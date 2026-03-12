package client;

import javax.swing.*;

public class LoginFrame extends JFrame {

    public LoginFrame(){

        setTitle("UNO Login");

        setSize(400,300);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(null);

        JLabel lb = new JLabel("UNO LOGIN");
        lb.setBounds(150,40,100,30);

        JButton btn = new JButton("LOGIN");
        btn.setBounds(150,120,100,40);

        add(lb);
        add(btn);

        btn.addActionListener(e -> {

            JOptionPane.showMessageDialog(this,"Connected!");

        });

    }

}