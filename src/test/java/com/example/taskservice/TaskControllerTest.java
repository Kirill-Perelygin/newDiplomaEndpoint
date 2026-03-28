package com.example.taskservice;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.time.LocalDateTime;
import java.util.Optional;

@WebMvcTest(TaskController.class)
public class TaskControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private TaskService taskService;

    @Test
    @WithMockUser(username = "1")
    public void testGetTaskFound() throws Exception {
        Task task = new Task("Test Task", "Tip", TaskStatus.taskInWork, true, LocalDateTime.now().plusDays(1), 1L);
        task.setId(1L);
        when(taskService.getTopTaskForUser(1L)).thenReturn(Optional.of(task));

        mockMvc.perform(get("/task"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value("1"))
                .andExpect(jsonPath("$.title").value("Test Task"))
                .andExpect(jsonPath("$.tip").value("Tip"))
                .andExpect(jsonPath("$.status").value("taskInWork"))
                .andExpect(jsonPath("$.shuttable").value(true));
    }

    @Test
    @WithMockUser(username = "1")
    public void testGetTaskNotFound() throws Exception {
        when(taskService.getTopTaskForUser(1L)).thenReturn(Optional.empty());

        mockMvc.perform(get("/task"))
                .andExpect(status().isOk())
                .andExpect(content().string(""));
    }

    @Test
    public void testGetTaskUnauthorized() throws Exception {
        mockMvc.perform(get("/task"))
                .andExpect(status().isUnauthorized());
    }
}
