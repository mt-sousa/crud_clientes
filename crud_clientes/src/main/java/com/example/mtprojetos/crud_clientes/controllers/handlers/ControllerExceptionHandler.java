package com.example.mtprojetos.crud_clientes.controllers.handlers;

import com.example.mtprojetos.crud_clientes.dto.CustomError;
import com.example.mtprojetos.crud_clientes.dto.ValidationError;
import com.example.mtprojetos.crud_clientes.services.exceptions.DataException;
import com.example.mtprojetos.crud_clientes.services.exceptions.ResourceNotFoundException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.Instant;

@ControllerAdvice//Esta classe é um conselheiro de controladores.
public class ControllerExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class) //Especifica que o metodo abaixo deve ser invocado para tratar exceções do tipo "ResourceNotFoundException".
    public ResponseEntity<CustomError> resourceNotFound(ResourceNotFoundException e, HttpServletRequest request){
        HttpStatus status = HttpStatus.NOT_FOUND;
        CustomError err = new CustomError(Instant.now(), status.value(), e.getMessage(),request.getRequestURI());
        return ResponseEntity.status(status).body(err);
    }

// Metodo para capturar e tratar exceções que ocorrem devido a operações no banco de dados
    @ExceptionHandler(DataException.class)
    public ResponseEntity<CustomError> database(DataException e, HttpServletRequest request){
        HttpStatus status = HttpStatus.BAD_REQUEST;
        CustomError err = new CustomError(Instant.now(), status.value(), e.getMessage(),request.getRequestURI());
        return ResponseEntity.status(status).body(err);
    }

// Metodo para ...

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<CustomError> methodArgumentNotValidation(MethodArgumentNotValidException e, HttpServletRequest request){
        HttpStatus status = HttpStatus.UNPROCESSABLE_ENTITY; // Status HTTP = requisição foi bem formada, mas não pôde ser devido a dados inválidos fornecidos pelo cliente.
        ValidationError err = new ValidationError(Instant.now(), status.value(),
                "Dados inválidos", request.getRequestURI());
        for (FieldError f : e.getBindingResult().getFieldErrors()){
            err.addError(f.getField(),f.getDefaultMessage());
        }
        return ResponseEntity.status(status).body(err);
    }
}

/*
ANOTAÇÕES:
1)ResponseEntity: constrói a resposta para a exceção com o status HTTP apropriado e o corpo contendo um objeto CustomError.
2)CustomError Creation: Um novo objeto CustomError é criado com o timestamp atual,
o status HTTP, a mensagem de erro e o caminho da URI solicitada.
 */
