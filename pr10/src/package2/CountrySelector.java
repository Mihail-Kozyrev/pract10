package package2;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CountrySelector {
    private JComboBox<CountryInfo> countryComboBox;
    private JTextArea infoTextArea;

    public CountrySelector() {
        JFrame frame = new JFrame("Выбор страны");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);

        countryComboBox = new JComboBox<>();
        infoTextArea = new JTextArea();
        infoTextArea.setEditable(false);

        // Добавляем данные о странах
        countryComboBox.addItem(new CountryInfo("Australia", "Canberra", "25 млн"));
        countryComboBox.addItem(new CountryInfo("China", "Beijing", "1.4 млрд"));
        countryComboBox.addItem(new CountryInfo("England", "London", "56 млн"));
        countryComboBox.addItem(new CountryInfo("Russia", "Moscow", "144 млн"));

        // Слушатель для JComboBox
        countryComboBox.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                CountryInfo selectedCountry = (CountryInfo) countryComboBox.getSelectedItem();
                infoTextArea.setText(selectedCountry != null ? selectedCountry.toString() : "");
            }
        });

        // Упаковывание компонентов в JFrame
        JPanel panel = new JPanel();
        panel.add(countryComboBox);
        panel.add(new JScrollPane(infoTextArea));

        frame.add(panel);
        frame.setVisible(true);
    }
}

