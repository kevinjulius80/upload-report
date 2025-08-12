package com.jatismobile.uploadreport.helper.file;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import com.jatismobile.uploadreport.helper.logger.LoggerHelper;
import com.jatismobile.uploadreport.util.AppLogUtil;

@Component
public class FileHelper {
    @Autowired
	private LoggerHelper helperLogger;
	
	/**
	 * 
	 * @param guid
	 * @param filePath
	 * @param file
	 *
	 */
	public boolean createDirUploadFile(String guid, String filePath, MultipartFile file)  {
		/**
		 * 
		 * try block initiate directory
		 * 
		 */
		try {
			final File uploadDirectory = new File(filePath);
			if(!uploadDirectory.exists()) {
				if(!uploadDirectory.mkdirs()) {
					AppLogUtil.WriteErrorLog(guid,
                            "[MAKE DIRECTORY]", 
							"Failed processing when trying create directory Failed create directory using file");
					return false;
				}else {
					/**
					 * 
					 * try block assign file to byte and create path directory
					 * 
					 */
					try {
						final byte[] fileUploaded = file.getBytes();
						final String filePathResult = filePath.concat(File.separator).concat(file.getOriginalFilename());
						/**
						 * 
						 * try block get file path directory
						 * 
						 */
						try {
							final Path path = Paths.get(filePathResult);
							/**
							 * 
							 * try block write file
							 * 
							 */
							try {
								Files.write(path, fileUploaded);
								return true;
								/**
								 * 
								 * catch block write file
								 * 
								 */
							} catch (Exception e) {
                                AppLogUtil.WriteErrorLog(guid,
                            "[MAKE DIRECTORY] | Failed processing when trying create directory when write file", 
							helperLogger.getStackTrace(e));
								return false;
							}
							/**
							 * 
							 * catch block get file path directory
							 * 
							 */
						} catch (Exception e) {
							AppLogUtil.WriteErrorLog(guid, 
                                    "[MAKE DIRECTORY] | Failed processing when trying create directory when get file path",
									helperLogger.getStackTrace(e));
							return false;
						}
						/**
						 * 
						 * catch block assign file to byte and create path directory
						 * 
						 */
					} catch (Exception e) {
						AppLogUtil.WriteErrorLog(guid,  
								"[MAKE DIRECTORY] | Failed processing when trying create directory on assign file to byte and create path directory",
								helperLogger.getStackTrace(e));
						return false;
					}
				}
			}else {
				AppLogUtil.WriteErrorLog(guid,  
						"[MAKE DIRECTORY]Failed processing when trying create directory",
						"Directory already exist");
				return false;
			}
			/**
			 * 
			 * catch block initiate directory
			 * 
			 */
		} catch (Exception e) {
			AppLogUtil.WriteErrorLog(guid, 
					"[MAKE DIRECTORY] | Failed processing create directory when initiate directory",
					helperLogger.getStackTrace(e));
			return false;
		}
	}
}
