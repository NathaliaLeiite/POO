package poo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;


@SpringBootApplication
@RestController
public class SistemaPedidos {

    List<Produto> produtos = new ArrayList<>();

    public static void main(String[] args) {
        SpringApplication.run(SistemaPedidos.class, args);
    }

    @GetMapping("/hello")
    public String hello(@RequestParam(value = "name", defaultValue = "World") String name) {
        return String.format("Hello %s!", name);
    }

    @GetMapping("/produtos")
    public Produto produtos() {
        try{
            FileReader reader = new FileReader("produtos.csv");
            BufferedReader bufferedReader = new BufferedReader(reader);
            bufferedReader.readLine();

            String linha = bufferedReader.readLine();
            String colunas[] = linha.split(",");
            int id = Integer.parseInt(colunas[0]);
            String nome = colunas[1];
            double preco = Double.parseDouble(colunas[2]);
            int estoque = Integer.parseInt(colunas[3]);

            Produto p5 = new Produto(id, nome, preco, estoque);
            produtos.add(p5);

        }catch(IOException e){

        }

        return null;
    }
}

