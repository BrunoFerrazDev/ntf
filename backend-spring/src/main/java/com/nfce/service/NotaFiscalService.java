
package com.nfce.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import com.nfce.model.NotaFiscal;
import com.nfce.repository.NotaFiscalRepository;

@Service
public class NotaFiscalService {

    @Autowired
    private NotaFiscalRepository repository;

    public NotaFiscal salvar(NotaFiscal nf){
        return repository.save(nf);
    }

    public List<NotaFiscal> listar(){
        return repository.findAll();
    }
}
