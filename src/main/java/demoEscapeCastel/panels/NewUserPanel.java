package demoEscapeCastel.panels;

import demoEscapeCastel.player.Player;
import demoEscapeCastel.player.Team;

import javax.swing.*;

import java.awt.*;

public class NewUserPanel extends JPanel {

    private JTextField nameField;
    private JButton createBtn;
    private JComboBox<Team> teamList;

    private Player createdPlayer;

    public NewUserPanel() {
        newPlayerUI();
    }

    private void newPlayerUI() {
        setLayout(new FlowLayout());

        // name
        add(new JLabel("Name:"));
        nameField = new JTextField(15);
        add(nameField);

        // team
        add(new JLabel("Team:"));
        teamList = new JComboBox<>(Team.values());
        add(teamList);

        // botton create player
        createBtn = new JButton("Create player");
        add(createBtn);
    }

    public String getPlayerNameFromField() {
        return nameField.getText();
    }

    public Team getSelectedTeam() {
        return (Team) teamList.getSelectedItem();
    }

    public Player getCreatedPlayer() {
        return createdPlayer;
    }

    public void setCreatedPlayer(Player createdPlayer) {
        this.createdPlayer = createdPlayer;
    }

    public JButton getCreateBtn() {
        return createBtn;
    }
}
