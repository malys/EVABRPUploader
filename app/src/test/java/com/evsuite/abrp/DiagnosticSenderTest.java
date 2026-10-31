package com.evsuite.abrp;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.util.Arrays;

import org.junit.Test;

public class DiagnosticSenderTest {

    @Test
    public void storedCredentialsAndUrlTokensNeverLeaveInTheReport() {
        String log = "E Upload failed: https://api.iternio.com/1/tlm/get_next_charge?token=URLSECRET\n"
                + "I key in clear KEYSECRET1 and token TOKSECRET1";

        String report = DiagnosticSender.report("EVABRPUploader 1.0", log,
                Arrays.asList("KEYSECRET1", "TOKSECRET1", null));

        assertFalse(report.contains("URLSECRET"));
        assertFalse(report.contains("KEYSECRET1"));
        assertFalse(report.contains("TOKSECRET1"));
        assertTrue(report.startsWith("EVABRPUploader 1.0"));
        assertTrue(report.contains("Upload failed"));
    }
}
