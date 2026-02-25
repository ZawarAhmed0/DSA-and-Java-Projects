/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.company.cosmetics;

import java.awt.Color;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextArea;
import javax.swing.Icon;
import javax.swing.ImageIcon;
/**
 *
 * @author ahmad
 */
public class Bill extends JFrame {
    JLabel l1;
    
    public static String  str="";
    JTextArea txt = new JTextArea();
    public static JTextArea area2;
    public void initialize()
    {l1 = new JLabel("-------INVOICE-------");
        l1.setFont(new Font("Times New Roman",Font.BOLD,30));
        l1.setForeground(Color.black);
        l1.setBounds(0,0,250,20);
        this.add(l1);
        
        area2=new JTextArea();
        area2.setBounds(0,20,300,400);
        this.add(area2);
        for(String itm: Products.s)
        {
        String str1= "Name:"+Products.s+"\n";
       String str2= "Product ID:"+Products.i+"\n"; 
       
       area2.setText(str1+str2);
       double tax =110.5;
        Products.sum+=tax;
        String price = ""+Products.sum;
         String str3= "TAX :"+tax+"\n"; 
        String str4= "Total Price Inc TAX:  "+Products.sum+"\n"; 
       area2.setText(str1+str2+str3+str4);
        }
        
        
        
//       if(rbtn2.isSelected( ))
//       {
//          str3="Gender:Female\n";
//       }
//       String str4 = "DOB:"+(String)combo1.getSelectedItem()+" "+(String)combo2.getSelectedItem()+" "+(String)combo3.getSelectedItem()+"\n";
//       String str5="Address:"+area1.getText()+"\n\n";
      // String str3="Gender:"
//       String str6=str1+str2+str3+str4+str5;
//       str=str+str6;
       
        
//        l1 = new JLabel(".....INVOICE.....");
//        l1.setFont(new Font("Times New Roman",Font.BOLD,30));
//        l1.setForeground(Color.blue);
//        l1.setBounds(50,10,300,30);
//        this.add(l1);
//        l2 = new JLabel("Product ID.....");
//        l2.setFont(new Font("Times New Roman",Font.BOLD,30));
//        l2.setForeground(Color.blue);
//        l2.setBounds(10,60,300,30);
//        this.add(l2);
//        l3 = new JLabel("Name.....");
//        l3.setFont(new Font("Times New Roman",Font.BOLD,30));
//        l3.setForeground(Color.blue);
//        l3.setBounds(10,120,300,30);
//        this.add(l3);
//        l4 = new JLabel("Price.....");
//        l4.setFont(new Font("Times New Roman",Font.BOLD,30));
//        l4.setForeground(Color.blue);
//        l4.setBounds(10,180,300,30);
//        this.add(l4);
//        
//        l5 = new JLabel("Total Price....");
//        l5.setFont(new Font("Times New Roman",Font.BOLD,30));
//        l5.setForeground(Color.blue);
//        l5.setBounds(10,180,300,30);
//        this.add(l5);
        
    }
}
