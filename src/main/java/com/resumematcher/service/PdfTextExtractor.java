
package com.resumematcher.service;

import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Service
public class PdfTextExtractor {

    public String extractText(MultipartFile file)
            throws IOException {

        // Load the uploaded PDF
        try (PDDocument document =
                     Loader.loadPDF(file.getBytes())) {

            // Create PDF text extractor
            PDFTextStripper stripper = new PDFTextStripper();

            // Extract text from PDF
            String extractedText = stripper.getText(document);

            return extractedText;
        }
    }
}
