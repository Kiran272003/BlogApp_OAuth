package com.example.demo.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import com.example.demo.service.BlogService;
import com.example.demo.repository.*;


@RestController
@RequestMapping("/blogs")
public class BlogController {

	
	@Autowired
	BlogService blogService;
	
	
	@GetMapping
	public List<Blogs> getBlogs()
	{
		return blogService.getallBlogs();
		
	}
	
	
	@PostMapping
	public ResponseEntity<Blogs> addBlog(@RequestBody Blogs blog)
	{
		Blogs blogs = blogService.addBlog(blog);
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(blogs);
	}
	
	
}
