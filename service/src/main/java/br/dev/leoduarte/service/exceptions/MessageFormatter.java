package br.dev.leoduarte.service.exceptions;

public interface MessageFormatter {

    String getMessage();

    default String format(Object... args) {
        return String.format(getMessage(), args);
    }

}
