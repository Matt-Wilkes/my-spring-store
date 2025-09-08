package com.mattwilkes.moshstore;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class MoshStoreApplication {

    public static void main(String[] args) {
//        Application context = IOC container, storage of objects
        ApplicationContext context = SpringApplication.run(MoshStoreApplication.class, args);
//      Get a bean or object managed by spring
        var orderService = context.getBean(OrderService.class);
//        Now there is no need for this
//        var orderService = new OrderService();
//        Set should only really be used for optional dependencies
//        orderService.setPaymentService(new PayPalPaymentService());
//        Constructor injection is the recommended way to inject dependencies
        orderService.placeOrder();
    }

}
