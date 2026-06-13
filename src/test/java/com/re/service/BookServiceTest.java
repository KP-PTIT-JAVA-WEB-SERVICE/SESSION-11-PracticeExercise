package com.re.service;

import com.re.exception.ResourceNotFoundException;
import com.re.model.Book;
import com.re.repository.BookRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class BookServiceTest {

    @Mock
    private BookRepository bookRepository;

    @InjectMocks
    private BookService bookService;

    @Test
    void getAllBooks_hasBooks_returnAllBooks() {
        // Arrange
        List<Book> books = Arrays.asList(
                new Book(1L, "Clean Code", "Robert C. Martin", "Science", 350000.0, true),
                new Book(2L, "Dune", "Frank Herbert", "Fiction", 290000.0, true)
        );
        when(bookRepository.findAll()).thenReturn(books);

        // Act
        List<Book> result = bookService.getAllBooks();

        // Assert
        assertThat(result).hasSize(2);
    }

    @Test
    void getBookById_existingId_returnBook() {
        // Arrange
        Book book = new Book(null, "Clean Code", "Robert C. Martin", "Science", 350000.0, true);
        when(bookRepository.findById(1L)).thenReturn(Optional.of(book));

        // Act
        Book result = bookService.getBookById(1L);

        // Assert
        assertThat(result.getTitle()).isEqualTo("Clean Code");
    }

    @Test
    void getBookById_notExistingId_throwException() {
        // Arrange
        when(bookRepository.findById(999L)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(ResourceNotFoundException.class, () -> bookService.getBookById(999L));
    }

    @Test
    void createBook_validBook_saveCalledOnce() {
        // Arrange
        Book book = new Book(null, "Clean Code", "Robert C. Martin", "Science", 350000.0, true);
        when(bookRepository.save(any(Book.class))).thenReturn(book);

        // Act
        bookService.createBook(book);

        // Assert
        verify(bookRepository, times(1)).save(any(Book.class));
    }
}
