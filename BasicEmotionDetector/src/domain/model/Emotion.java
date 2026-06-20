package domain.model;

public class Emotion {
    private String name;
    private Integer score;
    private double confidence;

    public Emotion(String name, Integer score) {
        this.name = name;
        this.score = score;
        this.confidence = 0.0;  
    }

    public Emotion(String name, Integer score, double confidence) {
        this.name = name;
        this.score = score;
        this.confidence = confidence;
    }

    public String getName() {
        return name;
    }

    public Integer getScore() {
        return score;
    }

    public double getConfidence() {
        return confidence;
    }
}