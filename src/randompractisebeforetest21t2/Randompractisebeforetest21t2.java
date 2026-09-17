/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package randompractisebeforetest21t2;
import javax.swing.*;
/**
 *
 * @author Contributor
 */
public class Randompractisebeforetest21t2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
   
       String choise ="";
        String words =("");
        String word1=("");
        String word2=("");
        String word3=("");
        String word21=("");
        String word31=("");
       words = JOptionPane.showInputDialog("Enter 3 words of your choise and hit space then enter");
        
       word1 = words.substring(0,words.indexOf(" "));
       word21 = words.substring(words.indexOf(" ") +1 ,words.length());
       word2 = word21.substring(0,word21.indexOf(" "));
       word31 =word21.substring(word21.indexOf(" ") +1 , word21.length());
       word3 = word31.substring(0, word31.indexOf(" "));
        System.out.println(words);
        System.out.println(word1);
        System.out.println(word2);
        System.out.println(word3);
        
       
           
    
   String name = "";
            name = name1(name);
        do {     
            
           choise = JOptionPane.showInputDialog("Enter 1 for music\n Enter 2 for games\n Enter 3 for food \n enter 4 to exit");
            switch (choise) {
                case "1":
                    String menu = JOptionPane.showInputDialog("Enter 1 for rnb \n enter 2 for rock");
                    int rnb = Integer.parseInt(menu);
                    music1(rnb);
                    break;
                   case "2":
                    games();
                    break;
                    case "3":
                    food();
                    break;
                    case "4":
                    
                    break;
                   
                default:
                    System.out.println("Show a valid input");
            }
        } while (!choise.equals("4"));
        
        
        
        
    }
    public static void food(){
        JOptionPane.showMessageDialog(null,"We have chicken \n we have fish \n we have vegtables \n Please call the nearist waiter using the buzzer to order your food!");
    }
    
    public static int games ()
    {
        int randomprise = (int) (Math.random()*90+10);
        
        System.out.println("Your prise number is " + randomprise);
        return randomprise;
    }
    
    public static void music1(int n1)
    {
        
        if (n1 == 1) {
            System.out.println("You chose rnb");
        } else {
            System.out.println("You chose rock");
        }
        
    }
    
    public static String name1 (String s1)
    {
         String name = JOptionPane.showInputDialog("Enter your name and we will encode it.").toUpperCase();
        for (int i = 0; i < name.length(); i++) {
            if (!(name.charAt(i) == 'A' || name.charAt(i)== 'E'|| name.charAt(i)== 'I'|| name.charAt(i)== 'O'|| name.charAt(i)== 'U')) {
                System.out.print(name.charAt(i));
            }
        }
        return name;
    }
    
}
