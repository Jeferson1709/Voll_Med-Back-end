package med.voll.api.endereco;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record DadosEndereco(
        @NotBlank
        String logradouro,

        @NotBlank
        String bairro,

        @NotBlank
        // Serve para garantir que o CEP tenha exatamente 8 dígitos numéricos
        @Pattern(regexp = "\\d{8}", message = "O CEP deve conter exatamente 8 dígitos numéricos")
        String cep,

        @NotBlank
        String cidade,

        @NotBlank
        String uf,


        String complemento,


        String numero) {
}
