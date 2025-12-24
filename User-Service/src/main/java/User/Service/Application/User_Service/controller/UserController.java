package User.Service.Application.User_Service.controller;

import User.Service.Application.User_Service.model.Book;
import User.Service.Application.User_Service.repository.BookRepository;
import User.Service.Application.User_Service.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
public class UserController {
        @Autowired
        private UserService userService;

        @PutMapping("/issue/{id}")
        public ResponseEntity<String> issueBook(@PathVariable Long id) {
            return ResponseEntity.ok(userService.issueBook(id));
        }

        @PutMapping("/submit/{id}")
        public ResponseEntity<String> submitBook(@PathVariable Long id) {
            return ResponseEntity.ok(userService.submitBook(id));
        }

    }
