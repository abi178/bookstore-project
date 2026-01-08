package com.example.bookstore.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.bookstore.model.Book;
import com.example.bookstore.repo.BookRepository;
import com.example.bookstore.service.BookService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService{
	
	private final BookRepository bRepo;
	
	//create book
	@Override
	public Book createBook(Book book) {
		return bRepo.save(book);
	}
	
	// get all books
	@Override
	public List<Book> getAllBooks() {
		return bRepo.findAll();
	}
	
	//get one book 
	@Override
	public Book getBookById(Long id) {
		return bRepo.findById(id)
				.orElseThrow(() -> new RuntimeException("Book not found with id: "+id));
	}
	
	//update book
	@Override
	public Book updateBook(Long id, Book book) {
		Book existingBook = getBookById(id);
		
		if (book.getTitle() != null)
		    existingBook.setTitle(book.getTitle());
		if (book.getAuthor() != null)
			existingBook.setAuthor(book.getAuthor());
		if (book.getPublisher() != null)
		    existingBook.setPublisher(book.getPublisher());
		if (book.getGenre() != null)
		    existingBook.setGenre(book.getGenre());
		if (book.getPrice() != null)
		    existingBook.setPrice(book.getPrice());
		if (book.getPublicationYear() != null)
		    existingBook.setPublicationYear(book.getPublicationYear());
		if (book.getIsbn() != null)
		    existingBook.setIsbn(book.getIsbn());
		if (book.getLanguage() != null)
		    existingBook.setLanguage(book.getLanguage());
		if (book.getDescription() != null)
		    existingBook.setDescription(book.getDescription());
		
		return bRepo.save(existingBook);
	}
	
	//delete book
	@Override
	public void deleteBook(Long id) {
		bRepo.deleteById(id);
		
	}

}
