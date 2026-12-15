package com.tpse86.student_funding_portal.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.multipart;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.forwardedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMultipartHttpServletRequestBuilder;

/**
 * Integration tests: real HTTP requests go through Spring MVC
 * (parameter binding, multipart handling, status codes) to the controllers.
 * Uses synthetic test data only.
 */
@WebMvcTest({FormController.class, FormPageController.class})
@TestPropertySource(properties = {
        "portal.submissions-file=build/test-output/submissions.txt",
        "portal.uploads-dir=build/test-output/uploads"
})
class FormControllerWebTests {

    @Autowired
    private MockMvc mockMvc;

    private static MockMultipartFile pdf() {
        return new MockMultipartFile("declarationPdf", "signed.pdf", "application/pdf", "%PDF-1.4 test".getBytes());
    }

    private static MockMultipartHttpServletRequestBuilder validRequest(MockMultipartFile file) {
        MockMultipartHttpServletRequestBuilder request = multipart("/api/submit");
        if (file != null) {
            request.file(file);
        }
        return (MockMultipartHttpServletRequestBuilder) request
                .param("studentFullName", "Test Student")
                .param("studentEmail", "student@example.org")
                .param("supervisorName", "Test Supervisor")
                .param("supervisorEmail", "supervisor@example.org")
                .param("studyDescription", "A short study")
                .param("participantCount", "10")
                .param("moneyPerParticipant", "12.5")
                .param("extraCosts", "5")
                .param("fundsExplanation", "Participant compensation");
    }

    @Test
    void validSubmissionReturnsOkAndCalculatedTotal() throws Exception {
        mockMvc.perform(validRequest(pdf()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalRequestedFunds").value("130.00"));
    }

    @Test
    void submissionWithoutPdfIsRejected() throws Exception {
        mockMvc.perform(validRequest(null))
                .andExpect(status().isBadRequest());
    }

    @Test
    void submissionWithNonPdfFileIsRejected() throws Exception {
        MockMultipartFile notPdf = new MockMultipartFile("declarationPdf", "notes.txt", "text/plain", "hello".getBytes());

        mockMvc.perform(validRequest(notPdf))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").exists());
    }

    @Test
    void submissionWithMissingRequiredFieldIsRejected() throws Exception {
        mockMvc.perform(multipart("/api/submit")
                        .file(pdf())
                        .param("studentFullName", "Test Student"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void formUrlForwardsToReactApp() throws Exception {
        mockMvc.perform(get("/form"))
                .andExpect(status().isOk())
                .andExpect(forwardedUrl("/index.html"));
    }
}
