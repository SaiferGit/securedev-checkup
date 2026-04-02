package com.munshi.securedevcheckup;

public final class ScoreUtils {

    private ScoreUtils() {
    }

    public static String getOverallLevel(int score) {
        if (score <= 32) {
            return "Low";
        } else if (score <= 56) {
            return "Medium";
        } else {
            return "High";
        }
    }

    public static String getSectionLevel(int score) {
        if (score <= 8) {
            return "Low";
        } else if (score <= 14) {
            return "Medium";
        } else {
            return "High";
        }
    }
}
