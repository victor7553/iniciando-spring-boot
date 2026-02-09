// contem a regra de negocio da aplicacao, ou seja, a logica de negocio, o que a aplicacao deve fazer

package com.victor_hugo.demo.service;

import org.springframework.stereotype.Service;

@Service
public class HelloWorldService {

    public String getHelloWorldMessage(String name) {
        return "Bem vindo ao meu primeiro projeto Spring Boot, " + name + "!";
    }

}
