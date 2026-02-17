// Erik Lehmann, Compinf 0401 section 1200 Assignment 1
import java.util.*;

public class assignment1 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        String ispurchase; // checks if the user is making a purchase, ends program if not
        String riddleAnswer = "towel"; // answer to the riddle
        String userAnswer = null; // user answer to the riddle
        int discApplied = 0; // checks discount
        int shopSelect = 0; // Used for user inputs while shopping
        int totalcost = 0; //total cost of all items
        int caps = 0; // number of caps in cart
        int pipes = 0; // number of pipes in cart
        int books = 0; //number of books in cart
        int abooks = 0; // number of autographed books in cart
        int shopnum = 0; //the int that gets sent into the shopping methods
        int ch1 = 0; //Variables for calculating total cost
        int ch2 = 0;
        int ch3 = 0;
        int ch4 = 0;
        int total = 0; //total cost of all items
        int hascheckedout = 0; //breaks shoping loop if checkout is complete (i just used an int since booleans were weird with if statements
        String currency = null; //string that hold the checkount currency
        int checkoutval = 0; //int that holds the total value of the checkout
        int checkoutint = 0; //the integer that holds the checkout input
        int rem = 0; //checkout remainder
        int opay = 0; //overpay value
        int epounds = 0; //pound change
        int eshills = 0; //shillings change
        int epence = 0; //pence change
while(true) //overall loop that holds the main process, allowing for multiple shoppers
{
        System.out.println("Welcome to the completely legitamate Sherlock Holmes Shoppe!");
        while(true) // loop that checks if a purchase is being made
        {
        System.out.println("Would you like to make a purchase? (y/n)");
        ispurchase = scanner.nextLine();
        
        if(ispurchase.equals("y"))
        {
            System.out.println("yes");
            break; //breaks out of the loop to continue down the program

        }
        else if(ispurchase.equals("n"))
        {
            System.out.println("have a good day!");
            System.exit(0); //exits program if the user doesnt shop
        }
        else
        {
            System.out.println("Invalid input, please input y/n");
        }
    }
        prices(); //calls a method that holds the price list
        System.out.println("If you can solve this riddle, you will recieve a discount!");
        System.out.println("What gets wet while drying?");
        userAnswer = scanner.nextLine();
        if (userAnswer.equalsIgnoreCase(riddleAnswer) || userAnswer.equalsIgnoreCase("a "+riddleAnswer)) //the riddle answer should count despite capitals or starting with a
        {
         System.out.println("Congratulations! You are correct, the discount will be applied");
         discPrices(); //prints the discounted prices
         discApplied = 1; //sets the discount to applied (1)
        }
        else
        {
            System.out.println("Unfortunately, that is incorrect. Try again next time!");
            discApplied = 0; //keeps the discount on unapplied
        }
        while(true) //This holds the primary shopping loop
        {
            shopprint(); // function that has the input options
            shopSelect = scanner.nextInt(); scanner.nextLine(); // checks input for shop
            switch(shopSelect) 
            {
                case 1: // for cases 1 through 3, it increments the variable of the item by the scanner int
                 System.out.println("Here is your current order");
                 System.out.println(caps + " Deerstalker Caps");
                 System.out.println("How many caps would you like to purchase for 480 pence each?");
                 caps += scanner.nextInt();
                 break;
                 

                case 2:
                 System.out.println("Here is your current order");
                 System.out.println(pipes + " Genuine Sherlock Holmes Pipes");
                 if(discApplied==1)
                 {System.out.print("How many pipes would you like for 168 pence each? Every 4 pipes are combined into a bag for 648 pence");}
                 if(discApplied==0)
                 {System.out.print( "How many pipes would you like for 192 pence each? Every 4 pipes are combined into a bag for 720 pence");}
                 pipes += scanner.nextInt();
                 break;
                case 3:
                  System.out.println("Here is your current order");
                  System.out.println(books + " Sherlock Holmes books and "+abooks+ " Autographed Sherlock Holmes Books");
                  System.out.println("How many Sherlock Holmes books would you like for 480 pence each");
                  books += scanner.nextInt();
                 if(discApplied == 1)
                 {System.out.print("How many autographed books would you like for 540 pence each");}
                 if(discApplied == 0)
                 {System.out.print("How many autographed books would you like for 600 pence each");}
                 abooks += scanner.nextInt();
                 break;

                  

                case 4: // prints the price list
                if(discApplied == 1)
                {discPrices();}
                if(discApplied == 0)
                {prices();}
                break;
 
                case 5: // ch1 through ch4 are the values from the methods that calculate prices
                System.out.println("Here is your current subtotal");
                ch1 = cprice(caps); //calls the caps method
                System.out.println( caps + " Deerstalker Caps at 360 pence each: " +ch1);
                ch2 = pprice(pipes,discApplied); //calls the pipes method
                if(discApplied == 1) // contains both pipes and autographed books discounts
                {
                    System.out.println(pipes + " Pipes at 168 pence each with every 4 pipes being combined into a bag worth 648 pence each: " + ch2);
                ch3 = bprice(books); //calls the books method
                    System.out.println(books + " Sherlock Holmes books at 480 pence each: " + ch3);
                ch4 = abprice(abooks,discApplied); //calls the autographed books method with the discount applied
                    System.out.println(abooks + " Autographed Sherlock Holmes books at 540 pence each: " + ch4 );
                }
                if(discApplied == 0)
                {
                    System.out.println(pipes + " Pipes at pence each with every 4 pipes being combined into a bag worth 720 pence each: " + ch2);
                shopnum = bprice(books); //calls the books method
                    System.out.println(books + " Sherlock Holmes books at 480 pence each: " + ch3);
                shopnum = abprice(abooks,discApplied); //calls the books method with the discoutn not applied
                    System.out.println(abooks + " Autographed Sherlock Holmes books at 600 pence each: " + ch4);
                 }
                 total = ch1 + ch2 + ch3 + ch4; //calculates total by adding all price results together
                 System.out.println("--------------------------------------------");
                 System.out.println("Your current subtotal is " + total + " pence");
                 break;

            

                

                case 6:
                System.out.println("You have elected to check out!");
                System.out.println("Here is your bill");
                ch1 = cprice(caps);
                if (caps > 0){ // doesnt print if there are not any items in cart
                System.out.println( caps + " Deerstalker Caps at 360 pence each: " +ch1);
                }
                ch2 = pprice(pipes,discApplied);
                
                
                if(discApplied == 1) //holds all the items that can be discounted (and books since it is in the middle)
                {
                if (pipes > 0)
                    {System.out.print(pipes + " Pipes at 168 pence each with every 4 pipes being combined into a bag worth 648 pence each: " + ch2);}
                ch3 = bprice(books);
                if (books > 0)
                    {System.out.println(books + " Sherlock Holmes books at 480 pence each: " + ch3);}
                ch4 = abprice(abooks,discApplied);
                if (abooks > 0)
                    {System.out.println(abooks + " Autographed Sherlock Holmes books at 540 pence each: " + ch4 );}
                }
                if(discApplied == 0) //holds all the items that cannot be discounted
                {
                 if (pipes > 0)
                    {System.out.print(pipes + " Pipes at 192 pence each with every 4 pipes being combined into a bag worth 720 pence each: " + ch2);}
                shopnum = bprice(books);
                if (books > 0)
                    {System.out.println(books + " Sherlock Holmes books at 480 pence each: " + ch3);}
                shopnum = abprice(abooks,discApplied);
                if (abooks > 0)
                    {System.out.println(abooks + " Autographed Sherlock Holmes books at 600 pence each: " + ch4);}
                 }
                
                 total = ch1 + ch2 + ch3 + ch4; //adds all the values from the methods together
                 System.out.println("Your bill is " + total + " pence");
                 if(discApplied == 1)
                 {double disc = total; //converts the discount to a double temporarily for convienence
                  double discval = 0; //variable that holds the value of the discount  
                  discval = disc * .05; // takes 5% of the value to set the discount
                  disc = disc - discval; //calculates the discounted value
                  total = (int)disc; //converts the discount back into an integer
                  System.out.println("With the discount applied, your updated bill is " + total + " pence");
                }
                 System.out.println("Please input a payment amount(as an integer), a space, and then input a currency as Pounds, Shillings, or Pence");
                 System.out.println("You may continue to input funds until sufficient funds are obtained");
                 System.out.println("Recall the currency exchange");
                 System.out.println("        12 pence = 1 shilling");
                 System.out.println("        240 pence = 20 shillings = 1 pound");
                 while(total > checkoutval) //loops until the customer has paid more then the checkout value
                 {
                 checkoutint = scanner.nextInt();
                 currency = scanner.nextLine(); // both scanners can pick up the input from the same line
                 System.out.println("Payment > "+checkoutint+ " " + currency); 
                if(currency.contains("Pounds"))
                {
                    checkoutint *= 240; //converts the currency into pence
                    checkoutval += checkoutint; //updates the checkout counter
                    rem = total - checkoutval; //finds the remainder
                    System.out.println("You have added " + checkoutint + " pence to your total");
                    System.out.println("You have paid "+checkoutval+ " out of "+total+" pence");
                    if(rem > 0) //only prints if there is still a remainder
                    {System.out.println("You still owe "+rem+" pence");}
                }
                else if(currency.contains("Pence"))
                {
                    checkoutval += checkoutint; //no conversion since it is already in pence
                    rem = total - checkoutval;
                    System.out.println("You have added " + checkoutint + " pence to your total");
                    System.out.println("You have paid "+checkoutval+ " out of "+total+" pence");
                    if(rem > 0)
                    {System.out.println("You still owe "+rem+" pence");}
                    
                }
                else if(currency.contains("Shillings"))
                {
                    checkoutint *= 12; //converts shillings to pence
                    checkoutval += checkoutint;
                    rem = total - checkoutval;
                    System.out.println("You have added " + checkoutint + " pence to your total");
                    System.out.println("You have paid "+checkoutval+ " out of "+total+" pence");
                    if(rem > 0)
                    {System.out.println("You still owe "+rem+" pence");}
                }
                else
                {System.out.println("Invalid currency");}
                 }
                 opay = checkoutval - total;
                 if(opay > 0) // opay is the amount of change required
                 {
                    System.out.println("You have overpaid by " + opay + " pence");
                    System.out.println("Here is your change:");
                    epounds = opay/240; //calculates change in pounds
                    opay %= 240; //calculates change that cannot be in pounds
                    eshills = opay/12; //calculates change in shillings
                    opay %= 12; //calculates change that cannot be in shillings
                    epence = opay; //remainder of change is paid in pence
                    if(epounds > 0)
                    {System.out.println("    "+epounds+" pounds");}
                    if(eshills > 0)
                    {System.out.println("    "+eshills+" shillings");}
                    if(epence > 0)
                    {System.out.println("    "+epence+" pence");}
                   
                 }
                 System.out.println("Thank you for shopping at the completely legitimate Sherlock Holmes Shoppe!"); 

                 
                 hascheckedout = 1; //updates the checkout value
                 break; //breaks shopping loop and goes back to beginning
                






            }
            if(hascheckedout == 1) // triggers if the customer has checked out
            {   discApplied = 0; //resets the riddle discount
                break; //breaks shopping loop, going back to introduction
            }
            





        }
        //System.out.println("Test message");
    }

        
    }
        
        

    
    public static void shopprint() //Prints the list while in shopping
    {
        System.out.println("Please choose an option:");
        System.out.println("     1) Add Deerstalker Caps to cart                ");
        System.out.println("     2) Add Genuine S.H. Pipes to cart              ");
        System.out.println("     3) Add S.H. Books to cart                      ");
        System.out.println("     4) View Price list                             ");
        System.out.println("     5) View current subtotal                       ");  
        System.out.println("     6) Move to check out                           "); 
    }
    public static void prices() // Method that prints the prices (mostly just to save space in the main method)
    {
        System.out.println("Here are your prices:");
        System.out.println("     Deerstalker Caps                360 pence");
        System.out.println("     Genuine S.H. Pipes(one)         192 pence");
        System.out.println("     Genuine S.H. Pipes(box of four) 720 pence");
        System.out.println("     S.H. Books(regular)             480 pence");
        System.out.println("     S.H. Books(autographed)         600 Pence");                  
        
    }
    public static void discPrices() // Method that prints the discounted prices (also mostly just to save space in the main method)
    {
        System.out.println("Here are your discounted prices:");
        System.out.println("     Deerstalker Caps                360 pence");
        System.out.println("     Genuine S.H. Pipes(one)         168 pence");
        System.out.println("     Genuine S.H. Pipes(box of four) 648 pence");
        System.out.println("     S.H. Books(regular)             480 pence");
        System.out.println("     S.H. Books(autographed)         540 Pence");
        System.out.println("As well as a further 5% discount on your total(rounded to the nearest pence)");       
    }
    public static int cprice(int caps) // calculates the total cost of all caps
    {
        if (caps < 1) //returns 0 if there are 0 or less items
        {return 0;}
        int price = 0;
        price = caps *= 360;
        return price;
    }
    public static int pprice(int pipes, int discApplied) //calculates price of all pipes
    {
        if(pipes < 1) // returns 0 if there are 0 or less items
        {return 0;}
        int price = 0;
        int bmod = 0;
        bmod = pipes % 4; // mods by 4 to account for boxes
        if(discApplied == 1) // calculating with discount
        {
            price = (pipes/4) *648; //price of all boxes
            price += bmod * 168; //price of leftover
        }
        if(discApplied == 0) // calculating without discount
        {
            price = (pipes/4) *720;
            price += bmod * 192;
        }

        return price;

    }

    public static int bprice(int books) //calculates the cost of all regular books
    {
        if(books < 1) //returns 0 are there are 0 or less items
        {return 0;}
    
        int price = 0;
        price = books *= 480;
        return price;
    }
    public static int abprice(int abooks, int discApplied) //calculates the cost of all autographed books
    {
        if (abooks < 1) //returns price as 0 if there are 0 or negative books
        { return 0;}
        int price = 0;
        if(discApplied == 1) // checks if discount is applied
     { price = abooks *540; }
        if(discApplied == 0)
     { price = abooks *600;}
     return price;
    }

}
