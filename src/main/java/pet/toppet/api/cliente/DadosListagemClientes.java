package pet.toppet.api.cliente;

public record DadosListagemClientes(Long id,String nome, String email, String nome_pet, TipoPet tipo_pet) {

    public DadosListagemClientes(Cliente cliente){
        this(cliente.getId(),cliente.getNome(), cliente.getEmail(), cliente.getNome_pet(), cliente.getTipo_pet());
    }

}
