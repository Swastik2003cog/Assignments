package Asg2;

import java.util.*;

public class SpamFilterAnalyzer {
    public List<Integer> modifyScores(List<Integer> scores) {
        List<Integer> modifiedScores = new ArrayList<>();

        for (int score : scores) {
            if (score >= 50) {
                modifiedScores.add(score + 10);
            } else {
                int newScore = score - 5;
                if (newScore < 0) {
                    newScore = 0;
                }
                modifiedScores.add(newScore);
            }
        }

        return modifiedScores;
    }

    public String calculateUniqueSum(List<Integer> modifiedScores) {
        Map<Integer, Integer> frequencyMap = new HashMap<>();

        for (int score : modifiedScores) {
            frequencyMap.put(score, frequencyMap.getOrDefault(score, 0) + 1);
        }

        int sum = 0;
        for (Map.Entry<Integer, Integer> entry : frequencyMap.entrySet()) {
            if (entry.getValue() == 1) {
                sum += entry.getKey();
            }
        }

        if (sum == 0) {
            return "No unique scores found after modification";
        } else {
            return String.valueOf(sum);
        }
    }
}
