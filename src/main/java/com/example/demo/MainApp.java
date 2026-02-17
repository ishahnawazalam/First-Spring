package com.example.demo;

import com.example.challenge.UserService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainApp {
    public static void main(String[] args) {
        ApplicationContext context =
                new ClassPathXmlApplicationContext("applicationBeanContext.xml");

        // Bean Fetching
        GreetingService greetingService = (GreetingService) context.getBean("myBean");
        greetingService.sayHello();

        // challenge wala
        UserService userService1 = (UserService) context.getBean("UserServiceInstagram");
        userService1.notifyUser("Wa Alaikum assalam");

        UserService userService2 = (UserService) context.getBean("UserServiceEmail");
        userService2.notifyUser("Wa Alaikum assalam");

/*
- Control invert kar diya matlab spring ko de diya that's why inversion of control
*/

    }
}
