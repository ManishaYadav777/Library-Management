package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.demo.Entity.Book;
import com.example.demo.Entity.Users;
import com.example.demo.service.BookService;
//import com.example.demo.Repository.UserRepository;
import com.example.demo.service.UserService;

@Controller
public class ScreenController {
	
	/*
	 * @Autowired private UserRepository r;
	 */
	 
	@Autowired
	private UserService userService;
	
	@Autowired
	private BookService bookService;
	
	//For Home Page
		@GetMapping("/homepage")
		public String homepage()
		{
			return "Homepage";
		}
	
	//For Registration Form
	@GetMapping("/register")
	public String register()
	{
		return "Register";
	}
	
	@PostMapping("/doregister")
	public String doregister(@ModelAttribute("users") Users users,Model model, RedirectAttributes rediAt)
	{    
		this.userService.saveUsers(users);
		model.addAttribute("users",users);
		rediAt.addFlashAttribute("message","Successfully Registered!");
		return "Login";
	}
	
	//For Login Page
	@GetMapping("/login")
	public String login()
	{	
		return "Login";		
	}
	
	@PostMapping("/dologin")
	public String dologin(@ModelAttribute("users") Users users, Model model, RedirectAttributes redirectAtt)
	{
		
		Users response =this.userService.usersLogin(users);
		redirectAtt.addFlashAttribute("message","Login Successfull");
		if(response.getEmail()==null) 
		{
			redirectAtt.addFlashAttribute("message","User Not Found! Please Register");
			return "Register";
		}
		else 
		{
			if(response.getRole().equals("Admin")) 
			{
				return "addBook";
			}
			else if(response.getRole().equals("User"))
			{
				return "searchBook";
			}
			else
			{
				redirectAtt.addFlashAttribute("message","Wrong Ceredentials!");
				return "Login";
			}
		}
	}
	
		//For addBook Page
		@GetMapping("/addBook")
		public String addBook(Model model)
		{
			return "addBook";
		}
		
		@PostMapping("/doaddbook")
		public String doaddbook(@ModelAttribute("book") Book book, Model model)
		{
			this.bookService.addBook(book);
			return "addBookSuccess";
		}
		
		//For searchBook Page
		@GetMapping("/searchBook")
		public String searchBook(Model model)
		{
		
					return "searchBook";
		}
		
		//For Fetching Book
		@GetMapping("/fetchbook")
		public String fetchbook(Model model)
		{
		
					return "fetchbook";
		}
//		@GetMapping("/fetchbook")
//		public String fetchbook(@ModelAttribute("book") Book book, Model model)
//		{
//			List<Book> = bookService.listBooks();
//			model.addAttribute("book", book);
//			//this.bookService.searchBook(book);
//			//model.addAttribute("name",book.getName() );
//			return "fetchbook";
//		}
}
