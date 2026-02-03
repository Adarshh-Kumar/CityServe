package com.example.cityServe.Controller;

import com.example.cityServe.Entity.Fields;
import com.example.cityServe.cityRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

@RestController
@CrossOrigin // allows React frontend
public class Controller {

    @Autowired
    private cityRepo repo;

    private static final String UPLOAD_DIR = System.getProperty("user.dir") + "/uploads/";

    // ===== POST — submit form + image =====
    @PostMapping("/submit")
    public String info(
            @RequestParam String name,
            @RequestParam String phone,
            @RequestParam String email,
            @RequestParam String city,
            @RequestParam String query,
            @RequestParam MultipartFile image
    ) throws IOException {

        if (image.isEmpty()) {
            return "Image is required";
        }

        // Create folder if not exists
        File dir = new File(UPLOAD_DIR);
        if (!dir.exists()) dir.mkdirs();

        String imageName = image.getOriginalFilename();
        File destFile = new File(UPLOAD_DIR + imageName);
        image.transferTo(destFile);

        // Save entity
        Fields data = new Fields();
        data.setName(name);
        data.setPhone(phone);
        data.setEmail(email);
        data.setCity(city);
        data.setQuery(query);
        data.setImageName(imageName);

        repo.save(data);

        return "Saved successfully!";
    }

    // ===== GET — fetch all submissions =====
    @GetMapping("/admin/all")
    public List<Fields> getAll() {
        return repo.findAll();
    }

    // ===== GET — serve image =====
    @GetMapping("/image/{name}")
    public ResponseEntity<Resource> getImage(@PathVariable String name) throws MalformedURLException {
        Path path = Paths.get(UPLOAD_DIR + name);
        Resource resource = new UrlResource(path.toUri());

        String contentType = "image/jpeg";
        if (name.endsWith(".png")) contentType = "image/png";
        else if (name.endsWith(".gif")) contentType = "image/gif";

        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(contentType))
                .body(resource);
    }
}
