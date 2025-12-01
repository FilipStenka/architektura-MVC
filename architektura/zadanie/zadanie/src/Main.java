import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Main {


    static class KwadratModel {
        public int obliczKwadrat(int liczba) {
            return liczba * liczba;
        }
    }


    static class KwadratView extends JFrame {
        JTextField pole = new JTextField(10);
        JButton oblicz = new JButton("Oblicz");
        JLabel wynik = new JLabel("Wynik: ");

        public KwadratView() {
            super("Kalkulator Kwadratu");
            setLayout(new FlowLayout());
            add(new JLabel("Podaj liczbę: "));
            add(pole);
            add(oblicz);
            add(wynik);

            setSize(250, 150);
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            setVisible(true);
        }
    }


    static class KwadratController {
        KwadratModel model;
        KwadratView view;

        KwadratController(KwadratModel m, KwadratView v) {
            model = m;
            view = v;

            view.oblicz.addActionListener(e -> {
                try {
                    int liczba = Integer.parseInt(view.pole.getText());
                    int wynik = model.obliczKwadrat(liczba);
                    view.wynik.setText("Wynik: " + wynik);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(view, "Wpisz poprawną liczbę");
                }
            });
        }
    }


    public static void main(String[] args) {
        new KwadratController(new KwadratModel(), new KwadratView());
    }
}
