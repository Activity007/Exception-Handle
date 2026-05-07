package exception.utils;

import exception.model.Book;
import org.nocrala.tools.texttablefmt.BorderStyle;
import org.nocrala.tools.texttablefmt.CellStyle;
import org.nocrala.tools.texttablefmt.ShownBorders;
import org.nocrala.tools.texttablefmt.Table;

import java.util.List;

public class TableView {

    public static void renderBookTable(List<Book> books) {

        Table table = new Table(
                6,
                BorderStyle.UNICODE_BOX_DOUBLE_BORDER,
                ShownBorders.ALL
        );

        CellStyle center =
                new CellStyle(CellStyle.HorizontalAlign.center);

        String[] columns = {
                "ID",
                "UUID",
                "NAME",
                "DESCRIPTION",
                "AUTHORS",
                "PUBLISHED DATE"
        };

        for (String column : columns) {
            table.addCell(column, center);
        }

        for (Book book : books) {

            table.addCell(
                    String.valueOf(book.getId()),
                    center
            );

            table.addCell(book.getUuid(), center);

            table.addCell(book.getName(), center);

            table.addCell(book.getDesc(), center);

            table.addCell(
                    String.join(", ", book.getAuthors()),
                    center
            );

            table.addCell(
                    book.getPublishedDate().toString(),
                    center
            );
        }

        System.out.println(table.render());
    }
}