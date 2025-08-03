import javax.xml.parsers.SAXParser;
import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        cadastroPessoa1();
        cadastroPessoa2();
    }

    static void cadastroPessoa1() {
        System.out.println("***** INSIRA LISTA DE NOMES SEPARADOS POR VÍRGULAS *****");
        String[] listaInput = (scanner.nextLine()).split(",");

        Arrays.sort(listaInput);

        for (String string : listaInput) {
            System.out.println(string);
        }
    }

    static void cadastroPessoa2() {
        System.out.println("***** INSIRA LISTA DE NOMES E SEXO. EX: LUANA-F,JOAO-M *****");
        String[] listaInput = (scanner.nextLine()).split(",");
        Map<String, String> lista = new HashMap<>();

        List<String> homens = new ArrayList<>();
        List<String> mulheres = new ArrayList<>();

        for (String string : listaInput) {
            String[] pessoa = string.split("-");
            lista.put(pessoa[0], pessoa[1]);
        }

        for (Map.Entry<String, String> entry : lista.entrySet()) {
            String nome = entry.getKey();
            String sexo = entry.getValue();

            if (sexo.equalsIgnoreCase("F")) {
                mulheres.add(nome);
            } else {
                homens.add(nome);
            }
        }

        System.out.println("Lista de mulheres: " + mulheres);
        System.out.println("Lista de homens: " + homens);
    }
}