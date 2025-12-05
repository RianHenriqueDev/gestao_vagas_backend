package br.com.rianhenrique.gestao_vagas.exceptions;


import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.ArrayList;
import java.util.List;

@ControllerAdvice
public class ExceptionHandlerController {

    private MessageSource messageSource;

    public ExceptionHandlerController(MessageSource msg) {
        this.messageSource = msg;
    }

    @ExceptionHandler(value = {MethodArgumentNotValidException.class})
    public ResponseEntity<List<ErrorMessageDTO>> handleMethodArgumentNotValid(MethodArgumentNotValidException e) {

        List<ErrorMessageDTO> dto = new ArrayList<>();

            e.getBindingResult().getFieldErrors().forEach((fieldError) -> {
               String message = messageSource.getMessage(fieldError, LocaleContextHolder.getLocale());

               dto.add(new ErrorMessageDTO(message, fieldError.getField()));
            });

            return new ResponseEntity<>(dto, HttpStatus.BAD_REQUEST);
    }
}
