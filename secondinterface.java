import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowEvent;
import javax.swing.*;
/**
 * secondinterface
 */
class secondinterface implements ActionListener{

    JFrame f = new JFrame();
    JTextField Winner = new JTextField();
    JButton Winnerlogo = new JButton();
    JButton playAgain = new JButton("PLAY AGAIN");
    JButton exitGame = new JButton("EXIT GAME");
    JPanel gamPanel = new JPanel(null);
    JLabel Score[] = new JLabel[2];
    JTextField scores[] = new JTextField[2];
    ImageIcon img = new ImageIcon("E:\\Assignments\\Java code\\Tic Tac Toe Game\\tic.png");

    secondinterface(ImageIcon logo){
      
        Winner.setBounds(85,10,310,30);
        Winner.setBorder(BorderFactory.createEmptyBorder());
        Winner.setBackground(new Color(119, 135, 139));
        Winner.setFont(new Font("Fira Code",Font.ITALIC,26));
        Winner.setForeground(new Color(221, 223, 223));
        Winner.setEditable(false);
        Winner.setFocusable(false);

        Score[0] = new JLabel(AfterFirst.playerOne);
        Score[0].setBounds(10,40,120,50);
        Score[0].setFont(new Font("",Font.BOLD,24));
        Score[0].setLayout(new GridLayout());
        scores[0] = new JTextField();
        scores[0].setBounds(170, 50, 30, 30);
        scores[0].setFocusable(false);
        scores[0].setFont(new Font("", Font.BOLD, 17));
        scores[0].setEditable(false);
        scores[0].setBorder(null);

        Score[1] = new JLabel(AfterFirst.playerTwo);
        Score[1].setBounds(230,40,120,50);
        Score[1].setFont(new Font("",Font.BOLD,24));
        scores[1] = new JTextField();
        scores[1].setBounds(400, 50, 30, 30);
        scores[1].setFocusable(false);
        scores[1].setFont(new Font("", Font.BOLD, 17));
        scores[1].setEditable(false);
        scores[1].setBorder(null);
        
        Winnerlogo.setBorder(null);
        Winnerlogo.setBackground(new Color(119, 135, 139));
        Winnerlogo.setIcon(logo);
        Winnerlogo.setBounds(153,110,120,120);
        Winnerlogo.setFocusable(false);

        playAgain.setBounds(40, 250, 140, 50);
        playAgain.setFocusable(false);
        playAgain.setBorder(null);
        playAgain.setBackground(new Color(48, 82, 82));
        playAgain.setForeground(new Color(221, 223, 223));
        playAgain.setFont(new Font("",Font.BOLD,17));
        playAgain.addActionListener(this);

        exitGame.setBounds(260, 250, 140, 50);
        exitGame.setFocusable(false);
        exitGame.setBorder(null);
        exitGame.setBackground(new Color(48, 82, 82));
        exitGame.setForeground(new Color(221, 223, 223));
        exitGame.setFont(new Font("",Font.BOLD,17));
        exitGame.addActionListener(this);

        gamPanel.add(Winner);
        gamPanel.add(Winnerlogo);
        gamPanel.add(playAgain);
        gamPanel.add(exitGame);
        gamPanel.add(scores[0]);
        gamPanel.add(Score[0]);
        gamPanel.add(scores[1]);
        gamPanel.add(Score[1]);

          
        if(logo == maininterface.X)
        {
            Main.score1++;
            maininterface.isPlayerX = false;
            Winner.setText("WINNER IS "+AfterFirst.playerOne);
            scores[0].setText("  " +String.valueOf(Main.score1));
            scores[1].setText("  "+String.valueOf(Main.score2));
        }
        else if(logo == maininterface.O)
        {
            Main.score2++;
            maininterface.isPlayerX = true;
            Winner.setText("WINNER IS "+AfterFirst.playerTwo);
            scores[1].setText("  "+String.valueOf(Main.score2));
            scores[0].setText("  "+String.valueOf(Main.score1));
        }
        else if(logo.equals(maininterface.img))
        {
            Winner.setText("THE GAME IS TIE");
            scores[0].setText("  "+String.valueOf(Main.score1));
            scores[1].setText("  "+String.valueOf(Main.score2));
        }

        gamPanel.setBackground(new Color(119, 135, 139));
        f.add(gamPanel);
        f.setIconImage(img.getImage());
        f.setTitle("TIC TAC TOE");
        f.setResizable(false);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setBounds(450,180,450,350);
        f.setVisible(true);

    }

    public void actionPerformed(ActionEvent e)
    {
        if(e.getSource() == playAgain)
        {
            // maininterface.isPlayerX= !(maininterface.isPlayerX);
            // AfterFirst.InterChangePlayers = AfterFirst.playerOne;
            // AfterFirst.playerOne = AfterFirst.playerTwo;
            // AfterFirst.playerTwo = AfterFirst.InterChangePlayers;
            new maininterface();
            f.dispose();
        }
        else if(e.getSource() == exitGame)
        {
            f.dispose();
        }
        
    }


}