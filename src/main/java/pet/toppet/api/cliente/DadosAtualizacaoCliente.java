package pet.toppet.api.cliente;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import pet.toppet.api.endereco.DadosEndereco;


public record DadosAtualizacaoCliente(
    @NotNull
    Long id, 
    
    String telefone, 
    
    @Valid 
    DadosEndereco endereco, 
    
    String nome) {

}
