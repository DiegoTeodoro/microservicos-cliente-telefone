package br.com.diego.clientes.dto;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.util.List;
public record ClienteRequest(@NotBlank String nome,@NotBlank @Pattern(regexp="\\d{11}") String cpf,@NotBlank @Email String email,@NotEmpty @Size(max=2) List<@Valid TelefoneDTO> telefones) {}
