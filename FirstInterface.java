import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;


/**
 * secondinterface
 */
public class FirstInterface implements ActionListener{

    JFrame f = new JFrame();
    JButton gameLogo = new JButton();
    JButton play = new JButton("PLAY");
    JPanel gamPanel = new JPanel(null);
    ImageIcon gameImage = new ImageIcon("E:\\Assignments\\Java code\\Tic Tac Toe Game\\Ticgame.png");
    ImageIcon img = new ImageIcon("E:\\Assignments\\Java code\\Tic Tac Toe Game\\tic.png");

    FirstInterface(){

        gameLogo.setBorder(null);
        gameLogo.setBackground(new Color(119, 135, 139));
        gameLogo.setIcon(gameImage);
        gameLogo.setBounds(75,5,180,180);
        gameLogo.setFocusable(false);

        play.setBounds(95, 200, 140, 50);
        play.setFocusable(false);
        play.setBackground(new Color(48, 82, 82));
        play.setFont(new Font("",Font.BOLD,32));
        play.setForeground(new Color(221, 223, 223));
        play.addActionListener(this);

        gamPanel.add(gameLogo);
        gamPanel.add(play);

        gamPanel.setBackground(new Color(119, 135, 139));
        f.add(gamPanel);
        f.setIconImage(img.getImage());
        f.setTitle("TIC TAC TOE");
        f.setResizable(false);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setBounds(450,180,350,300);
        f.setVisible(true);

    }

    public void actionPerformed(ActionEvent e){

        if(e.getSource() == play)
        {
            new AfterFirst();
            f.dispose();
            
        }
    }
}