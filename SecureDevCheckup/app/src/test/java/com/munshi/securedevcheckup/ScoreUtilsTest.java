package com.munshi.securedevcheckup;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

import com.munshi.securedevcheckup.ScoreUtils;

public class ScoreUtilsTest {

    @Test
    public void overallLevel_lowRange_isCorrect() {
        assertEquals("Low", ScoreUtils.getOverallLevel(0));
        assertEquals("Low", ScoreUtils.getOverallLevel(32));
    }

    @Test
    public void overallLevel_mediumRange_isCorrect() {
        assertEquals("Medium", ScoreUtils.getOverallLevel(33));
        assertEquals("Medium", ScoreUtils.getOverallLevel(56));
    }

    @Test
    public void overallLevel_highRange_isCorrect() {
        assertEquals("High", ScoreUtils.getOverallLevel(57));
        assertEquals("High", ScoreUtils.getOverallLevel(80));
    }

    @Test
    public void sectionLevel_lowRange_isCorrect() {
        assertEquals("Low", ScoreUtils.getSectionLevel(0));
        assertEquals("Low", ScoreUtils.getSectionLevel(8));
    }

    @Test
    public void sectionLevel_mediumRange_isCorrect() {
        assertEquals("Medium", ScoreUtils.getSectionLevel(9));
        assertEquals("Medium", ScoreUtils.getSectionLevel(14));
    }

    @Test
    public void sectionLevel_highRange_isCorrect() {
        assertEquals("High", ScoreUtils.getSectionLevel(15));
        assertEquals("High", ScoreUtils.getSectionLevel(20));
    }
}