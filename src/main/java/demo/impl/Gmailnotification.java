package demo.impl;

import demo.Notificationservice;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
@Qualifier("email")
public class Gmailnotification implements Notificationservice {

    @Override
    public void message() {

        System.out.println("gmail");
    }
}
