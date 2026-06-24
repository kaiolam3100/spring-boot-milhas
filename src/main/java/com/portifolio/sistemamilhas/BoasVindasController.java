package com.portifolio.sistemamilhas;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BoasVindasController {

    @GetMapping("/inicio")
    public String exibirMensagem() {
        return "Bem-vindo ao Sistema de Milhas Web V2.0! Tudo pronto para decolar.";
    }
}