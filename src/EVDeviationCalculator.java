import java.io.BufferedReader;
import java.io.FileReader;
import java.util.HashMap;
import java.util.Map;

public class EVDeviationCalculator {

    private static final String SOLUTION = "12 13 7 9 10 11 14 5 15 3 2 8 4 16 1 6";

    private static int calculateDeviation(String sequence, Map<String, Integer> sMap, int solutionLength) {
        if (sequence == null || sequence.isEmpty()) {
            throw new RuntimeException("Empty or null sequence");
        }
        String[] pieces = sequence.split(" ");
        validateInput(pieces, sMap);

        int totalDeviation = 0;

        // Fastest cars
        for (int x = 0; x < 3; x++) {
            String guessedFastestCar = pieces[x];
            int guessedPosition = x;
            Integer actualPosition = sMap.get(guessedFastestCar);
            totalDeviation += Math.abs(guessedPosition - actualPosition);
        }

        // Slowest cars
        for (int x = 0; x < 3; x++) {
            String guessedSlowestCar = pieces[pieces.length - 3 + x];
            int guessedPosition = solutionLength - 1 - x;
            Integer actualPosition = sMap.get(guessedSlowestCar);
            totalDeviation += Math.abs(guessedPosition - actualPosition);
        }

        return totalDeviation;
    }

    private static void validateInput(String[] pieces, Map<String, Integer> sMap) {
        if (pieces.length != 6) {
            throw new RuntimeException("Invalid input - expected 6 sequence elements but only found " + pieces.length);
        }

        for (String piece : pieces) {
            try {
                Integer.parseInt(piece);
            } catch (NumberFormatException nfe) {
                throw new RuntimeException("Invalid number in input: " + piece);
            }
            if (!sMap.containsKey(piece)) {
                throw new RuntimeException("Car number " + piece + " not found in solution");
            }
        }
    }

    private static void printSortedAscending(HashMap<String, Integer> scores) {
        scores.entrySet().stream()
                .sorted(Map.Entry.comparingByValue())
                .forEach(entry -> System.out.println(entry.getKey() + ": " + entry.getValue()));
    }

    public static void main(String[] args) throws Exception {
        String[] solution = SOLUTION.split(" ");
        Map<String, Integer> sMap = new HashMap<>();
        for (int x = 0; x < solution.length; x++) {
            sMap.put(solution[x], x);
        }

        try (BufferedReader bufferedReader = new BufferedReader(new FileReader("input/ev_responses.txt"))) {
            HashMap<String, Integer> scores = new HashMap<>();
            String name;
            while ((name = bufferedReader.readLine()) != null) {
                if (name.isEmpty()) continue;
                String sequence = bufferedReader.readLine();
                try {
                    int score = calculateDeviation(sequence, sMap, solution.length);
                    scores.put(name, score);
                } catch (Exception e) {
                    System.err.println("Error calculating score for " + name + ": " + e.getMessage());
                }
            }
            printSortedAscending(scores);
        }
    }
}