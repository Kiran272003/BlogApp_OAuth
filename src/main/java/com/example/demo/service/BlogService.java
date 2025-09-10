package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo.repository.*;
import com.example.demo.repository.BlogRepository;

@Service
public class BlogService {

	@Autowired
	private BlogRepository blogRepository;
	
	public List<Blogs> getallBlogs()
	{
		return blogRepository.findAll();
	}
	
	public Blogs addBlog(Blogs blog)
	{
		return blogRepository.save(blog);
	}
	
	
}
