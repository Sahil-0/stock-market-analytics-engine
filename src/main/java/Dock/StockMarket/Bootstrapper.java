package Dock.StockMarket;

import java.util.Scanner;

import Dock.StockMarket.Handler.StockEngine;
import Dock.StockMarket.Handler.StockEngineLearnApp;

public class Bootstrapper 
{
    public static void main( String[] args )
    {
        System.out.println( "********** Welcome to BIG DATA : Stock Exchange **********" );
        System.out.println( "**********************************************************" );
        System.out.println("");
        System.out.println("Please select from : ");
        System.out.println("1. NSE Listing ");
        System.out.println("2. Learn App Listing ");
        System.out.print("You choice : ");
        
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();
        
        int choice = Integer.parseInt(input);
        
        switch(choice) {
        	case 1 :	StockEngine.getInstance().run();
        				break;
        	case 2 :    StockEngineLearnApp.getInstance().run();
        				break;
        	default : 	System.out.println("Invalid input");
        				System.out.println("Please run program again");
        }
        
        sc.close();
    }
}