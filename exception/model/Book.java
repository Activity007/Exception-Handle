package exception.model;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
@AllArgsConstructor
public class Book {
    private Integer id;
    private String uuid;
    private String name;
    private String desc;
    private List<String> authors;
    private LocalDate publishedDate;
}
