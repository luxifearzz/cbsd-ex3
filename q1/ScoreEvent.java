package q1;

import java.util.EventObject;

public class ScoreEvent extends EventObject {
    private String liveScore;
    
    public ScoreEvent(Object source, String score) {
        super(source);
        liveScore = score;
    }
    public String getScoreLine() {
        return liveScore;
    }
}
