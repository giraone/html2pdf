package com.giraone.html2pdf;

import java.io.IOException;
import java.nio.file.Path;

public interface HtmlToPdfEngine {
    /**
     * Generate PDF from a single HTML input String
     * @param htmlInputContent the HTML input string
     * @param outputOptions PDF output options
     * @param pdfOutputPath File path to write the output to
     * @throws IOException IO exception, other exceptions must be RuntimeExceptions
     */
    void generate(String htmlInputContent, OutputOptions outputOptions, Path pdfOutputPath) throws IOException;
}
