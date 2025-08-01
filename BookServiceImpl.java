package com.example.demo.serviceImpl;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Entity.Book;
import com.example.demo.Repository.BookRepository;
import com.example.demo.service.BookService;

@Service
public class BookServiceImpl implements BookService {

	@Autowired
	private BookRepository bookRepository;
	
	@Override
	public Book addBook(Book book) 
	{
		book.setAddedAt(new Date());
	    book.setUpdatedAt(new Date());
		bookRepository.save(book);
		return book;
	}

	@Override
	public Book searchBook(Book book) 
	{
		Book b=new Book();
		
		book= bookRepository.findBookByName(book.getName());
		
		if(book != null)
		{
			book.setMessage("Book Found");
			book.setStatuscode("1");
			b= book;
			return b;
		}
		else
		{
			b.setMessage("Book not Found! Try Another Book");
			b.setStatuscode("0");
			return b;
		}
	}

	@Override
	public List<Book> listBooks() {
		// TODO Auto-generated method stub
		return bookRepository.findAll();
	}
		
		//return book;
	}
