package com.taashee.training.web.SpringWebApp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.taashee.training.web.SpringWebApp.config.CustomAppConfiguration;
import com.taashee.training.web.SpringWebApp.dao.HobbyJdbcDAO;
import com.taashee.training.web.SpringWebApp.dao.HobbyRepository;
import com.taashee.training.web.SpringWebApp.model.Hobby;

@Service
public class HobbyService {
   private final HobbyJdbcDAO hobbyDAO;
   
   private CustomAppConfiguration customApp;
   private final HobbyRepository hobbyRepository;
   
   @Autowired
	public HobbyService(HobbyJdbcDAO hobbyDAO,HobbyRepository hobbyRepository) {
	this.hobbyDAO = hobbyDAO;
	this.hobbyRepository =hobbyRepository;
   }
	public List<Hobby> getAllHobbies()
	{   
		//System.out.println(customApp.getUrl() + " | " + customApp.getState());
		return hobbyRepository.findAll();
	}
	public void addHobby(String name, String added_by, String type) {
		
    hobbyDAO.addHobby(name,added_by,type);
	}
	public Hobby getHobbyById(int id) {
	
		//return hobbyDAO.getHobbyById(id);
		return hobbyRepository.findById(id).orElse(new Hobby());
	}
	public void updateHobby(Hobby hobby) {
		
		//int rowsAffected=hobbyDAO.updateHobby(hobby);
		hobbyRepository.save(hobby);
	}
	public void deleteHobby(int id) {
		
	//	int rowsAffected=hobbyDAO.deleteHobby(id);
		hobbyRepository.deleteById(id);
	}
}
