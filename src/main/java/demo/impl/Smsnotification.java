package demo.impl;

import demo.Notificationservice;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;


@Component
@Primary
public class Smsnotification implements Notificationservice {
    @Override
    public void message() {
        System.out.println("sms");
    }
}

