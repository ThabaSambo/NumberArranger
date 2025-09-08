

import java.util.*;
import java.util.stream.Collectors;

/**
 * Implementation of NumberRangeSummarizer interface
 * Groups sequential numbers into ranges.
 */
public class NumberRangeSummarizerImpl implements NumberRangeSummarizer {

    /**
     * Collects numbers from a comma-separated string input,
     * trims spaces, removes duplicates, and sorts them.
     */
    @Override
    public Collection<Integer> collect(String input) {
        if (input == null || input.isEmpty()) {
            return Collections.emptyList();
        }

        return Arrays.stream(input.split(","))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .map(Integer::parseInt)
                .distinct()
                .sorted()
                .collect(Collectors.toList());
    }

    /**
     * Summarizes a collection of integers into a string with ranges.
     * Example:
     * Input:  [1,3,6,7,8,12,13,14,15,21,22,23,24,31]
     * Output: "1, 3, 6-8, 12-15, 21-24, 31"
     */
    @Override
    public String summarizeCollection(Collection<Integer> input) {
        if (input == null || input.isEmpty()) {
            return "";
        }

        List<Integer> numbers = new ArrayList<>(input);
        StringBuilder result = new StringBuilder();

        int start = numbers.get(0);
        int prev = start;

        for (int i = 1; i < numbers.size(); i++) {
            int current = numbers.get(i);

            if (current == prev + 1) {
                prev = current; // continue the range
            } else {
                appendRange(result, start, prev);
                start = prev = current;
            }
        }

        // append the final range
        appendRange(result, start, prev);

        return result.toString();
    }

    /**
     * Helper method to append a single number or a range.
     */
    private void appendRange(StringBuilder sb, int start, int end) {
        if (sb.length() > 0) {
            sb.append(", ");
        }
        if (start == end) {
            sb.append(start);
        } else {
            sb.append(start).append("-").append(end);
        }
    }

    /**
     * Demo main method to run the summarizer.
     */
    public static void main(String[] args) {
        NumberRangeSummarizer summarizer = new NumberRangeSummarizerImpl();

        String input = "1,3,6,7,8,12,13,14,15,21,22,23,24,31";
        Collection<Integer> collected = summarizer.collect(input);
        String summarized = summarizer.summarizeCollection(collected);

        System.out.println("Input: " + input);
        System.out.println("Output: " + summarized);
    }
}
