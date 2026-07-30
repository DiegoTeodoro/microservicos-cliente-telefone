package br.com.diego.clientes.repository;
import br.com.diego.clientes.domain.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ClienteRepository extends JpaRepository<Cliente,Long>{ boolean existsByCpf(String cpf); boolean existsByEmail(String email); }
