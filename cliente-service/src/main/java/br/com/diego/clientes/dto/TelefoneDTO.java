package br.com.diego.clientes.dto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
public record TelefoneDTO(Long id, Long clienteId, @NotBlank @Pattern(regexp="\\d{10,11}") String numero, @NotBlank String tipo) {}
