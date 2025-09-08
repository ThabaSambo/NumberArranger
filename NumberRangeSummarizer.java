

import java.util.Collection;

/**
 * Interface for summarizing a range of numbers.
 */
public interface NumberRangeSummarizer {

    // Collects numbers from a string input
    Collection<Integer> collect(String input);

    // Produces the summarized string of ranges
    String summarizeCollection(Collection<Integer> input);
}