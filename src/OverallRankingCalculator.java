import java.io.BufferedReader;
import java.io.FileReader;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class OverallRankingCalculator {

    private static final int[] PLACING_TO_SCORE_MAP = {0, 15, 12, 10, 9, 8, 7, 6, 5, 4, 3, 2, 1};

    private static void printSortedDescending(HashMap<String, Integer> scores) {
        List<Map.Entry<String, Integer>> ascending = scores.entrySet().stream().sorted(Map.Entry.comparingByValue()).toList();
        for (int x = ascending.size() - 1; x >= 0; x--) {
            Map.Entry<String, Integer> entry = ascending.get(x);
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }

    public static void main(String[] args) throws Exception {
        HashMap<String, Integer> scores = new HashMap<>();

        try (BufferedReader bufferedReader = new BufferedReader(new FileReader("input/overall_rankings.txt"))) {
            String name;
            while ((name = bufferedReader.readLine()) != null) {
                if (name.isEmpty()) continue;
                String placingLine = bufferedReader.readLine();
                if (placingLine == null) {
                    System.err.println("Warning: Missing rankings for " + name);
                    break;
                }
                String[] placings = placingLine.split(" ");
                int totalScore = 0;
                for (String placing : placings) {
                    try {
                        int rank = Integer.parseInt(placing);
                        if (rank >= 1 && rank < PLACING_TO_SCORE_MAP.length) {
                            totalScore += PLACING_TO_SCORE_MAP[rank];
                        }
                    } catch (NumberFormatException e) {
                        System.err.println("Warning: Invalid ranking '" + placing + "' for " + name);
                    }
                }
                scores.put(name, totalScore);
            }
        }

        printSortedDescending(scores);
    }
}
