package dashboard.proyectos;

import dashboard.Componentes.Boton;
import dashboard.Componentes.Tarjeta;
import dashboard.Tema;
import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Desktop;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RadialGradientPaint;
import java.awt.event.HierarchyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.AffineTransform;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Path2D;
import java.awt.geom.RoundRectangle2D;
import java.io.File;
import java.net.URI;
import java.util.Random;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.Timer;

/**
 * Proyecto 19 (secreto): «Algoritmo Ariana». Abre el juego «19 Vueltas al Sol»,
 * un cohete que debe dar 19 vueltas completas alrededor del Sol.
 */
public class ProyectoAriana extends JPanel {
    /** Clave de la tarjeta en el CardLayout del dashboard. */
    public static final String CLAVE = "ariana";
    /** Color de acento del proyecto secreto. */
    public static final Color ACENTO = new Color(0xDB2777);
    private static final Color ORO = new Color(0xF5B700);
    private static final String URL_JUEGO = "https://diegoanahuac.github.io/EDA_ORDINARIO_5/ariana/";
    private static final String ARCHIVO_LOCAL = "web/ariana/index.html";
    private static final String[] CODIGO = {
        "// Algoritmo Ariana: O(19) vueltas, O(∞) cariño",
        "Nodo sol = orbita.cabeza;  // lista circular",
        "for (int v = 1; v <= 19; v++) {",
        "    Nodo p = sol;",
        "    do {",
        "        cohete.esquivar(aliens);",
        "        p = p.siguiente;",
        "    } while (p != sol);    // 360°",
        "}",
        "celebrar(\"Felices 19 Vueltas al Sol Ari\");"
    };

    private final JLabel barraMensaje = new JLabel();
    private Color fondoMensaje = Tema.AZUL_SUAVE;
    private long ultimoLanzamiento;

    /** Construye el panel del proyecto secreto. */
    public ProyectoAriana() {
        super(new BorderLayout(0, 12));
        setBackground(Tema.FONDO);
        setBorder(BorderFactory.createEmptyBorder(18, 22, 14, 22));
        add(new Encabezado(), BorderLayout.NORTH);

        JPanel centro = new JPanel(new BorderLayout(14, 0));
        centro.setOpaque(false);
        centro.add(new Escena(), BorderLayout.CENTER);
        centro.add(crearExpediente(), BorderLayout.EAST);
        add(centro, BorderLayout.CENTER);

        JPanel barra = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                Tema.suavizar(g2);
                g2.setColor(fondoMensaje);
                g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 12, 12);
                g2.dispose();
            }
        };
        barra.setOpaque(false);
        barra.setBorder(BorderFactory.createEmptyBorder(8, 14, 8, 14));
        barraMensaje.setFont(Tema.TEXTO);
        barra.add(barraMensaje, BorderLayout.CENTER);
        add(barra, BorderLayout.SOUTH);
        mensaje("ℹ  Acceso concedido: proyecto 19 desbloqueado. Sube el volumen y lanza el cohete.",
                Tema.AZUL, Tema.AZUL_SUAVE);
    }

    /**
     * Abre el juego en la página web. Lo implementa web/index.html al iniciar
     * CheerpJ; en el escritorio no existe y se usa el navegador del sistema.
     */
    private static native void abrirJuegoWeb();

    private void lanzar() {
        // El botón escucha la acción y también el clic del mouse (en CheerpJ a veces
        // sólo llega uno de los dos); así se evita abrir el juego dos veces.
        long ahora = System.currentTimeMillis();
        if (ahora - ultimoLanzamiento < 800) {
            return;
        }
        ultimoLanzamiento = ahora;
        try {
            abrirJuegoWeb();
            mensaje("✔  Cohete lanzado. ¡Suerte, capitana!", Tema.VERDE, Tema.VERDE_SUAVE);
        } catch (UnsatisfiedLinkError e) {
            abrirEnEscritorio();
        }
    }

    private void abrirEnEscritorio() {
        try {
            File local = new File(ARCHIVO_LOCAL);
            URI destino = local.isFile() ? local.toURI() : new URI(URL_JUEGO);
            if (Desktop.isDesktopSupported() && Desktop.getDesktop().isSupported(Desktop.Action.BROWSE)) {
                Desktop.getDesktop().browse(destino);
                mensaje("✔  El juego se abrió en tu navegador.", Tema.VERDE, Tema.VERDE_SUAVE);
                return;
            }
        } catch (Exception e) {
            // Se avisa abajo con la dirección del juego.
        }
        mensaje("⚠  Abre " + URL_JUEGO + " en tu navegador.", Tema.AMBAR, Tema.AMBAR_SUAVE);
    }

    private void mensaje(String texto, Color color, Color fondo) {
        barraMensaje.setText(texto);
        barraMensaje.setForeground(color);
        fondoMensaje = fondo;
        repaint();
    }

    private JComponent crearExpediente() {
        Tarjeta tarjeta = new Tarjeta(null);
        tarjeta.setPreferredSize(new Dimension(400, 100));
        JPanel cuerpo = new JPanel();
        cuerpo.setOpaque(false);
        cuerpo.setLayout(new BoxLayout(cuerpo, BoxLayout.Y_AXIS));

        JLabel sello = new JLabel("EXPEDIENTE CLASIFICADO · N.º 19");
        sello.setFont(Tema.PEQUENA_NEGRITA);
        sello.setForeground(ACENTO);
        cuerpo.add(alinear(sello));
        cuerpo.add(espacio(6));
        JLabel titulo = new JLabel("19 Vueltas al Sol");
        titulo.setFont(Tema.SUBTITULO.deriveFont(18f));
        titulo.setForeground(Tema.TINTA);
        cuerpo.add(alinear(titulo));
        cuerpo.add(espacio(10));

        String[][] filas = {
            { "Estructura", "Lista circular: cada vuelta regresa al Sol" },
            { "Entrada", "1 cohete y 3 corazones" },
            { "Obstáculos", "Asteroides, cometas y aliens" },
            { "Salida", "Fuegos artificiales" }
        };
        for (String[] fila : filas) {
            JLabel etiqueta = new JLabel("<html><b>" + fila[0] + ":</b> " + fila[1] + "</html>");
            etiqueta.setFont(Tema.TEXTO);
            etiqueta.setForeground(Tema.GRIS);
            cuerpo.add(alinear(etiqueta));
            cuerpo.add(espacio(4));
        }
        cuerpo.add(espacio(8));
        cuerpo.add(alinear(new BloqueCodigo()));
        cuerpo.add(espacio(14));

        Boton boton = new Boton("▶  Lanzar el cohete", ACENTO, true);
        boton.setFont(Tema.SUBTITULO);
        boton.setBorder(BorderFactory.createEmptyBorder(12, 18, 12, 18));
        boton.setMaximumSize(new Dimension(Integer.MAX_VALUE, 46));
        boton.addActionListener(e -> lanzar());
        boton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                lanzar();
            }
        });
        cuerpo.add(alinear(boton));
        cuerpo.add(espacio(8));
        JLabel nota = new JLabel("Se juega con el mouse, las flechas o el dedo.");
        nota.setFont(Tema.PEQUENA);
        nota.setForeground(Tema.GRIS_CLARO);
        cuerpo.add(alinear(nota));

        tarjeta.add(cuerpo, BorderLayout.NORTH);
        return tarjeta;
    }

    private static JComponent alinear(JComponent c) {
        c.setAlignmentX(LEFT_ALIGNMENT);
        return c;
    }

    private static JComponent espacio(int alto) {
        JPanel p = new JPanel();
        p.setOpaque(false);
        p.setPreferredSize(new Dimension(1, alto));
        p.setMaximumSize(new Dimension(Integer.MAX_VALUE, alto));
        return alinear(p);
    }

    /**
     * @param x centro
     * @param y centro
     * @param exterior radio de las puntas
     * @param interior radio de los valles
     * @return una estrella de cinco puntas
     */
    public static Path2D estrella(double x, double y, double exterior, double interior) {
        Path2D p = new Path2D.Double();
        for (int i = 0; i < 10; i++) {
            double a = -Math.PI / 2 + i * Math.PI / 5;
            double r = i % 2 == 0 ? exterior : interior;
            if (i == 0) {
                p.moveTo(x + Math.cos(a) * r, y + Math.sin(a) * r);
            } else {
                p.lineTo(x + Math.cos(a) * r, y + Math.sin(a) * r);
            }
        }
        p.closePath();
        return p;
    }

    /** Encabezado como el de los demás proyectos, con el 19 en lugar del número. */
    private class Encabezado extends JComponent {
        Encabezado() {
            setPreferredSize(new Dimension(100, 62));
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            Tema.suavizar(g2);
            g2.setPaint(new GradientPaint(0, 6, ORO, 48, 54, ACENTO));
            g2.fillOval(0, 6, 48, 48);
            g2.setColor(Color.WHITE);
            g2.setFont(Tema.TITULO);
            Tema.centrado(g2, "19", 24, 38);

            String titulo = "Algoritmo Ariana";
            String chip = "Proyecto secreto · Lista circular";
            g2.setColor(Tema.TINTA);
            g2.drawString(titulo, 64, 28);
            int anchoTitulo = g2.getFontMetrics().stringWidth(titulo);
            g2.setFont(Tema.PEQUENA_NEGRITA);
            int anchoChip = g2.getFontMetrics().stringWidth(chip) + 20;
            int xChip = 64 + anchoTitulo + 12;
            g2.setColor(Tema.aclarar(ACENTO, 0.85));
            g2.fillRoundRect(xChip, 10, anchoChip, 22, 22, 22);
            g2.setColor(ACENTO);
            g2.drawString(chip, xChip + 10, 25);
            g2.setFont(Tema.TEXTO);
            g2.setColor(Tema.GRIS);
            g2.drawString("Un cohete, el Sol y 19 vueltas completas. Si te alcanza un alien, el cohete explota.", 64, 52);
            g2.dispose();
        }
    }

    /** Código del «algoritmo» sobre fondo oscuro, con colores sencillos. */
    private static class BloqueCodigo extends JComponent {
        private static final Font FUENTE = Tema.MONO.deriveFont(11.5f);

        BloqueCodigo() {
            setPreferredSize(new Dimension(368, CODIGO.length * 17 + 18));
            setMaximumSize(new Dimension(Integer.MAX_VALUE, CODIGO.length * 17 + 18));
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            Tema.suavizar(g2);
            g2.setColor(new Color(0x111827));
            g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 12, 12);
            g2.setFont(FUENTE);
            int y = 21;
            for (String linea : CODIGO) {
                dibujarLinea(g2, linea, 12, y);
                y += 17;
            }
            g2.dispose();
        }

        private void dibujarLinea(Graphics2D g2, String linea, int x, int y) {
            int comentario = linea.indexOf("//");
            String codigo = comentario >= 0 ? linea.substring(0, comentario) : linea;
            String[] partes = codigo.split("(?<=[ (){};])|(?=[ (){};])");
            boolean enCadena = false;
            for (String parte : partes) {
                if (parte.startsWith("\"")) {
                    enCadena = true;
                }
                Color color;
                if (enCadena) {
                    color = new Color(0xFCD34D);
                } else if (parte.matches("for|int|do|while")) {
                    color = new Color(0xF472B6);
                } else if (parte.matches("\\d+")) {
                    color = new Color(0xA78BFA);
                } else {
                    color = new Color(0xE5E7EB);
                }
                if (parte.endsWith("\"") && parte.length() > 1) {
                    enCadena = false;
                }
                g2.setColor(color);
                g2.drawString(parte, x, y);
                x += g2.getFontMetrics().stringWidth(parte);
            }
            if (comentario >= 0) {
                g2.setColor(new Color(0x6B7280));
                g2.drawString(linea.substring(comentario), x, y);
            }
        }
    }

    /** Sistema solar animado: un cohete da vueltas al Sol y cuenta hasta 19. */
    private class Escena extends JComponent {
        private final double[][] estrellas = new double[110][4];
        private final Timer animacion;
        private final long inicio = System.currentTimeMillis();
        private boolean encima;

        Escena() {
            Random azar = new Random(19);
            for (double[] e : estrellas) {
                e[0] = azar.nextDouble();
                e[1] = azar.nextDouble();
                e[2] = 0.6 + azar.nextDouble() * 1.6;
                e[3] = azar.nextDouble() * Math.PI * 2;
            }
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            setToolTipText("Haz clic para jugar");
            animacion = new Timer(40, e -> repaint());
            // Sólo se anima mientras se ve, para no gastar en las otras pantallas.
            addHierarchyListener(e -> {
                if ((e.getChangeFlags() & HierarchyEvent.SHOWING_CHANGED) != 0) {
                    if (isShowing()) {
                        animacion.start();
                    } else {
                        animacion.stop();
                    }
                }
            });
            addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    lanzar();
                }

                @Override
                public void mouseEntered(MouseEvent e) {
                    encima = true;
                }

                @Override
                public void mouseExited(MouseEvent e) {
                    encima = false;
                }
            });
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            Tema.suavizar(g2);
            int w = getWidth();
            int h = getHeight();
            double t = (System.currentTimeMillis() - inicio) / 1000.0;
            g2.setClip(new RoundRectangle2D.Double(0, 0, w, h, 18, 18));
            g2.setPaint(new GradientPaint(0, 0, new Color(0x1A1442), w, h, new Color(0x05060F)));
            g2.fillRect(0, 0, w, h);

            for (double[] e : estrellas) {
                float a = (float) (0.25 + 0.75 * Math.abs(Math.sin(t * e[2] + e[3])));
                g2.setColor(new Color(1f, 1f, 1f, a));
                double s = e[2] * 1.2;
                g2.fill(new Ellipse2D.Double(e[0] * w, e[1] * h, s, s));
            }

            double cx = w / 2.0;
            double cy = h / 2.0 + 14;
            double radio = Math.min(w, h) * 0.34;
            g2.setStroke(new BasicStroke(1f, BasicStroke.CAP_BUTT, BasicStroke.JOIN_MITER, 10f, new float[] { 4f, 7f }, 0f));
            g2.setColor(new Color(255, 255, 255, 50));
            g2.draw(new Ellipse2D.Double(cx - radio, cy - radio, radio * 2, radio * 2));
            g2.setStroke(new BasicStroke(1f));

            double rSol = radio * 0.3 * (1 + 0.04 * Math.sin(t * 2.4));
            float rBrillo = (float) (rSol * 3);
            g2.setPaint(new RadialGradientPaint((float) cx, (float) cy, rBrillo, new float[] { 0f, 0.35f, 1f },
                    new Color[] { new Color(255, 190, 80, 150), new Color(255, 120, 40, 50), new Color(255, 80, 20, 0) }));
            g2.fill(new Ellipse2D.Double(cx - rBrillo, cy - rBrillo, rBrillo * 2, rBrillo * 2));
            g2.setPaint(new RadialGradientPaint((float) (cx - rSol * 0.25), (float) (cy - rSol * 0.25), (float) rSol,
                    new float[] { 0f, 0.4f, 0.8f, 1f },
                    new Color[] { new Color(0xFFFDF0), new Color(0xFFE27A), new Color(0xFFB020), new Color(0xFF7A18) }));
            g2.fill(new Ellipse2D.Double(cx - rSol, cy - rSol, rSol * 2, rSol * 2));

            // El cohete gira en sentido contrario a las manecillas y deja una estela.
            double velocidad = 1.25;
            double angulo = Math.PI / 2 - t * velocidad;
            for (int i = 18; i >= 1; i--) {
                double a = angulo + i * 0.07;
                float alfa = (float) (0.75 * (1 - i / 19.0));
                g2.setColor(new Color(1f, 0.45f, 0.7f, alfa));
                double s = 5 - i * 0.2;
                g2.fill(new Ellipse2D.Double(cx + Math.cos(a) * radio - s / 2, cy + Math.sin(a) * radio - s / 2, s, s));
            }
            dibujarCohete(g2, cx + Math.cos(angulo) * radio, cy + Math.sin(angulo) * radio, angulo - Math.PI / 2,
                    Math.max(26, radio * 0.2));

            int vueltas = (int) (t * velocidad / (Math.PI * 2)) % 19;
            g2.setFont(Tema.TITULO.deriveFont(26f));
            g2.setColor(Color.WHITE);
            g2.drawString("19 Vueltas al Sol", 22, 42);
            g2.setFont(Tema.SUBTITULO);
            g2.setColor(new Color(0xFF8FAB));
            g2.drawString("Una misión espacial para Ari", 22, 64);

            g2.setFont(Tema.TEXTO_NEGRITA);
            g2.setColor(new Color(255, 255, 255, 200));
            g2.drawString("Vuelta " + (vueltas + 1) + " / 19", 22, h - 40);
            for (int i = 0; i < 19; i++) {
                double x = 26 + i * 13;
                if (i == 18) {
                    g2.setColor(i < vueltas ? ACENTO : new Color(219, 39, 119, 90));
                    g2.fill(estrella(x, h - 24, 6.5, 2.8));
                } else {
                    g2.setColor(i < vueltas ? ORO : new Color(255, 255, 255, 45));
                    g2.fill(new Ellipse2D.Double(x - 4, h - 28, 8, 8));
                }
            }

            String pista = "Haz clic para jugar ▶";
            g2.setFont(Tema.TEXTO_NEGRITA);
            int anchoPista = g2.getFontMetrics().stringWidth(pista) + 28;
            float pulso = (float) (0.55 + 0.45 * Math.sin(t * 3));
            g2.setColor(encima ? ACENTO : new Color(219 / 255f, 39 / 255f, 119 / 255f, 0.55f + 0.4f * pulso));
            g2.fillRoundRect(w - anchoPista - 18, h - 50, anchoPista, 32, 32, 32);
            g2.setColor(Color.WHITE);
            g2.drawString(pista, w - anchoPista - 4, h - 29);
            g2.dispose();
        }

        private void dibujarCohete(Graphics2D g, double x, double y, double giro, double largo) {
            AffineTransform antes = g.getTransform();
            g.translate(x, y);
            g.rotate(giro);
            g.scale(largo, largo);
            Path2D llama = new Path2D.Double();
            double f = 0.3 + Math.random() * 0.2;
            llama.moveTo(-0.34, -0.12);
            llama.quadTo(-0.36 - f * 0.6, -0.06, -0.36 - f, 0);
            llama.quadTo(-0.36 - f * 0.6, 0.06, -0.34, 0.12);
            llama.closePath();
            g.setColor(new Color(255, 170, 40, 220));
            g.fill(llama);

            g.setColor(new Color(0xFF4D8D));
            Path2D aleta = new Path2D.Double();
            aleta.moveTo(-0.12, -0.16);
            aleta.lineTo(-0.42, -0.36);
            aleta.lineTo(-0.36, -0.12);
            aleta.closePath();
            aleta.moveTo(-0.12, 0.16);
            aleta.lineTo(-0.42, 0.36);
            aleta.lineTo(-0.36, 0.12);
            aleta.closePath();
            g.fill(aleta);

            Path2D cuerpo = new Path2D.Double();
            cuerpo.moveTo(0.56, 0);
            cuerpo.quadTo(0.36, -0.22, -0.36, -0.17);
            cuerpo.lineTo(-0.36, 0.17);
            cuerpo.quadTo(0.36, 0.22, 0.56, 0);
            cuerpo.closePath();
            g.setColor(new Color(0xF1F3F8));
            g.fill(cuerpo);
            g.setColor(new Color(0xFF4D8D));
            g.fill(new Ellipse2D.Double(0.36, -0.1, 0.22, 0.2));
            g.setColor(new Color(0x2563EB));
            g.fill(new Ellipse2D.Double(0.0, -0.08, 0.16, 0.16));
            g.setTransform(antes);
        }
    }
}
