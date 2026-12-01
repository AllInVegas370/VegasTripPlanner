package finalproject.vegastripplanner.database;

import java.util.Comparator;

public record SortOption(String label, Comparator<Place> comparator) { }