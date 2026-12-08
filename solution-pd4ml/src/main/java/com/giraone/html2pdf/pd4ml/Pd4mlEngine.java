package com.giraone.html2pdf.pd4ml;

import com.giraone.html2pdf.HtmlToPdfEngine;
import com.giraone.html2pdf.OutputOptions;
import com.pd4ml.PD4ML;

import java.io.ByteArrayInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Path;

public class Pd4mlEngine implements HtmlToPdfEngine {

    @Override
    public void generate(String htmlInputContent, OutputOptions outputOptions, Path pdfOutputPath) throws IOException {

        PD4ML pd4ml = new PD4ML();
        ByteArrayInputStream bais = new ByteArrayInputStream(htmlInputContent.getBytes());
        pd4ml.readHTML(bais);
        try (FileOutputStream fos = new FileOutputStream(pdfOutputPath.toFile())) {
            pd4ml.writePDF(fos);
        }
    }
}
