package com.munshi.securedevcheckup;
import org.junit.Test;

import static org.junit.Assert.*;

public class QuestionModelTest {

    @Test
    public void selectedOption_isStoredCorrectly() {
        QuestionModel question = new QuestionModel(
                "Test question",
                QuestionModel.SectionType.DESIGN,
                false,
                "Never", "Rarely", "Sometimes", "Often", "Always"
        );

        question.setSelectedOptionIndex(3);

        assertEquals(3, question.getSelectedOptionIndex());
        assertTrue(question.hasSelection());
        assertEquals("Often", question.getSelectedOptionText());
    }

    @Test
    public void hasSelection_returnsFalse_whenNothingSelected() {
        QuestionModel question = new QuestionModel(
                "Test question",
                QuestionModel.SectionType.DESIGN,
                false,
                "Never", "Rarely", "Sometimes", "Often", "Always"
        );

        assertFalse(question.hasSelection());
        assertNull(question.getSelectedOptionText());
    }

    @Test
    public void likertScore_normalScoring_worksCorrectly() {
        QuestionModel question = new QuestionModel(
                "Test question",
                QuestionModel.SectionType.DESIGN,
                false,
                "Never", "Rarely", "Sometimes", "Often", "Always"
        );

        question.setSelectedOptionIndex(0);
        assertEquals(1, question.getLikertScore());

        question.setSelectedOptionIndex(4);
        assertEquals(5, question.getLikertScore());
    }

    @Test
    public void likertScore_reverseScoring_worksCorrectly() {
        QuestionModel question = new QuestionModel(
                "Reverse question",
                QuestionModel.SectionType.API_USAGE,
                true,
                "Never", "Rarely", "Sometimes", "Often", "Always"
        );

        question.setSelectedOptionIndex(0);
        assertEquals(5, question.getLikertScore());

        question.setSelectedOptionIndex(4);
        assertEquals(1, question.getLikertScore());
    }

    @Test
    public void likertScore_returnsZero_whenNoSelection() {
        QuestionModel question = new QuestionModel(
                "Test question",
                QuestionModel.SectionType.DESIGN,
                false,
                "Never", "Rarely", "Sometimes", "Often", "Always"
        );

        assertEquals(0, question.getLikertScore());
    }
}