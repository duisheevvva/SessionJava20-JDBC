package dao.daoImpl;

import dao.BookDao;
import peaksoft.config.JdbcConfig;
import peaksoft.models.Book;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

public class BookDaoImpl implements BookDao {
    private final Connection connection = JdbcConfig.getConnection();

    @Override
    public void createBook() {
        String sql = """
                create table if not exists books
                (id serial primary key,
                name varchar(255),
                published_year int,
                price int,
                author_id int references authors(id))
                """;
        try (Statement statement = connection.createStatement()) {
            statement.executeUpdate(sql);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public String saveBook(Book book) {
        String sql = """
                insert into books (name, published_year, price, author_id)
                values(?,?,?,?)
                """;
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, book.getName());
            preparedStatement.setInt(2,book.getPublishedYear() );
            preparedStatement.setInt(3, book.getPrice());
            preparedStatement.setLong(4, book.getAuthorId());
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return "";
    }
}
