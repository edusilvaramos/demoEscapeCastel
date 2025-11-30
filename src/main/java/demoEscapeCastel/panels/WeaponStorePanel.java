package demoEscapeCastel.panels;

import demoEscapeCastel.ascii.PrintAscii;
import demoEscapeCastel.player.Player;
import demoEscapeCastel.weapon.Weapon;
import demoEscapeCastel.weapon.WeaponStore;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class WeaponStorePanel extends JPanel {

    private final Player player;
    private final JPanel mainGame;
    private final WeaponStore store;

    public WeaponStorePanel(Player player, JPanel mainGame) {
        this.player = player;
        this.mainGame = mainGame;
        this.store = new WeaponStore();
        initUI();
    }

    private void initUI() {
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel title = new JLabel("Weapon Store - Money: " + player.getTeam().getTeamMoney());
        add(title, BorderLayout.NORTH);

        JPanel listPanel = new JPanel();
        listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));

        List<Weapon> stock = store.getStockWeapons();
        
        int i = 1;
        for (Weapon w : store.getStockWeapons()) {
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

            // button to buy
            JButton buyButton = new JButton("Buy");
            buyButton.setAlignmentX(Component.LEFT_ALIGNMENT);
            buyButton.addActionListener(e -> {
                boolean success = store.buyWeapon(w.getId(), player);
                if (!success) {
                    JOptionPane.showMessageDialog(
                            this,
                            "You don't have enough gold!",
                            "Cannot buy",
                            JOptionPane.WARNING_MESSAGE
                    );
                } else {
                    JOptionPane.showMessageDialog(
                            this,
                            "You bought " + w.getName() + "!",
                            "Success",
                            JOptionPane.INFORMATION_MESSAGE
                    );

                    // go back to inventory
                    mainGame.removeAll();
                    mainGame.setLayout(new BorderLayout());
                    mainGame.add(new InventoryPanel(player, mainGame), BorderLayout.CENTER);
                    mainGame.revalidate();
                    mainGame.repaint();
                }
            });

            weaponPanel.add(asciiScroll);
            weaponPanel.add(Box.createVerticalStrut(5));
            weaponPanel.add(info);
            weaponPanel.add(Box.createVerticalStrut(5));
            weaponPanel.add(buyButton);

            weaponPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 260));

            listPanel.add(weaponPanel);
            listPanel.add(Box.createVerticalStrut(10));
        }

        JScrollPane scroll = new JScrollPane(listPanel);
        add(scroll, BorderLayout.CENTER);

        JButton backButton = new JButton("Back to inventory");
        backButton.addActionListener(e -> {
            mainGame.removeAll();
            mainGame.setLayout(new BorderLayout());
            mainGame.add(new InventoryPanel(player, mainGame), BorderLayout.CENTER);
            mainGame.revalidate();
            mainGame.repaint();
        });

        JPanel bottom = new JPanel();
        bottom.add(backButton);
        add(bottom, BorderLayout.SOUTH);
    }
}
