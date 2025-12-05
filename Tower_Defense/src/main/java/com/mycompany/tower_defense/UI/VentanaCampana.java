/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tower_defense.UI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Ventana que muestra el progreso de las 3 batallas de la campaña
 * @author hp
 */
public class VentanaCampana extends JFrame {
    private JButton[] botonesBatalla;
    private JLabel[] etiquetasEstado;
    private JButton btnContinuar;
    private int batallaActual;
    
    // Imágenes para la campaña
    private ImageIcon iconoCastillo;
    private ImageIcon iconoTropa;
    
    public VentanaCampana() {
        this.batallaActual = 0;
        cargarImagenes();
        configurarVentana();
        inicializarComponentes();
    }
    
    private void cargarImagenes() {
        try {
            // Cargar imágenes desde la carpeta resources
            iconoCastillo = new ImageIcon(getClass().getResource("/castle.png"));
            iconoTropa = new ImageIcon(getClass().getResource("/archer.png"));
            System.out.println("✅ Imágenes cargadas correctamente");
        } catch (Exception e) {
            System.out.println("❌ Error al cargar imágenes: " + e.getMessage());
            // Si hay error, el juego seguirá funcionando con colores
        }
    }
    
    private void configurarVentana() {
        setTitle("Campaña de Invasión - Tower Defense");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(40, 40, 60));
    }
    
    private void inicializarComponentes() {
        setLayout(new BorderLayout());
        
        // Título con imagen
        JPanel panelTitulo = new JPanel(new FlowLayout());
        panelTitulo.setBackground(new Color(40, 40, 60));
        
        if (iconoCastillo != null) {
            JLabel lblIcono = new JLabel(new ImageIcon(iconoCastillo.getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH)));
            panelTitulo.add(lblIcono);
        }
        
        JLabel titulo = new JLabel("CAMPAÑA DE INVASIÓN", JLabel.CENTER);
        titulo.setFont(new Font("Castellar", Font.BOLD, 36));
        titulo.setForeground(new Color(255, 215, 0));
        panelTitulo.add(titulo);
        
        add(panelTitulo, BorderLayout.NORTH);
        
        // Panel central con las batallas
        JPanel panelBatallas = new JPanel(new GridLayout(3, 1, 0, 20));
        panelBatallas.setBackground(new Color(40, 40, 60));
        panelBatallas.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));
        
        botonesBatalla = new JButton[3];
        etiquetasEstado = new JLabel[3];
        
        String[] nombres = {"BATALLA 1: FRONTERA DEL REINO", 
                          "BATALLA 2: FORTALEZA INTERIOR", 
                          "BATALLA FINAL: CIUDADELA REAL"};
        String[] oponentes = {"vs Lord Cedric", "vs Lady Isolde", "vs Rey Magnus"};
        Color[] colores = {new Color(100, 150, 200), new Color(150, 100, 200), new Color(200, 100, 100)};
        
        for (int i = 0; i < 3; i++) {
            JPanel panelBatalla = crearPanelBatalla(nombres[i], oponentes[i], colores[i], i);
            panelBatallas.add(panelBatalla);
        }
        
        add(panelBatallas, BorderLayout.CENTER);
        
        // Panel inferior
        JPanel panelInferior = new JPanel();
        panelInferior.setBackground(new Color(50, 50, 70));
        btnContinuar = new JButton("⚔️  INICIAR BATALLA 1  ⚔️");
        estiloBotonBatalla(btnContinuar, new Color(0, 180, 0));
        btnContinuar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                iniciarBatalla(0);
            }
        });
        panelInferior.add(btnContinuar);
        add(panelInferior, BorderLayout.SOUTH);
    }
    
    private JPanel crearPanelBatalla(String titulo, String oponente, Color color, int indice) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(color);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.BLACK, 3),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
        
        // Título
        JLabel lblTitulo = new JLabel(titulo, JLabel.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 16));
        lblTitulo.setForeground(Color.WHITE);
        panel.add(lblTitulo, BorderLayout.NORTH);
        
        // Información con iconos
        JPanel panelInfo = new JPanel(new FlowLayout());
        panelInfo.setOpaque(false);
        
        // Icono del jugador
        if (iconoTropa != null) {
            JLabel iconoJugador = new JLabel(new ImageIcon(iconoTropa.getImage().getScaledInstance(30, 30, Image.SCALE_SMOOTH)));
            panelInfo.add(iconoJugador);
        }
        
        JLabel lblJugador = new JLabel("Tu Ejército");
        lblJugador.setFont(new Font("Arial", Font.BOLD, 14));
        lblJugador.setForeground(Color.WHITE);
        panelInfo.add(lblJugador);
        
        // VS
        JLabel lblVs = new JLabel("   VS   ");
        lblVs.setFont(new Font("Arial", Font.BOLD, 16));
        lblVs.setForeground(Color.YELLOW);
        panelInfo.add(lblVs);
        
        // Oponente
        JLabel lblOponente = new JLabel(oponente);
        lblOponente.setFont(new Font("Arial", Font.BOLD, 14));
        lblOponente.setForeground(Color.WHITE);
        panelInfo.add(lblOponente);
        
        panel.add(panelInfo, BorderLayout.CENTER);
        
        // Estado
        etiquetasEstado[indice] = new JLabel("⏳ PENDIENTE", JLabel.CENTER);
        etiquetasEstado[indice].setFont(new Font("Arial", Font.BOLD, 14));
        etiquetasEstado[indice].setForeground(Color.YELLOW);
        panel.add(etiquetasEstado[indice], BorderLayout.SOUTH);
        
        return panel;
    }
    
    private void estiloBotonBatalla(JButton boton, Color color) {
        boton.setFont(new Font("Arial", Font.BOLD, 18));
        boton.setBackground(color);
        boton.setForeground(Color.WHITE);
        boton.setFocusPainted(false);
        boton.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.BLACK, 2),
            BorderFactory.createEmptyBorder(10, 25, 10, 25) // CORREGIDO: createEmptyBorder
        ));
        
        // Efecto hover
        boton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                boton.setBackground(color.brighter());
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                boton.setBackground(color);
            }
        });
    }
    
    private void iniciarBatalla(int numeroBatalla) {
        System.out.println("🎯 Iniciando batalla " + (numeroBatalla + 1));
        this.dispose();
        
        VentanaBatalla ventanaBatalla = new VentanaBatalla(numeroBatalla + 1);
        ventanaBatalla.setVisible(true);
    }
    
    public void actualizarProgreso(int batallaGanada) {
        if (batallaGanada >= 0 && batallaGanada < 3) {
            etiquetasEstado[batallaGanada].setText("✅ VICTORIA");
            etiquetasEstado[batallaGanada].setForeground(Color.GREEN);
            
            if (batallaGanada < 2) {
                btnContinuar.setText("⚔️  INICIAR BATALLA " + (batallaGanada + 2) + "  ⚔️");
            } else {
                btnContinuar.setText("🎉 ¡CAMPAÑA COMPLETADA!");
                btnContinuar.setBackground(new Color(255, 215, 0));
            }
        }
    }
}
