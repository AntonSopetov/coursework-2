package pro.sky.java.course2.examinerservice.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pro.sky.java.course2.examinerservice.domain.Question;
import static org.junit.jupiter.api.Assertions.*;

class JavaQuestionServiceTest {
    private JavaQuestionService out;

    @BeforeEach
    void setUp() {
        out = new JavaQuestionService();
    }

    @Test
    void add_ShouldAddQuestion() {
        Question q = out.add("Q1", "A1");
        assertTrue(out.getAll().contains(q));
    }

    @Test
    void remove_ShouldRemoveQuestion() {
        Question q = out.add("Q1", "A1");
        out.remove(q);
        assertFalse(out.getAll().contains(q));
    }

    @Test
    void getRandomQuestion_ShouldReturnQuestion() {
        out.add("Q1", "A1");
        assertNotNull(out.getRandomQuestion());
    }
}
