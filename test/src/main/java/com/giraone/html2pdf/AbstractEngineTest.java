package com.giraone.html2pdf;

import com.giraone.assertions.pdf.PdfContentAssertion;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import static org.assertj.core.api.Assertions.assertThat;

public class AbstractEngineTest {

    @ParameterizedTest
    @CsvSource({
        "engine,x,y"
    })
   public void testHtmlToPdf(String engineName, String expectedCreator, String expectedProducer) throws IOException {

       // arrange
       String testName = "simple";

       int expectedPages = 1;
       String expectedText = "A simple generated PDF";
       String expectedTitle = "Simple PDF Example";

       String htmlInputContent = Files.readString(Paths.get("input", testName + ".html"));
       OutputOptions outputOptions = new OutputOptions("A4");
       Path outputPath = Paths.get("output", engineName + ".pdf");

       // act
       HtmlToPdfEngine htmlToPdfEngine = null;
       htmlToPdfEngine.generate(htmlInputContent,  outputOptions, outputPath);

       // assert
       byte[] pdfBytes = Files.readAllBytes(outputPath);
       assertThat(pdfBytes.length).isGreaterThan(htmlInputContent.getBytes().length);
       PdfContentAssertion.assertThat(pdfBytes)
           .isValidPdf()
           .hasNumberOfPages(expectedPages)
           .containsTextStringOnAnyPage(expectedText)
           .assertDocumentTitle(value -> assertThat(value).isEqualTo(expectedTitle))
           .assertDocumentCreator(value -> assertThat(value).isEqualTo(expectedCreator))
           .assertDocumentProducer(value -> assertThat(value).isEqualTo(expectedProducer))
       ;
   }
}
