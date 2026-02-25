/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.company.cosmetics;
import javax.swing.*;
import java.awt.event.*;
import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
//import java.awt.event.ActionEvent;
//import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.Icon;
import javax.swing.ImageIcon;
/**
 *
 * @author ahmad
 */
public class Products extends JFrame implements ActionListener {
    public static JButton chkLip=new JButton();
    public static JButton chkFoun=new JButton();
    public static JButton chkCon=new JButton();
    public static JButton chkBlush=new JButton();
    public static JButton chkHigh=new JButton();
    public static JButton chkEye=new JButton();
    public static JButton chkOk=new JButton();
    //public static JTextField field1,field2;
    JLabel l1;
    Icon ic = new ImageIcon(this.getClass().getResource("Main.png"));
    JLabel pic= new JLabel(ic);
    
    //public static String s="";
    public static String i="";
   public static ArrayList<String> s = new ArrayList<String>();
    public static double sum =0.0;
     public static Font f=new Font("Times New Roman",Font.PLAIN,20);
    public void initialize(){
        Image icon = new ImageIcon(this.getClass().getResource("Logo.png")).getImage();
            this.setIconImage(icon);
         
        l1 = new JLabel("Choose Your Products");
        l1.setFont(new Font("Times New Roman",Font.BOLD,30));
        l1.setForeground(Color.blue);
        l1.setBounds(75,25,350,30);
        this.add(l1);
        
        
        chkFoun.setText("Foundation");
        chkFoun.setFont(f);
        chkFoun.setBounds(50,120,130,40);
        chkFoun.setBackground(Color.CYAN);
        chkFoun.addActionListener(this);
        this.add(chkFoun);
        
        chkCon.setText("Concealer");
        chkCon.setFont(f);
        chkCon.setBounds(180,120,150,40);
        chkCon.setBackground(Color.CYAN);
        chkCon.addActionListener(this);
        this.add(chkCon);
        
        chkEye.setText("EyeLiner");
        chkEye.setFont(f);
        chkEye.setBounds(330,120,120,40);
        chkEye.setBackground(Color.CYAN);
        chkEye.addActionListener(this);
        this.add(chkEye);
        
        
        chkBlush.setText("Blush");
        chkBlush.setFont(f);
        chkBlush.setBounds(50,200,130,40);
        chkBlush.setBackground(Color.CYAN);
        chkBlush.addActionListener(this);
        this.add(chkBlush);
        
        chkHigh.setText("Highlighter");
        chkHigh.setFont(f);
        chkHigh.setBounds(180,200,150,40);
        chkHigh.setBackground(Color.CYAN);
        chkHigh.addActionListener(this);
        this.add(chkHigh);
        
        chkLip.setText("Lipstick");
        chkLip.setFont(f);
        chkLip.setBounds(330,200,120,40);
        chkLip.setBackground(Color.CYAN);
        chkLip.addActionListener(this);
        this.add(chkLip);
        
        chkOk.setText("Proceed to CheckOut");
        chkOk.setFont(f);
        chkOk.setBounds(150,300,300,40);
        chkOk.setBackground(Color.CYAN);
        chkOk.addActionListener(this);
        this.add(chkOk);
        
        pic.setBounds(0,0,ic.getIconWidth(),ic.getIconHeight());
        this.add(pic);
    }
    @Override
    public void actionPerformed(ActionEvent e) {
         JButton pb=(JButton)e.getSource();
	if(pb==chkFoun)
        {
            s.add(pb.getText());
            s.add("\n");
            i="1abc234";
            FounType obj = new FounType();
            obj.setBounds(100,100,600,400);
        obj.setSize(600,400);
      obj.setTitle("MyFirst Application");
      obj.initialize();
      obj.getContentPane().setBackground(Color.CYAN);
      obj.setLayout(null);
      obj.setVisible(true);
            sum+=4000;
        }
        else if (pb==chkCon){
           s.add(pb.getText());
            i="1abc234";
            sum+=1500;
            
        }
        else if (pb==chkEye){
            s.add(pb.getText());
            i="1abc234";
            sum+=1000;
            
        }
        else if (pb==chkBlush){
            s.add(pb.getText());
            i="1abc234";
            sum+=1800;
            
        }
        else if (pb==chkHigh){
            s.add(pb.getText());
            s.add("\n");
            i="1abc234";
            sum+=2000;
            
        }
        else if(pb==chkLip){
            s.add(pb.getText());
            i="1abc234";
            LipType obj = new LipType();
            obj.setBounds(100,100,600,400);
        obj.setSize(600,400);
      obj.setTitle("MyFirst Application");
      obj.initialize();
      obj.getContentPane().setBackground(Color.CYAN);
      obj.setLayout(null);
      obj.setVisible(true);
            sum+=2500;
        }
        else{
             JOptionPane.showMessageDialog(chkOk,"Are You Sure","..",JOptionPane.INFORMATION_MESSAGE);
                
            dispose();
            Bill obj= new Bill();
            obj.setBounds(400,50,300,400);
        obj.setSize(300,400);
      obj.setTitle("MyFirst Application");
      obj.initialize();
      //obj.getContentPane().setBackground(Color.CYAN);
      obj.setLayout(null);
      obj.setVisible(true);
      obj.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        }
       // throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    
   
}
