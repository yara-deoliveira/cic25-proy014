package es.cic.curso25.proy014.controller;

public class PlazaOcupadaException extends RuntimeException{

    public PlazaOcupadaException(){

    }

    public PlazaOcupadaException(String message){
        super(message);
    }

    public PlazaOcupadaException(String message, Throwable throwable){
        super(message,throwable);
    }


}
