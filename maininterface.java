import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * gui
 */
public class maininterface implements ActionListener{
    public JFrame GameFrame;
    public JButton[] TicButtons = new JButton[9]; 
    public JButton[] FuncButtons = new JButton[3];
    public JLabel[] Gamelabels = new JLabel[3];
    public JTextField GameMenu = new JTextField();
    public JTextField GameTxt = new JTextField();
    public JPanel TicTacPanel = new JPanel();
    public Font myFont = new Font(null,Font.PLAIN,24);

    static ImageIcon O = new ImageIcon("E:\\Assignments\\Java code\\Tic Tac Toe Game\\letter-o.png");
    static ImageIcon X = new ImageIcon("E:\\Assignments\\Java code\\Tic Tac Toe Game\\cancel.png");
    static ImageIcon img = new ImageIcon("E:\\Assignments\\Java code\\Tic Tac Toe Game\\tic.png");
    ImageIcon XO = null;
    static boolean isPlayerX = true;
    boolean gotWinner = false;
    byte gotTie = 0;
    
    maininterface(){
        GameFrame = new JFrame();
        GameFrame.setLayout(null);
        TicTacPanel.setLayout(new GridLayout(3,3,3,3));

        // Buttons naming
        FuncButtons[0] = new JButton("HOME");
        //FuncButtons[1] = new JButton("Undo");
        //FuncButtons[2] = new JButton("Redo");

        // panel adjustments
        

        for(int i=0;i<9;i++)
        {
            TicButtons[i] = new JButton("");
            TicTacPanel.add(TicButtons[i]);
            TicButtons[i].setFocusable(false);
            TicButtons[i].setFont(new Font(null,Font.PLAIN,24));   
            TicButtons[i].addActionListener(this);   
            TicButtons[i].setBorder(null);
            TicButtons[i].setBackground(new Color(48, 82, 82));
        }
    
        
        //for(int i=0;i<3;i++)
        //{
        
            GameFrame.add(FuncButtons[0]);
            FuncButtons[0].setFocusable(false);
        //}

        FuncButtons[0].setBackground(new Color(48, 82, 82));
        FuncButtons[0].setForeground(new Color(221, 223, 223));
        FuncButtons[0].setBorder(null);
        FuncButtons[0].setBounds(95,10,80,30);
        FuncButtons[0].addActionListener(this);
        //FuncButtons[1].setBounds(190,10,80,30);
        //FuncButtons[2].setBounds(285,10,80,30);

        GameFrame.add(GameMenu);
        GameTxt.setBounds(95,60,400,50);
        GameTxt.setEditable(false);
        GameTxt.setFocusable(false);
        GameTxt.setText(AfterFirst.playerOne + " VS " + AfterFirst.playerTwo);
        GameTxt.setForeground(new Color(221, 223, 223));
        GameTxt.setBackground(new Color(119, 135, 139));
        GameTxt.setFont(new Font("Consolas",Font.PLAIN,26));
        GameTxt.setBorder(null);

        GameFrame.add(GameTxt);
        GameMenu.setBounds(95,530,400,50);
        GameMenu.setEditable(false);
        GameMenu.setFocusable(false);
        GameMenu.setText("null");
        GameMenu.setForeground(new Color(221, 223, 223));
        GameMenu.setBackground(new Color(119, 135, 139));
        GameMenu.setFont(new Font("Consolas",Font.PLAIN,26));
        GameMenu.setBorder(null);

        GameFrame.add(TicTacPanel);
        TicTacPanel.setBounds(95,120,400,400);
        TicTacPanel.setBackground(new Color(119, 135, 139));


        GameFrame.add(TicTacPanel);
        GameFrame.setIconImage(img.getImage());
        GameFrame.setTitle("TIC TAC TOE");
        GameFrame.setResizable(false);
        GameFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        GameFrame.setBounds(320, 10, 600, 650);
        GameFrame.getContentPane().setBackground(new Color(119, 135, 139));
        GameFrame.setVisible(true);
        
        if(isPlayerX)
        {
            GameMenu.setText(" TURN OF " + AfterFirst.playerOne);
        }
        else
        {
            GameMenu.setText(" TURN OF " + AfterFirst.playerTwo);
        }
        
    }
    
    
    //////////////////////////////////////////////////ACTIONS////////////////////////////////////

    @Override
    public void actionPerformed(ActionEvent e){

        JButton clickButton = (JButton)e.getSource();

        //putting X or O
        if(isPlayerX)
        {
            XO = null;
            XO = X;
        }
        else
        {
            XO = null;
            XO = O;
        }

        if(clickButton.getIcon() == null)
        {
            for (int i = 0; i < 9; i++) {
                
                if(clickButton == TicButtons[i])
                {
                    TicButtons[i].setIcon(XO);
                    isPlayerX = !isPlayerX;
                }
            }
           
            // logic of winner
            int j=0; 
            for(int i=0;i<3;i++)
            {
                gotTie +=1;
                if(i == 0)
                    j=0;
                if(TicButtons[0+j].getIcon() == XO && TicButtons[2+j].getIcon() == XO && TicButtons[1+j].getIcon() == XO)
                {
                    if(isPlayerX){
                        gotWinner = true;
                        break;
                    } 
                    else
                    {
                        gotWinner = true;
                        break;
                    }
                }

                if(TicButtons[0+i].getIcon() == XO && TicButtons[3+i].getIcon() == XO && TicButtons[6+i].getIcon() == XO)
                {
                    if(isPlayerX){
                        gotWinner = true;
                        break;
                    } 
                    else
                    {
                        gotWinner = true;
                        break;
                    }
                }
                j+=3;
            }
            

            if(TicButtons[0].getIcon() == XO && TicButtons[4].getIcon() == XO && TicButtons[8].getIcon() == XO)
            {
                if(isPlayerX){
                    gotWinner = true;
                } 
                else
                {
                    gotWinner = true;
                }
            }

            if(TicButtons[2].getIcon() == XO && TicButtons[4].getIcon() == XO && TicButtons[6].getIcon() == XO)
            {
                if(isPlayerX){
                    gotWinner = true;
                } 
                else
                {
                    gotWinner = true;
                }        
            }

            if(gotWinner == true)
            {
                secondinterface second = new secondinterface(XO);
                GameFrame.dispose();
            }
            else if(gotTie == 27)
            {
                new secondinterface(img);
                GameFrame.dispose();
            }

            if(isPlayerX)
            {
                GameMenu.setText(" TURN OF " + AfterFirst.playerOne);
            }
            else
            {
                GameMenu.setText(" TURN OF " + AfterFirst.playerTwo);
            }
        }   
        if(e.getSource() == FuncButtons[0])
        {   
           FirstInterface first = new FirstInterface();
            GameFrame.dispose();
        }  
        
         
    }
}