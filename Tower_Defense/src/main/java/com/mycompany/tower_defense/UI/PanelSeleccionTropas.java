/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tower_defense.UI;
import com.mycompany.tower_defense.game.*;
import com.mycompany.tower_defense.Data.ListaEnlazada;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 *
 * @author hp
 */

 public class PanelSeleccionTropas extends JPanel {
    private AdministradorJuego administradorJuego;
    private JSpinner spnArqueros, spnMagos, spnCaballeros;
    private JComboBox<String> cmbCamino;
    private JButton btnConfirmar;
    private JLabel lblInfo;
    
    public PanelSeleccionTropas(AdministradorJuego administradorJuego) {
        this.administradorJuego = administradorJuego;
        configurarPanel();
        inicializarComponentes();
        agregarEventos();
    }
    
    private void configurarPanel() {
        setPreferredSize(new Dimension(250, 500));
        setBackground(new Color(70, 70, 90));
        setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(Color.YELLOW, 2), 
            "🎯 Selección de Tropas"
        ));
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
    }
    
    private void inicializarComponentes() {
        add(Box.createRigidArea(new Dimension(0, 10)));
        
        // Información de la ronda
        lblInfo = new JLabel("Ronda 1 - Máx: 2 tropas");
        lblInfo.setFont(new Font("Arial", Font.BOLD, 14));
        lblInfo.setForeground(Color.WHITE);
        lblInfo.setAlignmentX(CENTER_ALIGNMENT);
        add(lblInfo);
        
        add(Box.createRigidArea(new Dimension(0, 20)));
        
        // Selector de arqueros
        add(crearFilaSeleccion("Arqueros 🏹", "Fuerte contra Magos", Color.GREEN));
        add(Box.createRigidArea(new Dimension(0, 10)));
        
        // Selector de magos
        add(crearFilaSeleccion("Magos 🔮", "Fuerte contra Caballeros", Color.MAGENTA));
        add(Box.createRigidArea(new Dimension(0, 10)));
        
        // Selector de caballeros
        add(crearFilaSeleccion("Caballeros ⚔️", "Fuerte contra Arqueros", Color.ORANGE));
        add(Box.createRigidArea(new Dimension(0, 20)));
        
        // Selección de camino
        JPanel panelCamino = new JPanel(new FlowLayout());
        panelCamino.setBackground(new Color(70, 70, 90));
        panelCamino.setAlignmentX(CENTER_ALIGNMENT);
        
        JLabel lblCamino = new JLabel("Camino:");
        lblCamino.setForeground(Color.WHITE);
        panelCamino.add(lblCamino);
        
        cmbCamino = new JComboBox<>(new String[]{"Camino 1 (Superior)", "Camino 2 (Inferior)"});
        panelCamino.add(cmbCamino);
        
        add(panelCamino);
        add(Box.createRigidArea(new Dimension(0, 20)));
        
        // Botón confirmar
        btnConfirmar = new JButton("✅ CONFIRMAR TROPAS");
        btnConfirmar.setFont(new Font("Arial", Font.BOLD, 14));
        btnConfirmar.setBackground(new Color(0, 150, 0));
        btnConfirmar.setForeground(Color.WHITE);
        btnConfirmar.setAlignmentX(CENTER_ALIGNMENT);
        btnConfirmar.setFocusPainted(false);
        add(btnConfirmar);
        
        add(Box.createVerticalGlue());
        
        // Información de tropas CPU visibles
        add(crearPanelTropasCPU());
    }
    
    private JPanel crearFilaSeleccion(String nombre, String descripcion, Color color) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(new Color(70, 70, 90));
        panel.setAlignmentX(CENTER_ALIGNMENT);
        
        // Nombre y descripción
        JLabel lblNombre = new JLabel(nombre);
        lblNombre.setFont(new Font("Arial", Font.BOLD, 12));
        lblNombre.setForeground(color);
        
        JLabel lblDesc = new JLabel(descripcion);
        lblDesc.setFont(new Font("Arial", Font.PLAIN, 10));
        lblDesc.setForeground(Color.LIGHT_GRAY);
        
        // Spinner para cantidad
        SpinnerNumberModel model = new SpinnerNumberModel(0, 0, 10, 1);
        JSpinner spinner = new JSpinner(model);
        
        if (nombre.contains("Arqueros")) spnArqueros = spinner;
        else if (nombre.contains("Magos")) spnMagos = spinner;
        else if (nombre.contains("Caballeros")) spnCaballeros = spinner;
        
        JPanel panelSpinner = new JPanel(new FlowLayout());
        panelSpinner.setBackground(new Color(70, 70, 90));
        panelSpinner.add(new JLabel("Cantidad:"));
        panelSpinner.add(spinner);
        
        panel.add(lblNombre);
        panel.add(lblDesc);
        panel.add(Box.createRigidArea(new Dimension(0, 5)));
        panel.add(panelSpinner);
        
        return panel;
    }
    
    private JPanel crearPanelTropasCPU() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(new Color(90, 90, 110));
        panel.setBorder(BorderFactory.createTitledBorder("Tropas CPU Visibles"));
        panel.setAlignmentX(CENTER_ALIGNMENT);
        
        JLabel lblInfo = new JLabel("Primeras 3 tropas del CPU:");
        lblInfo.setForeground(Color.WHITE);
        lblInfo.setAlignmentX(CENTER_ALIGNMENT);
        panel.add(lblInfo);
        
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        
        // Aquí se mostrarían las tropas visibles del CPU
        JLabel lblTropas = new JLabel("🏹 🔮 ⚔️");
        lblTropas.setFont(new Font("Arial", Font.BOLD, 16));
        lblTropas.setAlignmentX(CENTER_ALIGNMENT);
        panel.add(lblTropas);
        
        JLabel lblNota = new JLabel("(Aleatorias cada ronda)");
        lblNota.setFont(new Font("Arial", Font.ITALIC, 10));
        lblNota.setForeground(Color.YELLOW);
        lblNota.setAlignmentX(CENTER_ALIGNMENT);
        panel.add(lblNota);
        
        return panel;
    }
    
    private void agregarEventos() {
        btnConfirmar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                confirmarSeleccion();
            }
        });
    }
    
    private void confirmarSeleccion() {
        Batalla batalla = administradorJuego.getBatallaActual();
        if (batalla == null) return;
        
        int arqueros = (Integer) spnArqueros.getValue();
        int magos = (Integer) spnMagos.getValue();
        int caballeros = (Integer) spnCaballeros.getValue();
        int camino = cmbCamino.getSelectedIndex();
        
        int totalTropas = arqueros + magos + caballeros;
        int maximoPermitido = batalla.getRondaActual() + 1;
        
        if (totalTropas > maximoPermitido) {
            JLabel mensaje = new JLabel("Máximo " + maximoPermitido + " tropas en ronda " + batalla.getRondaActual());
            mensaje.setForeground(Color.RED);
            // Mostrar mensaje de error
            return;
        }
        
        if (totalTropas == 0) {
            JLabel mensaje = new JLabel("Selecciona al menos 1 tropa");
            mensaje.setForeground(Color.RED);
            return;
        }
        
        // Crear lista de tropas
        ListaEnlazada<Tropa> tropas = new ListaEnlazada<>();
        
        for (int i = 0; i < arqueros; i++) {
            Tropa tropa = new Tropa(TipoTropa.ARQUERO, "Jugador");
            tropa.setCaminoId(camino);
            tropas.agregar(tropa);
        }
        
        for (int i = 0; i < magos; i++) {
            Tropa tropa = new Tropa(TipoTropa.MAGO, "Jugador");
            tropa.setCaminoId(camino);
            tropas.agregar(tropa);
        }
        
        for (int i = 0; i < caballeros; i++) {
            Tropa tropa = new Tropa(TipoTropa.CABALLERO, "Jugador");
            tropa.setCaminoId(camino);
            tropas.agregar(tropa);
        }
        
        // Procesar selección
        administradorJuego.procesarSeleccionTropas(tropas);
        setVisible(false);
        
        System.out.println("✅ " + totalTropas + " tropas confirmadas para el camino " + (camino + 1));
    }
    
    public void actualizar() {
        Batalla batalla = administradorJuego.getBatallaActual();
        if (batalla != null) {
            int maxTropas = batalla.getRondaActual() + 1;
            lblInfo.setText("Ronda " + batalla.getRondaActual() + " - Máx: " + maxTropas + " tropas");
            
            // Resetear spinners
            spnArqueros.setValue(0);
            spnMagos.setValue(0);
            spnCaballeros.setValue(0);
        }
    }
}