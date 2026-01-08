package service;

import peaksoft.models.Author;

import java.util.List;

public interface AuthorService {
    //    TODO methods for table
    boolean createTable();

    void dropTable();

    void cleanTable();
    //    TODO CRUD
    String saveAuthor(Author author);
    List<Author> getAllAuthors();
    Author getById(Long id);
    String updateAuthor(Long id, Author newAuthor);
    String deleteAuthor(Long id);
}
