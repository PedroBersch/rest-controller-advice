package io.bersch.restcontrolleradvice.exception.handler;

import io.bersch.restcontrolleradvice.dto.ErrorDTO;
import io.bersch.restcontrolleradvice.exception.BusinessException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.ServletWebRequest;

import java.time.Instant;

@Slf4j
@RestControllerAdvice
public class AdviceExceptionHandler {
    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ErrorDTO handleBusinessException(Exception ex, ServletWebRequest request) {
        log.error("Erro generico", ex);
        return new ErrorDTO(
                Instant.now(),
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                "Internal Server Error",
                "Error processing the request!",
                request.getRequest().getRequestURI());
    }
}
