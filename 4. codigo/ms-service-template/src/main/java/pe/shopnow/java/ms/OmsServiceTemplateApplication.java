package pe.edu.galaxy.training.java.ms;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@EnableJpaAuditing
@SpringBootApplication
public class OmsServiceTemplateApplication {

    public static void main(String[] args) {
        SpringApplication.run(OmsServiceTemplateApplication.class, args);
    }
}