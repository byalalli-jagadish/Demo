package demo;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DemoApplication {

//    @Autowired
//    private PaymentService paymentService;
//
//    //	@Autowired
//    Notificationservice notificationservice;

//    DemoApplication (Notificationservice notificationservice)
//    {
//        this.notificationservice = notificationservice;
//    }

//    @Autowired
//    public void setNotificationservice(@Qualifier("email") Notificationservice notificationservice)
//    {
//        this.notificationservice=notificationservice;
//    }

//    @Override
//    public void run(String... args) throws Exception {
//        System.out.println("jaga");
//        paymentService.pay();
//        notificationservice.message();
//    }

    public static void main(String[] args) {

        SpringApplication.run(DemoApplication.class, args);
        System.out.println("jaga");

    }
}