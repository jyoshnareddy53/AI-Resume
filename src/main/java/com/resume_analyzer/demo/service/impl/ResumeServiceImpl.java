package com.resume_analyzer.demo.service.impl;

import com.resume_analyzer.demo.service.ResumeService;
import lombok.RequiredArgsConstructor;
import net.sourceforge.tess4j.Tesseract;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.apache.poi.xwpf.extractor.XWPFWordExtractor;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.InputStream;
import java.net.URL;
import java.nio.charset.StandardCharsets;

@Service
@RequiredArgsConstructor
public class ResumeServiceImpl implements ResumeService {


    @Override
    public String extractText(MultipartFile file) {

        try {

            if (file == null || file.isEmpty()) {
                throw new IllegalArgumentException(
                        "File is empty"
                );
            }

            String fileName = file.getOriginalFilename();

            if (fileName == null || fileName.trim().isEmpty()) {
                throw new IllegalArgumentException(
                        "Invalid file name"
                );
            }

            fileName = fileName.toLowerCase();

            // PDF
            if (fileName.endsWith(".pdf")) {

                PDDocument document =
                        PDDocument.load(file.getInputStream());

                PDFTextStripper stripper =
                        new PDFTextStripper();

                String text = stripper.getText(document);

                document.close();

                return validateExtractedText(text);
            }

            // DOCX
            else if (fileName.endsWith(".docx")) {

                XWPFDocument document =
                        new XWPFDocument(file.getInputStream());

                XWPFWordExtractor extractor =
                        new XWPFWordExtractor(document);

                String text = extractor.getText();

                extractor.close();
                document.close();

                return validateExtractedText(text);
            }

            // TXT
            else if (fileName.endsWith(".txt")) {

                String text =
                        new String(
                                file.getBytes(),
                                StandardCharsets.UTF_8
                        );

                return validateExtractedText(text);
            }

            // IMAGE OCR
            else if (
                    fileName.endsWith(".png") ||
                            fileName.endsWith(".jpg") ||
                            fileName.endsWith(".jpeg")) {

                BufferedImage image =
                        ImageIO.read(file.getInputStream());

                if (image == null) {
                    throw new IllegalArgumentException(
                            "Invalid image file"
                    );
                }

                Tesseract tesseract =
                        new Tesseract();

                tesseract.setDatapath("C:\\Program Files\\Tesseract-OCR\\tessdata");

                String text =
                        tesseract.doOCR(image);

                return validateExtractedText(text);
            }

            throw new IllegalArgumentException(
                    "Supported formats: PDF, DOCX, TXT, PNG, JPG, JPEG"
            );

        } catch (Exception e) {

            throw new RuntimeException(
                    "Error extracting text",
                    e
            );
        }
    }
    @Override
    public String extractTextFromUrl(String url) {

        try {

            if (url == null || url.trim().isEmpty()) {
                throw new IllegalArgumentException(
                        "URL cannot be empty"
                );
            }

            // PDF URL
            if (url.toLowerCase().endsWith(".pdf")) {

                InputStream inputStream =
                        new URL(url).openStream();

                PDDocument document =
                        PDDocument.load(inputStream);

                PDFTextStripper stripper =
                        new PDFTextStripper();

                String text =
                        stripper.getText(document);

                document.close();
                inputStream.close();

                return validateExtractedText(text);
            }

            // Website URL
            Document document =
                    Jsoup.connect(url)
                            .userAgent("Mozilla/5.0")
                            .timeout(10000)
                            .get();

            return validateExtractedText(
                    document.text()
            );

        } catch (Exception e) {

            throw new RuntimeException(
                    "Failed to extract text from URL",
                    e
            );
        }
    }

    private String validateExtractedText(String text) {

        if (text == null || text.trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "No readable resume content found"
            );
        }
        return text.trim();
    }
}
