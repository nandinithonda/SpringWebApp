package com.taashee.training.web.SpringWebApp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.taashee.training.web.SpringWebApp.model.Hobby;
import com.taashee.training.web.SpringWebApp.service.HobbyService;

@RestController
@RequestMapping("/api")
public class HobbyRestController {
	

private final HobbyService hobbyService;

@Autowired
public HobbyRestController(HobbyService hobbyService) {
	this.hobbyService = hobbyService;
}
    
@GetMapping
public ResponseEntity<List<Hobby>> showDefaultPage() {
	List<Hobby> hobbies=hobbyService.getAllHobbies();
    return  ResponseEntity.ok(hobbies);
}
@PostMapping
public ResponseEntity addHobby(@RequestParam("name") String name,
                       @RequestParam("added_by") String added_by,
                       @RequestParam("type") String type) {
    System.out.println("Received Parameters: name=" + name + ", added_by=" + added_by + ", type=" + type);
    hobbyService.addHobby(name, added_by, type);
    return new ResponseEntity(HttpStatus.CREATED);
}
@PutMapping
public ResponseEntity updateHobby(@RequestBody Hobby hobby)
{
hobbyService.updateHobby(hobby);
return new ResponseEntity(HttpStatus.OK);
}
@DeleteMapping
public ResponseEntity deleteHobby(@RequestParam("id") int id)
{
	hobbyService.deleteHobby(id);
	return new ResponseEntity(HttpStatus.OK);
}


}
