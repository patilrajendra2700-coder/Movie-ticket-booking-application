package controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.constraints.Min;
import lombok.extern.slf4j.Slf4j;
import resource.UserResource;
import service.UserService;

@Slf4j
@RestController
@RequestMapping("/user")
public class UserController {
     
	@Autowired
	private UserService userService;

	@PostMapping("/signup")
	public ResponseEntity<UserResource> addUser(@RequestBody UserResource userResource) {
		return ResponseEntity.ok(userService.addUser(userResource));
	}

	@GetMapping("/{id}")
	public ResponseEntity<UserResource> getUser(@PathVariable(name = "id") @Min(value = 1, message = "User Id Cannot be -ve") long id) {
		return ResponseEntity.ok(userService.getUser(id));
	}
}
