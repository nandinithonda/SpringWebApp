package com.taashee.training.web.SpringWebApp.security;
import static com.taashee.training.web.SpringWebApp.security.UserPermission.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;

import static com.taashee.training.web.SpringWebApp.security.UserRole.ADMIN;
import static com.taashee.training.web.SpringWebApp.security.UserRole.USER;

@Configuration
@EnableWebSecurity
public class ApplicationSecurityConfig extends WebSecurityConfigurerAdapter {

   
    private CustomSuccessHandler successHandler; 
    private PasswordEncoder passwordEncoder;
 
    private UserDetailsService userDetailsService;
    
    
    
    @Autowired
    public ApplicationSecurityConfig(CustomSuccessHandler successHandler, PasswordEncoder passwordEncoder,
			UserDetailsService userDetailsService) {
		this.successHandler = successHandler;
		this.passwordEncoder = passwordEncoder;
		String encodedPassword=this.passwordEncoder.encode("password");
	    System.out.println("password:"+encodedPassword);
		this.userDetailsService = userDetailsService;
	}

	@Override
    protected void configure(HttpSecurity http) throws Exception {
        http.csrf().disable()
            .authorizeRequests()
            .antMatchers("/", "index", "/css/").permitAll()
           .antMatchers(HttpMethod.POST,"/api/**").hasAuthority(WRITE.getPermission())
           .antMatchers(HttpMethod.PUT,"/api/**").hasAuthority(WRITE.getPermission())
           .antMatchers(HttpMethod.DELETE,"/api/**").hasAuthority(WRITE.getPermission())
           .antMatchers(HttpMethod.GET,"/api/**").hasAuthority(READ.getPermission())
            .anyRequest().authenticated()
            .and()
           
           // .httpBasic();
            .formLogin()
            .successHandler(successHandler)
            .and().logout();
          
    }

    @Override
    protected void configure(AuthenticationManagerBuilder auth) throws Exception {
        auth.authenticationProvider(daoAuthenticationProvider());
    }

    @Bean
    public DaoAuthenticationProvider daoAuthenticationProvider() {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setUserDetailsService(userDetailsService);
        provider.setPasswordEncoder(passwordEncoder);
        return provider;
      }

    @Bean
    public UserDetailsService userDetailsService() {
       
        UserDetails nandini = User.builder()
            .username("nandini")
            .password(passwordEncoder.encode("$2a$10$.d.zvwZ.Rfcu9BLJn19yx.x9MaAGy2oxY.1AFNuJIRKFBS0wstSfG")) 
            .authorities(ADMIN.getGrantedAuthorities())
            .build();

        UserDetails prasanna = User.builder()
            .username("prasanna")
            .password(passwordEncoder.encode("$2a$10$.d.zvwZ.Rfcu9BLJn19yx.x9MaAGy2oxY.1AFNuJIRKFBS0wstSfG"))
            .authorities(USER.getGrantedAuthorities())
            .build();

        return new InMemoryUserDetailsManager(nandini, prasanna);
    }
}
