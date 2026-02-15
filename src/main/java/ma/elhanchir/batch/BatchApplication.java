package ma.elhanchir.batch;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.Random;

@SpringBootApplication
public class BatchApplication {

    public static void main(String[] args) {
        SpringApplication.run(BatchApplication.class, args);
    }

  //  @Bean
    CommandLineRunner generateCsv() {
        return args -> {
            Path path = Paths.get("data/students.csv");

            try {
                if (Files.exists(path)) {
                    Files.delete(path);
                    System.out.println("Ancien fichier supprimé.");
                }

                Files.createDirectories(path.getParent());

                System.out.println("Début de génération du fichier CSV...");
                long startTime = System.currentTimeMillis();

                try (BufferedWriter writer = Files.newBufferedWriter(path,
                        StandardOpenOption.CREATE,
                        StandardOpenOption.TRUNCATE_EXISTING)) {

                    writer.write("id,firstName,lastName,age");
                    writer.newLine();

                    Random random = new Random();
                    for (int i = 1; i <= 30000; i++) {
                        String firstName = "FirstName" + i;
                        String lastName = "LastName" + i;
                        int age = random.nextInt(100);

                        writer.write(i + "," + firstName + "," + lastName + "," + age);
                        writer.newLine();

                        // Afficher la progression
                        if (i % 100000 == 0) {
                            System.out.println("Lignes générées : " + i);
                        }
                    }

                    writer.flush(); // Force l'écriture
                }

                long endTime = System.currentTimeMillis();
                long lineCount = Files.lines(path).count();

                System.out.println("Fichier CSV généré avec succès.");
                System.out.println("Chemin complet : " + path.toAbsolutePath());
                System.out.println("Nombre de lignes : " + lineCount + " (dont 1 header)");
                System.out.println("Temps de génération : " + (endTime - startTime) + " ms");
                System.out.println("Taille du fichier : " + Files.size(path) + " bytes");

            } catch (IOException e) {
                e.printStackTrace();
            }
        };
    }

}
