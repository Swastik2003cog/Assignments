package Asg2;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SpamFilterAnalyzer analyzer = new SpamFilterAnalyzer();

        System.out.println("Enter the number of emails");
        int n = sc.nextInt();

        System.out.println("Enter the spam scores");
        List<Integer> scores = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            int score = sc.nextInt();
            if (score < 0) {
                System.out.println("Negative scores are not allowed");
                sc.close();
                return; 
            }
            scores.add(score);
        }

        List<Integer> modifiedScores = analyzer.modifyScores(scores);

        String result = analyzer.calculateUniqueSum(modifiedScores);

        System.out.println(result);

    }
}

