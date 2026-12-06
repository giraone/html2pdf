package com.giraone.html2pdf.playwright;

import com.giraone.html2pdf.HtmlToPdfEngine;
import com.giraone.html2pdf.OutputOptions;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import java.nio.file.Path;

public class PlaywrightEngine implements HtmlToPdfEngine {

    @Override
    public void generate(String htmlInputContent, OutputOptions outputOptions, Path pdfOutputPath) {
        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(true));
            Page page = browser.newPage();
            // Generate PDF
            page.setContent(htmlInputContent);
            Page.PdfOptions pdfOptions = new Page.PdfOptions()
                .setPath(pdfOutputPath)
                .setFormat(outputOptions.pageFormat());
            page.pdf(pdfOptions);
            browser.close();
        }
    }
}
