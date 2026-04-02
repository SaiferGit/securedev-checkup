package com.munshi.securedevcheckup;

import org.junit.Test;
import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.assertEquals;

public class SectionScoreTest {

    @Test
    public void calculateSectionScore_isCorrect() {

        List<QuestionModel> questions = new ArrayList<>();

        questions.add(new QuestionModel(
                "Q1",
                QuestionModel.SectionType.DESIGN,
                false,
                "Never","Rarely","Sometimes","Often","Always"
        ));

        questions.add(new QuestionModel(
                "Q2",
                QuestionModel.SectionType.DESIGN,
                false,
                "Never","Rarely","Sometimes","Often","Always"
        ));

        // simulate answers
        questions.get(0).setSelectedOptionIndex(4); // 5
        questions.get(1).setSelectedOptionIndex(2); // 3

        int score = 0;

        for (QuestionModel q : questions) {
            if (q.getSectionType() == QuestionModel.SectionType.DESIGN) {
                score += q.getLikertScore();
            }
        }

        assertEquals(8, score);
    }

    @Test
    public void reverseQuestion_behavesCorrectly() {
        QuestionModel q = new QuestionModel(
                "Reverse",
                QuestionModel.SectionType.API_USAGE,
                true,
                "Never","Rarely","Sometimes","Often","Always"
        );

        q.setSelectedOptionIndex(0);
        int low = q.getLikertScore();

        q.setSelectedOptionIndex(4);
        int high = q.getLikertScore();

        assertEquals(5, low);
        assertEquals(1, high);
    }
}