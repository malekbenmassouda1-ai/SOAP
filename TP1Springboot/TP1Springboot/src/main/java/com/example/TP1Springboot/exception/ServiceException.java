package com.example.TP1Springboot.exception;

/** Devient un SOAP Fault avec un message clair (sans détail technique). */
public class ServiceException extends RuntimeException {
    private final int code;

    public ServiceException(int code, String message) {
        super("Erreur " + code + " : " + message);
        this.code = code;
    }

    public int getCode() { return code; }
}
