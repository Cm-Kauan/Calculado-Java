import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.RoundRectangle2D;

public class Calculadora extends JFrame {

    private JTextField display;
    private String expressao = "";
    private boolean novaEntrada = true;
    private double memoria = 0;

    private static final Color BG_DARK      = new Color(0x1A, 0x1A, 0x2E);
    private static final Color BG_PANEL     = new Color(0x16, 0x16, 0x2E);
    private static final Color BTN_NUMBER   = new Color(0x25, 0x25, 0x4A);
    private static final Color BTN_OP       = new Color(0x0F, 0x3F, 0x8E);
    private static final Color BTN_ACCENT   = new Color(0x6C, 0x63, 0xFF);
    private static final Color BTN_DANGER   = new Color(0xC0, 0x39, 0x2B);
    private static final Color BTN_HOVER_N  = new Color(0x35, 0x35, 0x6A);
    private static final Color BTN_HOVER_O  = new Color(0x1A, 0x5A, 0xBE);
    private static final Color BTN_HOVER_A  = new Color(0x8C, 0x83, 0xFF);
    private static final Color TEXT_PRIMARY = new Color(0xE8, 0xE8, 0xFF);
    private static final Color TEXT_DIM     = new Color(0x88, 0x88, 0xAA);

    public Calculadora() {
        setTitle("Calculadora");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setBackground(BG_DARK);

        JPanel mainPanel = new JPanel(new BorderLayout(0, 0));
        mainPanel.setBackground(BG_DARK);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JPanel displayPanel = criarDisplayPanel();
        mainPanel.add(displayPanel, BorderLayout.NORTH);

        JPanel botoesPanel = criarBotoesPanel();
        mainPanel.add(botoesPanel, BorderLayout.CENTER);

        add(mainPanel);
        pack();
        setLocationRelativeTo(null);

        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                handleKeyPress(e);
            }
        });
        setFocusable(true);
    }

    private JPanel criarDisplayPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(BG_PANEL);
        panel.setBorder(BorderFactory.createCompoundBorder(
                new RoundBorder(14, new Color(0x3A, 0x3A, 0x6A)),
                BorderFactory.createEmptyBorder(14, 18, 14, 18)
        ));

        JLabel exprLabel = new JLabel(" ");
        exprLabel.setFont(new Font("Monospaced", Font.PLAIN, 13));
        exprLabel.setForeground(TEXT_DIM);
        exprLabel.setHorizontalAlignment(SwingConstants.RIGHT);
        exprLabel.setName("exprLabel");
        panel.add(exprLabel, BorderLayout.NORTH);

        display = new JTextField("0");
        display.setEditable(false);
        display.setBackground(BG_PANEL);
        display.setForeground(TEXT_PRIMARY);
        display.setCaretColor(BTN_ACCENT);
        display.setFont(new Font("Monospaced", Font.BOLD, 40));
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setBorder(null);
        display.setPreferredSize(new Dimension(320, 60));
        panel.add(display, BorderLayout.CENTER);

        return panel;
    }

    private JPanel criarBotoesPanel() {
        JPanel panel = new JPanel(new GridLayout(6, 4, 8, 8));
        panel.setBackground(BG_DARK);
        panel.setBorder(BorderFactory.createEmptyBorder(16, 0, 0, 0));

        panel.add(criarBotao("MC",  BTN_OP,     BTN_HOVER_O, e -> memoriaClear()));
        panel.add(criarBotao("MR",  BTN_OP,     BTN_HOVER_O, e -> memoriaRecall()));
        panel.add(criarBotao("M+",  BTN_OP,     BTN_HOVER_O, e -> memoriaAdd()));
        panel.add(criarBotao("M−",  BTN_OP,     BTN_HOVER_O, e -> memoriaSub()));

        panel.add(criarBotao("C",   BTN_DANGER, new Color(0xE0, 0x49, 0x3B), e -> limpar()));
        panel.add(criarBotao("±",   BTN_NUMBER, BTN_HOVER_N, e -> inverterSinal()));
        panel.add(criarBotao("%",   BTN_NUMBER, BTN_HOVER_N, e -> porcentagem()));
        panel.add(criarBotao("÷",   BTN_ACCENT, BTN_HOVER_A, e -> operador("/")));

        panel.add(criarBotao("7",   BTN_NUMBER, BTN_HOVER_N, e -> digito("7")));
        panel.add(criarBotao("8",   BTN_NUMBER, BTN_HOVER_N, e -> digito("8")));
        panel.add(criarBotao("9",   BTN_NUMBER, BTN_HOVER_N, e -> digito("9")));
        panel.add(criarBotao("×",   BTN_ACCENT, BTN_HOVER_A, e -> operador("*")));

        panel.add(criarBotao("4",   BTN_NUMBER, BTN_HOVER_N, e -> digito("4")));
        panel.add(criarBotao("5",   BTN_NUMBER, BTN_HOVER_N, e -> digito("5")));
        panel.add(criarBotao("6",   BTN_NUMBER, BTN_HOVER_N, e -> digito("6")));
        panel.add(criarBotao("−",   BTN_ACCENT, BTN_HOVER_A, e -> operador("-")));

        panel.add(criarBotao("1",   BTN_NUMBER, BTN_HOVER_N, e -> digito("1")));
        panel.add(criarBotao("2",   BTN_NUMBER, BTN_HOVER_N, e -> digito("2")));
        panel.add(criarBotao("3",   BTN_NUMBER, BTN_HOVER_N, e -> digito("3")));
        panel.add(criarBotao("+",   BTN_ACCENT, BTN_HOVER_A, e -> operador("+")));

        panel.add(criarBotao("√",   BTN_OP,     BTN_HOVER_O, e -> raizQuadrada()));
        panel.add(criarBotao("0",   BTN_NUMBER, BTN_HOVER_N, e -> digito("0")));
        panel.add(criarBotao(".",   BTN_NUMBER, BTN_HOVER_N, e -> ponto()));
        panel.add(criarBotao("=",   BTN_ACCENT, BTN_HOVER_A, e -> calcular()));

        return panel;
    }

    private JButton criarBotao(String texto, Color bg, Color hover, ActionListener acao) {
        JButton btn = new JButton(texto) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                Color c = getModel().isArmed() ? hover.darker()
                        : getModel().isRollover() ? hover : bg;
                g2.setColor(c);
                g2.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 12, 12));
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btn.setFont(new Font("SansSerif", Font.BOLD, 18));
        btn.setForeground(TEXT_PRIMARY);
        btn.setBackground(bg);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setContentAreaFilled(false);
        btn.setOpaque(false);
        btn.setPreferredSize(new Dimension(72, 60));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.addActionListener(acao);
        return btn;
    }


    private void digito(String d) {
        if (novaEntrada) {
            display.setText(d.equals("0") ? "0" : d);
            novaEntrada = false;
        } else {
            String atual = display.getText();
            if (atual.equals("0") && !d.equals(".")) {
                display.setText(d);
            } else {
                if (atual.length() < 14) display.setText(atual + d);
            }
        }
    }

    private void ponto() {
        if (novaEntrada) { display.setText("0."); novaEntrada = false; return; }
        if (!display.getText().contains(".")) display.setText(display.getText() + ".");
    }

    private void operador(String op) {
        expressao = display.getText() + " " + op + " ";
        atualizarExprLabel(expressao);
        novaEntrada = true;
    }

    private void calcular() {
        if (expressao.isEmpty()) return;
        try {
            String[] partes = expressao.trim().split(" ");
            double a = Double.parseDouble(partes[0]);
            String op  = partes[1];
            double b = Double.parseDouble(display.getText());
            double resultado = switch (op) {
                case "+" -> a + b;
                case "-" -> a - b;
                case "*" -> a * b;
                case "/" -> b == 0 ? Double.NaN : a / b;
                default  -> b;
            };
            if (Double.isNaN(resultado)) {
                display.setText("Erro");
            } else {
                display.setText(formatarResultado(resultado));
            }
            atualizarExprLabel(expressao + display.getText() + " =");
            expressao = "";
            novaEntrada = true;
        } catch (Exception ex) {
            display.setText("Erro");
            expressao = "";
            novaEntrada = true;
        }
    }

    private void limpar() {
        display.setText("0");
        expressao = "";
        atualizarExprLabel(" ");
        novaEntrada = true;
    }

    private void inverterSinal() {
        try {
            double v = Double.parseDouble(display.getText());
            display.setText(formatarResultado(-v));
        } catch (Exception ignored) {}
    }

    private void porcentagem() {
        try {
            double v = Double.parseDouble(display.getText()) / 100.0;
            display.setText(formatarResultado(v));
        } catch (Exception ignored) {}
    }

    private void raizQuadrada() {
        try {
            double v = Double.parseDouble(display.getText());
            display.setText(v < 0 ? "Erro" : formatarResultado(Math.sqrt(v)));
            novaEntrada = true;
        } catch (Exception ignored) {}
    }

    private void memoriaClear()  { memoria = 0; }
    private void memoriaRecall() { display.setText(formatarResultado(memoria)); novaEntrada = true; }
    private void memoriaAdd()    { try { memoria += Double.parseDouble(display.getText()); } catch (Exception ignored) {} }
    private void memoriaSub()    { try { memoria -= Double.parseDouble(display.getText()); } catch (Exception ignored) {} }

    private String formatarResultado(double v) {
        if (v == Math.floor(v) && !Double.isInfinite(v) && Math.abs(v) < 1e12)
            return String.valueOf((long) v);
        return String.format("%.8g", v).replaceAll("0+$", "").replaceAll("\\.$", "");
    }

    private void atualizarExprLabel(String texto) {
        for (Component c : ((JPanel)((JPanel)getContentPane().getComponent(0)).getComponent(0)).getComponents()) {
            if (c instanceof JLabel lbl) { lbl.setText(texto); break; }
        }
    }

    private void handleKeyPress(KeyEvent e) {
        char ch = e.getKeyChar();
        int code = e.getKeyCode();
        if (ch >= '0' && ch <= '9') digito(String.valueOf(ch));
        else if (ch == '.') ponto();
        else if (ch == '+') operador("+");
        else if (ch == '-') operador("-");
        else if (ch == '*') operador("*");
        else if (ch == '/') { e.consume(); operador("/"); }
        else if (ch == '=' || code == KeyEvent.VK_ENTER) calcular();
        else if (code == KeyEvent.VK_BACK_SPACE) backspace();
        else if (code == KeyEvent.VK_ESCAPE) limpar();
    }

    private void backspace() {
        if (novaEntrada) return;
        String s = display.getText();
        if (s.length() <= 1 || (s.length() == 2 && s.startsWith("-"))) {
            display.setText("0"); novaEntrada = true;
        } else {
            display.setText(s.substring(0, s.length() - 1));
        }
    }

    static class RoundBorder extends javax.swing.border.AbstractBorder {
        private final int radius;
        private final Color color;
        RoundBorder(int radius, Color color) { this.radius = radius; this.color = color; }
        @Override public void paintBorder(Component c, Graphics g, int x, int y, int w, int h) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(color);
            g2.draw(new RoundRectangle2D.Float(x, y, w-1, h-1, radius, radius));
            g2.dispose();
        }
        @Override public Insets getBorderInsets(Component c) { return new Insets(radius/2, radius/2, radius/2, radius/2); }
    }

    public static void main(String[] args) {
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); }
        catch (Exception ignored) {}
        SwingUtilities.invokeLater(() -> new Calculadora().setVisible(true));
    }
}

