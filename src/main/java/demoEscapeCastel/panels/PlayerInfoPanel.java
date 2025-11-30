package demoEscapeCastel.panels;

import demoEscapeCastel.ascii.PrintAscii;
import demoEscapeCastel.player.Player;

import javax.swing.*;
import java.awt.*;

public class PlayerInfoPanel extends JPanel {

    private final Player player;
    private final JPanel mainGame;

    public PlayerInfoPanel(Player player, JPanel mainGame) {
        this.player = player;
        this.mainGame = mainGame;
        initUI();
    }

    private void initUI() {
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // avatar 
        JTextArea asciiArea = new JTextArea();
        asciiArea.setEditable(false);
        asciiArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 23));

        String avatarAscii = PrintAscii.loadAsciiart(player.getFileName());
        asciiArea.setText(avatarAscii);

        JScrollPane asciiScroll = new JScrollPane(asciiArea);
        add(asciiScroll, BorderLayout.WEST);

        // Infos player
        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.Y_AXIS));

        infoPanel.add(new JLabel("Player created!"));
        infoPanel.add(Box.createVerticalStrut(15));

        infoPanel.add(new JLabel("Name: " + player.getDisplayName()));
        infoPanel.add(new JLabel("Life: " + player.getTeam().getTeamLife()));
        infoPanel.add(new JLabel("Team: " + player.getTeam().getTeamName()));
        infoPanel.add(new JLabel("Money: " + player.getTeam().getTeamMoney()));

        infoPanel.add(Box.createVerticalStrut(20));

        JButton inventoryBnt = new JButton("Inventory");
        JButton startGameBtn = new JButton("Start Game");

        // go to inventory
        inventoryBnt.addActionListener(e -> {
            mainGame.removeAll();
            mainGame.setLayout(new BorderLayout());
            mainGame.add(new InventoryPanel(player, mainGame), BorderLayout.CENTER);
            mainGame.revalidate();
            mainGame.repaint();
        });

        startGameBtn.addActionListener(e -> {
            mainGame.removeAll();
            mainGame.setLayout(new BorderLayout());
            mainGame.add(new GamePanel(player, mainGame), BorderLayout.CENTER);
            mainGame.revalidate();
            mainGame.repaint();
        });

        infoPanel.add(inventoryBnt);
        infoPanel.add(startGameBtn);
        add(infoPanel, BorderLayout.CENTER);
    }
}
