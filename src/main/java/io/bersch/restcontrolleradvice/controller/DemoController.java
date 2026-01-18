package io.bersch.restcontrolleradvice.controller;

import io.bersch.restcontrolleradvice.exception.BusinessException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {

    @GetMapping("/business-demo")
    public String businessDemo() {
        throw new BusinessException(
                "Ocorreu um erro nas regras de negocio.",
                HttpStatus.UNPROCESSABLE_CONTENT.value(),
                "unprocessable content");
    }
}
