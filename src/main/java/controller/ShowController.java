package controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import lombok.extern.slf4j.Slf4j;
import resource.ShowResource;
import service.ShowService;

@Slf4j
@RestController
@RequestMapping("/show")
public class ShowController {
    
	@Autowired
	private ShowService showService;

	@GetMapping("/search")
	public ResponseEntity<List<ShowResource>> search(
			@RequestParam(name="city",required = true) String cityName,
			@RequestParam(name = "movieName", required = false) String movieName,
			@RequestParam(name =  "theaterName",required = false) String theaterName) {
		return ResponseEntity.ok(showService.searchShows(movieName,cityName,theaterName));
	}

	@PostMapping("/add")
	public ResponseEntity<ShowResource> addShow(@RequestBody ShowResource showResource) {
		ShowResource savedShow = showService.addShow(showResource);
		return ResponseEntity.ok(savedShow);
	}
}
