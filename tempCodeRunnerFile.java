import javax.swing.event.*;
import javax.swing.*;
import java.awt.event.*;
import java.awt.*;


public class TypingUI{
    public static void main(String [] args){
        JFrame frame=new JFrame("Speed Typing Project");
        frame.setSize(600,500);
        frame.setLayout(null);
        
        TextProvider tp = new TextProvider();
        StatsCalculator calc = new StatsCalculator();
        TypingSession session = new TypingSession();
        session.start();
        String text = tp.getRandomText();
        
        //text area where user will write the text
        JTextArea typing=new JTextArea();
        typing.setBounds(50,250,500,150);
        typing.setFont(new Font("Arial", Font.PLAIN, 18));
        typing.setLineWrap(true);
        typing.setWrapStyleWord(true);
        
        
        //other variables
        JLabel timeLabel=new JLabel("time");
        JLabel WPMLabel=new JLabel("Speed(WPM)");
        JLabel accuracyLabel=new JLabel("Accuracy");
        JLabel time=new JLabel("0s");
        JLabel speed=new JLabel();
        JLabel accuracy=new JLabel();
        JTextArea textToWrite = new JTextArea(text);
        textToWrite.setEditable(false);
        textToWrite.setLineWrap(true);
        textToWrite.setWrapStyleWord(true);
        
        //position of heading text
        timeLabel.setBounds(100,10,50,100);
        WPMLabel.setBounds(250,10,100,100);
        accuracyLabel.setBounds(450,10,100,100);
        textToWrite.setBounds(100,100,400,100);
        textToWrite.setFont(new Font("Arial", Font.PLAIN, 18));
        textToWrite.setPreferredSize(new Dimension(400, 100));
        
        //position of values
        time.setBounds(90,30,50,100);
        speed.setBounds(250,30,100,100);
        accuracy.setBounds(450,30,100,100);
        //checking wether text area is void or not, to start timer
        int[] seconds = {0};

        javax.swing.Timer timer = new javax.swing.Timer(1000, new ActionListener(){
        public void actionPerformed(ActionEvent e){
        seconds[0]++;
        time.setText(seconds[0] + "s");
    }
});
        timer.start();
        typing.getDocument().addDocumentListener(new DocumentListener(){
    public void insertUpdate(DocumentEvent e){
        update();
    }
    public void removeUpdate(DocumentEvent e){
        update();
    }
    public void changedUpdate(DocumentEvent e){
        update();
    }
    void update(){
        long elapsed = (System.currentTimeMillis() - session.startTime) / 1000;
        int wpm = calc.calculateWPM(typing.getText(), elapsed);
        double acc = calc.calculateAccuracy(text, typing.getText());
        speed.setText(wpm + " WPM");
        accuracy.setText(acc + " %");
    }
});
        
        

        //reset button
        JButton reset=new JButton("reset");
        reset.setBounds(150,400,100,50);
        //reset button working
        reset.addActionListener(new ActionListener(){
    public void actionPerformed(ActionEvent e){
        typing.setText("");
        seconds[0] = 0;
        time.setText("0s");
        speed.setText("");
        accuracy.setText("");
        session.reset();
        session.start();
    }
});
        
        frame.add(timeLabel);
        frame.add(WPMLabel);
        frame.add(accuracyLabel);
        frame.add(time);
        frame.add(speed);
        frame.add(accuracy);
        frame.add(typing);
        frame.add(reset);
        frame.add(textToWrite);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}