package com.portifolio.sistemamilhas;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class ClienteController {
    @PostMapping ("/cadastrar")
    public String cadastroCliente(@RequestBody Cliente novoCliente){
        return "Cliente cadastrado com sucesso. \nNome do cliente: " + novoCliente.getNome() + "\nSaldo de Milhas: "
                + novoCliente.getSaldoDeMilhas();

    }

    @PostMapping ("/comprar")
    public String comprarPassagem(@RequestBody Cliente comprador){
        Destino cancun = new Destino("Cancun (partida 15/07)","Latam",40000);

        if (comprador.getSaldoDeMilhas() >= cancun.getValorEmMilhas()){
            int novoSaldo = comprador.getSaldoDeMilhas() - cancun.getValorEmMilhas();
            comprador.setSaldoDeMilhas(novoSaldo);
            return "Compra efetuada com sucesso! \nDestino: " + cancun.getNome() + "\nSaldo de Milhas: " + cancun.getValorEmMilhas()
                    + "\nCom a "+ cancun.getCompanhiaAerea() + "\nSeu saldo atual de milhas: " + comprador.getSaldoDeMilhas();
        }
        else{
            return "Erro: Saldo de milhas insuficiente para realizar a compra." + "\nSeu saldo atual de milhas: "
                    + comprador.getSaldoDeMilhas() + "\nCusto da passagem: " + cancun.getValorEmMilhas();
        }


    }


}
