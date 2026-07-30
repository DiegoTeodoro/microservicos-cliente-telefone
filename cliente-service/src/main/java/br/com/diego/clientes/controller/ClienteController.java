package br.com.diego.clientes.controller;
import br.com.diego.clientes.dto.*;
import br.com.diego.clientes.service.ClienteService;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/clientes")
public class ClienteController {
 private final ClienteService service; public ClienteController(ClienteService service){this.service=service;}
 @PostMapping public ResponseEntity<ClienteResponse> cadastrar(@Valid @RequestBody ClienteRequest req){return ResponseEntity.status(HttpStatus.CREATED).body(service.cadastrar(req));}
 @GetMapping public List<ClienteResponse> listar(){return service.listar();}
 @GetMapping("/{id}") public ClienteResponse buscar(@PathVariable Long id){return service.buscar(id);}
 @PutMapping("/{id}") public ClienteResponse atualizar(@PathVariable Long id,@Valid @RequestBody ClienteRequest req){return service.atualizar(id,req);}
 @DeleteMapping("/{id}") public ResponseEntity<Void> excluir(@PathVariable Long id){service.excluir(id);return ResponseEntity.noContent().build();}
}
