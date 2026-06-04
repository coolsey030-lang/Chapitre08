package bookstoread;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Comparator;

public class BookShelf {
    private final List<String> books = new ArrayList<>();

    public List<String> books() {
        return Collections.unmodifiableList(books);
    }

    public void add(String... booksToAdd){
        Arrays.stream(booksToAdd).forEach(books::add);
    }

    public List<String> arrange(){
        return books.stream()
                .sorted(Comparator.naturalOrder())
                .collect(java.util.stream.Collectors.toList());
    }
}