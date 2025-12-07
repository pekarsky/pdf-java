package com.pekarsky.pdf_java;

import org.apache.pdfbox.Loader;
import org.apache.pdfbox.io.RandomAccessReadBufferedFile;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.shell.standard.ShellComponent;
import org.springframework.shell.standard.ShellMethod;
import org.springframework.shell.standard.ShellOption;

import java.io.IOException;

@ShellComponent
public class ShellCommands {

    @ShellMethod(key = "load_pdf")
    public String helloWorld( @ShellOption(defaultValue = "spring") String arg ) throws IOException {
        var filePath = "invoice-or-fuel.pdf";

        PDDocument document = Loader.loadPDF(new RandomAccessReadBufferedFile(filePath));
        return new PDFTextStripper().getText(document);
    }

    static String PROMPT = """
            You are an invoice data extraction agent.\s
            Extract the key details and return them as a valid JSON object.
            
            If the Invoice contains multiple line items, extract only total amount.
            (line items if detailed ones are not clearly separated.)\s
            
            Fields to extract:
            - invoice_number (e.g., INV-123, Invoice #)
            - invoice_date (e.g., 2025-12-07)
            - total_amount (e.g., Amount Due, Grand Total, Net Amount)
            - currency (e.g., USD, EUR)
            - vendor_name (e.g., Supplier, Billed From)
            - line_items (array of objects with description, quantity, unit_price, line_total)
            
            Input Text:\s
            '''text
            '''
            
            """;
}