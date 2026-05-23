package com.transcriptor.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.transcriptor.services.AudioUploadService;

@RestController
public class AudioUploadController{
    
    private AudioUploadService audioUploadService;

    public AudioUploadController(AudioUploadService audioUploadService){
        this.audioUploadService = audioUploadService;
    }

    @PostMapping("/upload")
    public ResponseEntity<String> uploadAudio(
        @RequestParam("file") MultipartFile file
    )throws Exception{

        System.out.println("enters in audioUpload Controller");

        String transcript = audioUploadService.processAudio(file);

        System.out.println("transcript");

        return ResponseEntity.ok(transcript);
    }
}
