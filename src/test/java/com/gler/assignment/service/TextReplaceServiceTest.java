package com.gler.assignment.service;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
class TextReplaceServiceTest {

    private TextReplaceService textReplaceService;

    @BeforeEach
    void setUp() {
        textReplaceService = new TextReplaceService();
    }

    @ParameterizedTest
    @DisplayName("Should successfully transform valid strings of length > 2")
    @CsvSource({
            "elephant, *lephan$",
            "home, *om$",
            "abc, *b$",
            "abc#20xyz, *bc#20xy$",
            "TestingCodeAssignmentProject, *estingCodeAssignmentProjec$",
            "My Test Project, *y Test Projec$"
    })
    void testValidTextReplacement(String input, String expected) {
        // This will now resolve perfectly because of the static import above
        assertEquals(expected, textReplaceService.replaceCharacters(input));
    }

    @Test
    @DisplayName("Should return empty string when length equals 2")
    void testLengthEqualsTwo() {
        assertEquals("", textReplaceService.replaceCharacters("ab"));
        assertEquals("", textReplaceService.replaceCharacters("12"));
        assertEquals("", textReplaceService.replaceCharacters("#$"));
    }
}