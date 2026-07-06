package com.cheque.ocr.validation;

import java.awt.image.BufferedImage;
import java.io.File;
import java.util.Arrays;
import java.util.List;
import javax.imageio.ImageIO;

public class ImageValidator {

    private static final List<String> ALLOWED_EXTENSIONS = Arrays.asList("jpg", "jpeg", "png");

    // Allowed image extensions.
    private static final int MIN_WIDTH = 1000;  // Ensure image has enough pixels for OCR
    private static final int MIN_HEIGHT = 400;
    private static final double BLUR_THRESHOLD = 5.0; // Variance threshold for low contrast/blur

    public static void validate(File file, String fileName) throws IllegalArgumentException { // UploadServlet calls this.
        if (fileName == null || !fileName.contains(".")) {  // Verify filename exists.
            throw new IllegalArgumentException("Invalid file name configuration.");
        }

        // Extract extension.
        String ext = fileName.substring(fileName.lastIndexOf(".") + 1).toLowerCase();
        if (!ALLOWED_EXTENSIONS.contains(ext)) { // Check if extension is allowed.
            throw new IllegalArgumentException("Unsupported file format! Only JPG, JPEG, and PNG are allowed.");
        }

        // Check whether file actually exists.
        if (!file.exists() || file.length() == 0) {
            throw new IllegalArgumentException("Uploaded file image is empty or corrupted.");
        }

        try {
            // Read image into memory.
            BufferedImage image = ImageIO.read(file);
            if (image == null) { // If Java cannot decode image.

                throw new IllegalArgumentException("Failed to decode image content. File may be corrupted.");
            }

            // Check image resolution.
            int width = image.getWidth();
            int height = image.getHeight();
            if (width < MIN_WIDTH || height < MIN_HEIGHT) {
                throw new IllegalArgumentException(String.format(
                        "Image resolution too low (%dx%d)! Minimum required is %dx%d pixels for accurate OCR processing.",
                        width, height, MIN_WIDTH, MIN_HEIGHT
                ));
            }


            // Check blur / lighting.
            // Low variance = less details = blurrier img
            double variance = calculateEdgeVariance(image);
            if (variance < BLUR_THRESHOLD) {
                throw new IllegalArgumentException("Image is too blurry, dark, or lacks contrast. Please upload a clear, well-lit photo.");
            }

        } catch (IllegalArgumentException e) {
            throw e; // Pass validation rules straight through
        } catch (Exception e) {
            // Any unexpected image parsing failure.
            throw new IllegalArgumentException("Unable to analyze image quality: " + e.getMessage());
        }
    }

    /**
     algorithm to check image text clarity
     by calculating luminance variance over a grid sample.
     */
    private static double calculateEdgeVariance(BufferedImage image) {
        int w = image.getWidth();
        int h = image.getHeight();

        long sum = 0;
        long numPixels = 0;

        // Sample every 4th pixel to keep execution faster while maintaining reliability
        for (int y = 0; y < h; y += 4) {
            for (int x = 0; x < w; x += 4) {
                int rgb = image.getRGB(x, y);
                int r = (rgb >> 16) & 0xFF;
                int g = (rgb >> 8) & 0xFF;
                int b = rgb & 0xFF;

                // Convert RGB into grayscale.
                int luminance = (int)(0.299 * r + 0.587 * g + 0.114 * b);
                sum += luminance;
                numPixels++;
            }
        }

        double mean = (double) sum / numPixels; // Average brightness.
        double varianceSum = 0;

        for (int y = 0; y < h; y += 4) {
            for (int x = 0; x < w; x += 4) {
                int rgb = image.getRGB(x, y);
                int r = (rgb >> 16) & 0xFF;
                int g = (rgb >> 8) & 0xFF;
                int b = rgb & 0xFF;
                int luminance = (int)(0.299 * r + 0.587 * g + 0.114 * b);

                varianceSum += Math.pow(luminance - mean, 2);
            }
        }

        // A standard deviation score below 5 usually signifies an unreadable solid backdrop or massive blur
        // Higher value = sharper image else blurry img
        return Math.sqrt(varianceSum / numPixels);
    }
}