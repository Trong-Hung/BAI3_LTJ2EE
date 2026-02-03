package com.example.BAI_22.service;

import com.example.BAI_22.model.Book;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class BookService {
    private List<Book> books = new ArrayList<>();
    private int nextId = 1; // ID tự tăng

    // Constructor: Tạo sẵn 1 vài cuốn sách để test
    public BookService() {
        books.add(new Book(nextId++, "Spring Boot J2EE", "Huy Cuong"));
        books.add(new Book(nextId++, "Lap trinh Java", "Nguyen Van A"));
    }

    // 1. Lấy danh sách
    public List<Book> getAllBooks() {
        return books;
    }

    // 2. Lấy sách theo ID (Dùng Optional để tránh lỗi Null)
    public Optional<Book> getBookById(int id) {
        return books.stream()
                .filter(book -> book.getId() == id)
                .findFirst();
    }

    // 3. Thêm sách
    public void addBook(Book book) {
        book.setId(nextId++); // Tự động gán ID mới
        books.add(book);
    }

    // 4. Cập nhật sách
    public void updateBook(Book updatedBook) {
        getBookById(updatedBook.getId()).ifPresent(book -> {
            book.setTitle(updatedBook.getTitle());
            book.setAuthor(updatedBook.getAuthor());
        });
    }

    // 5. Xóa sách
    public void deleteBook(int id) {
        books.removeIf(book -> book.getId() == id);
    }
}