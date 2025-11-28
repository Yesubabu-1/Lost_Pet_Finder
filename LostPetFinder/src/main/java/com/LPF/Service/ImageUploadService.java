package com.LPF.Service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;

@Service
public class ImageUploadService {

    private final String uploadDir = "src/main/resources/static/uploads/";

    public String saveImage(MultipartFile file) throws IOException {
        if (file.isEmpty()) return null;

        String filePath = uploadDir + file.getOriginalFilename();
        File saveFile = new File(filePath);
        file.transferTo(saveFile);

        return "/uploads/" + file.getOriginalFilename();
    }
}
