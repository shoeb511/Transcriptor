package com.transcriptor.services;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class AudioUploadService {
    
//     public String processAudio(MultipartFile file) throws Exception{

//         System.out.println("inside audio upload service.");
        
//         // save file
//         String fileLocation = saveFile(file);

//         // run whisper
//         runWhisper(fileLocation);

//         return readTranscript();
//     }

    
//     // public String saveFile(MultipartFile file) throws IOException{
        
//     //     String uploadDir = "uploads/";

//     //     File directory = new File(uploadDir);

//     //     if(!directory.exists()){
//     //         directory.mkdirs();
//     //     }

//     //     String filePath = uploadDir + file.getOriginalFilename();

//     //     file.transferTo(
//     //         new File(filePath));

//     //     System.out.println("file saved .");

//     //     return filePath;
//     // }

//     public String saveFile(MultipartFile file) throws IOException {
    
//     // Use absolute path instead of relative
//     String uploadDir = System.getProperty("user.home") + "/uploads/";

//     File directory = new File(uploadDir);

//     if (!directory.exists()) {
//         directory.mkdirs();
//     }

//     String filePath = uploadDir + file.getOriginalFilename();

//     // transferTo() needs an absolute path — convert to Path for safety
//     Path destinationPath = Paths.get(filePath).toAbsolutePath().normalize();
    
//     Files.copy(file.getInputStream(), destinationPath);

//     System.out.println("file saved at: " + destinationPath);

//     return destinationPath.toString();
// }

//     public void runWhisper(String filePath) throws Exception{

//         ProcessBuilder processBuilder = new ProcessBuilder(
//             "/home/abc/whisper.cpp/build/bin/whisper-cli",
//             "-m",
//             "/home/abc/whisper.cpp/models/ggml-base.bin",
//             "-f",
//             filePath,
//             "-of",
//             "transcript",
//             "-otxt"
//         );

//         processBuilder.redirectErrorStream(true);

//         Process process = processBuilder.start();

//         process.waitFor();

//         System.out.println("whisper ran");
//     }

//     private String readTranscript() throws IOException {

//         Path path = Paths.get("transcript.txt");
        
//         return Files.readString(path);                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       
//     }

        public String processAudio(MultipartFile file) throws Exception {
    System.out.println("inside audio upload service.");
    
    String baseDir = System.getProperty("user.home") + "/transcriptor/";
    new File(baseDir).mkdirs();
    
    String fileLocation = saveFile(file, baseDir);
    String transcriptPath = baseDir + "transcript"; // no .txt — whisper adds it
    
    runWhisper(fileLocation, transcriptPath);
    
    return readTranscript(transcriptPath + ".txt");
}

public String saveFile(MultipartFile file, String baseDir) throws IOException {
    String filePath = baseDir + file.getOriginalFilename();
    Path destinationPath = Paths.get(filePath).toAbsolutePath().normalize();
    Files.copy(file.getInputStream(), destinationPath);
    System.out.println("file saved at: " + destinationPath);
    return destinationPath.toString();
}

public void runWhisper(String filePath, String outputPath) throws Exception {
    ProcessBuilder processBuilder = new ProcessBuilder(
        "/home/abc/whisper.cpp/build/bin/whisper-cli",
        "-m", "/home/abc/whisper.cpp/models/ggml-base.bin",
        "-f", filePath,
        "-of", outputPath,   // now absolute path
        "-otxt"
    );

    // set working directory to your project folder
    processBuilder.directory(new File(System.getProperty("user.dir")));
    processBuilder.redirectErrorStream(true);

    Process process = processBuilder.start();
    String output = new String(process.getInputStream().readAllBytes());
    int exitCode = process.waitFor();

    System.out.println("Whisper output: " + output);
    System.out.println("Whisper exit code: " + exitCode);

    if (exitCode != 0) {
        throw new RuntimeException("Whisper failed: " + output);
    }

    System.out.println("whisper ran successfully");
}

private String readTranscript(String transcriptPath) throws IOException {
    Path path = Paths.get(transcriptPath).toAbsolutePath().normalize();
    System.out.println("Reading transcript from: " + path);
    return Files.readString(path);
}
}
