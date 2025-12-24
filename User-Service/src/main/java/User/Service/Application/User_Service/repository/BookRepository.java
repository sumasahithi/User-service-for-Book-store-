package User.Service.Application.User_Service.repository;

import User.Service.Application.User_Service.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {
    List<Book> findByIssued(boolean issued);
    long countByIssued(boolean issued);

}
