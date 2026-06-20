package domain.strategies;

import java.util.stream.Stream;

import domain.interfaces.IEmotionStrategy;
import domain.model.Emotion;

public class SadnessStrategy implements IEmotionStrategy {

    private final String[] sadnessKeywords = { "sad", "depressed", "unhappy", "miserable", "heartbroken", "gloomy",
            "melancholy", "sorrowful", "downcast", "triste", "deprimido", "infeliz", "desdichado", "desolado", "llorar",
            "solo", "desesperado" };

    @Override
    public Emotion analyzeEmotion(String text) {
        if (text == null || text.trim().isEmpty()) {
            return new Emotion("Sadness", 0, 0.0);
        }
        
        String lowerText = text.toLowerCase();
        int score = (int) Stream.of(sadnessKeywords).filter(lowerText::contains).count();

        double confidence = (sadnessKeywords.length > 0) ? ((double) score / sadnessKeywords.length) * 100 : 0.0;
        
        return new Emotion("Sadness", score, confidence);
    }
}