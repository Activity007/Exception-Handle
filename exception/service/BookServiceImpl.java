package exception.service;

import exception.exceptionUtils.BookNotFoundException;
import exception.model.Book;
import exception.model.UpdateBook;
import exception.repository.BookRepository;

import java.util.List;

public class BookServiceImpl implements BookService {

    @Override
    public List<Book> getAllBooks() {
        return BookRepository.books;
    }

    @Override
    public Book addNewBook(Book book) {
        BookRepository.books.add(book);
        return book;
    }

    @Override
    public int deleteBookByUuid(String uuid)  {
        Book book = getBookByUuid(uuid);
        BookRepository.books.remove(book);
            return 1;
    }

    @Override
    public Book updateBookByUuid(String uuid, UpdateBook updateBook) {
        Book book = getBookByUuid(uuid);
        BookRepository.books.remove(book);
        if (updateBook.name().isEmpty()){
            book.setName(updateBook.name());
        }
        if (updateBook.desc().isEmpty()){
            book.setDesc(updateBook.desc());
        }
        if (updateBook.publishedDate().toString().isEmpty()){
            book.setPublishedDate(updateBook.publishedDate());
        }
        BookRepository.books.add(book);
        return book;
    }

    @Override
    public Book getBookByUuid(String uuid) {
        Book book = BookRepository.books
                .stream()
                .filter(b->b.getUuid().equals(uuid))
                .toList().getFirst();
        if(book==null){
            throw new BookNotFoundException("Book is not Found !!");
        }
        return book;
    }
}
