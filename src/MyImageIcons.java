package org.example;
import javax.swing.*;
import java.awt.*;
import javax.swing.border.EmptyBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

public class MyImageIcons extends JFrame{
    JFrame frame;
    JPanel panel;
    private JTextField searchBar;
    JButton button;
    JTextArea description;
    JPanel cardLayout01, cardLayout02, cardLayout03, cardLayout04, cardLayout05, cardLayout06, cardLayout07, cardLayout08;
    JLabel labeltitle,imagePath;
    ImageIcon icon;

    public MyImageIcons(){
        this.createFrame();
    }

    //method to create frame
    public JFrame createFrame() {
        //setting look and feel
        JFrame.setDefaultLookAndFeelDecorated(true);
        frame = new JFrame("Image Icons");
        frame.setLayout(new BorderLayout());
        frame.setSize(900, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JScrollPane scrollPane = new JScrollPane(this.createPanel());
        frame.add(this.createSearchBar(), BorderLayout.NORTH);
        frame.add(scrollPane, BorderLayout.CENTER);
        frame.setVisible(true);

        return frame;

    }

    public JTextField createSearchBar(){
        //creating search bar
        searchBar = new JTextField("Search...");
        searchBar.setToolTipText("Search items...");
