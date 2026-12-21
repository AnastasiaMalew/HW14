package skypro.shop.exam.service;

import org.springframework.stereotype.Service;
import skypro.shop.exam.exception.QuestionsAmountException;
import skypro.shop.exam.model.Question;

import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

@Service
public class ExaminerServiceImpl implements ExaminerService {

    private final QuestionService questionService;

    public ExaminerServiceImpl(QuestionService questionService) {
        this.questionService = questionService;
    }

    @Override
    public Collection<Question> getQuestions(int amount) {
        if (amount <= 0) {
            throw new QuestionsAmountException(
                    "Количество вопросов должно быть положительным: " + amount);
        }
        Collection<Question> allQuestions = questionService.getAll();
        if (amount > allQuestions.size()) {
            throw new QuestionsAmountException(
                    "Запрошено вопросов больше, чем есть в сервисе: "
                            + amount + " > " + allQuestions.size());
        }

        Set<Question> result = new HashSet<>();
        while (result.size() < amount) {
            result.add(questionService.getRandomQuestion());
        }
        return result;
    }
}
