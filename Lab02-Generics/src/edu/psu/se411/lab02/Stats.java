package edu.psu.se411.lab02;

import java.util.List;

public class Stats {

    // Part 3: write max here.
	public static <T extends Comparable<T>> T max(List<T> items) {
	    if (items.isEmpty()) {
	        throw new java.util.NoSuchElementException("The list is empty");
	    }

	    T best = items.get(0);

	    for (T item : items) {
	        if (item.compareTo(best) > 0) {
	            best = item;
	        }
	    }

	    return best;
	}
    // Part 4: this method compiles, but it is less useful than it looks.
    public static double sum(List<Number> numbers) {
        double total = 0;
        for (Number n : numbers) {
            total += n.doubleValue();
        }
        return total;
    }
}
