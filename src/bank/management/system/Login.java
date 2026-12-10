
package bank.management.system;

import javax.swing.*;
import java.awt.*;

public class Login extends JFrame{

    Login(){

        setTitle("Automated Teller Machine");

        setLayout(null);
        ImageIcon i1 = new ImageIcon("src/bank/icons/logo.jpg");
        Image i2 = i1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);

        JLabel label = new JLabel(i3);
        label.setBounds(30, 20, 100, 100);
        add(label);

        JLabel text = new JLabel("Welcome to ATM");
        text.setFont(new Font("Osward", Font.BOLD, 38));
        text.setBounds(200, 40, 500, 50);
        add(text);

        getContentPane().setBackground(Color.WHITE);

        setSize(600, 500);
        setVisible(true);
        setLocation(450, 200);

    }
        

    public static void main(String args[]){
        new Login();

    }
}