package br.fiap.teste.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class TesteContoller {
    @GetMapping("/saudacao")
    public Map<String, String> saudacao(@RequestParam(defaultValue="Fiap") String nome) {
        return Map.of("mensagem", "Olá, " + nome);
    }

    @GetMapping("/somar")
    public Map<String, Integer> somar(@RequestParam int x, int y) {
        if(x < 0 || y < 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Os valores devem ser positivos");
        }
        return Map.of("Soma: ", + x + y);
    }
}
