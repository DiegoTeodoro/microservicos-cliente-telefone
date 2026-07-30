package br.com.diego.clientes.service;
import br.com.diego.clientes.client.TelefoneClient;
import br.com.diego.clientes.domain.Cliente;
import br.com.diego.clientes.dto.*;
import br.com.diego.clientes.repository.ClienteRepository;
import br.com.diego.clientes.web.RegraNegocioException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
@Service
public class ClienteService {
 private final ClienteRepository repository; private final TelefoneClient telefoneClient;
 public ClienteService(ClienteRepository repository,TelefoneClient telefoneClient){this.repository=repository;this.telefoneClient=telefoneClient;}
 @Transactional public ClienteResponse cadastrar(ClienteRequest req){
  if(repository.existsByCpf(req.cpf())) throw new RegraNegocioException("CPF já cadastrado");
  if(repository.existsByEmail(req.email())) throw new RegraNegocioException("E-mail já cadastrado");
  Cliente c=new Cliente(); c.setNome(req.nome());c.setCpf(req.cpf());c.setEmail(req.email()); c=repository.save(c);
  final Long id=c.getId(); List<TelefoneDTO> tels=req.telefones().stream().map(t->telefoneClient.cadastrar(new TelefoneDTO(null,id,t.numero(),t.tipo()))).toList();
  return map(c,tels);
 }
 @Transactional(readOnly=true) public ClienteResponse buscar(Long id){Cliente c=repository.findById(id).orElseThrow(()->new RegraNegocioException("Cliente não encontrado"));return map(c,telefoneClient.buscarPorCliente(id));}
 @Transactional(readOnly=true) public List<ClienteResponse> listar(){return repository.findAll().stream().map(c->map(c,telefoneClient.buscarPorCliente(c.getId()))).toList();}
 @Transactional public ClienteResponse atualizar(Long id,ClienteRequest req){Cliente c=repository.findById(id).orElseThrow(()->new RegraNegocioException("Cliente não encontrado"));c.setNome(req.nome());c.setCpf(req.cpf());c.setEmail(req.email());repository.save(c);telefoneClient.excluirPorCliente(id);List<TelefoneDTO> tels=req.telefones().stream().map(t->telefoneClient.cadastrar(new TelefoneDTO(null,id,t.numero(),t.tipo()))).toList();return map(c,tels);}
 @Transactional public void excluir(Long id){if(!repository.existsById(id))throw new RegraNegocioException("Cliente não encontrado");telefoneClient.excluirPorCliente(id);repository.deleteById(id);}
 private ClienteResponse map(Cliente c,List<TelefoneDTO> tels){return new ClienteResponse(c.getId(),c.getNome(),c.getCpf(),c.getEmail(),tels);}
}
