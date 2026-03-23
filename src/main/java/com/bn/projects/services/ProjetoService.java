package com.bn.projects.services;

import com.bn.projects.models.ProjetoModel;
import com.bn.projects.repositories.ProjetoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProjetoService {

    @Autowired
    private ProjetoRepository projetoRepository;

    public List<ProjetoModel> findAll(){
        return projetoRepository.findAll();
    }

    public Optional<ProjetoModel> procurarPorId(Long id){
        return projetoRepository.findById(id);
    }

    public ProjetoModel salvarProjeto(ProjetoModel projetoModel){
        return projetoRepository.save(projetoModel);
    }

    /*
    public ProjetoModel atualizarProjeto(Long id, ProjetoModel projetoModel){
        ProjetoModel projeto = projetoRepository.findById(id).get();
        projeto.setNome(projetoModel.getNome());

        return projetoRepository.save(projetoModel);
    }
     */

    public void deletarProjeto(Long id){
        projetoRepository.deleteById(id);
    }
}
