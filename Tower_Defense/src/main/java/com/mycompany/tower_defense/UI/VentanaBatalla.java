/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tower_defense.UI;
import com.mycompany.tower_defense.game.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
/**
 *
 * @author adr
 */
public class VentanaBatalla extends JFrame {
    private int numeroBatalla;
    private AdministradorJuego administradorJuego;
    private PanelBatalla panelBatalla;
    private JButton btnPrepararTropas, btnEjecutarTurno, btnSiguienteRonda, btnMenuPrincipal;
    private JLabel lblEstado, lblInfoRonda, lblTituloBatalla;
    private JPanel panelControles;
    private PanelSeleccionTropas panelSeleccion;
    
    public VentanaBatalla(int numeroBatalla) {
        this.numeroBatalla = numeroBatalla;
        this.administradorJuego = new AdministradorJuego("Jugador");
        
        configurarVentana();
        inicializarComponentes();
        agregarEventos();
        administradorJuego.iniciarJuego();
        actualizarInterfaz();
    }
    
    private void configurarVentana() {
        setTitle("Batalla " + numeroBatalla + " - Tower Defense");
        setSize(900, 1000); // Más alto para disposición vertical
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(40, 40, 60));
    }
    
    private void inicializarComponentes() {
        // Panel superior con título e información
        JPanel panelSuperior = new JPanel(new GridLayout(3, 1, 5, 5));
        panelSuperior.setBackground(new Color(60, 60, 80));
        panelSuperior.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Título de la batalla
        lblTituloBatalla = new JLabel("BATALLA " + numeroBatalla, JLabel.CENTER);
        lblTituloBatalla.setFont(new Font("Arial", Font.BOLD, 24));
        lblTituloBatalla.setForeground(Color.YELLOW);
        panelSuperior.add(lblTituloBatalla);
        
        // Información de la ronda
        lblInfoRonda = new JLabel("", JLabel.CENTER);
        lblInfoRonda.setFont(new Font("Arial", Font.BOLD, 16));
        lblInfoRonda.setForeground(Color.WHITE);
        panelSuperior.add(lblInfoRonda);
        
        // Estado del juego
        lblEstado = new JLabel("Prepara tus tropas para la batalla", JLabel.CENTER);
        lblEstado.setFont(new Font("Arial", Font.BOLD, 14));
        lblEstado.setForeground(Color.ORANGE);
        panelSuperior.add(lblEstado);
        
        add(panelSuperior, BorderLayout.NORTH);
        
        // Panel central de batalla
        panelBatalla = new PanelBatalla(administradorJuego);
        add(panelBatalla, BorderLayout.CENTER);
        
        // Panel de selección de tropas (derecha)
        panelSeleccion = new PanelSeleccionTropas(administradorJuego);
        add(panelSeleccion, BorderLayout.EAST);
        
        // Panel de controles (sur) - ahora en vertical
        panelControles = new JPanel();
        panelControles.setLayout(new BoxLayout(panelControles, BoxLayout.Y_AXIS));
        panelControles.setBackground(new Color(50, 50, 60));
        panelControles.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        
        // Botones principales en columna
        btnPrepararTropas = crearBotonControl("PREPARAR TROPAS", new Color(0, 100, 200));
        btnEjecutarTurno = crearBotonControl("EJECUTAR TURNO", new Color(200, 100, 0));
        btnSiguienteRonda = crearBotonControl("SIGUIENTE RONDA", new Color(0, 150, 0));
        btnMenuPrincipal = crearBotonControl("MENU PRINCIPAL", new Color(100, 100, 150));
        
        // Centrar botones
        btnPrepararTropas.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnEjecutarTurno.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnSiguienteRonda.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnMenuPrincipal.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        panelControles.add(btnPrepararTropas);
        panelControles.add(Box.createRigidArea(new Dimension(0, 10)));
        panelControles.add(btnEjecutarTurno);
        panelControles.add(Box.createRigidArea(new Dimension(0, 10)));
        panelControles.add(btnSiguienteRonda);
        panelControles.add(Box.createRigidArea(new Dimension(0, 10)));
        panelControles.add(btnMenuPrincipal);
        
        add(panelControles, BorderLayout.SOUTH);
    }
    
    private JButton crearBotonControl(String texto, Color color) {
        JButton boton = new JButton(texto);
        boton.setFont(new Font("Arial", Font.BOLD, 14));
        boton.setBackground(color);
        boton.setForeground(Color.WHITE);
        boton.setFocusPainted(false);
        boton.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.BLACK, 2),
            BorderFactory.createEmptyBorder(10, 20, 10, 20)
        ));
        boton.setMaximumSize(new Dimension(300, 50));
        
        // Efecto hover
        boton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                boton.setBackground(color.brighter());
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                boton.setBackground(color);
            }
        });
        
        return boton;
    }
    
    private void agregarEventos() {
        btnPrepararTropas.addActionListener(e -> {
            panelSeleccion.setVisible(true);
            lblEstado.setText("Selecciona tus tropas para esta ronda");
            panelSeleccion.actualizar();
        });
        
        btnEjecutarTurno.addActionListener(e -> ejecutarTurnoBatalla());
        
        btnSiguienteRonda.addActionListener(e -> {
            administradorJuego.siguienteRonda();
            panelSeleccion.setVisible(true);
            lblEstado.setText("Nueva ronda - Prepara tus tropas");
            actualizarInterfaz();
        });
        
        btnMenuPrincipal.addActionListener(e -> regresarMenuPrincipal());
    }
    
    private void ejecutarTurnoBatalla() {
        Batalla batalla = administradorJuego.getBatallaActual();
        if (batalla == null || batalla.getTropasJugador().obtenerTamaño() == 0) {
            JOptionPane.showMessageDialog(this, 
                "Primero selecciona tus tropas usando 'Preparar Tropas'!", 
                "Acción Requerida", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        administradorJuego.ejecutarTurnoBatalla();
        actualizarInterfaz();
        
        if (batalla.estaTerminada()) {
            if (batalla.ganoJugador()) {
                lblEstado.setText("¡VICTORIA! Has ganado la batalla " + numeroBatalla);
                mostrarMensajeVictoria();
            } else {
                lblEstado.setText("DERROTA - Tu castillo ha caído");
                mostrarMensajeDerrota();
            }
            // Deshabilitar botones cuando termina la batalla
            btnEjecutarTurno.setEnabled(false);
            btnSiguienteRonda.setEnabled(false);
            btnPrepararTropas.setEnabled(false);
        } else {
            lblEstado.setText("Turno ejecutado - " + batalla.obtenerEstadoActual());
        }
    }
    
    private void mostrarMensajeVictoria() {
        int opcion = JOptionPane.showOptionDialog(this,
            "¡FELICIDADES! Has ganado la Batalla " + numeroBatalla + "\n¿Qué deseas hacer?",
            "¡VICTORIA!",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.INFORMATION_MESSAGE,
            null,
            new String[]{"Continuar Campaña", "Menú Principal"},
            "Continuar Campaña");
            
        if (opcion == 1) {
            regresarMenuPrincipal();
        }
    }
    
    private void mostrarMensajeDerrota() {
        int opcion = JOptionPane.showOptionDialog(this,
            "Tu castillo ha sido destruido en la Batalla " + numeroBatalla + "\n¿Que deseas hacer?",
            "Derrota",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.ERROR_MESSAGE,
            null,
            new String[]{"Reintentar Batalla", "Menú Principal"},
            "Reintentar Batalla");
            
        if (opcion == 1) {
            regresarMenuPrincipal();
        } else {
            // Reiniciar batalla
            reiniciarBatalla();
        }
    }
    
    private void reiniciarBatalla() {
        this.dispose();
        VentanaBatalla nuevaBatalla = new VentanaBatalla(numeroBatalla);
        nuevaBatalla.setVisible(true);
    }
    
    private void regresarMenuPrincipal() {
        this.dispose();
        VentanaMenuPrincipal menu = new VentanaMenuPrincipal();
        menu.setVisible(true);
    }
    
    private void actualizarInterfaz() {
        Batalla batalla = administradorJuego.getBatallaActual();
        if (batalla != null) {
            lblInfoRonda.setText("Ronda: " + batalla.getRondaActual() + 
                               " | Castillo Jugador: " + (int)batalla.getCastilloJugador().getPuntosVida() + " HP" +
                               " | Castillo CPU: " + (int)batalla.getCastilloCPU().getPuntosVida() + " HP");
        }
        
        panelBatalla.repaint();
        
        if (panelSeleccion.isVisible()) {
            panelSeleccion.actualizar();
        }
    }
}