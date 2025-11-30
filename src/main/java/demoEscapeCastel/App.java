package demoEscapeCastel;

import java.awt.BorderLayout;

import javax.swing.JFrame;
import javax.swing.JPanel;

import demoEscapeCastel.listeners.CreateUserListener;
import demoEscapeCastel.panels.NewUserPanel;
import demoEscapeCastel.panels.PlayerInfoPanel;
import demoEscapeCastel.player.Player;
import demoEscapeCastel.panels.StartPanel;


public class App {

    public static void main(String[] args) {
        JFrame window = new JFrame("Escape Game");
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setSize(1000, 700);

        // default container
        JPanel mainGame = new JPanel();
        // layout manager
        mainGame.setLayout(new BorderLayout());

        StartPanel startPanel = new StartPanel();
        mainGame.add(startPanel, BorderLayout.CENTER);
        startPanel.getStartButton().addActionListener(e -> {
            NewUserPanel newPlayerPanel = new NewUserPanel();

            mainGame.removeAll();
            mainGame.add(newPlayerPanel, BorderLayout.CENTER);

            // new player
            newPlayerPanel.getCreateBtn()
                    .addActionListener(new CreateUserListener(newPlayerPanel, mainGame));

            mainGame.revalidate();
            mainGame.repaint();
        });

        window.add(mainGame);
        window.setVisible(true);
    }
}
