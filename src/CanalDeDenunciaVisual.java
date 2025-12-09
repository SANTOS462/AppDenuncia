import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import javax.imageio.ImageIO;
import java.net.URL;
import java.net.URI;
import java.awt.Desktop;

public class CanalDeDenunciaVisual extends JFrame {

    // ----------------------
    // Constantes
    // ----------------------
    private static final int ICON_SIZE = 30;
    private static final int BANNER_HEIGHT = 120;
    private static final int BANNER_WIDTH = 150;
    private static final String WHATSAPP_ICON_PATH = "/zap.png";
    private static final String GITHUB_LINK = "https://github.com/SANTOS462";
    private static final String AUTHOR_NAME = "WILLIAM";

    public CanalDeDenunciaVisual() {
        setTitle("Canal de Denúncia Visual");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout());

        // Campo de busca
        JTextField searchField = new JTextField();
        searchField.setPreferredSize(new Dimension(0, 28));
        mainPanel.add(searchField, BorderLayout.NORTH);

        // ----------------------
        // Painel das denúncias
        // ----------------------
        JPanel gridPanel = new JPanel(new GridLayout(0, 2, 10, 10));
        gridPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        ImageIcon whatsappIcon = carregarIcone(WHATSAPP_ICON_PATH, ICON_SIZE);
        if (whatsappIcon == null) {
            whatsappIcon = new ImageIcon(new BufferedImage(ICON_SIZE, ICON_SIZE, BufferedImage.TYPE_INT_ARGB));
            Graphics g = whatsappIcon.getImage().getGraphics();
            g.setColor(Color.RED);
            g.fillRect(0, 0, ICON_SIZE, ICON_SIZE);
            g.dispose();
        }

        // Seções de denúncia
        adicionarSecaoDenuncia(gridPanel, "Violência Doméstica", "/violenciaDomestica.png", whatsappIcon, "5511999990001");
        adicionarSecaoDenuncia(gridPanel, "Perturbação do Sossego", "/Pertubacao.png", whatsappIcon, "5511999990002");
        adicionarSecaoDenuncia(gridPanel, "Pancadão/Festa Ilegal", "/festaIlegalpng.png", whatsappIcon, "5511999990003");
        adicionarSecaoDenuncia(gridPanel, "Segurança Escolar", "/escola.png", whatsappIcon, "5511999990004");
        adicionarSecaoDenuncia(gridPanel, "Roubo / Furto", "/Roubo.png", whatsappIcon, "5511999990005");
        adicionarSecaoDenuncia(gridPanel, "Risco Iminente/Emergência", "/emergencia.png", whatsappIcon, "5511999990006");
        adicionarSecaoDenuncia(gridPanel, "Abandono de Incapaz", "/Abandono.png", whatsappIcon, "5511999990007");
        adicionarSecaoDenuncia(gridPanel, "Descarte Irregular", "/Lixo.jpg", whatsappIcon, "5511999990008");

        JScrollPane denunciaScroll = new JScrollPane(gridPanel);
        denunciaScroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        // ----------------------
        // Painel FAQ
        // ----------------------
        JPanel faqPanel = new JPanel();
        faqPanel.setLayout(new BoxLayout(faqPanel, BoxLayout.Y_AXIS));
        faqPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        faqPanel.setBackground(Color.WHITE);

        // Violência doméstica
        adicionarPerguntaResposta(faqPanel,
                "Como denunciar violência doméstica?",
                "1. Ligue para o 190 em caso de emergência.\n" +
                        "2. Procure delegacias especializadas ou Centros de Referência de Atendimento à Mulher.\n" +
                        "3. Mantenha provas (mensagens, fotos) se possível.\n" +
                        "4. Busque apoio psicológico e legal.\n" +
                        "5. A denúncia deve ser feita de forma segura, evitando colocar a vítima em risco.");

        // Perturbação do sossego
        adicionarPerguntaResposta(faqPanel,
                "Como reclamar sobre perturbação do sossego?",
                "1. Tente conversar com o vizinho ou responsável de forma cordial.\n" +
                        "2. Caso persista, registre horários e evidências do barulho.\n" +
                        "3. Contate a prefeitura ou a polícia local.\n" +
                        "4. Utilize canais de mediação antes de ações legais.");

        // Pancadão / Festa Ilegal
        adicionarPerguntaResposta(faqPanel,
                "Como denunciar pancadão ou festa ilegal?",
                "1. Ligue para a polícia informando o endereço.\n" +
                        "2. Evite confrontos diretos.\n" +
                        "3. Registre evidências discretamente (como vídeos ou fotos).\n" +
                        "4. Informe a vizinhança ou síndico, se houver.");

        // Segurança escolar
        adicionarPerguntaResposta(faqPanel,
                "Como agir em casos de insegurança escolar?",
                "1. Informe a direção da escola.\n" +
                        "2. Denuncie casos de bullying, violência ou falta de segurança para a secretaria de educação.\n" +
                        "3. Participe de reuniões com pais e professores.\n" +
                        "4. Em situações graves, acione a polícia.");

        // Roubo / Furto
        adicionarPerguntaResposta(faqPanel,
                "Como agir em casos de roubo ou furto?",
                "1. Ligue imediatamente para o 190.\n" +
                        "2. Evite confrontar o suspeito.\n" +
                        "3. Registre boletim de ocorrência na delegacia ou online.\n" +
                        "4. Preserve evidências e informe testemunhas.");

        // Risco iminente / Emergência
        adicionarPerguntaResposta(faqPanel,
                "Como agir em situações de risco iminente ou emergência?",
                "1. Ligue para os serviços de emergência (190 ou 193).\n" +
                        "2. Evacue o local se necessário.\n" +
                        "3. Siga as instruções das autoridades.\n" +
                        "4. Evite agir sozinho em situações de risco.");

        // Abandono de incapaz
        adicionarPerguntaResposta(faqPanel,
                "Como denunciar abandono de incapaz?",
                "1. Ligue para a polícia ou conselho tutelar.\n" +
                        "2. Identifique o responsável, se possível.\n" +
                        "3. Mantenha evidências e testemunhas.\n" +
                        "4. A denúncia pode ser anônima.");

        // Descarte irregular
        adicionarPerguntaResposta(faqPanel,
                "Como denunciar descarte irregular de lixo?",
                "1. Use os canais da prefeitura ou disque 156.\n" +
                        "2. Tire fotos ou grave vídeos discretamente.\n" +
                        "3. Informe a localização exata.\n" +
                        "4. Incentive campanhas de conscientização no bairro.");

        JScrollPane faqScroll = new JScrollPane(faqPanel);
        faqScroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        // ----------------------
        // Painel com abas
        // ----------------------
        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.addTab("Denúncias", denunciaScroll);
        tabbedPane.addTab("FAQ", faqScroll);

        mainPanel.add(tabbedPane, BorderLayout.CENTER);

        // ----------------------
        // Rodapé
        // ----------------------
        JPanel footerPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 0));
        footerPanel.setBorder(BorderFactory.createEmptyBorder(5, 0, 5, 0));

        JLabel nameLabel = new JLabel(AUTHOR_NAME + " | ");
        nameLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));

        JLabel githubLabel = new JLabel("<html><u>GitHub: github.com/SANTOS462</u></html>");
        githubLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        githubLabel.setForeground(Color.BLUE.darker());
        githubLabel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        githubLabel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent e) {
                abrirLinkExterno(GITHUB_LINK);
            }
        });

        footerPanel.add(nameLabel);
        footerPanel.add(githubLabel);
        mainPanel.add(footerPanel, BorderLayout.SOUTH);

        add(mainPanel);
        pack();
        setSize(700, 750);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    // ===========================
    // MÉTODOS AUXILIARES
    // ===========================

    private void abrirLinkExterno(String url) {
        try {
            Desktop.getDesktop().browse(new URI(url));
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao abrir o link.", "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void abrirWhatsApp(String numero) {
        abrirLinkExterno("https://wa.me/" + numero);
    }

    private ImageIcon carregarIcone(String path, int size) {
        try {
            URL imageUrl = getClass().getResource(path);
            if (imageUrl == null) return null;
            Image img = ImageIO.read(imageUrl);
            return new ImageIcon(img.getScaledInstance(size, size, Image.SCALE_SMOOTH));
        } catch (IOException e) {
            return null;
        }
    }

    private ImageIcon carregarIconeBanner(String path, int larguraPainel, int altura) {
        try {
            URL imageUrl = getClass().getResource(path);
            if (imageUrl == null) return null;
            Image img = ImageIO.read(imageUrl);
            int larguraFinal = Math.min(larguraPainel, BANNER_WIDTH);
            Image resized = img.getScaledInstance(larguraFinal, altura, Image.SCALE_SMOOTH);
            return new ImageIcon(resized);
        } catch (Exception e) {
            return null;
        }
    }

    private void adicionarSecaoDenuncia(JPanel container, String titulo, String imagemPath,
                                        ImageIcon whatsappIcon, String numeroWhatsApp) {
        JPanel secaoPanel = new JPanel(new BorderLayout());
        secaoPanel.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));

        JLabel bannerLabel = new JLabel("", SwingConstants.CENTER);
        secaoPanel.addComponentListener(new java.awt.event.ComponentAdapter() {
            public void componentResized(java.awt.event.ComponentEvent e) {
                int largura = secaoPanel.getWidth();
                ImageIcon banner = carregarIconeBanner(imagemPath, largura, BANNER_HEIGHT);
                bannerLabel.setIcon(banner);
            }
        });

        JLabel tituloLabel = new JLabel(titulo, SwingConstants.CENTER);
        tituloLabel.setOpaque(true);
        tituloLabel.setBackground(new Color(200, 50, 50));
        tituloLabel.setForeground(Color.WHITE);
        tituloLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));

        JButton botaoWhatsApp = new JButton("Disc: WhatsApp", whatsappIcon);
        botaoWhatsApp.setBackground(new Color(30, 153, 0)); // verde destacado
        botaoWhatsApp.setForeground(Color.WHITE);
        botaoWhatsApp.setFont(new Font("Segoe UI", Font.BOLD, 14));
        botaoWhatsApp.addActionListener(e -> abrirWhatsApp(numeroWhatsApp));

        secaoPanel.add(bannerLabel, BorderLayout.NORTH);
        secaoPanel.add(tituloLabel, BorderLayout.CENTER);
        secaoPanel.add(botaoWhatsApp, BorderLayout.SOUTH);

        container.add(secaoPanel);
    }

    private void adicionarPerguntaResposta(JPanel faqPanel, String pergunta, String resposta) {
        JLabel perguntaLabel = new JLabel("❓ " + pergunta);
        perguntaLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        perguntaLabel.setForeground(new Color(50, 50, 50));

        JTextArea respostaArea = new JTextArea(resposta);
        respostaArea.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        respostaArea.setLineWrap(true);
        respostaArea.setWrapStyleWord(true);
        respostaArea.setEditable(false);
        respostaArea.setBackground(Color.WHITE);

        faqPanel.add(perguntaLabel);
        faqPanel.add(Box.createRigidArea(new Dimension(10, 5)));
        faqPanel.add(respostaArea);
        faqPanel.add(Box.createRigidArea(new Dimension(10, 14)));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(CanalDeDenunciaVisual::new);
    }
}
