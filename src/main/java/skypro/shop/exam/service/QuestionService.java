package skypro.shop.exam.service;

import skypro.shop.exam.model.Question;

public interface QuestionService {
    Question add(String question, String answer);

    Question add(Question question);

    Question remove(Question question);

    Question find(Question question);

    java.util.Collection<Question> getAll();

    Question getRandomQuestion();
}
