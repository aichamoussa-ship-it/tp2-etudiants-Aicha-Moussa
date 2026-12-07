
package com.sesame.etudiants;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
public class AfficheurBeans implements CommandLineRunner {

    private final ApplicationContext context;

    // Injection du conteneur par constructeur
    public AfficheurBeans(ApplicationContext context) {
        this.context = context;
    }

    @Override
    public void run(String... args) {

        System.out.println("=== Beans contenant 'etudiant' ===");

        String[] beans = context.getBeanDefinitionNames();

        Arrays.stream(beans)
                .filter(nom -> nom.toLowerCase().contains("etudiant"))
                .sorted()
                .forEach(System.out::println);
    }
}
