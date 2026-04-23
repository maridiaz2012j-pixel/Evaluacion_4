package vista;

import javax.swing.*;
import java.awt.*;

import modelos.*;
import servicios.*;

public class FrmMelodia extends JFrame {

    private JComboBox<Nota> cmbNota;
    private JComboBox<Figura> cmbFigura;
    private JComboBox<Integer> cmbOctava;
    private JButton btnAgregar, btnEliminar, btnReproducir;
    private JList<String> lista;
    private DefaultListModel<String> modelo;

    private Melodia melodia = new Melodia();

    public FrmMelodia() {

        setTitle("Editor de Melodías");
        setSize(500, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        cmbNota = new JComboBox<>(Nota.values());
        cmbFigura = new JComboBox<>(Figura.values());
        cmbOctava = new JComboBox<>();

        for (int i = 1; i <= 7; i++) cmbOctava.addItem(i);

        btnAgregar = new JButton("Agregar");
        btnEliminar = new JButton("Eliminar");
        btnReproducir = new JButton("Reproducir");

        modelo = new DefaultListModel<>();
        lista = new JList<>(modelo);

        JPanel panel = new JPanel();
        panel.add(cmbNota);
        panel.add(cmbFigura);
        panel.add(cmbOctava);
        panel.add(btnAgregar);
        panel.add(btnEliminar);
        panel.add(btnReproducir);

        add(panel, BorderLayout.NORTH);
        add(new JScrollPane(lista), BorderLayout.CENTER);

        btnAgregar.addActionListener(e -> agregar());
        btnEliminar.addActionListener(e -> eliminar());
        btnReproducir.addActionListener(e -> reproducir());
    }

    private void agregar() {
        Nota n = (Nota) cmbNota.getSelectedItem();
        Figura f = (Figura) cmbFigura.getSelectedItem();
        int o = (int) cmbOctava.getSelectedItem();

        NotaMusical nota = new NotaMusical(n, f, o);
        melodia.agregar(nota);

        modelo.addElement(n + " - " + f + " - " + o);
    }

    private void eliminar() {
        int i = lista.getSelectedIndex();
        if (melodia.seleccionar(i)) {
            melodia.eliminar();
            modelo.remove(i);
        }
    }

    private void reproducir() {
        new Thread(() -> {
            ReproductorAudioMIDI.iniciarMelodia();
            Nodo aux = melodia.getCabeza();
            while (aux != null) {
                ReproductorAudioMIDI.reproducirNota(aux.getNota());
                aux = aux.siguiente;
            }
            ReproductorAudioMIDI.finalizarMelodia();
        }).start();
    }
}