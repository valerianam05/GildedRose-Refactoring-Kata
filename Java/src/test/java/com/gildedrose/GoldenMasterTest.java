package com.gildedrose;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class GoldenMasterTest {

    @Test
    void fixtureOutputMatchesCurrentBehaviorForThreeDays() throws IOException {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;

        try (PrintStream capturedOut = new PrintStream(output, true, StandardCharsets.UTF_8.name())) {
            System.setOut(capturedOut);
            TexttestFixture.main(new String[] { "2" });
        } finally {
            System.setOut(originalOut);
        }

        assertEquals(
                trimFinalNewlines(normalize(readGoldenMaster())),
                trimFinalNewlines(normalize(new String(output.toByteArray(), StandardCharsets.UTF_8))));
    }

    private String readGoldenMaster() throws IOException {
        InputStream resource = getClass().getResourceAsStream("/golden-master.txt");
        assertNotNull(resource, "Golden master resource was not found");

        try (InputStream input = resource; ByteArrayOutputStream contents = new ByteArrayOutputStream()) {
            byte[] buffer = new byte[1024];
            int bytesRead;
            while ((bytesRead = input.read(buffer)) != -1) {
                contents.write(buffer, 0, bytesRead);
            }
            return new String(contents.toByteArray(), StandardCharsets.UTF_8);
        }
    }

    private String normalize(String text) {
        return text.replace("\r\n", "\n").replace("\r", "\n");
    }

    private String trimFinalNewlines(String text) {
        int end = text.length();
        while (end > 0 && text.charAt(end - 1) == '\n') {
            end--;
        }
        return text.substring(0, end);
    }
}
