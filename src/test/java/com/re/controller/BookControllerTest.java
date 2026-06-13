package com.re.controller;

import com.re.exception.ResourceNotFoundException;
import com.re.model.Book;
import com.re.service.BookService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import java.util.Arrays;
import java.util.List;

import static org.hamcrest.Matchers.hasSize;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(BookController.class)
class BookControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private BookService bookService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void getAllBooks_returnOkWith3Books() throws Exception {
        List<Book> books = Arrays.asList(
                new Book(1L, "Clean Code", "Robert C. Martin", "Science", 350000.0, true),
                new Book(2L, "Dune", "Frank Herbert", "Fiction", 290000.0, true),
                new Book(3L, "Sapiens", "Yuval Noah Harari", "History", 320000.0, false)
        );
        when(bookService.getAllBooks()).thenReturn(books);

        mockMvc.perform(get("/api/books")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(3)));
    }

    @Test
    void getBookById_existingId_returnOkWithBook() throws Exception {
        Book book = new Book(1L, "Clean Code", "Robert C. Martin", "Science", 350000.0, true);
        when(bookService.getBookById(1L)).thenReturn(book);

        mockMvc.perform(get("/api/books/1")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Clean Code"))
                .andExpect(jsonPath("$.author").value("Robert C. Martin"));
    }

    @Test
    void getBookById_notExistingId_returnNotFound() throws Exception {
        when(bookService.getBookById(999L)).thenThrow(new ResourceNotFoundException("Book not found with id: 999"));

        mockMvc.perform(get("/api/books/999")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
    }

    @Test
    void createBook_validBook_returnCreated() throws Exception {
        Book book = new Book(null, "Clean Code", "Robert C. Martin", "Science", 350000.0, true);
        Book savedBook = new Book(1L, "Clean Code", "Robert C. Martin", "Science", 350000.0, true);
        when(bookService.createBook(any(Book.class))).thenReturn(savedBook);

        mockMvc.perform(post("/api/books")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(book)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.title").value("Clean Code"))
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void createBook_missingTitle_return400() throws Exception {
        Book book = new Book(null, null, "Robert C. Martin", "Science", 350000.0, true);

        mockMvc.perform(post("/api/books")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(book)))
                .andExpect(status().isBadRequest());
    }
}
