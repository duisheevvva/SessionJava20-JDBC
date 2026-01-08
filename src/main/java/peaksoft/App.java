package peaksoft;

import peaksoft.models.Author;
import peaksoft.models.Book;
import service.AuthorService;
import service.BookService;
import service.serviceImpl.AuthorServiceImpl;
import service.serviceImpl.BookServiceImpl;

import java.time.LocalDate;

/**
 * Hello world!
 *
 */
public class App {
    public static void main(String[] args) {

        AuthorService authorService = new AuthorServiceImpl();
//        authorService.createTable();
//        authorService.saveAuthor(new Author("Aidana","Turatbekova","ai@gmail.com","KG",
//                LocalDate.of(2007,5,5)));
//        authorService.saveAuthor(new Author("Adina","Erkinbek k","adina@gmail.com","KG",
//                LocalDate.of(2006,5,5)));
//        System.out.println(authorService.getById(2L));
//        System.out.println(authorService.deleteAuthor(2l));

        BookService bookService = new BookServiceImpl();
//        bookService.createBook();
        bookService.saveBook(new Book("Test",2005,2000,1L));
    }
}
