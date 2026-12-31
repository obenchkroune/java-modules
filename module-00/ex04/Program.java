import java.util.Scanner;

public class Program {

    private static final int CHAR_RANGE = 65536;
    private static final int TOP_COUNT = 10;
    private static final int MAX_CHART_HEIGHT = 10;

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            String line = scanner.nextLine();
            int[] frequencies = new int[CHAR_RANGE];
            char[] uniqueChars = new char[line.length()];
            int uniqueCount = countFrequencies(line, frequencies, uniqueChars);

            char[] topChars = new char[TOP_COUNT];
            int[] topFrequencies = new int[TOP_COUNT];
            int topCount = selectTopCharacters(
                    uniqueChars, uniqueCount, frequencies, topChars, topFrequencies);

            if (topCount == 0) {
                return;
            }

            int[] heights = new int[topCount];
            scaleHeights(topFrequencies, topCount, heights);
            printHistogram(topChars, topFrequencies, heights, topCount);
        }
    }

    private static int countFrequencies(String line, int[] frequencies, char[] uniqueChars) {
        int uniqueCount = 0;

        for (char current : line.toCharArray()) {
            if (frequencies[current] == 0) {
                uniqueChars[uniqueCount] = current;
                uniqueCount++;
            }
            frequencies[current]++;
        }
        return uniqueCount;
    }

    private static int selectTopCharacters(
            char[] uniqueChars,
            int uniqueCount,
            int[] frequencies,
            char[] topChars,
            int[] topFrequencies) {
        int topCount = 0;

        for (int i = 0; i < uniqueCount; i++) {
            char current = uniqueChars[i];
            int frequency = frequencies[current];
            int insertAt = topCount;

            while (insertAt > 0
                    && isHigherRank(current, frequency, topChars[insertAt - 1], topFrequencies[insertAt - 1])) {
                insertAt--;
            }

            if (insertAt >= TOP_COUNT) {
                continue;
            }

            int lastIndex = topCount < TOP_COUNT ? topCount : TOP_COUNT - 1;
            for (int j = lastIndex; j > insertAt; j--) {
                topChars[j] = topChars[j - 1];
                topFrequencies[j] = topFrequencies[j - 1];
            }
            topChars[insertAt] = current;
            topFrequencies[insertAt] = frequency;
            if (topCount < TOP_COUNT) {
                topCount++;
            }
        }
        return topCount;
    }

    private static boolean isHigherRank(
            char candidate, int candidateFrequency, char current, int currentFrequency) {
        if (candidateFrequency != currentFrequency) {
            return candidateFrequency > currentFrequency;
        }
        return candidate < current;
    }

    private static void scaleHeights(int[] topFrequencies, int topCount, int[] heights) {
        int maxFrequency = topFrequencies[0];

        for (int i = 0; i < topCount; i++) {
            heights[i] = topFrequencies[i] * MAX_CHART_HEIGHT / maxFrequency;
        }
    }

    private static void printHistogram(
            char[] topChars, int[] topFrequencies, int[] heights, int topCount) {
        for (int row = MAX_CHART_HEIGHT; row >= 0; row--) {
            int lastVisible = lastVisibleColumn(heights, topCount, row);

            for (int i = 0; i <= lastVisible; i++) {
                boolean lastColumn = i == lastVisible;

                if (heights[i] == row) {
                    System.out.printf(lastColumn ? "%3d" : "%3d ", topFrequencies[i]);
                } else {
                    System.out.print(lastColumn ? "  #" : "  # ");
                }
            }
            System.out.println();
        }

        for (int i = 0; i < topCount; i++) {
            System.out.printf(i == topCount - 1 ? "%3c" : "%3c ", topChars[i]);
        }
        System.out.println();
    }

    private static int lastVisibleColumn(int[] heights, int topCount, int row) {
        int lastVisible = 0;

        for (int i = 0; i < topCount; i++) {
            if (heights[i] >= row) {
                lastVisible = i;
            }
        }
        return lastVisible;
    }
}
