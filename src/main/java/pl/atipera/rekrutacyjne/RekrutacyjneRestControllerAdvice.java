package pl.atipera.rekrutacyjne;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.client.HttpClientErrorException;

@RestControllerAdvice
public class RekrutacyjneRestControllerAdvice {

    @ExceptionHandler(exception = HttpClientErrorException.class)
    public ResponseEntity<ErrorResponse> handleException(HttpClientErrorException e) {
        return ResponseEntity
                .status(e.getStatusCode())
                .body(new ErrorResponse(e.getStatusCode().toString(), e.getMessage()));
    }

    @Getter
    @AllArgsConstructor
    static final class ErrorResponse {
        private String status;
        private String message;
    }
}
