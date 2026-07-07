import java.util.Scanner;

public class Adventure_Game
{
    public static void main(String args[])
    {
        char ch, ch1;
        
        ch = 'a';
        ch1 = 'Y';

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your name : ");
        String name = sc.nextLine();
        
        while(ch1 == 'Y' || ch1 == 'y')
        {
            for(int i=3;i>0;i--)
            {
                System.out.println("===============================================================================");
                System.out.println("===================WELCOME TO THIS ADVENTURE WORLD=============================");
                System.out.println("You have 3 lives, everytime you die your live will be reduced by one, Best of Luck");
                System.out.println("===============================================================================");
                
                System.out.println("You are just a normal high schooler going home after school praying that this world becomes more interesting......");
                System.out.println("Interesting meansss you have superpowers or 'surper strength' so that no one will bully you ever again!!!!!!!");
                System.out.println("==================================HOURS LATER==============================================");
                System.out.println("At night you felt something weird while sleeping when you opened your eyes you found yourself in a town not familiar to your senses but the town was beautiful");
                System.out.println("Everyone here is too busy to feel that you are an outsider until you go in front of them");
                System.out.println("What will you do?");
                System.out.println("Option A :Cry and scream for help");
                System.out.println("Option B :Move quietly as if you belong to this place to find anyone trustworthy");
                
                ch = sc.next().charAt(0);
                if(ch == 'a' || ch == 'A')
                {
                    System.out.println("Everyone saw you realized you don't belong to this place");
                    System.out.println("You are taken to court");
                    System.out.println("You are executed");
                    System.out.println("DEAD!!!!!!!");
                    System.out.println("=======================================================================");
                    System.out.println("Lives left : "+(i-1));
                    if(i>1)
                    {
                        System.out.println("Game is restarting in 3.........2...........1..........");
                        System.out.println("GO!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
                    }
                    continue;
                }
                else
                {
                    System.out.println(" ");
                    System.out.println("No one has noticed you......");
                    System.out.println("Good job!!");
                    System.out.println("You are safe for now.......");
                    System.out.println("========================================================================");
                    System.out.println("=*=*=*=*=*=*=*=*=*=*==*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=");
                    System.out.println("************************************************************************");
                    System.out.println("========================================================================");
                    System.out.println("Now after walking sometime you saw two ways one leading towards people who looks like police and path leading to forest");
                    System.out.println("What will you do?");
                    System.out.println("Option A : Walk into the forest");
                    System.out.println("Option B : Walk to the police and ask for help");
                    
                    ch = sc.next().charAt(0);
                    if(ch == 'b' || ch == 'B')
                    {
                        System.out.println("Those officers found your clothing and everything weird so they took you to court");
                        System.out.println("You are declared to be an outsider in the court");
                        System.out.println("You have give death sentence");
                        System.out.println("DEAD!!!!!!!");
                        System.out.println("=======================================================================");
                        System.out.println("Lives left : "+(i-1));
                        if(i>1)
                        {
                            System.out.println("Game is restarting in 3.........2...........1..........");
                            System.out.println("GO!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
                        }
                        continue;
                    }
                    else
                    {
                        System.out.println(" ");
                        System.out.println("You have quietly went into the forest.........");
                        System.out.println("Excellent Decision!!!!!!");
                        System.out.println("You are safe for now............");
                        System.out.println("========================================================================");
                        System.out.println("=*=*=*=*=*=*=*=*=*=*==*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=");
                        System.out.println("************************************************************************");
                        System.out.println("========================================================================");
                        System.out.println("After walking deeper in the forest you felt thirsty but then you saw a river of crytal clear water");
                        System.out.println("What will you do?");
                        System.out.println("Option A : Drink water from the river");
                        System.out.println("Option B : Don't Drink water and keep walking controlling the thirst and find an exit");
                        
                        ch = sc.next().charAt(0);
                        
                        if(ch == 'a' || ch == 'A')
                        {
                            System.out.println("Wait!! Oh noooooooo");
                            System.out.println("This is not water you can't......breathe.....");
                            System.out.println("DEAD!!!!!!!");
                            System.out.println("=======================================================================");
                            System.out.println("Lives left : "+(i-1));
                            if(i>1)
                            {
                                System.out.println("Game is restarting in 3.........2...........1..........");
                                System.out.println("GO!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
                            }
                            continue;
                        }
                        else
                        {
                            System.out.println(" ");
                            System.out.println("Amazing Choice!!!!!!!!");
                            System.out.println("You should never drink anything unknown!!!");
                            System.out.println("========================================================================");
                            System.out.println("=*=*=*=*=*=*=*=*=*=*==*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=");
                            System.out.println("************************************************************************");
                            System.out.println("========================================================================");
                            System.out.println("After walking for a while you reached an end you can see two doors there");
                            System.out.println("One is Red door and other is black door both have their own secret destiny");
                            System.out.println("What will you choose?");
                            System.out.println("Enter 'R' for Red door and 'B' for Black door");
                            
                            ch = sc.next().charAt(0);

                            if(ch == 'r' || ch == 'R')
                            {
                                System.out.println("WOOOOOO HOOOOOOOOOO");
                                System.out.println("CONGRATULATIONS!!!!!!!!!!!!!!!!!!!!!!!!!!!"+name);
                                System.out.println("You have just became prince of a magical kingdom named 'Utopia' this place just like you always dreamed");
                                System.out.println("PERFECT!!!!!!!!!");
                                System.out.println("Congratulations for this new life!!");
                                break;
                            }
                            else
                            {
                                System.out.println("You woke up in your bed....");
                                System.out.println("What? was that all a dream....");
                                System.out.println("Just a stupid dream");
                                System.out.println("But it's over now and it's morning!!!!");
                                System.out.println("Let's start day of the same life");
                                System.out.println("Congratulations......");
                                System.out.println("That you at least survived.");
                                break;
                            }
                        }
                    }
                }
            }

            System.out.println("Wanna play this adventure game again?");
            System.out.println("Enter Y if yes or N if no : ");
            ch1 = sc.next().charAt(0);
        }
        
        System.out.println(" ");
        System.out.println("========================================================================");
        System.out.println("=*=*=*=*=*=*=*=*=*=*==*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=");
        System.out.println("************************************************************************");
        System.out.println("========================================================================");
        System.out.println("============================THE END=====================================");

        System.out.println("Thank you very much for playing this adventure game hope you enjoyed this");
        System.out.println("Please rate it out of 10");
        
        int rate = sc.nextInt();
    }
}