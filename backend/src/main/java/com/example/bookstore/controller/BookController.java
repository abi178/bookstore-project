package com.example.bookstore.controller;

import java.util.List;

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
	public ResponseEntity<Book>createBook(@Valid @RequestBody Book book) {
		Book savedBook = bSer.createBook(book);
		return new ResponseEntity<>(savedBook, HttpStatus.CREATED);
	}
	
	@GetMapping
	public ResponseEntity<List<Book>>getAllBooks() {
		return ResponseEntity.ok(bSer.getAllBooks());
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Book>getBookById(@PathVariable Long id) {
		return ResponseEntity.ok(bSer.getBookById(id));
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Book>updateBookPut(
			@PathVariable Long id, 
			@Valid @RequestBody Book book)
	{
		Book updatedBook = bSer.updateBook(id, book);
		return ResponseEntity.ok(updatedBook);
	}
	
	@PatchMapping("/{id}")
	public ResponseEntity<Book>updateBookPatch(
			@PathVariable Long id,
			@RequestBody Book book) {
		Book updatedBook = bSer.updateBook(id, book);
		return ResponseEntity.ok(updatedBook);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void>deleteBook(@PathVariable Long id) {
		bSer.deleteBook(id);
		return ResponseEntity.noContent().build();
	}

}
