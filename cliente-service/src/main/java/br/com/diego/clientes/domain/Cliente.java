package br.com.diego.clientes.domain;
import jakarta.persistence.*;
@Entity
@Table(name="clientes", uniqueConstraints={@UniqueConstraint(name="uk_cliente_cpf",columnNames="cpf"),@UniqueConstraint(name="uk_cliente_email",columnNames="email")})
public class Cliente {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false,length=120) private String nome;
 @Column(nullable=false,length=11) private String cpf;
 @Column(nullable=false,length=150) private String email;
 public Long getId(){return id;} public void setId(Long id){this.id=id;} public String getNome(){return nome;} public void setNome(String nome){this.nome=nome;} public String getCpf(){return cpf;} public void setCpf(String cpf){this.cpf=cpf;} public String getEmail(){return email;} public void setEmail(String email){this.email=email;}
}
