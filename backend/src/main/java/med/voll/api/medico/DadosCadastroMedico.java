package med.voll.api.medico;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import med.voll.api.endereco.DadosEndereco;

public record DadosCadastroMedico(

        @NotBlank
        String nome,
        @NotBlank
        @Email
        String email,
        String telefone,
        @Pattern(regexp = "\\d{4,6}")
        @NotBlank
        String crm,
        @NotNull
        Especialidade especialidade,
        @NotNull
       //Ser para pegar as validações da classe DadosEndereco
        @Valid
        DadosEndereco endereco) {
}


