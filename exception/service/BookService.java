package exception.service;

import exception.exceptionUtils.BookNotFoundException;
import exception.model.Book;
import exception.model.UpdateBook;

import java.util.ArrayList;
import java.util.List;

public interface BookService {
    List<Book> getAllBooks ();
    Book addNewBook(Book book);
    int deleteBookByUuid(String uuid) throws BookNotFoundException;
    Book updateBookByUuid(String uuid , UpdateBook updateBook);
    Book getBookByUuid (String uuid);
}
