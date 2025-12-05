package com.mycompany.tower_defense.UI;

import com.mycompany.tower_defense.game.*;
import com.mycompany.tower_defense.Data.ListaEnlazada;
/**
 *
 * @author adr
 */

import com.mycompany.tower_defense.Data.ListaEnlazada;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class PanelBatalla extends JPanel {
    private AdministradorJuego administradorJuego;
    private Image imagenFondo;
    private Image imagenCastilloJugador;
    private Image imagenCastilloCPU;
    private Image imagenArquero;
    private Image imagenMago;
    private Image imagenCaballero;
    private Image imagenCamino;
    private Timer refrescarTimer;

public PanelBatalla(AdministradorJuego administradorJuego) {
        this.administradorJuego = administradorJuego;
        setBackground(new Color(10, 30, 20));
        setPreferredSize(new Dimension(800, 500));
        cargarImagenes();

        refrescarTimer = new Timer(100, e -> repaint());
        refrescarTimer.start();
    }

    private void cargarImagenes() {
        try {
            // En NetBeans, las imágenes deben estar en src/main/resources
            imagenFondo = new ImageIcon(getClass().getResource("/background.jpeg")).getImage();
            imagenCastilloJugador = new ImageIcon(getClass().getResource("/castle.png")).getImage();
            imagenCastilloCPU = new ImageIcon(getClass().getResource("/castle.png")).getImage();
            imagenArquero = new ImageIcon(getClass().getResource("/archer.png")).getImage();
            imagenMago = new ImageIcon(getClass().getResource("/mage.png")).getImage();
            imagenCaballero = new ImageIcon(getClass().getResource("/knight.png")).getImage();
            imagenCamino = new ImageIcon(getClass().getResource("/path.png")).getImage();
        } catch (Exception e) {
            System.out.println("No se pudieron cargar algunas imágenes: " + e.getMessage());
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        Batalla batalla = administradorJuego.getBatallaActual();

        dibujarFondoEscalado(g2d);

        if (batalla == null) {
            dibujarMensajeBienvenida(g2d);
            return;
        }

        dibujarCaminosVerticales(g2d);
        dibujarCastillos(g2d, batalla);
        dibujarTropas(g2d, batalla);
        dibujarInformacion(g2d, batalla);
    }

    private void dibujarFondoEscalado(Graphics2D g2d) {
        if (imagenFondo != null) {
            g2d.drawImage(imagenFondo, 0, 0, getWidth(), getHeight(), this);
        } else {
            // Fondo gradiente como fallback
            GradientPaint gradiente = new GradientPaint(0, 0, new Color(10, 50, 30), 
                                                         getWidth(), getHeight(), new Color(20, 70, 40));
            g2d.setPaint(gradiente);
            g2d.fillRect(0, 0, getWidth(), getHeight());
        }
    }

    private void dibujarMensajeBienvenida(Graphics2D g2d) {
        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Arial", Font.BOLD, 20));
        String mensaje = "PREPARA TUS TROPAS PARA COMENZAR LA BATALLA";
        int x = (getWidth() - g2d.getFontMetrics().stringWidth(mensaje)) / 2;
        g2d.drawString(mensaje, x, getHeight() / 2);
    }

    private void dibujarCaminosVerticales(Graphics2D g2d) {
        int anchoCamino = 60;
        int separacion = 100;
        int xCamino1 = getWidth() / 2 - separacion;
        int xCamino2 = getWidth() / 2 + separacion - anchoCamino;
        
        // Dibujar caminos verticales
        if (imagenCamino != null) {
            int tileH = 40;
            for (int y = 100; y < getHeight() - 100; y += tileH) {
                g2d.drawImage(imagenCamino, xCamino1, y, anchoCamino, tileH, this);
                g2d.drawImage(imagenCamino, xCamino2, y, anchoCamino, tileH, this);
            }
        } else {
            g2d.setColor(new Color(139, 69, 19)); // Color marrón para caminos
            g2d.fillRect(xCamino1, 100, anchoCamino, getHeight() - 200);
            g2d.fillRect(xCamino2, 100, anchoCamino, getHeight() - 200);
            
            // Bordes de los caminos
            g2d.setColor(new Color(101, 67, 33));
            g2d.drawRect(xCamino1, 100, anchoCamino, getHeight() - 200);
            g2d.drawRect(xCamino2, 100, anchoCamino, getHeight() - 200);
        }

        // Etiquetas de caminos
        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Arial", Font.BOLD, 14));
        g2d.drawString("CAMINO 1", xCamino1 + 5, 90);
        g2d.drawString("CAMINO 2", xCamino2 + 5, 90);
    }

    private void dibujarCastillos(Graphics2D g2d, Batalla batalla) {
        int anchoCastillo = 80;
        int altoCastillo = 100;
        int x = getWidth() / 2 - anchoCastillo / 2;
        
        // Castillo superior (CPU)
        if (imagenCastilloCPU != null) {
            g2d.drawImage(imagenCastilloCPU, x, 20, anchoCastillo, altoCastillo, this);
        } else {
            g2d.setColor(Color.RED);
            g2d.fillRect(x, 20, anchoCastillo, altoCastillo);
            g2d.setColor(Color.BLACK);
            g2d.drawRect(x, 20, anchoCastillo, altoCastillo);
        }
        
        // Castillo inferior (Jugador)
        if (imagenCastilloJugador != null) {
            g2d.drawImage(imagenCastilloJugador, x, getHeight() - altoCastillo - 20, anchoCastillo, altoCastillo, this);
        } else {
            g2d.setColor(Color.BLUE);
            g2d.fillRect(x, getHeight() - altoCastillo - 20, anchoCastillo, altoCastillo);
            g2d.setColor(Color.BLACK);
            g2d.drawRect(x, getHeight() - altoCastillo - 20, anchoCastillo, altoCastillo);
        }

        // Barras de vida
        dibujarBarraVida(g2d, x, 10, anchoCastillo, batalla.getCastilloCPU(), Color.RED);
        dibujarBarraVida(g2d, x, getHeight() - altoCastillo - 30, anchoCastillo, batalla.getCastilloJugador(), Color.BLUE);
    }

    private void dibujarBarraVida(Graphics2D g2d, int x, int y, int ancho, Castillo castillo, Color color) {
        double porcentaje = castillo.getPuntosVida() / castillo.getVidaMaxima();
        int anchoVida = (int) (ancho * porcentaje);

        g2d.setColor(Color.RED);
        g2d.fillRect(x, y, ancho, 12);
        g2d.setColor(color);
        g2d.fillRect(x, y, anchoVida, 12);
        g2d.setColor(Color.WHITE);
        g2d.drawRect(x, y, ancho, 12);

        // Texto de vida
        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Arial", Font.BOLD, 10));
        String textoVida = (int) castillo.getPuntosVida() + "/" + (int) castillo.getVidaMaxima();
        int textoX = x + (ancho - g2d.getFontMetrics().stringWidth(textoVida)) / 2;
        g2d.drawString(textoVida, textoX, y + 10);
    }

    private void dibujarTropas(Graphics2D g2d, Batalla batalla) {
        // CORRECCIÓN: Ahora se recibe ListaEnlazada<Camino> en lugar de Camino[]
        ListaEnlazada<Camino> caminosLista = batalla.getCaminos();
        if (caminosLista == null) return;

        int anchoCamino = 60;
        int separacion = 100;
        
        // Usamos un arreglo de dos elementos para las coordenadas de la GUI, que es aceptable.
        int[] xCaminos = {
            getWidth() / 2 - separacion,
            getWidth() / 2 + separacion - anchoCamino
        };

        // CORRECCIÓN: Se itera usando los métodos de la ListaEnlazada
        for (int i = 0; i < caminosLista.obtenerTamaño(); i++) {
            // Acceso al elemento usando obtener(i) en lugar de caminos[i]
            Camino camino = caminosLista.obtener(i); 
            
            if (camino == null) continue;
            
            int xBase = xCaminos[i];
            ListaEnlazada<Tropa> tropasEnCamino = camino.getTropas().toLista();

            if (tropasEnCamino != null) {
                for (int j = 0; j < tropasEnCamino.obtenerTamaño(); j++) {
                    Tropa tropa = tropasEnCamino.obtener(j);
                    if (tropa != null && tropa.estaViva()) {
                        // En vertical, la posición Y se calcula basada en la posición de la tropa
                        int y = calcularPosicionVertical(tropa.getPosicion());
                        dibujarTropa(g2d, tropa, xBase, y);
                    }
                }
            }
        }
    }

    private int calcularPosicionVertical(int posicion) {
        // Convertir posición horizontal a vertical
        int alturaTotal = getHeight() - 240; // Altitud disponible para movimiento
        int maxPosicion = 10; // Máxima posición en el camino
        int yBase = 120; // Donde empiezan las tropas (abajo para jugador, arriba para CPU)
        
        return yBase + (posicion * alturaTotal) / maxPosicion;
    }

    private void dibujarTropa(Graphics2D g2d, Tropa tropa, int x, int y) {
        Image imagenTropa = null;
        Color colorTropa = Color.GRAY;

        switch (tropa.getTipo()) {
            case ARQUERO:
                imagenTropa = imagenArquero;
                colorTropa = Color.GREEN;
                break;
            case MAGO:
                imagenTropa = imagenMago;
                colorTropa = Color.MAGENTA;
                break;
            case CABALLERO:
                imagenTropa = imagenCaballero;
                colorTropa = Color.ORANGE;
                break;
        }

        // Dibujar tropa
        if (imagenTropa != null) {
            g2d.drawImage(imagenTropa, x + 12, y, 36, 36, this);
        } else {
            g2d.setColor(colorTropa);
            g2d.fillOval(x + 15, y, 30, 30);
            g2d.setColor(Color.BLACK);
            g2d.drawOval(x + 15, y, 30, 30);
        }

        // Indicador de propietario
        Color borde = tropa.getPropietario().equals("Jugador") ? Color.BLUE : Color.RED;
        g2d.setColor(borde);
        g2d.drawRect(x + 12, y, 36, 36);

        // Barra de vida
        double porcentajeVida = tropa.getVida() / 100.0;
        g2d.setColor(Color.RED);
        g2d.fillRect(x + 12, y - 8, 36, 4);
        g2d.setColor(Color.GREEN);
        g2d.fillRect(x + 12, y - 8, (int) (36 * porcentajeVida), 4);
        
        // Indicador de tipo
        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Arial", Font.BOLD, 9));
        String tipoAbrev = tropa.getTipo().toString().substring(0, 1);
        g2d.drawString(tipoAbrev, x + 25, y + 22);
    }

    private void dibujarInformacion(Graphics2D g2d, Batalla batalla) {
        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Arial", Font.BOLD, 14));

        if (batalla != null) {
            String info = "Ronda: " + batalla.getRondaActual() +
                    " | Jugador: " + batalla.getTropasJugador().obtenerTamaño() + " tropas" +
                    " | CPU: " + batalla.getTropasCPU().obtenerTamaño() + " tropas";
            int x = (getWidth() - g2d.getFontMetrics().stringWidth(info)) / 2;
            g2d.drawString(info, x, getHeight() - 10);
        }
    }
}