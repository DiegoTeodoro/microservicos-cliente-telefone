package br.com.diego.clientes.web;
import org.springframework.http.*;import org.springframework.web.bind.MethodArgumentNotValidException;import org.springframework.web.bind.annotation.*;import java.time.Instant;import java.util.*;
@RestControllerAdvice public class ApiExceptionHandler{
 @ExceptionHandler(RegraNegocioException.class) ResponseEntity<?> regra(RegraNegocioException e){return ResponseEntity.badRequest().body(Map.of("timestamp",Instant.now(),"status",400,"erro",e.getMessage()));}
 @ExceptionHandler(MethodArgumentNotValidException.class) ResponseEntity<?> valid(MethodArgumentNotValidException e){List<String> erros=e.getBindingResult().getFieldErrors().stream().map(f->f.getField()+": "+f.getDefaultMessage()).toList();return ResponseEntity.badRequest().body(Map.of("timestamp",Instant.now(),"status",400,"erros",erros));}
}
