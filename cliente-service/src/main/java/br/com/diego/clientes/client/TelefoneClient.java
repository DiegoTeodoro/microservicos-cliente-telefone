package br.com.diego.clientes.client;
import br.com.diego.clientes.dto.TelefoneDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import java.util.List;
@Component
public class TelefoneClient {
 private final RestClient restClient;
 public TelefoneClient(RestClient.Builder builder,@Value("${telefone-service.url}") String url){this.restClient=builder.baseUrl(url).build();}
 public List<TelefoneDTO> buscarPorCliente(Long id){return restClient.get().uri("/api/telefones/cliente/{id}",id).retrieve().body(new ParameterizedTypeReference<>(){});}
 public TelefoneDTO cadastrar(TelefoneDTO dto){return restClient.post().uri("/api/telefones").contentType(MediaType.APPLICATION_JSON).body(dto).retrieve().body(TelefoneDTO.class);}
 public void excluirPorCliente(Long id){restClient.delete().uri("/api/telefones/cliente/{id}",id).retrieve().toBodilessEntity();}
}
