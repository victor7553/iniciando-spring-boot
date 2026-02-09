// recebe as requisições HTTP e retorna as respostas HTTP, ou seja, é responsável por lidar com as requisições e enviar as respostas para o cliente

package com.victor_hugo.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.victor_hugo.demo.service.HelloWorldService;

@RestController
@RequestMapping("/hello-world")
public class HelloWorldController {

    @Autowired
    private HelloWorldService helloWorldService;

    //----- exemplo de injeção de dependência de classe externa, como aws, banco de dados, etc
    // @Autowired
    // private SDKAWS aws;
    //------------------------------------------------------------------------- 

    //---------------segundo metodo de injeção de dependência------------------
    // private final HelloWorldService helloWorldService;

    // public HelloWorldController(HelloWorldService helloWorldService) {
    //     this.helloWorldService = helloWorldService;
    // }
    //-------------------------------------------------------------------------

    // Método para lidar com requisições GET em "/hello-world"
    @GetMapping
    public String helloWorld() {
        return helloWorldService.getHelloWorldMessage("Victor Hugo");
    }

    @PostMapping("")
    public String helloWorldPost(@RequestBody com.victor_hugo.demo.domain.User body) {
        return "hello post" + body.getName();
    }

    // exemplo de path variable, onde o id é passado na url, e o body é passado no corpo da requisição
    @PostMapping("/{id}")
    public String helloWorldPath(@PathVariable("id") String id, @RequestBody com.victor_hugo.demo.domain.User body) {
        return "hello post id: " + id;
    }

    // // exemplo de query param, onde o filter é passado na url, e o body é passado no corpo da requisição
    @PostMapping("/{isfysjd}")
    public String helloWorldQuery(@RequestParam(value = "filter", defaultValue = "nenhum") String filter, @RequestBody com.victor_hugo.demo.domain.User body) {
        return "hello world: " + filter;
    }
}
