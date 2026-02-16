package pet.toppet.api.cliente;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import pet.toppet.api.endereco.DadosEndereco;

public record DadosCadastroClientes(
    
    @NotBlank
    String nome, 

    @NotBlank
    @Email
    String email, 

    @NotBlank
    String telefone,

    @NotBlank
    String nome_pet, 

    

    @NotNull
    TipoPet tipo_pet, 

    @NotNull @Valid
    DadosEndereco endereco) {
    

}
