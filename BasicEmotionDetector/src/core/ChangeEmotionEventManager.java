package core;

import java.util.ArrayList;
import java.util.List;

import core.utils.Pair;
import domain.listener.ChangeEmotionEventListener;
import domain.model.Emotion;

public class ChangeEmotionEventManager {

    private final List<ChangeEmotionEventListener> listeners = new ArrayList<>();

    public void addListener(ChangeEmotionEventListener listener) {
        listeners.add(listener);
    }

    public void removeListener(ChangeEmotionEventListener listener) {
        listeners.remove(listener);
    }

    public void notify(Emotion detectedEmotion, Pair<java.awt.Color, java.awt.Color> gradientColors) {
        for (ChangeEmotionEventListener listener : listeners) {
            listener.onEmotionChanged(detectedEmotion, gradientColors);
        }
    }
}