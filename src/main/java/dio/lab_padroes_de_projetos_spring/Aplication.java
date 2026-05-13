package dio.lab_padroes_de_projetos_spring;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * Projeto spring boot gerado via Spring initializr.
 * Os seguintes módulos forão selecionados:
 * Spring Data JPA
 * Spring Web
 * H2 DataBase
 * Openfeign
 */
@EnableFeignClients
@SpringBootApplication
public class Aplication {
    public static void main(String[] args){
        SpringApplication.run(Aplication.class,args);
    }
}
