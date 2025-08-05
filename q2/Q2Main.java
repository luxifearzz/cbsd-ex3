package q2;

import java.util.Scanner;

public class Q2Main {
    public static void main(String[] args) {
        LiveScoreBean scoreSource = new LiveScoreBean();
        Subscriber listener1 = new Subscriber();
        Subscriber listener2 = new Subscriber();
        scoreSource.addPropertyChangeListener(listener1);
        scoreSource.addPropertyChangeListener(listener2);

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Score: ");
        String score = sc.nextLine();
        while (!score.equals("")) {
            scoreSource.setScoreLine(score);
            System.out.print("Enter Score: ");
            score = sc.nextLine();
        }

        sc.close();
    }
}
