package skypro.shop.exam.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class QuestionsAmountException extends RuntimeException {
    public QuestionsAmountException(String message) {
        super(message);
    }
}
