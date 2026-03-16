package br.com.fiap.GestaoFutebol.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ElencoController {

    @GetMapping("/elenco/titulares")
    public String obterTitulares() {
        return "Time titular atual pronto para o jogo: 11 jogadores escalados.";
    }
}