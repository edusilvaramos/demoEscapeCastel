package demoEscapeCastel.panels;

import demoEscapeCastel.gameMap.GameMap;
import demoEscapeCastel.player.Player;
import demoEscapeCastel.App;
import demoEscapeCastel.ascii.PrintAscii;

import javax.swing.*;
import java.awt.*;

public class GamePanel extends JPanel {

    private final Player player;
    private final JPanel mainGame;
    private final GameMap gameMap;

    private JTextArea mapArea;
    private JTextArea logArea;

    public GamePanel(Player player, JPanel mainGame) {
        this.player = player;
        this.mainGame = mainGame;
        this.gameMap = new GameMap(player);
        initUI();
        refreshMap();
    }

    private void initUI() {
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // mapa em ASCII
        mapArea = new JTextArea();
        mapArea.setEditable(false);
        mapArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 14));
        add(new JScrollPane(mapArea), BorderLayout.CENTER);

        logArea = new JTextArea(4, 40);
        logArea.setEditable(false);
        logArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        add(new JScrollPane(logArea), BorderLayout.SOUTH);

        // mov
        JPanel controls = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        JButton upBtn = new JButton("up");
        JButton downBtn = new JButton("down");
        JButton leftBtn = new JButton("left");
        JButton rightBtn = new JButton("right");
        JButton quitBtn = new JButton("Quit");

        gbc.gridx = 1;
        gbc.gridy = 0;
        controls.add(upBtn, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        controls.add(leftBtn, gbc);

        gbc.gridx = 1;
        gbc.gridy = 1;
        controls.add(downBtn, gbc);

        gbc.gridx = 2;
        gbc.gridy = 1;
        controls.add(rightBtn, gbc);

        gbc.gridx = 1;
        gbc.gridy = 2;
        controls.add(quitBtn, gbc);

        add(controls, BorderLayout.EAST);

        // listeners buttons
        upBtn.addActionListener(e -> doMove("z"));
        downBtn.addActionListener(e -> doMove("s"));
        leftBtn.addActionListener(e -> doMove("q"));
        rightBtn.addActionListener(e -> doMove("d"));

        quitBtn.addActionListener(e -> {
            // player info
            mainGame.removeAll();
            mainGame.setLayout(new BorderLayout());
            mainGame.add(new PlayerInfoPanel(player, mainGame), BorderLayout.CENTER);
            mainGame.revalidate();
            mainGame.repaint();
        });
    }

    private void refreshMap() {
        mapArea.setText(gameMap.renderMap());
    }

    private void log(String msg) {
        if (msg == null || msg.isEmpty()) {
            return;
        }
        logArea.append(msg + "\n");
    }

    private void doMove(String move) {
        GameMap.MoveResult res = gameMap.moveOnce(move);
        refreshMap();

        if (res.needBattleChoice) {
            showBattleScreen(res);

            // "Fight
            int choice = JOptionPane.showOptionDialog(
                    this,
                    "Fight or chicken out?",
                    "Enemy encounter",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    new Object[]{"Fight", "Chicken out"},
                    "Fight"
            );

            boolean fightChoice = (choice == JOptionPane.YES_OPTION);
            GameMap.MoveResult battleRes
                    = gameMap.resolveBattle(res.targetRow, res.targetCol, fightChoice);

            refreshMap();
            log(battleRes.message);

            if (battleRes.playerDied) {
                showGameOver(battleRes);

            }
            return;
        }

        log(res.message);

        if (res.playerDied) {
            showGameOver(res);
        } else if (res.reachedExit) {
            showWin(res);
        }
    }

    private void showBattleScreen(GameMap.MoveResult res) {
        if (res.battleAscii == null) {
            return;
        }

        JTextArea area = new JTextArea(res.battleAscii);
        area.setEditable(false);
        area.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 14));

        JScrollPane scroll = new JScrollPane(area);
        scroll.setPreferredSize(new Dimension(600, 400));

        JOptionPane.showMessageDialog(
                this,
                scroll,
                "Battle!",
                JOptionPane.PLAIN_MESSAGE
        );
    }

    private void showGameOver(GameMap.MoveResult res) {
        // ascii
        String ascii = PrintAscii.loadAsciiart("logo/gameOver.txt");

        JTextArea area = new JTextArea(ascii + "\n\nYou died!\n" + res.message);
        area.setEditable(false);
        area.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 14));

        JScrollPane scroll = new JScrollPane(area);
        scroll.setPreferredSize(new Dimension(600, 400));

        // ok = start game 
        JOptionPane.showMessageDialog(
                this,
                scroll,
                "Game Over",
                JOptionPane.PLAIN_MESSAGE
        );
        restartApp();
    }

    private void showWin(GameMap.MoveResult res) {
        // ascii
        String ascii = PrintAscii.loadAsciiart("logo/win.txt");

        JTextArea area = new JTextArea(ascii + "\n\nYou escaped the castle!\n" + res.message);
        area.setEditable(false);
        area.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 14));

        JScrollPane scroll = new JScrollPane(area);
        scroll.setPreferredSize(new Dimension(600, 400));

        JOptionPane.showMessageDialog(
                this,
                scroll,
                "Victory",
                JOptionPane.PLAIN_MESSAGE
        );
        // ok = start game 
        restartApp();
    }

    private void restartApp() {
        Window window = SwingUtilities.getWindowAncestor(this);

        if (window != null) {
            window.dispose();
        }

        App.main(new String[0]);
    }

}
