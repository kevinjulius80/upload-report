package com.jatismobile.uploadreport.pojo.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.gson.annotations.SerializedName;

import lombok.Data;

@Data
public class UploadReportResponsePojo {
    
    @SerializedName("message")
    @JsonProperty("message")
    private String message;

    @SerializedName("file_name")
    @JsonProperty("file_name")
    private String fileName;

    @SerializedName("file_path")
    @JsonProperty("file_path")
    private String filePath;

    @SerializedName("summary_file")
    @JsonProperty("summary_file")
    private String summaryFile;

    @SerializedName("summary_file_path")
    @JsonProperty("summary_file_path")
    private String summaryFilePath;

}
