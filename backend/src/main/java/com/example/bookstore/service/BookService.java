package com.example.bookstore.service;

import java.util.List;

import com.example.bookstore.model.Book;

public interface BookService {
	
//	Create a new book
	Book createBook(Book book);
	
//	Get all books
	List<Book> getAllBooks();
	
//	Get one book by id
	Book getBookById(Long id);
	
//	Update a book
	Book updateBook(Long id, Book book);
	
//	Delete a book
	void deleteBook(Long id);
	

}
