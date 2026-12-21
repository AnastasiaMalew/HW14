package skypro.shop.exam.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import skypro.shop.exam.exception.QuestionsAmountException;
import skypro.shop.exam.model.Question;

import java.util.Collection;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ExaminerServiceImplTest {

    @Mock
    private QuestionService questionService;

    @InjectMocks
    private ExaminerServiceImpl out;

    @Test
    void getQuestions_positive_returnsUniqueQuestions() {
        Question q1 = new Question("Q1", "A1");
        Question q2 = new Question("Q2", "A2");
        when(questionService.getAll()).thenReturn(List.of(q1, q2));
        when(questionService.getRandomQuestion())
                .thenReturn(q1, q2, q1, q2, q2, q1); // с повторами — HashSet их отсеет

        Collection<Question> actual = out.getQuestions(2);

        assertThat(actual).hasSize(2)
                .containsExactlyInAnyOrder(q1, q2);
    }

    @Test
    void getQuestions_amountTooBig_throwsException() {
        when(questionService.getAll()).thenReturn(List.of(new Question("Q", "A")));

        assertThatExceptionOfType(QuestionsAmountException.class)
                .isThrownBy(() -> out.getQuestions(5));
    }

    @Test
    void getQuestions_zeroOrNegative_throwsException() {
        assertThatExceptionOfType(QuestionsAmountException.class)
                .isThrownBy(() -> out.getQuestions(0));
        assertThatExceptionOfType(QuestionsAmountException.class)
                .isThrownBy(() -> out.getQuestions(-1));
        verify(questionService, never()).getAll();
    }
}
