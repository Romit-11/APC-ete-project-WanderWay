package com.wanderway.controllers;

import com.wanderway.models.Blog;
import com.wanderway.repositories.BlogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/blogs")
public class BlogController {

    @Autowired
    private BlogRepository blogRepository;

    // List blogs
    @GetMapping
    public String listBlogs(Model model, Authentication authentication) {
        model.addAttribute("blogs", blogRepository.findAll());
        model.addAttribute("username", authentication != null ? authentication.getName() : null);
        return "blogs";
    }

    // Show add blog form
    @GetMapping("/new")
    public String showBlogForm(Model model) {
        model.addAttribute("blog", new Blog());
        return "add-blog";
    }

    // Add new blog
    @PostMapping
    public String addBlog(@ModelAttribute Blog blog, Authentication authentication) {
        blog.setAuthor(authentication.getName()); // auto-assign logged-in user
        blogRepository.save(blog);
        return "redirect:/blogs";
    }

    // Show edit blog form
    @GetMapping("/edit/{id}")
    public String editBlog(@PathVariable Long id, Model model, Authentication authentication) {
        Blog blog = blogRepository.findById(id).orElseThrow();
        if (!blog.getAuthor().equals(authentication.getName())) {
            return "redirect:/blogs?error=not_authorized";
        }
        model.addAttribute("blog", blog);
        return "edit-blog";
    }

    // Update blog
    @PostMapping("/update/{id}")
    public String updateBlog(@PathVariable Long id, @ModelAttribute Blog updatedBlog, Authentication authentication) {
        Blog blog = blogRepository.findById(id).orElseThrow();
        if (!blog.getAuthor().equals(authentication.getName())) {
            return "redirect:/blogs?error=not_authorized";
        }
        blog.setTitle(updatedBlog.getTitle());
        blog.setContent(updatedBlog.getContent());
        blogRepository.save(blog);
        return "redirect:/blogs";
    }

    // Delete blog
    @GetMapping("/delete/{id}")
    public String deleteBlog(@PathVariable Long id, Authentication authentication) {
        Blog blog = blogRepository.findById(id).orElseThrow();
        if (blog.getAuthor().equals(authentication.getName())) {
            blogRepository.delete(blog);
        }
        return "redirect:/blogs";
    }
}
