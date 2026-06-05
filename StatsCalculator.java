public class StatsCalculator {
    int calculateWPM(String typedText, long elapsedSecond){
        int characters = typedText.length();
        int words = characters/5;
        double minutes = elapsedSecond/60.0;
        return (int)(words/minutes);
    }

    double calculateAccuracy(String targetText, String typedText){
        int correct = 0;
        for(int i = 0; i< typedText.length(); i++){
            if (targetText.charAt(i) == typedText.charAt(i)) {
                correct++;
            }
        }
        double accuracy = (correct*100.0)/typedText.length();
        return accuracy;
    }
}
