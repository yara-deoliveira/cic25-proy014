package es.cic.curso25.proy014.configuration;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import es.cic.curso25.proy014.controller.NoEncontradoException;
import es.cic.curso25.proy014.controller.PlazaOcupadaException;
import es.cic.curso25.proy014.controller.SecurityCreationException;
import es.cic.curso25.proy014.controller.SecurityModificationException;


@RestControllerAdvice
public class ControllerAdvice {

    //Excepción modificación - 400
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(SecurityModificationException.class)
    public void modificationControl(){
        
    }

    //Excepción creación - 400
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(SecurityCreationException.class)
    public void creationControl(){
        
    }

    //Excepción no encontrada - 404
    @ResponseStatus(HttpStatus.NOT_FOUND)
    @ExceptionHandler(NoEncontradoException.class)
    public void notFoundControl(){
        
    }

    //Excepción de plaza ocupada - 409
    @ResponseStatus(HttpStatus.CONFLICT)
    @ExceptionHandler(PlazaOcupadaException.class)
    public void plazaOcupadaControl(){
        
    }

}
