package com.jatismobile.uploadreport.helper.builder;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import com.jatismobile.uploadreport.pojo.response.UploadReportResponsePojo;
import com.google.gson.Gson;

@Component
public class ResponseBuilder {

    @Autowired
    Gson gson;
    
    public ResponseEntity<String> buildResponse(HttpStatus status, String message, String fileName, String filePath, String summaryFileName, String summaryFilePath) {
        UploadReportResponsePojo uploadReportResponsePojo = new UploadReportResponsePojo();
        uploadReportResponsePojo.setMessage(message);
        uploadReportResponsePojo.setFileName(fileName);
        uploadReportResponsePojo.setFilePath(filePath);
        uploadReportResponsePojo.setSummaryFile(summaryFileName);
        uploadReportResponsePojo.setSummaryFilePath(summaryFilePath);

        return ResponseEntity.status(status).body(gson.toJson(uploadReportResponsePojo));
    }

}
