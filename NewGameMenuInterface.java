package gui.windows;

import gui.components.buttons.DifficultyRadioButton;
import gui.components.PlayerIdentifier;
import gui.components.SlotsName;
import gui.components.buttons.CustomButton;
import java.awt.*;
import javax.swing.*;
import javax.swing.border.LineBorder;
import actions.StartGameAction;

/*
 * NewGameMenuInterface: Versão Preparada para Artes Customizadas
 * Ajustada para evitar NullPointerException no intercâmbio de botões (Fallback vs Custom)
 */
public class NewGameMenuInterface extends JPanel {
    
    private final WindowManager windowManager;

    // Dimensões transformadas em constantes para proteção de escopo
    private static final int MENU_WIDTH = 560;
    private static final int MENU_HEIGHT = 420;
    
    // Cores baseadas na identidade visual do jogo
    private final Color PURPLE_BG = new Color(52, 34, 64);      // Roxo profundo
    private final Color GOLD_ACCENT = new Color(222, 179, 102);  // Dourado fosco
    private static final Color INPUT_BG = new Color(25, 14, 33); // Escuro das caixas de texto

    // Componentes de entrada
    private final JRadioButton rbEasy;
    private final JRadioButton rbMedium;
    private final JRadioButton rbHard;
    private final JTextField txtP1;
    private final JTextField txtCPU1;
    private final JTextField txtCPU2;
    private final JTextField txtCPU3;
    
    // Botões de ação (Será exibido apenas um por vez)
    private CustomButton btnJogarCustom; 
    private JButton btnJogarFallback; 

    public NewGameMenuInterface(WindowManager windowManager) {
        this.windowManager = windowManager;
        
        // Define as dimensões padrão da placa do menu
        Dimension offlineMenuSize = new Dimension(MENU_WIDTH, MENU_HEIGHT); 
        setSize(offlineMenuSize); 
        setPreferredSize(offlineMenuSize); 
        setMinimumSize(offlineMenuSize);
        setMaximumSize(offlineMenuSize);
        
        setOpaque(false); // Mantém transparente para o painel de fundo renderizar as curvas
        setLayout(null);  // Layout absoluto para posicionamento cirúrgico dos elementos

        // --- TÍTULO DO MENU ---
        JLabel title = new JLabel("MODO JOGO OFFLINE", SwingConstants.CENTER); 
        title.setFont(new Font("Serif", Font.BOLD, 22));
        title.setForeground(GOLD_ACCENT);
        title.setBounds(0, 25, MENU_WIDTH, 30); 
        add(title); 

        // --- SELEÇÃO DE DIFICULDADE ---
        JLabel lblDif = new JLabel("Dificuldade da CPU:", SwingConstants.RIGHT);
        lblDif.setFont(new Font("SansSerif", Font.BOLD, 13));
        lblDif.setForeground(GOLD_ACCENT);
        lblDif.setBounds(20, 70, 140, 25);
        add(lblDif); 

        rbEasy = DifficultyRadioButton.goldenBtnRd("Fácil");
        rbEasy.setBounds(180, 70, 70, 25);
        
        rbMedium = DifficultyRadioButton.goldenBtnRd("Médio");
        rbMedium.setBounds(260, 70, 80, 25);
        rbMedium.setSelected(true);
        
        rbHard = DifficultyRadioButton.goldenBtnRd("Difícil");
        rbHard.setBounds(350, 70, 80, 25);

        ButtonGroup group = new ButtonGroup();
        group.add(rbEasy); 
        group.add(rbMedium); 
        group.add(rbHard);
        
        add(rbEasy); 
        add(rbMedium); 
        add(rbHard);

        // --- SEÇÃO DOS SLOTS DOS JOGADORES ---
        JLabel subTitle = new JLabel("INSERIR NOMES DOS JOGADORES", SwingConstants.CENTER);
        subTitle.setFont(new Font("SansSerif", Font.BOLD, 14));
        subTitle.setForeground(GOLD_ACCENT);
        subTitle.setBounds(0, 120, MENU_WIDTH, 20);
        add(subTitle);

        // LINHA 1
        add(PlayerIdentifier.squarePlayerIdentifier("1", 45, 155));
        txtP1 = SlotsName.slotsName(88, 155, 155, 35, true); 
        txtP1.setText("Digite seu nome");
        add(txtP1);
        add(criarSlotIcone("👤", 250, 155)); 

        add(PlayerIdentifier.squarePlayerIdentifier("2", 305, 155));
        txtCPU1 = SlotsName.slotsName(348, 155, 155, 35, false); 
        txtCPU1.setText("Computador 1");
        add(txtCPU1);
        add(criarSlotIcone("⚙️", 510, 155)); 

        // LINHA 2
        add(PlayerIdentifier.squarePlayerIdentifier("3", 45, 210));
        txtCPU2 = SlotsName.slotsName(88, 210, 155, 35, false);
        txtCPU2.setText("Computador 2");
        add(txtCPU2);
        add(criarSlotIcone("⚙️", 250, 210));

        add(PlayerIdentifier.squarePlayerIdentifier("4", 305, 210));
        txtCPU3 = SlotsName.slotsName(348, 210, 155, 35, false);
        txtCPU3.setText("Computador 3");
        add(txtCPU3);
        add(criarSlotIcone("⚙️", 510, 210));

        // --- SEÇÃO SEGURA DO BOTÃO JOGAR ---
        StartGameAction acaoJogar = new StartGameAction(this, this.windowManager);
        
        try {
            // Tenta carregar as imagens customizadas
            java.net.URL imgNormalUrl = getClass().getResource("/assets/playButton.png");
            java.net.URL imgHoverUrl = getClass().getResource("/assets/playButtonSelected.png");
            
            // Se as imagens não existirem no diretório, força a ida direto para o catch
            if (imgNormalUrl == null || imgHoverUrl == null) {
                throw new java.io.FileNotFoundException("Imagens de arte ainda não encontradas.");
            }

            ImageIcon imgNormal = new ImageIcon(imgNormalUrl);
            ImageIcon imgHover = new ImageIcon(imgHoverUrl);
            
            btnJogarCustom = new CustomButton(imgNormal, imgHover, true);
            btnJogarCustom.setBounds(205, 295, 145, 45);
            btnJogarCustom.addActionListener(acaoJogar);
            add(btnJogarCustom);
            
        } catch (Exception e) {
            // Inicializa de forma segura o botão reserva de testes se a imagem falhar
            btnJogarFallback = new JButton("JOGAR");
            btnJogarFallback.setBounds(205, 295, 145, 45);
            btnJogarFallback.setBackground(GOLD_ACCENT);
            btnJogarFallback.setForeground(INPUT_BG);
            btnJogarFallback.setFont(new Font("Arial", Font.BOLD, 18));
            btnJogarFallback.setFocusPainted(false);
            btnJogarFallback.setBorder(new LineBorder(GOLD_ACCENT.darker(), 2));
            btnJogarFallback.addActionListener(acaoJogar);
            add(btnJogarFallback);
        }
    }

    private JLabel criarSlotIcone(String unicodePadrao, int x, int y) {
        JLabel lbl = new JLabel(unicodePadrao, SwingConstants.CENTER);
        lbl.setBounds(x, y, 25, 35);
        lbl.setFont(new Font("Segoe UI Symbol", Font.PLAIN, 18));
        lbl.setForeground(GOLD_ACCENT);
        return lbl;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Placa roxa de fundo
        g2.setColor(PURPLE_BG);
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 24, 24);
        
        // Moldura dourada externa
        g2.setColor(GOLD_ACCENT);
        g2.setStroke(new BasicStroke(3));
        g2.drawRoundRect(2, 2, getWidth() - 5, getHeight() - 5, 24, 24);
    }

    // --- MÉTODOS AUXILIARES PARA A AÇÃO LER OS DADOS ---

    public String getNomeJogador() {
        return txtP1.getText();
    }

    public String getDificuldadeSelecionada() {
        if (rbEasy.isSelected()) return "FÁCIL";
        if (rbHard.isSelected()) return "DIFÍCIL";
        return "MÉDIO"; 
    }
}