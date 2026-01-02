package com.taashee.training.web.SpringWebApp.model;

import java.util.Collection;
import java.util.Objects;
import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.taashee.training.web.SpringWebApp.security.UserRole;
import javax.persistence.Id;

@Entity(name="hobby")
public class Hobby implements UserDetails{
	@Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
	private int id;
	private String name;
	private String added_by;
	private String type;
	private String  username;
	private String password;
	private String role;
	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	@Override
	public int hashCode() {
		return Objects.hash(added_by, id, name, type);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Hobby other = (Hobby) obj;
		return Objects.equals(added_by, other.added_by) && id == other.id && Objects.equals(name, other.name)
				&& Objects.equals(type, other.type);
	}

	public Hobby(int id, String name, String added_by, String type) {
		super();
		this.id = id;
		this.name = name;
		this.added_by = added_by;
		this.type = type;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAdded_by() {
		return added_by;
	}

	public void setAdded_by(String added_by) {
		this.added_by = added_by;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public Hobby() {
		
	}

	@Override
	public Set<SimpleGrantedAuthority> getAuthorities() {
		UserRole userRole=UserRole.USER;
		if(role.equalsIgnoreCase(UserRole.ADMIN.name()))
		{
			userRole=UserRole.ADMIN;
		}
		Set<SimpleGrantedAuthority>  permissions=userRole.getGrantedAuthorities();
		permissions.add(new SimpleGrantedAuthority("ROLE_"+ role) );
		return permissions;
	}

	@Override
	public boolean isAccountNonExpired() {
		
		return true;
	}

	@Override
	public boolean isAccountNonLocked() {
		
		return true;
	}

	@Override
	public boolean isCredentialsNonExpired() {
		
		return true;
	}

	@Override
	public boolean isEnabled() {
		
		return true;
	}
	
}
