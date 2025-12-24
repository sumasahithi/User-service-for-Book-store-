package User.Service.Application.User_Service.service;

import User.Service.Application.User_Service.model.Book;
import User.Service.Application.User_Service.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Recover;
import org.springframework.retry.annotation.Retryable;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    private BookRepository bookRepository;

    @Retryable(
            value = { Exception.class },
            maxAttempts = 3,
            backoff = @Backoff(delay = 2000))  // wait 2 seconds between retries
    public String issueBook(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        if (book.isIssued()) {
            return "Book already issued";
        }

        book.setIssued(true);
        bookRepository.save(book);
        return "Book issued successfully.";
    }

    public String submitBook(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        if (!book.isIssued()) {
            return "Book was not issued";
        }

        book.setIssued(false);
        bookRepository.save(book);
        return "Book submitted successfully.";
    }

    @Recover
    public String recover(Exception e, Long id) {
        return "Failed to issue book after retries. Reason: " + e.getMessage();
    }
}
