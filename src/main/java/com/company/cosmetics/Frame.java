/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.company.cosmetics;

/**
 *
 * @author ahmad
 */
import javax.swing.JFrame;
import java.awt.Color;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.Border;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import javax.swing.JButton;
import javax.swing.Icon;
import javax.swing.ImageIcon;

public class Frame extends JFrame implements ActionListener {
 JLabel Icon = new JLabel();
 JLabel lbUName = new JLabel();
 JButton btnRadio=new JButton();
Font f = new Font("Times New Roman",Font.ITALIC+Font.BOLD,20);
public void initialize(){
//    Icon ic = new ImageIcon(this.getClass().getResource("ct.gif"));
//    Icon.setText("Icon Label");
//    Icon.setBounds(20,290,450,400);
//    Icon.setHorizontalAlignment(SwingConstants.RIGHT);
//    Icon.setVerticalTextPosition(SwingConstants.TOP);
//    Icon.setHorizontalTextPosition(SwingConstants.LEFT);
//    Icon.setIcon(ic);
//    Icon.setFont(f);
////    Icon.setOpaque(true);
////    Icon.setBackground(Color.red);
////    Icon.setForeground(Color.WHITE);
//    this.add(Icon);

lbUName.setText("Emans Cosmetics Gallery");
lbUName.setBounds(80,100,250,50);
    lbUName.setFont(f);
    lbUName.setOpaque(true);
    lbUName.setBackground(Color.CYAN);
    lbUName.setForeground(Color.WHITE);
    this.add(lbUName);
    Border b = BorderFactory.createLineBorder(Color.BLUE, 2);
     btnRadio.setText("Next");
        btnRadio.setBounds(50,200,450,100);
        btnRadio.setBorder(BorderFactory.createLineBorder(Color.BLUE,2));
        btnRadio.setFont(f);
        btnRadio.addActionListener(this);
      
        this.add(btnRadio);

}

    @Override
    public void actionPerformed(ActionEvent e) {
        JButton pb=(JButton)e.getSource();
	if(pb==btnRadio)
        {
            dispose();
            Products obj = new Products();
            obj.setBounds(100,100,600,400);
        obj.setSize(600,400);
      obj.setTitle("MyFirst Application");
      obj.initialize();
      obj.getContentPane().setBackground(Color.CYAN);
      obj.setLayout(null);
      obj.setVisible(true);
      obj.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        }
       // throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
