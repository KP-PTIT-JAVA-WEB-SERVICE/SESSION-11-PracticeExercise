package com.re.repository;

import com.re.model.Book;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class BookRepositoryTest {

    @Autowired
    private BookRepository bookRepository;

    @BeforeEach
    void setUp() {
        bookRepository.deleteAll();
        bookRepository.save(new Book(null, "Clean Code", "Robert C. Martin", "Science", 350000.0, true));
        bookRepository.save(new Book(null, "Dune", "Frank Herbert", "Fiction", 290000.0, true));
        bookRepository.save(new Book(null, "Sapiens", "Yuval Noah Harari", "History", 320000.0, false));
    }

    @Test
    void findByGenre_existingGenre_returnMatchingBooks() {
        List<Book> result = bookRepository.findByGenre("Fiction");

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getTitle()).isEqualTo("Dune");
    }

    @Test
    void findByInStock_trueValue_returnTwoBooks() {
        List<Book> result = bookRepository.findByInStockTrue();

        assertThat(result).hasSize(2);
    }

    @Test
    void findByGenre_nonExistentGenre_returnEmptyList() {
        List<Book> result = bookRepository.findByGenre("Unknown");

        assertThat(result).isEmpty();
    }
}
