package config;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import exception.NotFoundException;
import jakarta.persistence.EntityNotFoundException;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(EntityNotFoundException.class)
	public ResponseEntity<ErrorResponse> handleEntityNotFound(EntityNotFoundException ex) {
		log.error("Entity not found: {}", ex.getMessage());
		String message = ex.getMessage();
		// Check if it's a movie search and format accordingly
		if (message.contains("Movie not found")) {
			message = message.replace("Movie not found:", "Movie not found with id: ");
		}
		ErrorResponse error = ErrorResponse.builder()
			.status(HttpStatus.NOT_FOUND.value())
			.message(message)
			.build();
		return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
	}

	@ExceptionHandler(NotFoundException.class)
	public ResponseEntity<ErrorResponse> handleNotFound(NotFoundException ex) {
		log.error("Resource not found: {}", ex.getMessage());
		String message = ex.getMessage();
		// Check if it's a movie search by title and format accordingly
		if (message.contains("Movie not found")) {
			message = message.replace("Movie not found:", "Movie not found with title: ");
		}
		ErrorResponse error = ErrorResponse.builder()
			.status(HttpStatus.NOT_FOUND.value())
			.message(message)
			.build();
		return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
	}

	@ExceptionHandler(Exception.class)
	public ResponseEntity<ErrorResponse> handleGenericException(Exception ex) {
		log.error("Internal server error: ", ex);
		ErrorResponse error = ErrorResponse.builder()
			.status(HttpStatus.INTERNAL_SERVER_ERROR.value())
			.message("Internal Server Error: " + ex.getMessage())
			.build();
		return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
	}
}
