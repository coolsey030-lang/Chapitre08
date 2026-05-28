
package bookstoread;
import java.util.Collections;
import java.util.List;

 public class BookShelf {
        public List<String> books() {
            return books;
        }
        public void add (String...booktoAdd) {
            books.addAll(Arrays.asList(booktoAdd));
    }

}
