package dao;

import peaksoft.models.Book;

import java.util.List;

public interface BookDao {
    void createBook();
    String saveBook(Book book);
//    CRUD
//    Dop methods
    List<Book> getBooksByAuthorId(Long id);
//    country KG ga barabar bolgon authorlordyn kitepterin alyp chykkyla
//    en kymbat kitepti authorynyn aty menen chygar
//    authordun kitepterinin obshii summasyn chygar


}
