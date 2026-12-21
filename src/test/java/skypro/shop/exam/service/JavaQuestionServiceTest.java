package skypro.shop.exam.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import skypro.shop.exam.exception.QuestionAlreadyAddedException;
import skypro.shop.exam.exception.QuestionNotFoundException;
import skypro.shop.exam.exception.QuestionsEmptyException;
import skypro.shop.exam.model.Question;

import java.util.Collection;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

class JavaQuestionServiceTest {

    private JavaQuestionService out;

    @BeforeEach
    void setUp() {
        out = new JavaQuestionService();
    }

    @Test
    void addAndGetAll_positive() {
        Question expected = new Question("Что такое JVM", "Виртуальная машина Java");

        out.add("Что такое JVM", "Виртуальная машина Java");

        Collection<Question> actual = out.getAll();
        assertThat(actual).containsExactly(expected);
        assertThat(actual).hasSize(1);
    }

    @Test
    void add_duplicate_throwsException() {
        out.add("Q", "A");

        assertThatExceptionOfType(QuestionAlreadyAddedException.class)
                .isThrownBy(() -> out.add("Q", "A"));
    }

    @Test
    void remove_positive() {
        out.add("Q", "A");

        Question removed = out.remove(new Question("Q", "A"));

        assertThat(removed).isEqualTo(new Question("Q", "A"));
        assertThat(out.getAll()).isEmpty();
    }

    @Test
    void remove_notFound_throwsException() {
        assertThatExceptionOfType(QuestionNotFoundException.class)
                .isThrownBy(() -> out.remove(new Question("Нет", "Такого")));
    }

    @Test
    void find_positive() {
        out.add("Q", "A");

        Question actual = out.find(new Question("Q", "A"));

        assertThat(actual.getQuestion()).isEqualTo("Q");
        assertThat(actual.getAnswer()).isEqualTo("A");
    }

    @Test
    void find_notFound_throwsException() {
        assertThatExceptionOfType(QuestionNotFoundException.class)
                .isThrownBy(() -> out.find(new Question("Нет", "Такого")));
    }

    @Test
    void getRandomQuestion_positive_returnsQuestionFromList() {
        out.add("Q1", "A1");
        out.add("Q2", "A2");
        out.add("Q3", "A3");

        Question actual = out.getRandomQuestion();

        assertThat(out.getAll()).contains(actual);
    }

    @Test
    void getRandomQuestion_empty_throwsException() {
        assertThatExceptionOfType(QuestionsEmptyException.class)
                .isThrownBy(out::getRandomQuestion);
    }

    @ParameterizedTest
    @MethodSource("nullArguments")
    void add_null_throwsException(String question, String answer) {
        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> out.add(question, answer));
    }

    static Stream<Arguments> nullArguments() {
        return Stream.of(
                Arguments.of(null, "A"),
                Arguments.of("Q", null),
                Arguments.of(null, null)
        );
    }

    @Test
    void getAll_onEmpty_returnsEmptyCollection() {
        assertThat(out.getAll()).isEmpty();
    }

    @Test
    void remove_onEmpty_throwsException() {
        assertThatExceptionOfType(QuestionNotFoundException.class)
                .isThrownBy(() -> out.remove(new Question("Q", "A")));
    }

}
