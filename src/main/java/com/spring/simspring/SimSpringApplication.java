package com.spring.simspring;

import Beans.Sim;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class SimSpringApplication {

    public static void main(String[] args) {

        ApplicationContext context =
                new ClassPathXmlApplicationContext("applicationContext.xml");

        Sim sim = context.getBean("airtel", Sim.class);
        sim.Calling();
           sim.setName("Airtel");
        sim.displaySim();
    }
}






    

























