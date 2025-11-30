package demoEscapeCastel.listeners;

import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JOptionPane;
import javax.swing.JPanel;

import demoEscapeCastel.panels.NewUserPanel;
import demoEscapeCastel.panels.PlayerInfoPanel;
import demoEscapeCastel.player.Player;
import demoEscapeCastel.player.Team;

public class CreateUserListener implements ActionListener {

    private final NewUserPanel formPanel;
    private final JPanel mainGame;

    public CreateUserListener(NewUserPanel formPanel, JPanel mainGame) {
        this.formPanel = formPanel;
        this.mainGame = mainGame;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // get data from form
        String name = formPanel.getPlayerNameFromField().trim();
        Team team = formPanel.getSelectedTeam();

        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(formPanel, "Please enter a name");
            return;
        }

        Player player = new Player(name, team);
        formPanel.setCreatedPlayer(player);

        // player info
        mainGame.removeAll();
        mainGame.setLayout(new BorderLayout());
        mainGame.add(new PlayerInfoPanel(player, mainGame), BorderLayout.CENTER);
        
        mainGame.revalidate();
        mainGame.repaint();

    }
}
