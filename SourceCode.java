import java.util.*;
public class Train
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        String Destination = "" , card ="";
        int Aseat = 0 , Cseat = 0 , nseat = 0;
        char choice ='\0'; 
        double Cost =0.0 , amount =0.0 , GST =0.0 , Totalamt =0.0 , Aamt =0.0 , Camt = 0.0 , CAdult = 0.0 , CChild =0.0;
        System.out.println("            Welcome to IRCTC Train eticket Reservation!!!            ");
        System.out.println("                Hope You Enjoy Your Travel!!!                        ");
        System.out.println();

        String name;
        do
        {
            System.out.println("Enter your Name: ");
            name = sc.nextLine().trim();

            if (name.isEmpty())
                System.out.println("Invalid input! Name cannot be empty.");

        } while (name.isEmpty());

        String phno;
        do
        {
            System.out.println("Enter your Phone Number: ");
            phno = sc.next();

            if (!phno.matches("[0-9]{10}"))
                System.out.println("Invalid input! Phone number must contain exactly 10 digits.");

        } while (!phno.matches("[0-9]{10}"));

        int age;
        do
        {
            System.out.println("Enter your age: ");
            age = sc.nextInt();

            if (age <= 0)
                System.out.println("Invalid input! Age must be greater than zero.");

        } while (age <= 0);

        System.out.println("Ahmedabad ");
        System.out.println("Kolkata   ");
        System.out.println("Delhi     ");
        System.out.println("Coimbatore");
        System.out.println("Mysore    ");
        String dest;

        do
        {
            System.out.println("Enter your Destination: ");
            dest = sc.next().trim().toUpperCase();

            if (!dest.equals("AHMEDABAD") && !dest.equals("KOLKATA") &&
                !dest.equals("DELHI") && !dest.equals("COIMBATORE") &&
                !dest.equals("MYSORE"))
            {
                System.out.println("Invalid destination! Please enter a valid destination.");
            }

        } while (!dest.equals("AHMEDABAD") && !dest.equals("KOLKATA") &&
                !dest.equals("DELHI") && !dest.equals("COIMBATORE") &&
                !dest.equals("MYSORE"));
        

        switch(dest)
        {
            case "AHMEDABAD":
                Destination = "Ahmedabad";
                System.out.println("        Welcome to Howrah Express !!!");
                System.out.println("Cost Of travel: ");
                System.out.println("1 Adult = 2830.0 ");
                System.out.println("1 Child = 1455.0 ");
                CAdult = 2830.0;
                CChild = 1455.0;                
                
                System.out.println();
                do
                {
                    do
                    {
                        System.out.println("Enter the number of seat for Adult: ");
                        Aseat = sc.nextInt();

                        if (Aseat < 0)
                        System.out.println("Invalid input! Seat number cannot be negative.");

                    } while (Aseat < 0);

                    do
                    {
                        System.out.println("Enter the number of seat for Child: ");
                        Cseat = sc.nextInt();

                        if (Cseat < 0)
                        System.out.println("Invalid input! Seat number cannot be negative.");

                    } while (Cseat < 0);

                    nseat = Aseat + Cseat;

                    if (nseat == 0)
                        System.out.println("Invalid booking! You must book at least one seat.");

                } while (nseat == 0);

                Aamt = CAdult * Aseat;
                Camt = CChild * Cseat;

                System.out.println("Cost of " + Aseat + " Seat(Adult) : " + Aamt);
                System.out.println("Cost of " + Cseat + " Seat(Child) : " + Camt);
                System.out.println("Total number of seats: " + nseat);
                 
                amount = Aamt + Camt;
                GST = (amount*10)/100;
                Totalamt = amount+GST;
                
                do
                {
                    System.out.println("Payment mode only card");
                    System.out.println("Enter Credit or Debit:");
                    card = sc.next().trim();

                    if (!card.equalsIgnoreCase("Credit") &&
                        !card.equalsIgnoreCase("Debit") &&
                        !card.equalsIgnoreCase("Credit Card") &&
                        !card.equalsIgnoreCase("Debit Card"))
                    {
                        System.out.println("Invalid payment mode! Please enter Credit Card or Debit Card.");
                    }

                } while (!card.equalsIgnoreCase("Credit") &&
                        !card.equalsIgnoreCase("Debit") &&
                        !card.equalsIgnoreCase("Credit Card") &&
                        !card.equalsIgnoreCase("Debit Card"));

                System.out.println();
                
                System.out.println("Congratulations! You  Have Successfully Booked your ticket !!!");
                System.out.println();
                System.out.println("                                My Trip                              ");
                System.out.println("       Howrah Express     ");
                System.out.println("Train No. : 12833  ");
                System.out.println("Name     :"+name);
                System.out.println("Age      :"+age);
                System.out.println("Phone no :"+phno);
                System.out.println();
                System.out.println("Destination :"+Destination);
                System.out.println("Date        : 2.2.24");
                System.out.println("Time        : 12:15 AM  - 13:30 PM");
                System.out.println("Seat        : Lower berth (17A)");
                System.out.println("Duration    : 37 hrs 15 mins (3 Days)");
                System.out.println();
                System.out.println("        My Receipt");
                System.out.println("Mode of card         :"+card);
                System.out.println("No. of seat          :"+nseat);
                System.out.println("Trip Assured Fee     :"+amount);
                System.out.println("GST                  :"+GST);
                System.out.println("Total Booking Amount :"+Totalamt);
                System.out.println();
                
                System.out.println("            Enjoy Your Trip In Howrah Express !!! ");
                System.out.println("        Thank You For Booking in IRCTC eticket !!! ");
                System.out.println("                        Visit Again !!! ");
                
                break;
                
            case "KOLKATA":
                Destination = "Kolkata";
                System.out.println("        Welcome to Coromandel Express !!!");
                System.out.println("Cost Of travel: ");
                System.out.println("1 Adult = 2520.0 ");
                System.out.println("1 Child = 2320.0 ");
                CAdult = 2520.0;
                CChild = 2320.0;                
                
                System.out.println();
                do
                {
                    do
                    {
                        System.out.println("Enter the number of seat for Adult: ");
                        Aseat = sc.nextInt();

                        if (Aseat < 0)
                        System.out.println("Invalid input! Seat number cannot be negative.");

                    } while (Aseat < 0);

                    do
                    {
                        System.out.println("Enter the number of seat for Child: ");
                        Cseat = sc.nextInt();

                        if (Cseat < 0)
                        System.out.println("Invalid input! Seat number cannot be negative.");

                    } while (Cseat < 0);

                    nseat = Aseat + Cseat;

                    if (nseat == 0)
                        System.out.println("Invalid booking! You must book at least one seat.");

                } while (nseat == 0);

                Aamt = CAdult * Aseat;
                Camt = CChild * Cseat;

                System.out.println("Cost of " + Aseat + " Seat(Adult) : " + Aamt);
                System.out.println("Cost of " + Cseat + " Seat(Child) : " + Camt);
                System.out.println("Total number of seats: " + nseat);
                 
                amount = Aamt + Camt;
                GST = (amount*15)/100;
                Totalamt = amount+GST;
                
                do
                {
                    System.out.println("Payment mode only card");
                    System.out.println("Enter Credit or Debit:");
                    card = sc.next().trim();

                    if (!card.equalsIgnoreCase("Credit") &&
                        !card.equalsIgnoreCase("Debit") &&
                        !card.equalsIgnoreCase("Credit Card") &&
                        !card.equalsIgnoreCase("Debit Card"))
                    {
                        System.out.println("Invalid payment mode! Please enter Credit Card or Debit Card.");
                    }

                } while (!card.equalsIgnoreCase("Credit") &&
                        !card.equalsIgnoreCase("Debit") &&
                        !card.equalsIgnoreCase("Credit Card") &&
                        !card.equalsIgnoreCase("Debit Card"));

                System.out.println();
                
                System.out.println("Congratulations! You  Have Successfully Booked your ticket !!!");
                System.out.println();
                System.out.println("                                My Trip                              ");
                System.out.println("       Coromandel Express     ");
                System.out.println("Train No. : 12841  ");
                System.out.println("Name     :"+name);
                System.out.println("Age      :"+age);
                System.out.println("Phone no :"+phno);
                System.out.println();
                System.out.println("Destination :"+Destination);
                System.out.println("Date        : 30.1.24");
                System.out.println("Time        : 12:00 AM  - 17:15 PM");
                System.out.println("Seat        : Upper berth (30A)");
                System.out.println("Duration    : 17 hrs 15 mins (2 Days)");
                System.out.println();
                System.out.println("        My Receipt");
                System.out.println("Mode of card         :"+card);
                System.out.println("No. of seat          :"+nseat);
                System.out.println("Trip Assured Fee     :"+amount);
                System.out.println("GST                  :"+GST);
                System.out.println("Total Booking Amount :"+Totalamt);
                System.out.println();
                
                System.out.println("            Enjoy Your Trip In Coromandel Express !!! ");
                System.out.println("        Thank You For Booking in IRCTC eticket !!! ");
                System.out.println("                        Visit Again !!! ");
                
                break;
                
            case "DELHI":
                Destination = "Delhi";
                System.out.println("        Welcome to Duronto Express !!!");
                System.out.println("Cost Of travel: ");
                System.out.println("1 Adult = 3120.0 ");
                System.out.println("1 Child = 2500.0 ");
                CAdult = 3120.0;
                CChild = 2500.0;
                
                System.out.println();
                do
                {
                    do
                    {
                        System.out.println("Enter the number of seat for Adult: ");
                        Aseat = sc.nextInt();

                        if (Aseat < 0)
                        System.out.println("Invalid input! Seat number cannot be negative.");

                    } while (Aseat < 0);

                    do
                    {
                        System.out.println("Enter the number of seat for Child: ");
                        Cseat = sc.nextInt();

                        if (Cseat < 0)
                        System.out.println("Invalid input! Seat number cannot be negative.");

                    } while (Cseat < 0);

                    nseat = Aseat + Cseat;

                    if (nseat == 0)
                        System.out.println("Invalid booking! You must book at least one seat.");

                } while (nseat == 0);

                Aamt = CAdult * Aseat;
                Camt = CChild * Cseat;

                System.out.println("Cost of " + Aseat + " Seat(Adult) : " + Aamt);
                System.out.println("Cost of " + Cseat + " Seat(Child) : " + Camt);
                System.out.println("Total number of seats: " + nseat);
                
                amount = Aamt + Camt;
                GST = (amount*12)/100;
                Totalamt = amount+GST;
                
                do
                {
                    System.out.println("Payment mode only card");
                    System.out.println("Enter Credit or Debit:");
                    card = sc.next().trim();

                    if (!card.equalsIgnoreCase("Credit") &&
                        !card.equalsIgnoreCase("Debit") &&
                        !card.equalsIgnoreCase("Credit Card") &&
                        !card.equalsIgnoreCase("Debit Card"))
                    {
                        System.out.println("Invalid payment mode! Please enter Credit Card or Debit Card.");
                    }

                } while (!card.equalsIgnoreCase("Credit") &&
                        !card.equalsIgnoreCase("Debit") &&
                        !card.equalsIgnoreCase("Credit Card") &&
                        !card.equalsIgnoreCase("Debit Card"));

                System.out.println();
                
                System.out.println("Congratulations! You  Have Successfully Booked your ticket !!!");
                System.out.println();
                System.out.println("                                My Trip                              ");
                System.out.println("       Duronto Express     ");
                System.out.println("Train No. : 12270  ");
                System.out.println("Name     :"+name);
                System.out.println("Age      :"+age);
                System.out.println("Phone no :"+phno);
                System.out.println();
                System.out.println("Destination :"+Destination);
                System.out.println("Date        : 4.1.24");
                System.out.println("Time        : 6:40 AM  - 22:35 PM");
                System.out.println("Seat        : Middle berth (1A)");
                System.out.println("Duration    : 27 hrs 55 mins (2 Days)");
                System.out.println();
                System.out.println("        My Receipt");
                System.out.println("Mode of card         :"+card);
                System.out.println("No. of seat          :"+nseat);
                System.out.println("Trip Assured Fee     :"+amount);
                System.out.println("GST                  :"+GST);
                System.out.println("Total Booking Amount :"+Totalamt);
                System.out.println();
                
                System.out.println("            Enjoy Your Trip In Duronto Express !!! ");
                System.out.println("        Thank You For Booking in IRCTC eticket !!! ");
                System.out.println("                        Visit Again !!! ");
                
                break;
                
            case "COIMBATORE":
                Destination = "Coimbatore";
                System.out.println("       Welcome to Chennai Express !!!");
                System.out.println("Cost Of travel: ");
                System.out.println("1 Adult = 2220.0 ");
                System.out.println("1 Child = 2110.0 ");
                CAdult = 2220.0;
                CChild = 2110.0;                
                
                System.out.println();
                do
                {
                    do
                    {
                        System.out.println("Enter the number of seat for Adult: ");
                        Aseat = sc.nextInt();

                        if (Aseat < 0)
                        System.out.println("Invalid input! Seat number cannot be negative.");

                    } while (Aseat < 0);

                    do
                    {
                        System.out.println("Enter the number of seat for Child: ");
                        Cseat = sc.nextInt();

                        if (Cseat < 0)
                        System.out.println("Invalid input! Seat number cannot be negative.");

                    } while (Cseat < 0);

                    nseat = Aseat + Cseat;

                    if (nseat == 0)
                        System.out.println("Invalid booking! You must book at least one seat.");

                } while (nseat == 0);

                Aamt = CAdult * Aseat;
                Camt = CChild * Cseat;

                System.out.println("Cost of " + Aseat + " Seat(Adult) : " + Aamt);
                System.out.println("Cost of " + Cseat + " Seat(Child) : " + Camt);
                System.out.println("Total number of seats: " + nseat);
                 
                amount = Aamt + Camt;
                GST = (amount*16)/100;
                Totalamt = amount+GST;
                
                do
                {
                    System.out.println("Payment mode only card");
                    System.out.println("Enter Credit or Debit:");
                    card = sc.next().trim();

                    if (!card.equalsIgnoreCase("Credit") &&
                        !card.equalsIgnoreCase("Debit") &&
                        !card.equalsIgnoreCase("Credit Card") &&
                        !card.equalsIgnoreCase("Debit Card"))
                    {
                        System.out.println("Invalid payment mode! Please enter Credit Card or Debit Card.");
                    }

                } while (!card.equalsIgnoreCase("Credit") &&
                        !card.equalsIgnoreCase("Debit") &&
                        !card.equalsIgnoreCase("Credit Card") &&
                        !card.equalsIgnoreCase("Debit Card"));

                System.out.println();
                
                System.out.println("Congratulations! You  Have Successfully Booked your ticket !!!");
                System.out.println();
                System.out.println("                                My Trip                              ");
                System.out.println("       Chennai Express     ");
                System.out.println("Train No. : 12163  ");
                System.out.println("Name     :"+name);
                System.out.println("Age      :"+age);
                System.out.println("Phone no :"+phno);
                System.out.println();
                System.out.println("Destination :"+Destination);
                System.out.println("Date        : 14.1.24");
                System.out.println("Time        : 20:30 PM  - 19:45 PM");
                System.out.println("Seat        : Upper berth (17A)");
                System.out.println("Duration    : 23 hrs 15 mins (2 Days)");
                System.out.println();
                System.out.println("        My Receipt");
                System.out.println("Mode of card         :"+card);
                System.out.println("No. of seat          :"+nseat);
                System.out.println("Trip Assured Fee     :"+amount);
                System.out.println("GST                  :"+GST);
                System.out.println("Total Booking Amount :"+Totalamt);
                System.out.println();
                
                System.out.println("            Enjoy Your Trip In Chennai Express !!! ");
                System.out.println("        Thank You For Booking in IRCTC eticket !!! ");
                System.out.println("                        Visit Again !!! ");
                
                break;    
            
            case "MYSORE":
                Destination = "Mysore";
                System.out.println("       Welcome to Kaveri Express !!!");
                System.out.println("Cost Of travel: ");
                System.out.println("1 Adult = 1885.0 ");
                System.out.println("1 Child = 1165.0 ");
                CAdult = 1885.0;
                CChild = 1165.0;
                
                System.out.println();
                do
                {
                    do
                    {
                        System.out.println("Enter the number of seat for Adult: ");
                        Aseat = sc.nextInt();

                        if (Aseat < 0)
                        System.out.println("Invalid input! Seat number cannot be negative.");

                    } while (Aseat < 0);

                    do
                    {
                        System.out.println("Enter the number of seat for Child: ");
                        Cseat = sc.nextInt();

                        if (Cseat < 0)
                        System.out.println("Invalid input! Seat number cannot be negative.");

                    } while (Cseat < 0);

                    nseat = Aseat + Cseat;

                    if (nseat == 0)
                        System.out.println("Invalid booking! You must book at least one seat.");

                } while (nseat == 0);

                Aamt = CAdult * Aseat;
                Camt = CChild * Cseat;

                System.out.println("Cost of " + Aseat + " Seat(Adult) : " + Aamt);
                System.out.println("Cost of " + Cseat + " Seat(Child) : " + Camt);
                System.out.println("Total number of seats: " + nseat);
                
                
                amount = Aamt + Camt;
                GST = (amount*13)/100;
                Totalamt = amount+GST;
                
                do
                {
                    System.out.println("Payment mode only card");
                    System.out.println("Enter Credit or Debit:");
                    card = sc.next().trim();

                    if (!card.equalsIgnoreCase("Credit") &&
                        !card.equalsIgnoreCase("Debit") &&
                        !card.equalsIgnoreCase("Credit Card") &&
                        !card.equalsIgnoreCase("Debit Card"))
                    {
                        System.out.println("Invalid payment mode! Please enter Credit Card or Debit Card.");
                    }

                } while (!card.equalsIgnoreCase("Credit") &&
                        !card.equalsIgnoreCase("Debit") &&
                        !card.equalsIgnoreCase("Credit Card") &&
                        !card.equalsIgnoreCase("Debit Card"));

                System.out.println();
                
                System.out.println("Congratulations! You  Have Successfully Booked your ticket !!!");
                System.out.println();
                System.out.println("                                My Trip                              ");
                System.out.println("        Kaveri Express     ");
                System.out.println("Train No. : 16021  ");
                System.out.println("Name     :"+name);
                System.out.println("Age      :"+age);
                System.out.println("Phone no :"+phno);
                System.out.println();
                System.out.println("Destination :"+Destination);
                System.out.println("Date        : 23.1.24");
                System.out.println("Time        : 21:00 PM  - 18:50 PM");
                System.out.println("Seat        : Middle berth (28A)");
                System.out.println("Duration    : 9 hrs 50 mins (next day)");
                System.out.println();
                System.out.println("        My Receipt");
                System.out.println("Mode of card         :"+card);
                System.out.println("No. of seat          :"+nseat);
                System.out.println("Trip Assured Fee     :"+amount);
                System.out.println("GST                  :"+GST);
                System.out.println("Total Booking Amount :"+Totalamt);
                System.out.println();
                
                System.out.println("            Enjoy Your Trip In Kaveri Express !!! ");
                System.out.println("        Thank You For Booking in IRCTC eticket !!! ");
                System.out.println("                        Visit Again !!! ");
                
                break;
                
            default :
                System.out.println("Your Booking Has failed ");
            
        }  
    }
}