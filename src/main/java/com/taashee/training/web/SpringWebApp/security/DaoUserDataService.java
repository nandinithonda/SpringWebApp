package com.taashee.training.web.SpringWebApp.security;

import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.taashee.training.web.SpringWebApp.dao.HobbyRepository;

@Service
public class DaoUserDataService implements UserDetailsService{
    @Autowired
	HobbyRepository hobbyRepository;
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		
		return  hobbyRepository.getUserByUsername(username);
	}


	}
