package com.wanderway.repositories;

import com.wanderway.models.Gallery;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface GalleryRepository extends JpaRepository<Gallery, Long> {
    List<Gallery> findByUploader(String uploader);
}
