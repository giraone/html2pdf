package com.giraone.html2pdf;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class HtmlToPdfMainCli {

    private static final Logger LOGGER = LoggerFactory.getLogger(HtmlToPdfMainCli.class);

    static void main(String[] args) throws Exception {
        String engineName = args.length > 0 ? args[0] : "Playwright";
        String testName = args.length > 1 ? args[1] : "simple";
        int runs = args.length > 2 ? Integer.parseInt(args[2]) : 2;

        String engineClassPath = "com.giraone.html2pdf." + engineName.toLowerCase() + "." + engineName + "Engine";
        HtmlToPdfEngine engine = (HtmlToPdfEngine) Class.forName(engineClassPath).getConstructor().newInstance();
        try {
            long start = System.currentTimeMillis();
            for (int i = 1; i <= runs; i++) {
                generate(engineName, engine, testName);
            }
            long end = System.currentTimeMillis();
            LOGGER.info("PDF generated successfully with {} with {} ms per run.", engineName, (end - start) / runs);
        } catch (Exception e) {
            LOGGER.error("Error generating PDF!", e);
        }
    }

    static void generate(String engineName, HtmlToPdfEngine engine, String testName) throws IOException {
        String htmlInputContent = Files.readString(Paths.get("../input", testName + ".html"));
        OutputOptions outputOptions = new OutputOptions("A4");
        Path outputPath = Paths.get("output", engineName + "-" + testName + ".pdf");
        LOGGER.warn("Generated to {} with {} using {}", outputPath, outputOptions, engineName);
        engine.generate(htmlInputContent, outputOptions, outputPath);
    }
}
