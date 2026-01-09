package com.example.bookstore.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.bookstore.model.Book;
import com.example.bookstore.service.BookService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@CrossOrigin(origins = {"http://127.0.0.1:5500",
                      "http://localhost:3000"})
@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookController {
	private final BookService bSer;
	
	@PostMapping
	public ResponseEntity<?>createBook(@Valid @RequestBody Book book) {
		try {
		    return new ResponseEntity<>(bSer.createBook(book), HttpStatus.CREATED);
		} catch (Exception e) {
			return error(HttpStatus.BAD_REQUEST, e);
		}
	}
	
	@GetMapping
	public ResponseEntity<?>getAllBooks() {
		try {
			return ResponseEntity.ok(bSer.getAllBooks());
		} catch (Exception e) {
			return error(HttpStatus.INTERNAL_SERVER_ERROR, e);
			}
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<?>getBookById(@PathVariable Long id) {
		try {
			return ResponseEntity.ok(bSer.getBookById(id));
		} catch (RuntimeException e) {
			return error(HttpStatus.NOT_FOUND, e);
		  }
	} 
	
	@PutMapping("/{id}")
	public ResponseEntity<?>updateBookPut(
			@PathVariable Long id, 
			@Valid @RequestBody Book book)
	{
		try {
		return ResponseEntity.ok(bSer.updateBook(id, book));
		} catch (RuntimeException e) {
			return error(HttpStatus.NOT_FOUND, e);
		}
	}
	
	@PatchMapping("/{id}")
	public ResponseEntity<?>updateBookPatch(
			@PathVariable Long id,
			@RequestBody Book book) {
		try {
		return ResponseEntity.ok(bSer.updateBook(id, book));
		} catch (RuntimeException e) {
			return error(HttpStatus.NOT_FOUND, e);
		}
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<?>deleteBook(@PathVariable Long id) {
		try {
		bSer.deleteBook(id);
		return ResponseEntity.noContent().build();
		} catch (RuntimeException e) {
			return error(HttpStatus.NOT_FOUND, e);
		}
	}
	private ResponseEntity<String> error(HttpStatus status, Exception e) {
		return ResponseEntity
				.status(status)
				.body(e.getMessage());
	}

}
