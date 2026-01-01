package com.example.todo_api.service;

import com.example.todo_api.dto.TodoRequest;
import com.example.todo_api.dto.TodoResponse;
import com.example.todo_api.entity.Todo;
import com.example.todo_api.repository.TodoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TodoServiceTest {

    @Mock
    private TodoRepository todoRepository;

    @InjectMocks
    private TodoService todoService;

    @Test
    void createTodo_shouldReturnTodoResponse() {
        // Given
        TodoRequest request = new TodoRequest("Test Todo", "Description");
        Todo savedTodo = Todo.builder()
                .id(1L)
                .title("Test Todo")
                .description("Description")
                .completed(false)
                .build();

        when(todoRepository.save(any(Todo.class))).thenReturn(savedTodo);

        // When
        TodoResponse response = todoService.createTodo(request);

        // Then
        assertNotNull(response);
        assertEquals("Test Todo", response.title());
        assertEquals(1L, response.id());
        verify(todoRepository, times(1)).save(any(Todo.class));
    }
}