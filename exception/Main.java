package exception;

import exception.exceptionUtils.BookNotFoundException;
import exception.model.Book;
import exception.model.UpdateBook;
import exception.service.BookService;
import exception.service.BookServiceImpl;
import exception.utils.TableView;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;
import java.util.UUID;

public class Main {

    private static final Scanner scanner =
            new Scanner(System.in);

    private static final BookService bookService =
            new BookServiceImpl();

    private static void thumbnail() {

        System.out.println("""
                ========== Book MIS ===========
                1. Add New Book
                2. Search Book By UUID
                3. Update Book By UUID
                4. Delete Book By UUID
                5. List all Books
                6. Exit
                ===============================
                """);
    }

    private static int insertOption() {
        System.out.print("[+] Insert your option : ");
        return Integer.parseInt(scanner.nextLine());
    }
    public static void main(String[] args) {
        int id = 1;
        id++;
        while (true) {
            thumbnail();
            switch (insertOption()) {
                case 1 -> {
                    System.out.println("======== Add New Book =========");
                    String uuid = UUID.randomUUID().toString();
                    System.out.print("[+] Enter Book Name : ");
                    String name = scanner.nextLine();

                    System.out.print("[+] Enter Book Description : ");
                    String desc = scanner.nextLine();
                    System.out.print("[+] Enter Authors Name  : ");

                    List<String> authors = List.of(scanner.nextLine().split(","));
                    System.out.print("[+] Enter Published Date (yyyy-mm-dd) : ");

                    LocalDate publishedDate = LocalDate.parse(scanner.nextLine());
                    Book book = new Book(
                                    id++,
                                    uuid,
                                    name,
                                    desc,
                                    authors,
                                    publishedDate
                            );
                    bookService.addNewBook(book);
                    System.out.println("[+] Book Added Successfully");
                    System.out.println("[+] UUID : " + uuid);
                    TableView.renderBookTable(List.of(book));
                }
                case 2 -> {
                    try {
                        System.out.print("[+] Enter UUID : ");
                        String uuid = scanner.nextLine();
                        Book book = bookService.getBookByUuid(uuid);

                        TableView.renderBookTable(List.of(book));
                    }
                    catch (BookNotFoundException e) {
                        System.out.println(e.getMessage());
                    }
                }
                case 3 -> {
                    try {
                        System.out.print("[+] Enter UUID : ");
                        String uuid = scanner.nextLine();

                        System.out.print("[+] New Name : ");
                        String name = scanner.nextLine();

                        System.out.print("[+] New Description : ");
                        String desc = scanner.nextLine();

                        System.out.print(
                                "[+] New Authors (comma separated) : "
                        );

                        List<String> authors =
                                List.of(scanner.nextLine().split(","));
                        System.out.print("[+] New Published Date (yyyy-mm-dd) : ");

                        LocalDate publishedDate = LocalDate.parse(scanner.nextLine());
                        UpdateBook updateBook = new UpdateBook(
                                        name,
                                        desc,
                                        authors,
                                        publishedDate
                                );
                        bookService.updateBookByUuid(uuid, updateBook);
                        System.out.println("[+] Book Updated Successfully");
                        Book updatedBook = bookService.getBookByUuid(uuid);
                        TableView.renderBookTable(List.of(updatedBook));
                    }
                    catch (BookNotFoundException e) {
                        System.out.println(e.getMessage());
                    }
                }
                case 4 -> {
                    try {
                        System.out.print("[+] Enter UUID : ");
                        String uuid = scanner.nextLine();
                        Book book = bookService.getBookByUuid(uuid);
                        bookService.deleteBookByUuid(uuid);
                        System.out.println("[+] Book Deleted Successfully");
                        System.out.println("[+] Deleted Book:");
                        TableView.renderBookTable(List.of(book));

                        List<Book> books = bookService.getAllBooks();
                        if (books.isEmpty()) {
                            System.out.println("[!] No Books Remaining");
                        }
                        else {
                            System.out.println("[+] Remaining Books: ");
                            TableView.renderBookTable(books);
                        }
                    } catch (BookNotFoundException e) {
                        System.out.println(e.getMessage());
                    }
                }
                case 5 -> {
                    List<Book> books = bookService.getAllBooks();
                    if (books.isEmpty()) {
                        System.out.println("[!] Book Not Found");
                        continue;
                    }
                    TableView.renderBookTable(books);
                }
                case 6 -> {
                    System.out.println("[+] Exit...");
                    System.exit(0);
                }
                default -> System.out.println("[!] Invalid Option");
            }
        }
    }
}