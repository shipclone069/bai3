/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package spc.edu;

import static java.time.Clock.system;






/**
 *
 * @author ADMIN
 */
public class bai3 {
    public static void main(String[] args) {
        System.out.println("chuong trinh tinh hieu 2 so");
        scanner sc = new scanner(system.in);
        System.out.println("nhap so a");
        int a = sc.nextint();
        System.out.println("nhap so b");
        int b = sc.nextint();
        int hieu = a - b;
        System.out.println(a+"-"+ b + "=" + hieu);
    
    
    }
}
