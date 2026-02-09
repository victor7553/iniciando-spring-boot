// contem as configurações da aplicacao, ou seja, as propriedades e as configurações que a aplicacao precisa para funcionar corretamente
// injeção de dependêmcia de classe externa como aws, banco de dados, etc

package com.victor_hugo.demo.configuration;

//import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class HelloConfiguration {

    // ----- exemplo de injeção de dependência de classe externa, como aws, banco de dados, etc
    // @Bean
    // public SDKAWS aws() {
    //     return new SDKAWS();
    // }
    // ---------------------------------------------------------------------------
}
