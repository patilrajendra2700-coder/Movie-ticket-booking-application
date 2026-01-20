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
import resource.TheaterResource;
import service.TheaterService;

@Slf4j
@RestController
@RequestMapping("/theater")
public class TheaterController {
      
	@Autowired
	private TheaterService theaterService;

	@PostMapping("/add")
	public ResponseEntity<TheaterResource> addUser(@RequestBody TheaterResource theaterResource) {

		return ResponseEntity.ok(theaterService.addTheater(theaterResource));
	}

	@GetMapping("/{id}")
	public ResponseEntity<TheaterResource> getUser(@PathVariable(name = "id") @Min(value = 1, message = "Theater Id Cannot be -ve") long id) {

		return ResponseEntity.ok(theaterService.getTheater(id));
	}
}
