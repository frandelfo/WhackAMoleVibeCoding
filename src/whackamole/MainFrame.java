package whackamole;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

public class MainFrame extends JFrame {

    private static final java.util.logging.Logger logger =
            java.util.logging.Logger.getLogger(MainFrame.class.getName());

    // Pannello griglia 3x3
    private JPanel gridPanel;
    private JButton[] moleButtons = new JButton[9];

    // Pannello destra
    private JPanel rightPanel;
    private JLabel classificaLabel;
    private JList<String> scoreList;

    // Pulsanti in basso
    private JButton startButton;
    private JButton stopButton;
    private JLabel punteggiLabel;
    private JLabel valoreLabel;

    // Logica di gioco
    private GestoreGioco gestoreGioco;

    public MainFrame() {
        gestoreGioco = new GestoreGioco(1000);
        initComponents();
    }

    private void initComponents() {
        setTitle("Whack-A-Mole");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // --- Pannello sinistro: griglia 3x3 ---
        gridPanel = new JPanel(new GridLayout(3, 3, 5, 5));
        for (int i = 0; i < 9; i++) {
            moleButtons[i] = new JButton("Buca " + (i + 1));
            gridPanel.add(moleButtons[i]);
        }

        // Wrapper per allineare la griglia a sinistra
        JPanel leftWrapper = new JPanel(new FlowLayout(FlowLayout.LEFT));
        leftWrapper.add(gridPanel);

        // --- Pannello destro: label + lista ---
        classificaLabel = new JLabel("Classifica");
        scoreList = new JList<>();
        JScrollPane scrollPane = new JScrollPane(scoreList);

        rightPanel = new JPanel();
        rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));
        rightPanel.add(classificaLabel);
        rightPanel.add(scrollPane);

        // --- Area centrale: sinistra + destra affiancate ---
        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.add(leftWrapper, BorderLayout.WEST);
        centerPanel.add(rightPanel, BorderLayout.CENTER);

        // --- Pannello inferiore: pulsanti + label ---
        startButton = new JButton("Inizia");
        stopButton = new JButton("Stop");
        punteggiLabel = new JLabel("Punteggi");
        valoreLabel = new JLabel("Valore");

        startButton.addActionListener(e -> new Thread(gestoreGioco).start());

        JPanel buttonsPanel = new JPanel(new FlowLayout());
        buttonsPanel.add(startButton);
        buttonsPanel.add(stopButton);

        JPanel labelsPanel = new JPanel(new FlowLayout());
        labelsPanel.add(punteggiLabel);
        labelsPanel.add(valoreLabel);

        JPanel bottomPanel = new JPanel();
        bottomPanel.setLayout(new BoxLayout(bottomPanel, BoxLayout.Y_AXIS));
        bottomPanel.add(buttonsPanel);
        bottomPanel.add(labelsPanel);

        // --- Assemblaggio frame ---
        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(centerPanel, BorderLayout.CENTER);
        getContentPane().add(bottomPanel, BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(null);
    }
}
