package exception.repository;

import exception.model.Book;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class BookRepository {
    public static List<Book> books =new ArrayList<>(
            List.of(new Book(
                    1,
                    UUID.randomUUID().toString(),
                    "Java-Exception",
                    "to handle runtime error",
                    List.of("koko","momo"),
                    LocalDate.of(2002,2,2)))
    );
}
