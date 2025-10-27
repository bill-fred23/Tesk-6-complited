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
        searchBar.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) {
                filterCards();
            }
            public void removeUpdate(DocumentEvent e) {
                filterCards();
            }
            public void changedUpdate(DocumentEvent e) {
                filterCards();
            }

            private void filterCards() {
                String text = searchBar.getText().toLowerCase();
                cardLayout01.setVisible("280 sl".contains(text));
                cardLayout02.setVisible("190 sl".contains(text));
                cardLayout03.setVisible("300 sl".contains(text));
                cardLayout04.setVisible("350 sl".contains(text));
                cardLayout05.setVisible("1998 500 sl".contains(text));
                cardLayout06.setVisible("500 sl".contains(text));
                cardLayout07.setVisible("sl-r231".contains(text));
                cardLayout08.setVisible("amg sl 63".contains(text));
                panel.revalidate();
                panel.repaint();
            }
        });

        return searchBar;
    }
    public JPanel createPanel(){
        //creating panel
        panel = new JPanel();
        panel.setLayout(new GridLayout(0,4,10,10));
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));

        panel.add(createCardLayoutOne());
        panel.add(createCardLayoutTwo());
        panel.add(createCardLayoutThree());
        panel.add(createCardLayoutFour());
        panel.add(createCardLayoutFive());
        panel.add(createCardLayoutSix());
        panel.add(createCardLayoutSeven());
        panel.add(createCardLayoutEight());

        return panel;
    }

    public JPanel createCardPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.LIGHT_GRAY);
        panel.setPreferredSize(new Dimension(200, 300));
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));
        return panel;
    }
    public JTextArea createDescription(String text) {
        JTextArea desc = new JTextArea();
        desc.setText(text);
        desc.setLineWrap(true);
        desc.setWrapStyleWord(true);
        desc.setEditable(false);
        desc.setOpaque(false);
        return desc;
    }
    public JPanel createSouthPanel(JLabel image, JButton button) {
        JPanel southPanel = new JPanel();
        southPanel.setLayout(new BoxLayout(southPanel, BoxLayout.Y_AXIS));
        southPanel.setBackground(Color.LIGHT_GRAY);
        southPanel.add(image);
        southPanel.add(button);
        return southPanel;
    }