package com.vc.controller;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.vc.dto.UserRequest;
import com.vc.entity.User;
import com.vc.exception.UserNotFoundException;
import com.vc.service.UserService;
import jakarta.validation.Valid;
@RestController
@RequestMapping("/users")
public class UserController {
	@Autowired
	private UserService service;
	@PostMapping("/insert")
	public ResponseEntity<User> insert(@RequestBody @Valid UserRequest usRequest) {
		
		User saveUser = service.saveUser(usRequest);
		ResponseEntity<User> responseEntity = new ResponseEntity<User>(saveUser,HttpStatus.CREATED);
		return responseEntity;
	}
	@PutMapping("/update/{usid}")
	public ResponseEntity<User> update(@PathVariable int usid,@Valid @RequestBody UserRequest us) throws UserNotFoundException {
		User updateUser = service.updateUser(usid, us);
		return ResponseEntity.ok(updateUser);	
	}
	@PatchMapping("/patchupdate/{usid}")
	public ResponseEntity<User> partial(@PathVariable int usid, @Valid @RequestBody UserRequest updates) throws UserNotFoundException {
	    User updatedUser = service.partialUpdateUser(usid, updates);
	    return ResponseEntity.ok(updatedUser);
	}
	
	@GetMapping("/getall")
	public ResponseEntity<List<User>> getall() {
			List<User> allUsers = service.getAllUsers();
			return ResponseEntity.ok(allUsers);
			//return ResponseEntity.ok(service.getAllUsers());
	}
	@GetMapping("/{id}")
	public ResponseEntity<User> getUser(@PathVariable int id) throws UserNotFoundException {
		return ResponseEntity.ok(service.getUser(id));
	}
	@DeleteMapping("/deleteid/{id}")
	public ResponseEntity<String> name(@PathVariable int id) throws UserNotFoundException {
		String message=service.deletebyid(id);
		 return ResponseEntity.ok(message);
	}
}