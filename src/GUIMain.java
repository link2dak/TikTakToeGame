import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.Dimension;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.Color;

import javax.swing.*;

public class GUIMain extends JFrame implements ActionListener{
    JButton button1a, button1b, button1c, button2a, button2b, button2c, button3a, button3b, button3c, resetButton;
    JPanel XOButtonPanel, resetPanel, titlePanel, winPanel;
    JLabel title, winLabel;
    Game ticTacTracker = new Game();
    int[][] ticTacMatrix = new int[3][3];
    int player = 1;


    public static void main(String[] args) {

        GUIMain frame = new GUIMain();
        frame.setSize(new Dimension(700,700));
        frame.setLayout(new BorderLayout());
        frame.createGUI();
        frame.setVisible(true);
    }
    public void disableButtons(){
        button1a.setEnabled(false);
        button1b.setEnabled(false);
        button1c.setEnabled(false);
        button2a.setEnabled(false);
        button2b.setEnabled(false);
        button2c.setEnabled(false);
        button3a.setEnabled(false);
        button3b.setEnabled(false);
        button3c.setEnabled(false);
    }
    public void enableButtons(){
        button1a.setEnabled(true);
        button1b.setEnabled(true);
        button1c.setEnabled(true);
        button2a.setEnabled(true);
        button2b.setEnabled(true);
        button2c.setEnabled(true);
        button3a.setEnabled(true);
        button3b.setEnabled(true);
        button3c.setEnabled(true);
    }
    public void buttonFONT(String shape, JButton button, Color color){
        button.setFont(new Font("Ariel", Font.PLAIN, 200));
        button.setText(shape);
        button.setForeground(color);
    }
    public void usedButton(JButton button){
        button.setBackground(Color.lightGray);
    }
    public void unUsedButton(JButton button){
        button.setBackground(null);
    }
    public void createGUI(){
        winTitle();
        title();
        resetButton();
        xOButtons();
        registerButtons();
    }
    public void winTitle(){
        winPanel = new JPanel();
        winLabel = new JLabel("");
        winPanel.add(winLabel);
        getContentPane().add(winPanel, BorderLayout.CENTER);
    }


    public void title(){
        titlePanel = new JPanel();
        title = new JLabel("This is a game of tic tac toe, to play, click a box for where you want to place your first move");
        titlePanel.add(title);
        getContentPane().add(titlePanel, BorderLayout.NORTH);

    }
    public void xOButtons(){
        XOButtonPanel = new JPanel();
        XOButtonPanel.setLayout(new GridLayout(3,3));
        button1a = new JButton();
        button1b = new JButton();
        button1c = new JButton();
        button2a = new JButton();
        button2b = new JButton();
        button2c = new JButton();
        button3a = new JButton();
        button3b = new JButton();
        button3c = new JButton();
        XOButtonPanel.add(button1a);
        XOButtonPanel.add(button1b);
        XOButtonPanel.add(button1c);
        XOButtonPanel.add(button2a);
        XOButtonPanel.add(button2b);
        XOButtonPanel.add(button2c);
        XOButtonPanel.add(button3a);
        XOButtonPanel.add(button3b);
        XOButtonPanel.add(button3c);
        getContentPane().add(XOButtonPanel, BorderLayout.CENTER);

    }
    public void resetButton(){
        resetPanel = new JPanel();
        resetButton = new JButton("Reset");
        resetPanel.add(resetButton);
        getContentPane().add(resetPanel, BorderLayout.SOUTH);
    }
    public void registerButtons(){
        button1a.addActionListener(this);
        button1b.addActionListener(this);
        button1c.addActionListener(this);
        button2a.addActionListener(this);
        button2b.addActionListener(this);
        button2c.addActionListener(this);
        button3a.addActionListener(this);
        button3b.addActionListener(this);
        button3c.addActionListener(this);
        resetButton.addActionListener(this);
    }


    //checks what the input is and changes the button accordingly
    private void makeActionOnButton(int x, int y, JButton button){
        if(ticTacTracker.checkForPlayer(player) == 1) {
            if (ticTacTracker.checkForInput(x, y)) {
                title.setText("It is O's turn");
                ticTacTracker.playerInput(1, x, y);
                usedButton(button);
                buttonFONT("X", button, Color.blue);
                button.setEnabled(false);
                UIManager.put("Button.disabledText", Color.blue); // match player color
                }
            else{player = 0;}
        }
        else if(ticTacTracker.checkForPlayer(player) == 2) {
            if (ticTacTracker.checkForInput(x, y)) {
                title.setText("It is X's turn");
                ticTacTracker.playerInput(2, x, y);
                usedButton(button);
                buttonFONT("O", button, Color.red);
                button.setEnabled(false);
                UIManager.put("Button.disabledText", Color.red); // match player color
            }
//            else{player = 1;}
        }

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        ticTacTracker.insertMatrix(ticTacMatrix);

        if(e.getSource()==button1a){
            makeActionOnButton(0,0,button1a);
        }
        if(e.getSource()==button1b){
            makeActionOnButton(0,1,button1b);
        }
        if(e.getSource()==button1c){
            makeActionOnButton(0,2,button1c);
        }
        if(e.getSource()==button2a){
            makeActionOnButton(1,0,button2a);
        }
        if(e.getSource()==button2b){
            makeActionOnButton(1,1,button2b);
        }
        if(e.getSource()==button2c){
            makeActionOnButton(1,2,button2c);
        }
        if(e.getSource()==button3a){
            makeActionOnButton(2,0,button3a);
        }
        if(e.getSource()==button3b){
            makeActionOnButton(2,1,button3b);
        }
        if(e.getSource()==button3c){
            makeActionOnButton(2,2,button3c);
        }

        //checks for reset button click
        if(e.getSource()==resetButton){
            title.setForeground(Color.black);
            title.setText("This is a game of tic tac toe, to play click a box for where you want to place your circle square");
            ticTacTracker.resetGame();
            player = 1;
            buttonFONT("",button1a, Color.black);
            buttonFONT("",button1b, Color.black);
            buttonFONT("",button1c, Color.black);
            buttonFONT("",button2a, Color.black);
            buttonFONT("",button2b, Color.black);
            buttonFONT("",button2c, Color.black);
            buttonFONT("",button3a, Color.black);
            buttonFONT("",button3b, Color.black);
            buttonFONT("",button3c, Color.black);

            unUsedButton(button1a);
            unUsedButton(button1b);
            unUsedButton(button1c);
            unUsedButton(button2a);
            unUsedButton(button2b);
            unUsedButton(button2c);
            unUsedButton(button3a);
            unUsedButton(button3b);
            unUsedButton(button3c);
            enableButtons();
        }

        //checking for win
        if(ticTacTracker.checkWin(2)){
            title.setText("player 2 wins the match click restart to refresh the game");
            title.setForeground(Color.red);
            UIManager.put("Button.disabledText", Color.red);
            repaint();
        }
        else if(ticTacTracker.checkWin(1)){
            title.setText("player 1 wins the match click restart to refresh the game");
            disableButtons();
            title.setForeground(Color.blue);
            UIManager.put("Button.disabledText", Color.blue);
            repaint();

        }
//        checking for cat-draw
        else if(ticTacTracker.checkForTie()){
            disableButtons();
            UIManager.put("Button.disabledText", Color.gray);
            repaint();
            title.setText("Cat-draw, press reset button to play again");
        }
        player++;

    }

}
