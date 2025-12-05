/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tower_defense;
import com.mycompany.tower_defense.UI.*;
import javax.swing.*;

/**
 *
 * @author hp
 */
public class Tower_Defense {
    public static void main(String[] args) {
        System.out.println("Iniciando Tower Defense...");
        
        try {
            String lookAndFeel = UIManager.getSystemLookAndFeelClassName();
            UIManager.setLookAndFeel(lookAndFeel);
            System.out.println("Look and Feel configurado al sistema.");
        } catch (ClassNotFoundException | InstantiationException | 
                 IllegalAccessException | UnsupportedLookAndFeelException e) {
            // Se manejan las excepciones de Look and Feel correctamente
            System.err.println("No se pudo configurar el look and feel del sistema. Usando el predeterminado: " + e.getMessage());
        }
        
        SwingUtilities.invokeLater(() -> {
            try {
                // Asumiendo que VentanaMenuPrincipal está disponible
                VentanaMenuPrincipal menu = new VentanaMenuPrincipal();
                menu.setVisible(true);
                System.out.println("Menu principal cargado correctamente");
            } catch (Exception e) {
                System.err.println("Error al iniciar el juego: " + e.getMessage());
                e.printStackTrace();
            }
        });
    }
}