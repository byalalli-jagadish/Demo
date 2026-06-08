package demo;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;



@Component
public class PaymentService {

    public void pay()
    {
        System.out.println("pay");
    }
}
