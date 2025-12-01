import javax.swing.*;
import java.awt.*;

public class Main {


    static class WalidacjaModel {
        public int pomnoz(int liczba) {
            return liczba * 2;
        }
    }


    static class WalidacjaView extends JFrame {
        JTextField pole = new JTextField(10);
        JButton ok = new JButton("OK");
        JLabel wynik = new JLabel("Wynik: ");

        public WalidacjaView() {
            super("Walidacja MVC");
            setLayout(new FlowLayout());

            add(new JLabel("Podaj liczbę > 0:"));
            add(pole);
            add(ok);
            add(wynik);

            setSize(260, 150);
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            setVisible(true);
        }

        public void blad(String msg) {
            JOptionPane.showMessageDialog(this, msg, "Błąd", JOptionPane.ERROR_MESSAGE);
        }
    }


    static class WalidacjaController {
        WalidacjaModel model;
        WalidacjaView view;

        WalidacjaController(WalidacjaModel m, WalidacjaView v) {
            model = m;
            view = v;

            view.ok.addActionListener(e -> {
                try {
                    int liczba = Integer.parseInt(view.pole.getText());
                    if (liczba <= 0) {
                        view.blad("Liczba musi być > 0!");
                        return;
                    }
                    view.wynik.setText("Wynik: " + model.pomnoz(liczba));

                } catch (NumberFormatException ex) {
                    view.blad("Wpisz liczbę!");
                }
            });
        }
    }


    public static void main(String[] args) {
        new WalidacjaController(new WalidacjaModel(), new WalidacjaView());
    }
}
