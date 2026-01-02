package com.taashee.training.web.SpringWebApp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.taashee.training.web.SpringWebApp.model.Hobby;
import com.taashee.training.web.SpringWebApp.service.HobbyService;

@Controller
//@RequestMapping("/hobby")
public class HobbyController {
    private final HobbyService hobbyService;
    
    @Autowired
    public HobbyController(HobbyService hobbyService) {
	
		this.hobbyService = hobbyService;
	}
    @GetMapping("/all")
    @PreAuthorize(value="hasRole('ADMIN')")
    public String showDefaultPage(ModelMap modelMap) {
    	List<Hobby> hobbies=hobbyService.getAllHobbies();
    	modelMap.put("hobbies", hobbies);
        return "hobby-list";
    }
	
	@GetMapping("/addHobbyForm")
	public String addHobbyForm()
	{
		return "save-hobby-form";
	}
	@PostMapping("/addHobby")
	public String addHobby(@RequestParam("name") String name,
	                       @RequestParam("added_by") String added_by,
	                       @RequestParam("type") String type,
	                       ModelMap modelMap) {
	    System.out.println("Received Parameters: name=" + name + ", added_by=" + added_by + ", type=" + type);
	    hobbyService.addHobby(name, added_by, type);
	    return showDefaultPage(modelMap);
	}
	@GetMapping("/updateHobbyForm")
	public String updateHobbyForm(@RequestParam("id") int id, ModelMap modelMap)
	{
		Hobby existingHobby=hobbyService.getHobbyById(id);
		modelMap.put("hobby",existingHobby);
		return "save-hobby-form";
	}
	@PostMapping("/updateHobby")
	public String updateHobby( @RequestParam("id") int id,@RequestParam("name") String name,
	                       @RequestParam("added_by") String added_by,
	                       @RequestParam("type") String type,
	                      
	                       ModelMap modelMap) {
	    System.out.println("Received Parameters: name=" + name + ", added_by=" + added_by + ", type=" + type);
	    hobbyService.updateHobby(new Hobby(id,name, added_by, type));
	    return showDefaultPage(modelMap);
	}
	@GetMapping("/deleteHobby")
	public String deleteHobby( @RequestParam("id") int id,
	                       ModelMap modelMap) {
	    System.out.println("Received Parameters: name=" + id );
	    hobbyService.deleteHobby(id);
	    return showDefaultPage(modelMap);
	}
}

