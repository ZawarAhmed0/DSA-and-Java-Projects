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
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
/**
 *
 * @author ahmad
 */
public class LipType extends JFrame implements ActionListener {
    public JButton chkLip=new JButton();
    public JButton chkFoun=new JButton();
    public JButton chkCon=new JButton();
    public Font f=new Font("Times New Roman",Font.PLAIN,20);
     Icon ic = new ImageIcon(this.getClass().getResource("Lip.png"));
    JLabel pic= new JLabel(ic);
    public void initialize()
    {
        Image icon = new ImageIcon(this.getClass().getResource("Logo.png")).getImage();
            this.setIconImage(icon);
         chkFoun.setText("Pink");
        chkFoun.setFont(f);
        chkFoun.setBounds(50,120,120,40);
        chkFoun.setBackground(Color.CYAN);
        chkFoun.addActionListener(this);
        this.add(chkFoun);
        
        chkCon.setText("Red");
        chkCon.setFont(f);
        chkCon.setBounds(180,120,130,40);
        chkCon.setBackground(Color.CYAN);
        chkCon.addActionListener(this);
        this.add(chkCon);
        
        chkLip.setText("Brown");
        chkLip.setFont(f);
        chkLip.setBounds(310,120,120,40);
        chkLip.setBackground(Color.CYAN);
        chkLip.addActionListener(this);
        this.add(chkLip);
        
         pic.setBounds(0,0,ic.getIconWidth(),ic.getIconHeight());
        this.add(pic);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        JButton pb=(JButton)e.getSource();
        if(pb==chkFoun)
        {
            dispose();
        }
        else if(pb==chkCon)
        {
            dispose();
        }
         else if(pb==chkLip)
        {
            dispose();
        }
        //thr
        //throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
        
}
