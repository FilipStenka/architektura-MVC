import javax.swing.*;
import java.awt.FlowLayout;
import java.io.*;
import java.util.*;


public class Main {


    static class TodoModel {
        private final File plik = new File("zadania.txt");

        public List<String> pobierzWszystkie() {
            List<String> lista = new ArrayList<>();
            try (BufferedReader br = new BufferedReader(new FileReader(plik))) {
                String linia;
                while ((linia = br.readLine()) != null)
                    lista.add(linia);
            } catch (IOException ignored) {}
            return lista;
        }

        public void dodaj(String t) {
            try (FileWriter fw = new FileWriter(plik, true)) {
                fw.write(t + "\n");
            } catch (IOException ignored) {}
        }

        public void usun(int index) {
            List<String> lista = pobierzWszystkie();
            if (index < 0 || index >= lista.size()) return;

            lista.remove(index);
            try (FileWriter fw = new FileWriter(plik)) {
                for (String s : lista) fw.write(s + "\n");
            } catch (IOException ignored) {}
        }
    }


    static class TodoView extends JFrame {
        DefaultListModel<String> modelListy = new DefaultListModel<>();
        JList<String> lista = new JList<>(modelListy);

        JTextField pole = new JTextField(15);
        JButton dodaj = new JButton("Dodaj");
        JButton usun = new JButton("Usuń");

        public TodoView() {
            super("To-Do Lista MVC");
            setLayout(new FlowLayout());

            add(new JScrollPane(lista));
            add(pole);
            add(dodaj);
            add(usun);

            setSize(300, 300);
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            setVisible(true);
        }
    }


    static class TodoController {
        TodoModel model;
        TodoView view;

        TodoController(TodoModel m, TodoView v) {
            model = m;
            view = v;

            odswiezListe();

            view.dodaj.addActionListener(e -> {
                if (!view.pole.getText().isEmpty()) {
                    model.dodaj(view.pole.getText());
                    view.pole.setText("");
                    odswiezListe();
                }
            });

            view.usun.addActionListener(e -> {
                int idx = view.lista.getSelectedIndex();
                model.usun(idx);
                odswiezListe();
            });
        }

        private void odswiezListe() {
            view.modelListy.clear();
            for (String s : model.pobierzWszystkie())
                view.modelListy.addElement(s);
        }
    }


    public static void main(String[] args) {
        new TodoController(new TodoModel(), new TodoView());
    }
}
