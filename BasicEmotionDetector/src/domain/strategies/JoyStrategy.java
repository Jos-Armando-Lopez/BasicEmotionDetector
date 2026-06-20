package domain.strategies;

import java.util.stream.Stream;

import domain.interfaces.IEmotionStrategy;
import domain.model.Emotion;

public class JoyStrategy implements IEmotionStrategy {

    private final String[] joyKeywords = { "happy", "joy", "delighted", "pleased", "content", "satisfied",
            "cheerful", "elated", "ecstatic", "feliz", "contento", "alegre", "maravilloso" };

    @Override
    public Emotion analyzeEmotion(String text) {
        if (text == null || text.trim().isEmpty()) {
            return new Emotion("Joy", 0, 0.0);
        }
        
        String lowerText = text.toLowerCase();
        int score = (int) Stream.of(joyKeywords).filter(lowerText::contains).count();
        
        double confidence = (joyKeywords.length > 0) ? ((double) score / joyKeywords.length) * 100 : 0.0;
        
        return new Emotion("Joy", score, confidence);
    }
}