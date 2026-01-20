package com.david.test.Proyecto_3;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.HashMap;


/*
* HECHO CON PERPLEXITY SOLO PARA VER COMO FUNCIONA
*
* FARID NO PIENSES MAL DE MI !! (No quiero un 0)
*
* */

public class WordleGUI extends JFrame {

    private JTextField inputField;
    private JButton submitButton;
    private JPanel gridPanel;
    private JPanel tecladoPanel;

    private ArrayList<String> intentos = new ArrayList<>();
    private String palabraSecreta;
    private int intentosMax = 1;
    private int longitud = 5;  // inicial por defecto

    private final int MAX_INTENTOS = 6;
    private final HashMap<Character, JButton> teclas = new HashMap<>();

    public WordleGUI() {
        setTitle("Wordle en Swing");
        setSize(600, 700);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // PANEL SUPERIOR: selección de longitud y botón de inicio
        JPanel topPanel = new JPanel();
        topPanel.add(new JLabel("Longitud:"));
        JComboBox<Integer> longitudCombo = new JComboBox<>(new Integer[]{5, 7});
        topPanel.add(longitudCombo);
        JButton startButton = new JButton("Iniciar");
        topPanel.add(startButton);
        add(topPanel, BorderLayout.NORTH);

        // PANEL CENTRAL (GRID DEL JUEGO)
        gridPanel = new JPanel();
        gridPanel.setLayout(new GridLayout(MAX_INTENTOS, 1, 5, 5));
        gridPanel.setBackground(Color.DARK_GRAY);
        add(gridPanel, BorderLayout.CENTER);

        // PANEL INFERIOR para entrada del jugador
        JPanel bottomPanel = new JPanel(new FlowLayout());
        inputField = new JTextField(10);
        submitButton = new JButton("Probar");
        submitButton.setEnabled(false);
        bottomPanel.add(inputField);
        bottomPanel.add(submitButton);
        add(bottomPanel, BorderLayout.SOUTH);

        // PANEL DEL TECLADO
        tecladoPanel = new JPanel(new GridLayout(3, 10, 5, 5));
        tecladoPanel.setBackground(Color.GRAY);
        inicializarTeclado();
        add(tecladoPanel, BorderLayout.EAST);

        // Acción del botón Iniciar
        startButton.addActionListener(e -> {
            longitud = (Integer) longitudCombo.getSelectedItem();
            iniciarJuego();
        });

        // Acción del botón Probar
        submitButton.addActionListener((ActionEvent e) -> {
            procesarIntento();
        });
    }

    private void iniciarJuego() {
        intentos.clear();
        gridPanel.removeAll();
        palabraSecreta = DictionaryUtils.seleccionarPalabraAleatoria(DictionaryUtils.cargarDiccionario(), longitud);
        palabraSecreta = palabraSecreta.toLowerCase();

        for (int i = 0; i < MAX_INTENTOS; i++) {
            JPanel fila = new JPanel(new GridLayout(1, longitud, 5, 5));
            fila.setBackground(Color.DARK_GRAY);
            for (int j = 0; j < longitud; j++) {
                JLabel celda = crearCelda(' ');
                fila.add(celda);
            }
            gridPanel.add(fila);
        }

        gridPanel.revalidate();
        gridPanel.repaint();
        intentosMax = 1;
        submitButton.setEnabled(true);
        resetearTeclado();

        JOptionPane.showMessageDialog(this, "Palabra de " + longitud + " letras seleccionada. ¡Empieza el juego!");
    }

    private void procesarIntento() {
        String intento = inputField.getText().trim().toLowerCase();
        if (intento.length() != longitud) {
            JOptionPane.showMessageDialog(this, "La palabra debe tener " + longitud + " letras.");
            return;
        }

        if (intentos.contains(intento)) {
            JOptionPane.showMessageDialog(this, "Ya has usado esa palabra.");
            return;
        }

        intentos.add(intento);
        JPanel fila = (JPanel) gridPanel.getComponent(intentosMax - 1);
        pintarFila(fila, intento, palabraSecreta);

        actualizarTeclado(intento);

        if (intento.equals(palabraSecreta)) {
            JOptionPane.showMessageDialog(this, "¡Has ganado!");
            submitButton.setEnabled(false);
        } else if (intentosMax == MAX_INTENTOS) {
            JOptionPane.showMessageDialog(this, "Has perdido. La palabra era: " + palabraSecreta);
            submitButton.setEnabled(false);
        }

        intentosMax++;
        inputField.setText("");
    }

    // Crea una celda visual
    private JLabel crearCelda(char letra) {
        JLabel label = new JLabel(String.valueOf(letra).toUpperCase(), SwingConstants.CENTER);
        label.setFont(new Font("Arial Black", Font.BOLD, 24));
        label.setOpaque(true);
        label.setBackground(Color.LIGHT_GRAY);
        label.setForeground(Color.BLACK);
        label.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 2));
        return label;
    }

    // Colorear fila según aciertos
    private void pintarFila(JPanel fila, String intento, String secreta) {
        for (int i = 0; i < longitud; i++) {
            JLabel celda = (JLabel) fila.getComponent(i);
            char c = intento.charAt(i);
            celda.setText(String.valueOf(c).toUpperCase());

            if (c == secreta.charAt(i)) {
                celda.setBackground(new Color(83, 141, 78)); // verde
                celda.setForeground(Color.WHITE);
            } else if (secreta.contains(String.valueOf(c))) {
                celda.setBackground(new Color(181, 159, 59)); // amarillo
                celda.setForeground(Color.WHITE);
            } else {
                celda.setBackground(new Color(58, 58, 60)); // gris oscuro
                celda.setForeground(Color.WHITE);
            }
        }
    }

    // Inicializa teclado visual (A-Z)
    private void inicializarTeclado() {
        String letras = "QWERTYUIOPASDFGHJKLZXCVBNM";
        for (char c : letras.toCharArray()) {
            JButton tecla = new JButton(String.valueOf(c));
            tecla.setFont(new Font("Arial Black", Font.PLAIN, 14));
            tecla.setBackground(Color.LIGHT_GRAY);
            tecla.setFocusable(false);
            teclas.put(c, tecla);
            tecladoPanel.add(tecla);
        }
    }

    private void resetearTeclado() {
        for (JButton tecla : teclas.values()) {
            tecla.setBackground(Color.LIGHT_GRAY);
        }
    }

    private void actualizarTeclado(String intento) {
        for (char c : intento.toUpperCase().toCharArray()) {
            JButton tecla = teclas.get(c);
            if (tecla == null) continue;

            if (palabraSecreta.toUpperCase().contains(String.valueOf(c))) {
                tecla.setBackground(new Color(181, 159, 59)); // amarillo
            } else {
                tecla.setBackground(new Color(58, 58, 60)); // gris
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new WordleGUI().setVisible(true));
    }
}
