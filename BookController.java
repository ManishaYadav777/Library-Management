package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Entity.Book;
import com.example.demo.Entity.Users;
import com.example.demo.service.BookService;

@RestController
@RequestMapping("/api/book")
public class BookController {

	@Autowired
	private BookService bookService;
	
	@PostMapping
	public String addBook(@RequestBody Book book) {
		// TODO Auto-generated method stub
		bookService.addBook(book);
		return "Login";
	}
	
	@GetMapping
	public Book searchBook(@RequestBody Book book)
	{
		book= bookService.searchBook(book);
		
		return book;
	}
}
