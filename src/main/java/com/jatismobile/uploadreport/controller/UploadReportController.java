package com.jatismobile.uploadreport.controller;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.jatismobile.uploadreport.service.iservice.UploadReportService;

@RestController
public class UploadReportController {

    @Autowired
    private UploadReportService uploadReportService;

    @PostMapping(value = {"/uploadreport"})
    public ResponseEntity<String> uploadReport(
            @RequestParam("file") 
            MultipartFile file,
            @RequestParam("summaryFile")
            MultipartFile summaryFile,
            @RequestParam("filePath")
            String filePath,
            @RequestParam("summaryFilePath")
            String summaryFilePath
    ) {
        String guid = UUID.randomUUID().toString();

        ResponseEntity<String> responseEntity = uploadReportService.processUpload(guid, file, filePath, summaryFile, summaryFilePath);
        return responseEntity;
    }

    
}
