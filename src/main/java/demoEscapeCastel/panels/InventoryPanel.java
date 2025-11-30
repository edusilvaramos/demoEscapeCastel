package demoEscapeCastel.panels;

import demoEscapeCastel.ascii.PrintAscii;
import demoEscapeCastel.player.Inventory;
import demoEscapeCastel.player.Player;
import demoEscapeCastel.weapon.Weapon;

import javax.swing.*;
import java.awt.*;

public class InventoryPanel extends JPanel {

    private final Player player;
    private final JPanel mainGame;

    public InventoryPanel(Player player, JPanel mainGame) {
        this.player = player;
        this.mainGame = mainGame;
        initUI();
    }

    private void initUI() {
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel title = new JLabel("Inventory of " + player.getName());
        add(title, BorderLayout.NORTH);

        Inventory inv = player.getInventory();

        // if inventory is empty
        if (inv.viewWeapons().isEmpty()) {
            JLabel msg = new JLabel("Inventory is empty.");
            msg.setHorizontalAlignment(SwingConstants.CENTER);
            add(msg, BorderLayout.CENTER);

            JButton goShop = new JButton("Buy a weapon");
            goShop.addActionListener(e -> openShop());

            JPanel bottom = new JPanel();
            bottom.add(goShop);
            add(bottom, BorderLayout.SOUTH);
            return;
        }

        JPanel listPanel = new JPanel();
        listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));

        int i = 1;
        for (Weapon w : inv.viewWeapons()) {
            JPanel weaponPanel = new JPanel();
            weaponPanel.setLayout(new BoxLayout(weaponPanel, BoxLayout.Y_AXIS));
            weaponPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

            JTextArea asciiArea = new JTextArea(PrintAscii.loadAsciiart(w.resourcePath()));
            asciiArea.setEditable(false);
            asciiArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 18));
            asciiArea.setRows(8);

            JScrollPane asciiScroll = new JScrollPane(asciiArea);
            asciiScroll.setPreferredSize(new Dimension(250, 160));

            asciiScroll.setAlignmentX(Component.LEFT_ALIGNMENT);

            JLabel info = new JLabel(String.format(
                    "%d) %s - Damage: %d - Price: %d",
                    i++, w.getName(), w.getDamage(), w.getPrice()
            ));
            info.setAlignmentX(Component.LEFT_ALIGNMENT);

            weaponPanel.add(asciiScroll);
            weaponPanel.add(Box.createVerticalStrut(5));
            weaponPanel.add(info);
            weaponPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 220));

            listPanel.add(weaponPanel);
            listPanel.add(Box.createVerticalStrut(10));
        }

        JScrollPane scroll = new JScrollPane(listPanel);
        add(scroll, BorderLayout.CENTER);

        JPanel bottom = new JPanel();

        JButton backBtn = new JButton("Back");
        backBtn.addActionListener(e -> {
            mainGame.removeAll();
            mainGame.setLayout(new BorderLayout());
            mainGame.add(new PlayerInfoPanel(player, mainGame), BorderLayout.CENTER);
            mainGame.revalidate();
            mainGame.repaint();
        });

        JButton goShop = new JButton("Go to weapon shop");
        goShop.addActionListener(e -> openShop());

        bottom.add(backBtn);
        bottom.add(goShop);

        add(bottom, BorderLayout.SOUTH);
    }

    private void openShop() {
        mainGame.removeAll();
        mainGame.setLayout(new BorderLayout());
        mainGame.add(new WeaponStorePanel(player, mainGame), BorderLayout.CENTER);
        mainGame.revalidate();
        mainGame.repaint();
    }
}
