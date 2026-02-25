# Deviation and Ranking Calculator

This project contains two Java utilities for calculating scores and rankings, likely for a racing-related competition.

## Utilities

### 1. EVDeviationCalculator
Calculates a "deviation score" based on how closely a participant's predictions for the fastest and slowest cars match the actual results.

- **Logic**:
    - Compares the top 3 predicted cars against their actual positions in a master solution.
    - Compares the bottom 3 predicted cars against their actual positions (last 3 spots) in the master solution.
    - The score is the sum of the absolute differences in positions.
    - **Lower scores are better** (less deviation from the truth).
- **Input File**: `input/ev_responses.txt`
    - Format:
      ```
      Participant Name
      Car1 Car2 Car3 Car4 Car5 Car6
      ```
    - The sequence should contain 6 car numbers.
    - The code expects the 6 numbers to represent: [1st Fastest, 2nd Fastest, 3rd Fastest, Slowest, 2nd Slowest, 3rd Slowest].

### 2. OverallRankingCalculator
Calculates a total score based on a participant's placings across multiple events.

- **Logic**:
    - Assigns points based on the placing:
        - 1st: 15 pts
        - 2nd: 12 pts
        - 3rd: 10 pts
        - 4th-12th: 9, 8, 7, 6, 5, 4, 3, 2, 1 pts respectively.
    - **Higher scores are better**.
- **Input File**: `input/overall_rankings.txt`
    - Format:
      ```
      Participant Name
      Rank1 Rank2 Rank3 ...
      ```

## How to Run

1. Compile the source files:
   ```bash
   javac src/*.java
   ```

2. Run the EV Deviation Calculator:
   ```bash
   java -cp src EVDeviationCalculator
   ```

3. Run the Overall Ranking Calculator:
   ```bash
   java -cp src OverallRankingCalculator
   ```
