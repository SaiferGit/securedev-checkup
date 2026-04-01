package com.example.questionanwerapp;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class QuestionModel {

    public enum QuestionType {
        LIKERT,
        MULTIPLE_CHOICE,
        WRITTEN,
        GROUPED_WRITTEN
    }

    public enum SectionType {
        DESIGN,
        IMPLEMENTATION,
        TESTING_REVIEW,
        API_USAGE
    }

    private String questionText;
    private SectionType sectionType;
    private QuestionType questionType;

    // Used for Likert / MCQ questions
    private List<String> options;

    // Stores selected option position, e.g. 0..4 for Likert
    private int selectedOptionIndex = -1;

    // Used if a question is reverse scored
    private boolean reverseScored;

    // Future support for written questions
    private String writtenAnswer;

    // Future support for grouped written questions
    private String groupedAnswerOne;
    private String groupedAnswerTwo;
    private String groupedAnswerThree;

    public QuestionModel() {
        options = new ArrayList<>();
    }

    public QuestionModel(String questionText,
                         SectionType sectionType,
                         QuestionType questionType,
                         List<String> options,
                         boolean reverseScored) {
        this.questionText = questionText;
        this.sectionType = sectionType;
        this.questionType = questionType;
        this.options = options != null ? options : new ArrayList<>();
        this.reverseScored = reverseScored;
    }

    public QuestionModel(String questionText,
                         SectionType sectionType,
                         boolean reverseScored,
                         String... options) {
        this.questionText = questionText;
        this.sectionType = sectionType;
        this.questionType = QuestionType.LIKERT;
        this.options = options != null ? Arrays.asList(options) : new ArrayList<>();
        this.reverseScored = reverseScored;
    }

    public String getQuestionText() {
        return questionText;
    }

    public void setQuestionText(String questionText) {
        this.questionText = questionText;
    }

    public SectionType getSectionType() {
        return sectionType;
    }

    public void setSectionType(SectionType sectionType) {
        this.sectionType = sectionType;
    }

    public QuestionType getQuestionType() {
        return questionType;
    }

    public void setQuestionType(QuestionType questionType) {
        this.questionType = questionType;
    }

    public List<String> getOptions() {
        return options;
    }

    public void setOptions(List<String> options) {
        this.options = options != null ? options : new ArrayList<>();
    }

    public int getSelectedOptionIndex() {
        return selectedOptionIndex;
    }

    public void setSelectedOptionIndex(int selectedOptionIndex) {
        this.selectedOptionIndex = selectedOptionIndex;
    }

    public boolean isReverseScored() {
        return reverseScored;
    }

    public void setReverseScored(boolean reverseScored) {
        this.reverseScored = reverseScored;
    }

    public String getWrittenAnswer() {
        return writtenAnswer;
    }

    public void setWrittenAnswer(String writtenAnswer) {
        this.writtenAnswer = writtenAnswer;
    }

    public String getGroupedAnswerOne() {
        return groupedAnswerOne;
    }

    public void setGroupedAnswerOne(String groupedAnswerOne) {
        this.groupedAnswerOne = groupedAnswerOne;
    }

    public String getGroupedAnswerTwo() {
        return groupedAnswerTwo;
    }

    public void setGroupedAnswerTwo(String groupedAnswerTwo) {
        this.groupedAnswerTwo = groupedAnswerTwo;
    }

    public String getGroupedAnswerThree() {
        return groupedAnswerThree;
    }

    public void setGroupedAnswerThree(String groupedAnswerThree) {
        this.groupedAnswerThree = groupedAnswerThree;
    }

    public boolean hasSelection() {
        return selectedOptionIndex >= 0;
    }

    public String getSelectedOptionText() {
        if (options == null || selectedOptionIndex < 0 || selectedOptionIndex >= options.size()) {
            return null;
        }
        return options.get(selectedOptionIndex);
    }

    /**
     * Returns the score for a 5-point Likert question.
     * For normal scoring:
     * Never=1, Rarely=2, Sometimes=3, Often=4, Always=5
     *
     * For reverse scoring:
     * Never=5, Rarely=4, Sometimes=3, Often=2, Always=1
     */
    public int getLikertScore() {
        if (selectedOptionIndex < 0) {
            return 0;
        }

        int rawScore = selectedOptionIndex + 1;

        if (reverseScored) {
            return 6 - rawScore;
        }

        return rawScore;
    }
}
