package com.taashee.training.web.SpringWebApp.security;

import java.util.Set;
import java.util.stream.Collectors;
import static com.taashee.training.web.SpringWebApp.security.UserPermission.READ;
import static com.taashee.training.web.SpringWebApp.security.UserPermission.WRITE;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;


public enum UserRole {
  ADMIN(Set.of(READ,WRITE)),
 USER(Set.of(READ));
	
   private final Set<UserPermission> permissions;

private UserRole(Set<UserPermission> permissions) {
	this.permissions = permissions;
}

public Set<UserPermission> getPermissions(){
	return permissions;
}

   public Set<SimpleGrantedAuthority> getGrantedAuthorities()
   {
	   Set<SimpleGrantedAuthority>  grantedAuthorities=getPermissions().stream().map(permission->new SimpleGrantedAuthority(permission.getPermission())).collect(Collectors.toSet());
      return grantedAuthorities;
   }

   
}
