package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.Entity.Book;

@Service
public interface BookService {

	public Book addBook(Book book);
	public Book searchBook(Book book);
	
	public List<Book>listBooks();
}
