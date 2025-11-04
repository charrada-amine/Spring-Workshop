package tn.esprit.spring.gfoyeramine;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.core.env.Environment;

@SpringBootApplication
public class Application {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

    @Bean
    public CommandLineRunner logSwaggerUrls(Environment env) {
        return args -> {
            String port = env.getProperty("server.port", "8080");
            String contextPath = env.getProperty("server.servlet.context-path", "");
            String base = "http://localhost:" + port + contextPath;
            System.out.println("Swagger UI: " + base + "/swagger-ui/index.html");
            System.out.println("OpenAPI JSON: " + base + "/v3/api-docs");
        };
    }

}
