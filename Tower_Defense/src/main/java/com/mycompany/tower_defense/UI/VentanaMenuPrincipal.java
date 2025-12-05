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
 *
 * @author adr
 */
public class VentanaMenuPrincipal extends JFrame {
    private JButton btnIniciar;
    private JButton btnSalir;
    private JLabel titulo;
    
    public VentanaMenuPrincipal() {
        configurarVentana();
        inicializarComponentes();
        agregarEventos();
    }
    
    private void configurarVentana() {
        setTitle("Tower Defense - Invasión del Reino");
        setSize(900, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
    }
    
    private void inicializarComponentes() {
        // Panel principal con fondo personalizado
        JPanel panelPrincipal = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                dibujarFondoEpico(g);
            }
        };
        panelPrincipal.setLayout(new GridBagLayout());
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.insets = new Insets(15, 15, 15, 15);
        
        // Título épico
        titulo = new JLabel("TOWER DEFENSE");
        titulo.setFont(new Font("Castellar", Font.BOLD, 48));
        titulo.setForeground(new Color(255, 215, 0));
        gbc.insets = new Insets(60, 15, 20, 15);
        panelPrincipal.add(titulo, gbc);
        
        // Botón iniciar
        btnIniciar = new JButton("⚔️  COMENZAR INVASIÓN  ⚔️");
        estiloBotonEpico(btnIniciar, new Color(0, 150, 0), 28);
        gbc.insets = new Insets(20, 15, 15, 15);
        panelPrincipal.add(btnIniciar, gbc);
        
        // Botón salir
        btnSalir = new JButton("SALIR DEL JUEGO");
        estiloBotonEpico(btnSalir, new Color(150, 0, 0), 20);
        gbc.insets = new Insets(15, 15, 60, 15);
        panelPrincipal.add(btnSalir, gbc);
        
        // Créditos
        JLabel creditos = new JLabel("Proyecto SC-304 - Universidad Fidélitas");
        creditos.setFont(new Font("Arial", Font.PLAIN, 12));
        creditos.setForeground(Color.WHITE);
        gbc.insets = new Insets(40, 15, 20, 15);
        panelPrincipal.add(creditos, gbc);
        
        add(panelPrincipal);
    }
    
    private void dibujarFondoEpico(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        
        // Fondo gradiente nocturno
        Color noche1 = new Color(10, 20, 40);
        Color noche2 = new Color(30, 50, 80);
        GradientPaint gradiente = new GradientPaint(0, 0, noche1, getWidth(), getHeight(), noche2);
        g2d.setPaint(gradiente);
        g2d.fillRect(0, 0, getWidth(), getHeight());
        
        // Castillo en el fondo (dibujo simple)
        g2d.setColor(new Color(100, 100, 120));
        int[] xPoints = {getWidth()/2-100, getWidth()/2+100, getWidth()/2+80, getWidth()/2-80};
        int[] yPoints = {200, 200, 300, 300};
        g2d.fillPolygon(xPoints, yPoints, 4);
        
        // Torres
        g2d.fillRect(getWidth()/2-120, 150, 40, 150);
        g2d.fillRect(getWidth()/2+80, 150, 40, 150);
    }
    
    private void estiloBotonEpico(JButton boton, Color color, int tamanoFuente) {
        boton.setFont(new Font("Arial", Font.BOLD, tamanoFuente));
        boton.setBackground(color);
        boton.setForeground(Color.WHITE);
        boton.setFocusPainted(false);
        boton.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.BLACK, 2),
            BorderFactory.createEmptyBorder(15, 30, 15, 30)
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
    
    private void agregarEventos() {
        btnIniciar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("Iniciando campaña...");
                abrirVentanaCampana();
            }
        });
        
        btnSalir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("Saliendo del juego...");
                System.exit(0);
            }
        });
    }
    
    private void abrirVentanaCampana() {
        this.dispose();
        VentanaCampana campana = new VentanaCampana();
        campana.setVisible(true);
    }
}
