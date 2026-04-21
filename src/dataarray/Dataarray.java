/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package dataarray;

/**
 *
 * @author user
 */
public class Dataarray {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        String data[][] = {
            {"ABDUL", "085646668991", "Kediri"},
            {"KUSNO", "085646668992", "Trenggalek"},
            {"PONIRAN", "085646668999", "Bojonegoro"}
        };
        System.out.printf("%-15s %-15s %-15s\n", "NAMA", "ALAMAT", "TELEPON");
        System.out.println("--------------------------------------------------");

        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-15s %-15s %-15s\n", data[i][0], data[i][2], data[i][1]);
        }
    }
    
}
