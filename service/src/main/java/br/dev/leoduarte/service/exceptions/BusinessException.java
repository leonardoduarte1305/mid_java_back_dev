package br.dev.leoduarte.service.exceptions;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public class BusinessException extends RuntimeException {

    private final HttpStatus httpstatus;

    private final String campo;

    public BusinessException(String message, HttpStatus httpStatus) {
        super(message);
        this.httpstatus = httpStatus;
        this.campo = "";
    }

}
