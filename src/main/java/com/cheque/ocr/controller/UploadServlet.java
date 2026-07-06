package com.cheque.ocr.controller;

import com.cheque.ocr.model.ChequeData;// Import the class that stores all extracted cheque information.
import com.cheque.ocr.util.OCRUtil;// Import the class that performs OCR using Tesseract.
import com.cheque.ocr.validation.ImageValidator;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;// Enables this servlet to accept uploaded files.
import javax.servlet.annotation.WebServlet;// Maps this servlet to a URL.
import javax.servlet.http.HttpServlet;// Base servlet class.
import javax.servlet.http.HttpServletRequest;// Represents everything sent FROM the browser.
import javax.servlet.http.HttpServletResponse;// Represents everything sent BACK to the browser.
import javax.servlet.http.Part;// Represents one uploaded file inside the HTTP request.
import java.io.File;// Used for creating folders/files.
import java.io.IOException;// Needed because file operations may fail.
import java.util.UUID;// Used to generate a unique filename.


@WebServlet("/upload") // Tells Tomcat this servlet accepts multipart/form-data
@MultipartConfig(
        fileSizeThreshold = 1024 * 1024 * 2,  // Files below 2MB remain in RAM before writing to disk.
        maxFileSize = 1024 * 1024 * 10,       // Reject files larger than 10MB.
        maxRequestSize = 1024 * 1024 * 50     // Total HTTP request cannot exceed 50MB.
)
public class UploadServlet extends HttpServlet { // UploadServlet inherits all HTTP handling features from HttpServlet.
    // Tomcat automatically calls this method whenever a POST request
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

       // Find a safe temporary folder on the operating system.
        String uploadPath = System.getProperty("java.io.tmpdir") + File.separator + "cheque_uploads";
        File uploadDir = new File(uploadPath); // Create a File object representing that folder.

        // If the folder doesn't already exist
        if (!uploadDir.exists()) {
            uploadDir.mkdirs(); //create one
        }

        try {

            Part filePart = request.getPart("file"); //extracts the uploaded file
            if (filePart == null || filePart.getSize() == 0) { // Check whether user uploaded anything.
                throw new IllegalArgumentException("No valid image asset detected in stream payload.");
            }


            String originalFileName = getFileName(filePart);  // Read original filename.
            String fileExtension = originalFileName.substring(originalFileName.lastIndexOf("."));  // Get extension.

            // Generate an isolated tracking string identifier to avoid disk overwrite collisions
            String uniqueFileName = UUID.randomUUID().toString() + fileExtension; // Generates a unique filename.
            String absoluteDiskFilePath = uploadPath + File.separator + uniqueFileName;// Build full file path.

            File savedFile = new File(absoluteDiskFilePath);

// Save uploaded image to the temporary folder
            filePart.write(absoluteDiskFilePath);

// Validate the uploaded image before OCR.
// If validation fails,
// ImageValidator throws an exception,

            ImageValidator.validate(savedFile, originalFileName);

// Image is valid, so start OCR
            ChequeData extractedContext = OCRUtil.extractChequeData(savedFile);

            // Store extracted data inside the current request allowing result.jsp to access it
            request.setAttribute("data", extractedContext);
            request.setAttribute("fileName", originalFileName);

            // Transfer control to result.jsp
            request.getRequestDispatcher("result.jsp").forward(request, response);

        } catch (Exception ex) {
            // If something fails.
            request.setAttribute("errorMessage", "Processing Failure: " + ex.getMessage());
            // Send user back to upload page.
            request.getRequestDispatcher("upload.jsp").forward(request, response);
        }
    }

    /* Helper method.
     Reads HTTP header: content-disposition
      and extracts filename="cheque.jpg",Returns: cheque.jpg */

    private String getFileName(Part part) {
        String contentHeader = part.getHeader("content-disposition");
        for (String contextToken : contentHeader.split(";")) {
            if (contextToken.trim().startsWith("filename")) {
                return contextToken.substring(contextToken.indexOf("=") + 2, contextToken.length() - 1);
            }
        }
        return "uploaded_asset.jpg";  // Default filename if browser doesn't provide one.
    }
}