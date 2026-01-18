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
public class BusinessExceptionHandler {
    @ExceptionHandler(BusinessException.class)
    @ResponseStatus(HttpStatus.UNPROCESSABLE_CONTENT)
    public ErrorDTO handleBusinessException(BusinessException ex, ServletWebRequest request) {
        log.error(ex.getMessage(), ex);
        return new ErrorDTO(
                Instant.now(),
                ex.getStatus(),
                ex.getError(),
                ex.getMessage(),
                request.getRequest().getRequestURI());
    }
}
