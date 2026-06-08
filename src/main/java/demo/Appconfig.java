package demo;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


//@Configuration
public class Appconfig{

    @Bean
    public PaymentService bean() {
        System.out.println("bean");
        return new PaymentService();
    }
}

