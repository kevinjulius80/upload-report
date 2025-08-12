package com.jatismobile.uploadreport.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.jatismobile.uploadreport.helper.builder.ErrorResponseBuilder;
import com.jatismobile.uploadreport.helper.builder.ResponseBuilder;
import com.jatismobile.uploadreport.helper.file.FileHelper;
import com.jatismobile.uploadreport.service.iservice.UploadReportService;
import com.jatismobile.uploadreport.util.AppErrorLogUtil;
import com.jatismobile.uploadreport.util.AppLogUtil;

@Service
public class UploadReportServiceImpl implements UploadReportService {

    @Autowired
    private ErrorResponseBuilder errorResponseBuilder;

    @Autowired
    private ResponseBuilder responseBuilder;

    @Autowired
    private FileHelper fileHelper;

    @Override
    public ResponseEntity<String> processUpload(String guid, MultipartFile file, String filePath, MultipartFile summaryFile, String summaryFilePath) {
        // if (file.isEmpty() || summaryFile.isEmpty()) {
        //     AppErrorLogUtil.WriteErrorLog(guid, "[UPLOAD FILE] | File is empty", "File is empty");
        //     return errorResponseBuilder.build(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error", "File is empty");
        // }

        // if (filePath.isEmpty() || summaryFilePath.isEmpty()) {
        //     AppErrorLogUtil.WriteErrorLog(guid, "[UPLOAD FILE] | File path is empty", "File path is empty");
        //     return errorResponseBuilder.build(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error", "File path is empty");
            
        // }

        try {
            AppLogUtil.WriteInfoLog(guid, "[UPLOAD FILE] | start upload file");
            if (!file.isEmpty()) {
                if (!fileHelper.createDirUploadFile(guid, filePath, file)) {
                    return errorResponseBuilder.build(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error", "Failed create directory using file");
                }   
            }
            AppLogUtil.WriteInfoLog(guid, "[UPLOAD FILE] | end upload file");

            AppLogUtil.WriteInfoLog(guid, "[UPLOAD FILE] | start upload summary file");
            if (!summaryFile.isEmpty()) {
                if (!fileHelper.createDirUploadFile(guid, summaryFilePath, summaryFile)) {
                    return errorResponseBuilder.build(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error", "Failed create directory using summary file");
                }
                
            }
            AppLogUtil.WriteInfoLog(guid, "[UPLOAD FILE] | end upload summary file");            

            String fileName = file.getOriginalFilename();
            String summaryFilename = summaryFile.getOriginalFilename();

            return responseBuilder.buildResponse(HttpStatus.OK, "File uploaded successfully", fileName, filePath, summaryFilename, summaryFilePath);
        } catch (Exception e) {
            AppErrorLogUtil.WriteErrorLog(guid, "Internal Server Error", e.getMessage());
            return errorResponseBuilder.build(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error", e.getMessage());
        }


    }
    
}
