package com.jatismobile.uploadreport.service.iservice;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public interface UploadReportService {
    ResponseEntity<String> processUpload(String guid, MultipartFile file, String filePath, MultipartFile summaryFile, String summaryFilePath);
}
