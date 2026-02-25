/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.company.cosmetics;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
//import javax.swing.Icon;
//import javax.swing.ImageIcon;
/**
 *
 * @author ahmad
 */
public class Opening extends JFrame implements ActionListener {
    JLabel l1,l2;
     public static JButton chkOk=new JButton();
   // Icon ic = new ImageIcon(this.getClass().getResource("Open.png"));
   // JLabel pic= new JLabel(ic);
    public void initialize()
    {
        
       // Image icon = new ImageIcon(this.getClass().getResource("Logo.png")).getImage();
      //      this.setIconImage(icon);
        l1 = new JLabel("Welcome to Eiman's Cosmetics");
        l1.setFont(new Font("Times New Roman",Font.BOLD,30));
        l1.setForeground(Color.black);
        l1.setBounds(75,25,400,30);
        this.add(l1);
        l2 = new JLabel("Gallery");
        l2.setFont(new Font("Times New Roman",Font.BOLD,30));
        l2.setForeground(Color.black);
        l2.setBounds(210,60,100,35);
        this.add(l2);
        
        chkOk.setText("Proceed");
        //chkOk.setFont(f);
        chkOk.setBounds(150,300,200,40);
        chkOk.setBackground(Color.CYAN);
        chkOk.addActionListener(this);
        this.add(chkOk);
        
       // pic.setBounds(0,0,ic.getIconWidth(),ic.getIconHeight());
      //  this.add(pic);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
          JButton pb=(JButton)e.getSource();
	if(pb==chkOk)
        {
            dispose();
           Products obj = new Products();
        obj.setBounds(100,100,300,400);
        obj.setSize(600,400);
      obj.setTitle("MyFirst Application");
      obj.initialize();
      obj.setResizable(false);
      obj.getContentPane().setBackground(Color.CYAN);
      obj.setLayout(null);
      obj.setVisible(true);
      obj.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        }
        //throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
