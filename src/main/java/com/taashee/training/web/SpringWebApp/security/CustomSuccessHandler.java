package com.taashee.training.web.SpringWebApp.security;

import java.io.IOException;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.web.DefaultRedirectStrategy;
import org.springframework.security.web.RedirectStrategy;
import org.springframework.security.web.authentication.SavedRequestAwareAuthenticationSuccessHandler;
import org.springframework.stereotype.Service;
@Service
public class CustomSuccessHandler extends SavedRequestAwareAuthenticationSuccessHandler
{
	private final RedirectStrategy redirectStrategy=new DefaultRedirectStrategy();
	
	public void onAuthenticationSuccess(HttpServletRequest request,HttpServletResponse response,Authentication authentication) throws IOException
	{
	   if(isAdminAuthority(authentication))
	   {
		   redirectStrategy.sendRedirect(request, response, "/addHobbyForm");
	   }
		
		else
		{
		redirectStrategy.sendRedirect(request, response, "/all");
		}
	}
	private boolean isAdminAuthority(Authentication authentication) {
		
		return authentication.getAuthorities().contains(new SimpleGrantedAuthority("ROLE_ADMIN"));
	}

}
