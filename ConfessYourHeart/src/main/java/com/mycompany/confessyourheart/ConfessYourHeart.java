/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.confessyourheart;

/**
 *
 * @author Admin
 */
import javax.swing.*;
import java.util.*;
import java.io.*;
import java.util.logging.Level;
import java.util.logging.Logger;
public class ConfessYourHeart {

    public static void main(String[] args) 
    {
        try
        {
            PrintWriter print = new PrintWriter (new FileWriter ("Love Letter.txt"));
            String confess = JOptionPane.showInputDialog("Write the things what you love about your crush ;)");
            while(!confess.equalsIgnoreCase("nothing"))
                {
                    print.println(confess);
                    confess = JOptionPane.showInputDialog("Write what you love about your crush ;)");
                }
            print.close();
            
        } 
        catch (IOException x) 
        {
             System.out.println("Error occured: " + x);

        }
        System.out.println("Hello World!");
    }
}
