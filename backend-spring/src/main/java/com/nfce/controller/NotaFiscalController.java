
package com.nfce.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;

import com.nfce.model.NotaFiscal;
import com.nfce.service.NotaFiscalService;

@RestController
@RequestMapping("/nfce")
@CrossOrigin("*")
public class NotaFiscalController {

    private final NotaFiscalService service;

    public NotaFiscalController(NotaFiscalService service){
        this.service = service;
    }

    @PostMapping
    public NotaFiscal emitir(@RequestBody NotaFiscal nf){
        return service.salvar(nf);
    }

    @GetMapping
    public List<NotaFiscal> listar(){
        return service.listar();
    }
}
