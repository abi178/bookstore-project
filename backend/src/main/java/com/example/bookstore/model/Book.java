package com.example.bookstore.model;

import java.math.BigDecimal;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "books")
public class Book {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@NotBlank(message = "Title must not be blank")
	private String title;
	@NotBlank(message = "Author must not be blank")
	private String author;
	
	private String publisher;
	
	private String genre;
	
	@Column(precision = 10, scale = 2)
	@Positive(message = "Price must be greater than zero")
	private BigDecimal price;
	
	@Min(value = 1400, message = "Publication year must be realistic")
	private Integer publicationYear;
	
	@Column(unique = true)
	private String isbn;
	
	private String language;
	
	@Column(columnDefinition = "TEXT")
	private String description;
	

}
