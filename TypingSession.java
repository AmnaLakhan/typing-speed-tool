public class TypingSession {
    String targetText;
    long startTime;
    boolean isActive;

    void start(){
        startTime = System.currentTimeMillis();
        isActive = true;
    }
    void reset(){
        startTime = 0;
        isActive = false;
    }
}
