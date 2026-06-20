package domain.strategies;

import java.util.stream.Stream;

import domain.interfaces.IEmotionStrategy;
import domain.model.Emotion;

public class AngerStrategy implements IEmotionStrategy {

    private final String[] angerKeywords = { "angry", "furious", "rage", "mad", "enojado", "furioso", 
            "molesto", "ira", "rabia", "odio" };

    @Override
    public Emotion analyzeEmotion(String text) {
        if (text == null || text.trim().isEmpty()) {
            return new Emotion("Anger", 0, 0.0);
        }
        
        String lowerText = text.toLowerCase();
        int score = (int) Stream.of(angerKeywords).filter(lowerText::contains).count();
        
        double confidence = (angerKeywords.length > 0) ? ((double) score / angerKeywords.length) * 100 : 0.0;
        return new Emotion("Anger", score, confidence);
    }
}