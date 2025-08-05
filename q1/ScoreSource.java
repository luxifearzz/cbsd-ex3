package q1;

import java.util.ArrayList;
import java.util.List;

public class ScoreSource {
    private String liveScore;
    private List<ScoreListener> listeners;
    
    public ScoreSource() {
        listeners = new ArrayList<>();
    }
    public void setScoreLine(String score) {
        liveScore = score;
        fireScoreEvent(new ScoreEvent(this, score));
    }
    public String getScoreLine() {
        return liveScore;
    }
    public void addScoreListener(ScoreListener l) {
        listeners.add(l);
    }
    public void removeScoreListener(ScoreListener l) {
        listeners.remove(l);
    }
    public void fireScoreEvent(ScoreEvent e) {
        for (ScoreListener listener : listeners) {
            listener.scoreChange(e);
        }
    }
}
