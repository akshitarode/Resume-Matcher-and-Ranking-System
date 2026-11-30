
package com.resumematcher.controller;

import com.resumematcher.service.PdfTextExtractor;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/api/resumes")
public class ResumeUploadController {

    private final PdfTextExtractor pdfTextExtractor;

    public ResumeUploadController(
            PdfTextExtractor pdfTextExtractor) {

        this.pdfTextExtractor = pdfTextExtractor;
    }

    @PostMapping(
            value = "/extract-text",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public String extractResumeText(
            @RequestParam("file") MultipartFile file)
            throws IOException {

        if (file.isEmpty()) {
            throw new IllegalArgumentException(
                    "Please upload a PDF file."
            );
        }

        return pdfTextExtractor.extractText(file);
    }
}
