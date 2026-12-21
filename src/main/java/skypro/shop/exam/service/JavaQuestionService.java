package skypro.shop.exam.service;

import org.springframework.stereotype.Service;
import skypro.shop.exam.exception.QuestionNotFoundException;
import skypro.shop.exam.exception.QuestionsEmptyException;
import skypro.shop.exam.model.Question;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Random;

@Service
public class JavaQuestionService implements QuestionService {

    private final List<Question> questions = new ArrayList<>();
    private final Random random = new Random();

    @Override
    public Question add(String question, String answer) {
        Question q = new Question(question, answer);
        if (!questions.contains(q)) {
            questions.add(q);
        }
        return q;
    }

    @Override
    public Question add(Question question) {
        if (!questions.contains(question)) {
            questions.add(question);
        }
        return question;
    }

    @Override
    public Question remove(Question question) {
        if (!questions.remove(question)) {
            throw new QuestionNotFoundException("Вопрос не найден: " + question);
        }
        return question;
    }

    @Override
    public Question find(Question question) {
        int index = questions.indexOf(question);
        if (index < 0) {
            throw new QuestionNotFoundException("Вопрос не найден: " + question);
        }
        return questions.get(index);
    }

    @Override
    public Collection<Question> getAll() {
        return new ArrayList<>(questions);
    }

    @Override
    public Question getRandomQuestion() {
        if (questions.isEmpty()) {
            throw new QuestionsEmptyException("Список вопросов пуст");
        }
        return questions.get(random.nextInt(questions.size()));
    }

}
