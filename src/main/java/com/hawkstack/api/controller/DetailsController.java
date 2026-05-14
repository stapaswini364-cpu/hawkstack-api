package com.hawkstack.api.controller;

import com.hawkstack.api.dto.DetailsDTO;
import com.hawkstack.api.repository.DetailsRepository;
import com.hawkstack.api.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.File;
import java.io.IOException;
import java.util.List;
import com.hawkstack.api.entity.Details;

@RestController
@RequestMapping("/details")
public class DetailsController {

    @Autowired
    private DetailsRepository detailsRepository;

    @Autowired
    private JwtUtil jwtUtil;

    private Long getUserIdFromToken(String token) {
        String jwt = token.substring(7);
        String username = jwtUtil.extractUsername(jwt);
        return 1L; // Temp: UserService se actual id nikal lena
    }

    @PostMapping
    public ResponseEntity<Details> create(@RequestBody DetailsDTO dto, @RequestHeader("Authorization") String token) {
        Details details = new Details();
        details.setName(dto.getName());
        details.setEmail(dto.getEmail());
        details.setCountryCode(dto.getCountryCode());
        details.setPhone(dto.getPhone());
        details.setAddress(dto.getAddress());
        details.setUserId(getUserIdFromToken(token));
        return ResponseEntity.ok(detailsRepository.save(details));
    }

    @GetMapping
    public ResponseEntity<List<Details>> getAll(@RequestHeader("Authorization") String token) {
        Long userId = getUserIdFromToken(token);
        return ResponseEntity.ok(detailsRepository.findByUserId(userId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Details> update(@PathVariable Long id, @RequestBody DetailsDTO dto) {
        Details details = detailsRepository.findById(id).orElseThrow();
        details.setName(dto.getName());
        details.setEmail(dto.getEmail());
        details.setCountryCode(dto.getCountryCode());
        details.setPhone(dto.getPhone());
        details.setAddress(dto.getAddress());
        return ResponseEntity.ok(detailsRepository.save(details));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        detailsRepository.deleteById(id);
        return ResponseEntity.ok("Deleted");
    }

    @PostMapping("/upload-pdf/{id}")
    public ResponseEntity<String> uploadPdf(@PathVariable Long id, @RequestParam("file") MultipartFile file) throws IOException {
        String filePath = "uploads/" + file.getOriginalFilename();
        new File("uploads").mkdirs();
        file.transferTo(new File(filePath));

        Details details = detailsRepository.findById(id).orElseThrow();
        details.setPdfPath(filePath);
        detailsRepository.save(details);
        return ResponseEntity.ok("PDF Uploaded: " + filePath);
    }

    @PostMapping("/upload-video/{id}")
    public ResponseEntity<String> uploadVideo(@PathVariable Long id, @RequestParam("file") MultipartFile file) throws IOException {
        String filePath = "uploads/" + file.getOriginalFilename();
        new File("uploads").mkdirs();
        file.transferTo(new File(filePath));

        Details details = detailsRepository.findById(id).orElseThrow();
        details.setVideoPath(filePath);
        detailsRepository.save(details);
        return ResponseEntity.ok("Video Uploaded: " + filePath);
    }
}