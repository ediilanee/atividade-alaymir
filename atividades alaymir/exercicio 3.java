import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

class Contatinho {
    String nome;
    String email;
    String telefone;
    String categoria;

    public Contatinho(String nome, String email, String telefone, String categoria) {
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
        this.categoria = categoria;
    }

    public String formatar() {
        return nome + "#" + email + "#" + telefone + "#" + categoria;
    }
}

class Agenda {
    ArrayList<Contatinho> lista = new ArrayList<>();

    public void addContatinho(Contatinho c) {
        lista.add(c);
    }

   
    public void ordenarLista() {
        for (int i = 0; i < lista.size() - 1; i++) {
            for (int j = i + 1; j < lista.size(); j++) {
                if (lista.get(i).nome.compareTo(lista.get(j).nome) > 0) {
                    Contatinho temp = lista.get(i);
                    lista.set(i, lista.get(j));
                    lista.set(j, temp);
                }
            }
        }
    }

    public void salvarLista() {
        try {
            FileWriter fw = new FileWriter("contatinhos.txt");

            for (Contatinho c : lista) {
                fw.write(c.formatar() + "\n");
            }

            fw.close();
            System.out.println("Salvo com sucesso!");
        } catch (IOException e) {
            System.out.println("Erro ao salvar.");
        }
    }
}


public class Main {
    public static void main(String[] args) {

        Agenda agenda = new Agenda();

        Contatinho c1 = new Contatinho("Nick Ferreira", "nick@gmail.com", "83988888", "Professor");
        Contatinho c2 = new Contatinho("Amanda", "amanda@gmail.com", "99999999", "Amiga");
        Contatinho c3 = new Contatinho("Carlos", "carlos@gmail.com", "88882222", "Trabalho");

        agenda.addContatinho(c1);
        agenda.addContatinho(c2);
        agenda.addContatinho(c3);

        agenda.ordenarLista();
        agenda.salvarLista();
    }
}
