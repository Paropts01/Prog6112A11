package bunny.momento;

import java.util.ArrayList;
import java.util.Scanner;



public class BunnyMomento 
{
     private static ArrayList<RegisteredUser> users = new ArrayList<>();
    private static Scanner input = new Scanner(System.in);
    private static RegisteredUser currentUser = null;

    public static void main(String[] args) 
    {
          Scanner input = new Scanner(System.in);
         
          
        System.out.print("Welcome to BunnyMomento\n");
        System.out.print("BunnyMomento is here to assist you to remember your schedule\n Please log in or sign-up\n");
        
        
        String choice;
        
        while(true)
        {
            
            System.out.print("1. login\n");
            System.out.print("2. sign-up\n");
            System.out.print("3. Exit\n");
            System.out.print("Choose an option: \n");
            choice = input.nextLine();
            
            
            switch(choice)
            {
                case "1" : login();
                break;
                
                case "2" : SignUp();
                break;
                
                case "3" : System.out.print("Goodbye");
                return;
                
                default : System.out.print("Invaid option, please try again");
                
            }
                        
                         }
        }
        
      
    private static void SignUp()
    {
        System.out.print("Enter new username : \n");
        String username = input.nextLine();
        System.out.print("Enter new password :" );
        String password = input.nextLine();
        
        users.add(new RegisteredUser(username, password));
        System.out.print("Account created successfully \n");
                
        
    }
    
  private static void login()
  {
      
      System.out.print("Enter username: \n");
      String username = input.nextLine();
      System.out.print("Enter password: \n");
      String password = input.nextLine();
      
      for (RegisteredUser u : users)
      {
          if(u.getUsername().equals(username)&& u.checkPassword(password))
          {
              currentUser = u;
              System.out.print("login succesfull! Welcome " + username);
              userMenu();
              return;
          }
      }
      
      System.out.print("Invalid username or password." );
  }
  
  
  private static void userMenu() {
        while (true) {
            System.out.println("\nBunny Momento Menu\n");
            System.out.println("1. Add Schedule");
            System.out.println("2. View Schedules");
            System.out.println("3. Check Reminders");
            System.out.println("4. Logout");
            System.out.print("Choose an option: ");
            int choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter activity: \n");
                    String activity = input.nextLine();
                    System.out.print("Enter time (HH:MM): \n");
                    String time = input.nextLine();
                    currentUser.addSchedule(activity, time);
                    System.out.println("Schedule added.");
                }
                case 2 -> currentUser.viewSchedules();
                case 3 -> currentUser.checkReminders();
                case 4 -> {
                    System.out.println("Logged out.");
                    currentUser = null;
                    return;
                }
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
  }
  
  
  
  
  
  
  
  
 }
    

