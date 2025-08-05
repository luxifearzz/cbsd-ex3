package q1;

import java.util.Scanner;

public class Q1Main {
    public static void main(String[] args) {
        ScoreSource source = new ScoreSource();
        Subscriber s1 = new Subscriber();
        Subscriber s2 = new Subscriber();
        source.addScoreListener(s1);
        source.addScoreListener(s2);
        
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter Score: ");
        String score = sc.nextLine();
        while (!score.equals("")) {
            source.setScoreLine(score);
            System.out.print("Enter Score: ");
            score = sc.nextLine();
        }
                
        sc.close();
    }
}
