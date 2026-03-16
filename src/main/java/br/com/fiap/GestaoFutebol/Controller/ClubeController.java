package br.com.fiap.GestaoFutebol.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ClubeController {

    @GetMapping("/clube")
    public String obterInformacoesClube() {
        return "Clube de Regatas Vasco da Gama - Gigante da Colina";
    }

    @GetMapping("/clube/estadio")
    public String obterInformacoesEstadio() {
        return "Estádio São Januário - O Caldeirão";
    }
}