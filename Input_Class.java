
package ice.task.pkg1.prog;

import javax.swing.JOptionPane;

public class Input_Class {
    public void main(String[] args) {
        
        
         //price declaraion for the system   
         int Burger = 40;
         int Chips = 20;
         int Toasted_Sand = 25;
         int Energy_Drink = 20;
        
        
   
            String Student_Name;
            String Student_Number;
            String User_Input_Food;
            String Quantity;            
            double Price;
            

            
            
            Student_Name = JOptionPane.showInputDialog(null,"What is your full name?");
            Student_Number = JOptionPane.showInputDialog(null,"What is your student number?");
            User_Input_Food = JOptionPane.showInputDialog(null,"What would you like to order?");
            Quantity = JOptionPane.showInputDialog(null,"How many would you like?");
            
            //converting the quantity string to an int so that it can be used in calculations
            int Converted_Quantity = Integer.parseInt(Quantity);
            
            
            
            // if statements to match the users input to the correct price
            if(User_Input_Food.equals("Burger")) {
                Price = Burger;
            }
            else if(User_Input_Food.equals("Chips")) {
                Price = Chips;
                
            }
            else if(User_Input_Food.equals("Toasted Sandwitch")) {
                Price = Toasted_Sand;
            }
            else if(User_Input_Food.equals("Energy Drink")) {
                Price = Energy_Drink;
            }
            else {
                Price = 0;
            }
            
            
            
            //Subtotal calculator
            double sub_total = Price*Converted_Quantity;
            
            //VAT Calculator
            double After_VAT = sub_total*0.15;
            
            //Total Calculator
            double Total = After_VAT+sub_total;
            
            //discount
            double discount = Price*0.18;
        
            if(Converted_Quantity>=3) {
                Price = Price-discount;
            }
            else {
                Price = Price;
            }
            
            
            
            
            //General layout for Output
            System.out.println("----------CAMPUSQUICKSERVE----------");
            System.out.println("Customer:" + Student_Name);
            System.out.println("Stuent Number:" + Student_Number);
            System.out.println("");//blank space
            System.out.println("");//blank space
            System.out.println("Item Ordered:" + User_Input_Food);
            System.out.println("Quantity:" + Quantity);
            System.out.println("Price per item:" + Price);
            System.out.println("");//blank space
            System.out.println("");//blank space
            System.out.println("Subtotal:" + sub_total);
            System.out.println("VAT(15%):" + After_VAT );
            System.out.println("Total:" + Total);
            System.out.println("");//blank space
            System.out.println("");//blank space
            System.out.println("Thank you for your order");
            System.out.println("---------------------------");
            
            
             
        
            
           

    }       
}
        
                
                
                