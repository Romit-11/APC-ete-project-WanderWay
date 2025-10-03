package com.wanderway.controllers;

import com.wanderway.models.*;
import com.wanderway.repositories.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.*;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private static final String UPLOAD_DIR = "uploads/";

    @Autowired private UserRepository userRepository;
    @Autowired private BlogRepository blogRepository;
    @Autowired private GalleryRepository galleryRepository;
    @Autowired private HotelRepository hotelRepository;

    @GetMapping("/dashboard")
    public String dashboard() {
        return "admin-dashboard";
    }

    // Users
    @GetMapping("/users")
    public String viewUsers(Model model) {
        model.addAttribute("users", userRepository.findAll());
        return "admin-users";
    }

    // Blogs
    @GetMapping("/blogs")
    public String viewBlogs(Model model) {
        model.addAttribute("blogs", blogRepository.findAll());
        return "admin-blogs";
    }

    @GetMapping("/blogs/delete/{id}")
    public String deleteBlog(@PathVariable Long id) {
        blogRepository.deleteById(id);
        return "redirect:/admin/blogs";
    }

    // Gallery
    @GetMapping("/gallery")
    public String viewGallery(Model model) {
        model.addAttribute("images", galleryRepository.findAll());
        return "admin-gallery";
    }

    @GetMapping("/gallery/delete/{id}")
    public String deleteImage(@PathVariable Long id) {
        galleryRepository.deleteById(id);
        return "redirect:/admin/gallery";
    }

    // Hotels
    @GetMapping("/hotels")
    public String viewHotels(Model model) {
        model.addAttribute("hotels", hotelRepository.findAll());
        return "admin-hotels";
    }

    @GetMapping("/hotels/new")
    public String addHotelForm(Model model) {
        model.addAttribute("hotel", new Hotel());
        return "add-hotel";
    }

    @PostMapping("/hotels")
    public String addHotel(@ModelAttribute Hotel hotel,
                           @RequestParam("imageFile") MultipartFile file) throws IOException {
        if (!file.isEmpty()) {
            File folder = new File(UPLOAD_DIR);
            if (!folder.exists()) folder.mkdirs();
            Path filePath = Paths.get(UPLOAD_DIR, file.getOriginalFilename());
            Files.write(filePath, file.getBytes());
            hotel.setImage(file.getOriginalFilename());
        }
        hotelRepository.save(hotel);
        return "redirect:/admin/hotels";
    }



    @GetMapping("/hotels/delete/{id}")
    public String deleteHotel(@PathVariable Long id) {
        hotelRepository.deleteById(id);
        return "redirect:/admin/hotels";
    }


    @GetMapping("/hotels/edit/{id}")
    public String editHotelForm(@PathVariable Long id, Model model) {
        Hotel hotel = hotelRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid hotel Id:" + id));
        model.addAttribute("hotel", hotel);
        return "edit-hotel";
    }

    @PostMapping("/hotels/update/{id}")
    public String updateHotel(@PathVariable Long id,
                              @ModelAttribute Hotel hotel,
                              @RequestParam("imageFile") MultipartFile file) throws IOException {
        Hotel existingHotel = hotelRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid hotel Id:" + id));

        existingHotel.setName(hotel.getName());
        existingHotel.setLocation(hotel.getLocation());
        existingHotel.setPricePerNight(hotel.getPricePerNight());

        if (!file.isEmpty()) {
            File folder = new File(UPLOAD_DIR);
            if (!folder.exists()) folder.mkdirs();
            Path filePath = Paths.get(UPLOAD_DIR, file.getOriginalFilename());
            Files.write(filePath, file.getBytes());
            existingHotel.setImage(file.getOriginalFilename());
        }

        hotelRepository.save(existingHotel);
        return "redirect:/admin/hotels";
    }

}
