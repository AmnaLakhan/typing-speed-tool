public class TextProvider{
    String[] arr = {
    "The quick brown fox jumps over the lazy dog and the dog did not even bother to move from its spot near the old wooden fence",
    "Every morning the sun rises from the east and sets in the west and in between those hours a person can achieve so many great things if they stay focused",
    "Java was created by James Gosling and it became one of the most popular programming languages in the world because it runs on any machine",
    "A good programmer does not just write code that works but writes code that other people can easily read and understand without any confusion",
    "Practice makes a man perfect and this is especially true for typing because the more you type the faster and more accurate your fingers become over time"
};
    String getRandomText(){
        int index = (int)(Math.random()*arr.length);
        return arr[index];
    }
}