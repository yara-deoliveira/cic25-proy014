package es.cic.curso25.proy014.controller;

public class NoEncontradoException extends RuntimeException {
    
    public NoEncontradoException(){

    }

    public NoEncontradoException(String message){
        super(message);
    }

    public NoEncontradoException(String message, Throwable throwable){
        super(message,throwable);
    }

}

