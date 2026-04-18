package pro.sky.java.course2.examinerservice.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.server.ResponseStatusException;
import pro.sky.java.course2.examinerservice.domain.Question;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ExaminerServiceImplTest {
    @Mock
    private QuestionService questionService;
    @InjectMocks
    private ExaminerServiceImpl out;

    @Test
    void getQuestions_ShouldReturnCorrectAmount() {
        Question q1 = new Question("Q1", "A1");
        Question q2 = new Question("Q2", "A2");
        when(questionService.getAll()).thenReturn(List.of(q1, q2));
        when(questionService.getRandomQuestion()).thenReturn(q1, q2);

        assertEquals(2, out.getQuestions(2).size());
    }

    @Test
    void getQuestions_ShouldThrowException_WhenAmountTooHigh() {
        when(questionService.getAll()).thenReturn(List.of());
        assertThrows(ResponseStatusException.class, () -> out.getQuestions(1));
    }
}
