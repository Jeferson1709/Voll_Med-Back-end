package med.voll.api.controllers;

import jakarta.validation.Valid;

import med.voll.api.paciente.DadosAtualizacaoPaciente;
import med.voll.api.paciente.DadosListagemPaciente;
import med.voll.api.paciente.DadosPaciente;
import med.voll.api.paciente.Paciente;
import med.voll.api.repository.MedicoRepository;
import med.voll.api.repository.PacienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/pacientes")
public class PacienteController {
    @Autowired
    private PacienteRepository pacienteRepository;
    @Autowired
    private MedicoRepository medicoRepository;

    @GetMapping
    public Page<DadosListagemPaciente> listarPacientes(@PageableDefault( sort = {"nome"}) Pageable pageable){
        return  pacienteRepository.findAll(pageable).map(DadosListagemPaciente::new);
    }


    @PostMapping
    @Transactional
    public void cadastrar(@RequestBody @Valid DadosPaciente dados) {

        pacienteRepository.save(new Paciente(dados));
    }
    @PutMapping
    @Transactional
    public void atualizar(@RequestBody @Valid DadosAtualizacaoPaciente dados) {

        var paciente = pacienteRepository.getReferenceById(dados.id());
        paciente.atualizarInformacoesPaciente(dados);

    }
    @DeleteMapping("/{id}")
    @Transactional
    public void excluir(@PathVariable Long id) {
      var medico =  pacienteRepository.getReferenceById(id);
        medico.excluir();
    }
}

