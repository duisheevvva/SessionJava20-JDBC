package service;

import peaksoft.models.Book;

public interface BookService {
    void createBook();
    String saveBook(Book book);
}
