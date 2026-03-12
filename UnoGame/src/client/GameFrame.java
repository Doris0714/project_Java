package client;

import javax.swing.*;
import java.awt.*;

public class GameFrame extends JFrame{

    public GameFrame(){

        setTitle("UNO GAME");

        setSize(900,600);

        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        JLabel table = new JLabel("UNO TABLE",SwingConstants.CENTER);

        table.setFont(new Font("Arial",Font.BOLD,40));

        add(table,BorderLayout.CENTER);

    }

}