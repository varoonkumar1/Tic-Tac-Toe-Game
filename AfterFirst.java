import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;


/**
 * secondinterface
 */
public class AfterFirst implements ActionListener{

    static String playerOne; 
    static String playerTwo; 
    static String InterChangePlayers;

    JFrame f = new JFrame();
    JButton play = new JButton("PLAY");
    JPanel gamPanel = new JPanel(null);
    JTextField player1 = new JTextField();
    JTextField player2 = new JTextField();
    JLabel p1 = new JLabel("Name of PLayer1 :"); 
    JLabel p2 = new JLabel("Name of Player2 :");
    JButton[] image = new JButton[2]; 
    JLabel p[] = new JLabel[2];
    ImageIcon gameImage = new ImageIcon("E:\\Assignments\\Java code\\Tic Tac Toe Game\\Tic game.png");
    ImageIcon img = new ImageIcon("E:\\Assignments\\Java code\\Tic Tac Toe Game\\tic.png");

    AfterFirst(){
        image[0] = new JButton("");
        image[1] = new JButton("");
        p[0] = new JLabel("Player1");
        p[1] = new JLabel("Player2");

        p1.setBounds(10,15,140,20);
        p1.setFont(new Font("",Font.BOLD,15));
        p1.setForeground(new Color(237, 242, 239));

        player1.setBounds(150,10,260,30);
        player1.setBorder(null);
        player1.setFont(new Font("",Font.PLAIN,18));

        p2.setBounds(10,55,140,20);
        p2.setFont(new Font("",Font.BOLD,15));
        p2.setForeground(new Color(237, 242, 239));

        player2.setBounds(150,50,260,30);
        player2.setBorder(null);
        player2.setFont(new Font("",Font.PLAIN,18));

        image[0].setBounds(40,105,105,105);
        p[0].setBounds(55,210,140,30);
        p[0].setFont(new Font("",Font.BOLD,19));
        p[0].setForeground(new Color(237, 242, 239));
        // p[0].setBackground(null);
        image[0].setIcon(new ImageIcon("E:\\Assignments\\Java code\\Tic Tac Toe Game\\cancel.png"));
        image[0].setBackground(null);

        image[1].setBounds(300,105,105,105);
        p[1].setBounds(315,210,140,30);
        p[1].setFont(new Font("",Font.BOLD,19));
        p[1].setForeground(new Color(237, 242, 239));
        image[1].setIcon(new ImageIcon("E:\\Assignments\\Java code\\Tic Tac Toe Game\\letter-o.png"));
        image[1].setBackground(null);
        
        play.setBounds(150, 250, 140, 50);
        play.setFocusable(false);
        play.setBackground(new Color(48, 82, 82));
        play.setFont(new Font("",Font.BOLD,32));
        play.setForeground(new Color(221, 223, 223));
        play.addActionListener(this);

        
        gamPanel.add(play);
        gamPanel.add(p1);
        gamPanel.add(player1);
        gamPanel.add(p2);
        gamPanel.add(player2);
        gamPanel.add(image[0]);
        gamPanel.add(p[0]);
        gamPanel.add(image[1]);
        gamPanel.add(p[1]);

        gamPanel.setBackground(new Color(119, 135, 139));
        f.add(gamPanel);
        f.setIconImage(img.getImage());
        f.setTitle("TIC TAC TOE");
        f.setResizable(false);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setBounds(450,180,450,350);
        f.setVisible(true);

    }

    public void actionPerformed(ActionEvent e){

        if(e.getSource() == play)
        {
           playerOne = player1.getText();
           playerTwo = player2.getText();

            new maininterface();
            f.dispose();
            
        }
    }
}