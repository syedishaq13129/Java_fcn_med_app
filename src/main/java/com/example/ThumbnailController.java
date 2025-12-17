package com.example;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.core.io.FileSystemResource;
import org.springframework.http.MediaType;
import java.io.IOException;
import java.io.File;

@RestController
@RequestMapping("/api")
public class ThumbnailController {
    
    @PostMapping("/thumbnail")
    public String generateThumbnail(@RequestParam String videoPath) {
        try {
            String thumbnailPath = videoPath.replaceAll("\\.[^.]+$", "_thumb.jpg");
            
            ProcessBuilder pb = new ProcessBuilder(
                "ffmpeg", "-i", videoPath, "-vf", "scale=320:240", 
                "-frames:v", "1", "-y", thumbnailPath
            );
            
            Process process = pb.start();
            int exitCode = process.waitFor();
            
            if (exitCode == 0) {
                return "Thumbnail generated: " + thumbnailPath;
            } else {
                return "Error generating thumbnail";
            }
        } catch (IOException | InterruptedException e) {
            return "Error: " + e.getMessage();
        }
    }
    
    @GetMapping("/thumbnails/{filename}")
    public ResponseEntity<FileSystemResource> getThumbnail(@PathVariable String filename) {
        File file = new File("/app/movies/" + filename);
        if (file.exists()) {
            return ResponseEntity.ok()
                .contentType(MediaType.IMAGE_JPEG)
                .body(new FileSystemResource(file));
        }
        return ResponseEntity.notFound().build();
    }
}
