package br.com.cadUser;

import java.util.ArrayList;

import javax.enterprise.context.RequestScoped;
import javax.inject.Named;

@Named
@RequestScoped
public class Pessoa {

    private String nome;

    // A lista é static porque o bean @RequestScoped é recriado a cada requisição;
    // assim os nomes cadastrados continuam guardados entre um envio e outro.
    private static ArrayList<String> nomes = new ArrayList<>();

    public void cadastrar() {
        if (nome != null && !nome.trim().isEmpty()) {
            nomes.add(nome.trim());
        }
        nome = null;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public ArrayList<String> getNomes() {
        return nomes;
    }

    public void setNomes(ArrayList<String> nomes) {
        Pessoa.nomes = nomes;
    }
}