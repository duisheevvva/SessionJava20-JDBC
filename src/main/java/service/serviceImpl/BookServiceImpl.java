package service.serviceImpl;

import dao.BookDao;
import dao.daoImpl.BookDaoImpl;
import peaksoft.models.Book;
import service.BookService;

public class BookServiceImpl implements BookService {
    private final BookDao bookDao = new BookDaoImpl();
    @Override
    public void createBook() {
        bookDao.createBook();
    }

    @Override
    public String saveBook(Book book) {
        bookDao.saveBook(book);
        return "";
    }
}
