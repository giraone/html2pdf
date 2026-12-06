package com.giraone.html2pdf.flyingsaucer;

import com.giraone.html2pdf.HtmlToPdfEngine;
import com.giraone.html2pdf.OutputOptions;
import org.xhtmlrenderer.pdf.ITextRenderer;

import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Path;

public class FlyingSaucerEngine implements HtmlToPdfEngine {

    @Override
    public void generate(String htmlInputContent, OutputOptions outputOptions, Path pdfOutputPath) throws IOException {

        try (FileOutputStream outputStream = new FileOutputStream(pdfOutputPath.toFile())) {
            ITextRenderer renderer = new ITextRenderer();
            renderer.setDocumentFromString(htmlInputContent);
            renderer.layout();
            renderer.createPDF(outputStream);
        }
    }
}
