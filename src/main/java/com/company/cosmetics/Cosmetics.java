/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */

package com.company.cosmetics;

import java.awt.Color;
import javax.swing.JFrame;
import javax.swing.Icon;
import javax.swing.ImageIcon;
/**
 *
 * @author ahmad
 */
public class Cosmetics {

    public static void main(String[] args) {
//        System.out.println("Hello World!");
//        Products obj = new Products();

        Opening obj = new Opening();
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
}
