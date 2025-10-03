package com.wanderway.controllers;

import com.wanderway.models.Gallery;
import com.wanderway.repositories.GalleryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.*;

@Controller
@RequestMapping("/gallery")
public class GalleryController {

    private static final String UPLOAD_DIR = "uploads/";

    @Autowired
    private GalleryRepository galleryRepository;

    // Show all gallery images
    @GetMapping
    public String gallery(Model model, Authentication authentication) {
        model.addAttribute("images", galleryRepository.findAll());
        model.addAttribute("username", authentication != null ? authentication.getName() : null);
        return "gallery";
    }

    // Upload new image
    @PostMapping("/upload")
    public String uploadImage(@RequestParam("file") MultipartFile file,
                              @RequestParam("location") String location,
                              Authentication authentication) throws IOException {
        if (!file.isEmpty()) {
            File folder = new File(UPLOAD_DIR);
            if (!folder.exists()) folder.mkdirs();

            Path filePath = Paths.get(UPLOAD_DIR, file.getOriginalFilename());
            Files.write(filePath, file.getBytes());

            Gallery gallery = new Gallery();
            gallery.setFileName(file.getOriginalFilename());
            gallery.setLocation(location);
            gallery.setUploader(authentication.getName()); // auto-assign uploader
            galleryRepository.save(gallery);
        }
        return "redirect:/gallery";
    }

    // Delete image (only uploader can delete)
    @GetMapping("/delete/{id}")
    public String deleteImage(@PathVariable Long id, Authentication authentication) {
        Gallery image = galleryRepository.findById(id).orElseThrow();
        if (image.getUploader().equals(authentication.getName())) {
            galleryRepository.delete(image);
            try {
                Files.deleteIfExists(Paths.get(UPLOAD_DIR, image.getFileName()));
            } catch (IOException ignored) {}
        }
        return "redirect:/gallery";
    }
}
