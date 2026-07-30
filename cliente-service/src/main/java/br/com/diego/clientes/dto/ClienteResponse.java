package br.com.diego.clientes.dto;
import java.util.List;
public record ClienteResponse(Long id,String nome,String cpf,String email,List<TelefoneDTO> telefones) {}
