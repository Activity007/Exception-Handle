package exception.model;

import java.time.LocalDate;
import java.util.List;

public record UpdateBook(
        String name,
        String desc,
        List<String> authors,
        LocalDate publishedDate
) {
}
