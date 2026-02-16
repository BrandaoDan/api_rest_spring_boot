package pet.toppet.api.cliente;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import pet.toppet.api.endereco.Endereco;


@Table(name = "clientes")
@Entity(name = "Cliente")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")

public class Cliente {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private String email;
    private String telefone;
    private String nome_pet;

    @Enumerated(EnumType.STRING)
    private TipoPet tipo_pet;

    @Embedded
    private Endereco endereco;

    private boolean ativo;

    public Cliente(DadosCadastroClientes dados) {
        this.ativo =true;
        this.nome = dados.nome();
        this.email = dados.email();
        this.telefone = dados.telefone();
        this.nome_pet = dados.nome_pet();
        this.tipo_pet = dados.tipo_pet();
        this.endereco = new Endereco(dados.endereco());
    }

    public void atualizarInformacoes(DadosAtualizacaoCliente dados) {
        
        if(dados.nome() != null){
            this.nome = dados.nome();
        }
        if (dados.telefone() != null) {
            this.telefone = dados.telefone();
        }
        if (dados.endereco() != null) {
            this.endereco.atualizarInformacoes (dados.endereco());
            { 
        }  
    }
}
    public void excluir() {
        this.ativo = false;
    }
}