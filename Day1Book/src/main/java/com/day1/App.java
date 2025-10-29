package com.day1;


import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import java.util.Scanner;




public class App 
{
    public static void main( String[] args )
    {
        ApplicationContext applicationContext = new ClassPathXmlApplicationContext("Spring.xml");


        OrderService order = (OrderService) applicationContext.getBean("orderservice");
        InventoryService inventory = (InventoryService) applicationContext.getBean("inventoryservice");
        Notification notification1 = (Notification) applicationContext.getBean("notification");
        Notification notification2 = (Notification) applicationContext.getBean("notification");


        inventory.ship();
        Scanner scanner = new Scanner(System.in);
        order.pay(50);
        System.out.println("Please enter the notification desired: ");
        String message = scanner.nextLine();
        notification1.setMessage(message);
        notification1.getMessage();

        System.out.println("Please enter the notification desired: ");
        message = scanner.nextLine();

        notification2.setMessage(message);
        notification2.getMessage();
        notification1.getMessage();



    }
}

/*


Scenario: You are designing a simple Online Shopping System.

Requirements:

Create an interface PaymentService with at least two implementations (CreditCardPaymentService, PaypalPaymentService).

Mark one of the implementations as primary.

Create OrderService that depends on PaymentService. Use constructor injection. done

Create InventoryService that depends on PaymentService. Use setter injection.

Create ShippingService that depends on PaymentService. Use field injection.

Create NotificationService and experiment with different bean scopes (singleton, prototype).

Write a main application class to get all the beans from the Spring context and demonstrate that each service works as expected.

Extra: Test different injections and scopes by fetching the beans multiple times and observing behavior.
* */