package yourcaryourapp.api.configuration;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import lombok.RequiredArgsConstructor;
import yourcaryourapp.api.model.User;
import yourcaryourapp.api.service.UserService;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private static final Logger logger = LoggerFactory.getLogger(DataInitializer.class);
    private final UserService userService;

    @Override
    public void run(String... args) throws Exception {
        // Vérifier si les utilisateurs existent déjà
        if (userService.findAll().isEmpty()) {
            // Créer deux utilisateurs de test
            User client = new User();
            client.setName("Client");
            client.setEmail("client@test.com");
            client.setPassword("password123"); // En production, il faudrait hasher
            userService.save(client);

            User serviceClient = new User();
            serviceClient.setName("Service Client");
            serviceClient.setEmail("service@test.com");
            serviceClient.setPassword("password123"); // En production, il faudrait hasher
            userService.save(serviceClient);

            logger.info("Utilisateurs de test créés :");
            logger.info("- Client (ID: {})", client.getId());
            logger.info("- Service Client (ID: {})", serviceClient.getId());
        }
    }
}
