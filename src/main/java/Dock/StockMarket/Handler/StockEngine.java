package Dock.StockMarket.Handler;

import java.util.Collections;
import java.util.List;

import Dock.StockMarket.Actions.Generator;
import Dock.StockMarket.Database.DatabaseCSVHandler;
import Dock.StockMarket.Stock.Stock;
import Dock.StockMarket.util.CommonMethods;
import Dock.StockMarket.util.CompareUtil;
import Dock.StockMarket.util.StockConstants;

public class StockEngine {

	private static StockEngine engineInstance;
	
	private static List<Stock> stockList100;
	private static List<Stock> stockList500;
	private static List<Stock> stockListTotal;
	private static List<Stock> stockListTotalLow;

	
	private StockEngine(){
	}
	public static StockEngine getInstance() {
		if(engineInstance == null)
			engineInstance = new StockEngine();
		
		return engineInstance;
	}
	
	public void run() {
		
		System.out.println("");
		boolean dbStatus = initDatabase();
		boolean status100 = false,status500 = false,statusTotal = false,statusTotalLow = false;
		int currSize100 =0, updatedSize100=0;
		int currSize500 =0, updatedSize500=0;
		int currSizeTotal =0, updatedSizeTotal=0;
		int currSizeTotalLow =0, updatedSizeTotalLow=0;
		
		if(!dbStatus) {
			System.out.println("Could not find NSE servers!");
			System.out.println("Please load all NSE servers first.");
			
			System.exit(0);
		}
		else {
			List<String[]> highList = get52High();
			List<String[]> lowList = get52Low();

			if(highList.isEmpty()) 
				System.out.println("52 week high file is missing");
			
			if(lowList.isEmpty())
				System.out.println("52 week low file is missing");

			//remove 52 High/Low headers from NSE
			highList.remove(0);
			lowList.remove(0);
			
			List<String> nifty100 = CommonMethods.getInstance().getFilterAndFix(100);
			List<String> nifty500 = CommonMethods.getInstance().getFilterAndFix(500);
			List<String> niftyTotal = CommonMethods.getInstance().getFilterAndFix(751);
			
			if(nifty100.isEmpty() || nifty500.isEmpty() || niftyTotal.isEmpty()) {
				
				System.out.println("");
				System.out.println("One or more nifty filter(s) is/are missing");
				System.out.println("Please ensure all 3 nifty filters are available, and try again");
				
				System.exit(0);
			}
			
			//load All stockList with NSE server database
			stockList100 = Generator.loadNSEserverDB(100);
			stockList500 = Generator.loadNSEserverDB(500);
			stockListTotal = Generator.loadNSEserverDB(751);
			stockListTotalLow = Generator.loadNSEserverDB(0);

			currSize100 = stockList100.size();
			currSize500 = stockList500.size();
			currSizeTotal = stockListTotal.size();
			currSizeTotalLow = stockListTotalLow.size();
			System.out.println("");
			
			List<String> list100 = CommonMethods.getInstance().shrink(highList, nifty100);
			List<String> list500Only = CommonMethods.getInstance().shrink(highList, nifty500);
			List<String> listTotalOnly = CommonMethods.getInstance().shrink(highList, niftyTotal);
			List<String> listTotalLow = CommonMethods.getInstance().shrinkForLow(lowList, niftyTotal);
			
			/*** Debugger ***
			/*System.out.println("52 week high in Nifty 100 : " + list100.size());
			System.out.println(list100);
			System.out.println("52 week high in Nifty 500 only : " + list500Only.size());
			System.out.println(list500Only);
			System.out.println("52 week high in Nifty Total only : " + listTotalOnly.size());
			System.out.println(listTotalOnly);
			System.out.println("52 week low in Nifty Total : " + listTotalLow.size());
			System.out.println(listTotalLow);*/
			
			stockList100 = Generator.merge52(stockList100, list100, StockConstants.SERVER_FILE_100);
			stockList500 = Generator.merge52(stockList500, list500Only, StockConstants.SERVER_FILE_500);
			stockListTotal = Generator.merge52(stockListTotal, listTotalOnly, StockConstants.SERVER_FILE_TOTAL);
			stockListTotalLow = Generator.merge52(stockListTotalLow, listTotalLow, StockConstants.SERVER_FILE_TOTAL_LOW);

			updatedSize100 = stockList100.size();
			updatedSize500 = stockList500.size();
			updatedSizeTotal = stockListTotal.size();
			updatedSizeTotalLow = stockListTotalLow.size();
			System.out.println("");
			
			CommonMethods.getInstance().printStockListDiff(currSize100, updatedSize100, 100);
			CommonMethods.getInstance().printStockListDiff(currSize500, updatedSize500, 500);
			CommonMethods.getInstance().printStockListDiff(currSizeTotal, updatedSizeTotal, 751);
			CommonMethods.getInstance().printStockListDiff(currSizeTotalLow, updatedSizeTotalLow, 0);
			System.out.println("");
			
			//sort the final Lists
			Collections.sort(stockList100,new CompareUtil());
			Collections.sort(stockList500,new CompareUtil());
			Collections.sort(stockListTotal,new CompareUtil());
			Collections.sort(stockListTotalLow,new CompareUtil());

			
			//Convert to File format
			List<String[]> updated100 = Generator.convertToFileFormat(stockList100);
			List<String[]> updated500 = Generator.convertToFileFormat(stockList500);
			List<String[]> updatedTotal = Generator.convertToFileFormat(stockListTotal);
			List<String[]> updatedTotalLow = Generator.convertToFileFormat(stockListTotalLow);
			
			//write to file
			status100 = writeToNewFiledb(updated100,100);
			status500 = writeToNewFiledb(updated500,500);
			statusTotal = writeToNewFiledb(updatedTotal,751);
			statusTotalLow = writeToNewFiledb(updatedTotalLow,0);

		}
		
		if(status100 && status500 && statusTotal && statusTotalLow) {
			System.out.println("New Files Generated Successfully");
			System.out.println("");

			int diff100 = updatedSize100-currSize100;
			System.out.println("Number of new stocks added this week in Nifty100 : " + diff100);
			int diff500 = updatedSize500-currSize500;
			System.out.println("Number of new stocks added this week in Nifty500 only : " + diff500);
			int diffTotal = updatedSizeTotal-currSizeTotal;
			System.out.println("Number of new stocks added this week in NiftyTotal only : " + diffTotal);
			int diffTotalLow = updatedSizeTotalLow-currSizeTotalLow;
			System.out.println("Number of new stocks added this week in NiftyTotalLow : " + diffTotalLow);
			System.out.println("");

			System.out.println("Please rename new file as \"" + StockConstants.SERVER_FILE_100 + "\" for next iteration");
			System.out.println("Please rename new file as \"" + StockConstants.SERVER_FILE_500 + "\" for next iteration");
			System.out.println("Please rename new file as \"" + StockConstants.SERVER_FILE_TOTAL + "\" for next iteration");
			System.out.println("Please rename new file as \"" + StockConstants.SERVER_FILE_TOTAL_LOW + "\" for next iteration");

		}
		else {
			System.out.println("Unable to generate all new file");
		}
		
		System.exit(0);			
	}
	
	public boolean initDatabase() {
		
		DatabaseCSVHandler db = new DatabaseCSVHandler();
		return db.fetchAllNSEserverDB();
	}
	
	public List<String[]> get52High(){
		DatabaseCSVHandler db = new DatabaseCSVHandler();
		return db.fetch52High();
	}
	
	public List<String[]> get52Low(){
		DatabaseCSVHandler db = new DatabaseCSVHandler();
		return db.fetch52Low();
	}
	
	public boolean writeToNewFiledb(List<String[]> stockListArray, int sector) {
		
		String fileName="";
		switch(sector){
			case 100 : fileName = StockConstants.NEW_SERVER_FILE_100;
									break;
			case 500 : fileName = StockConstants.NEW_SERVER_FILE_500;
									break;
			case 751 : fileName = StockConstants.NEW_SERVER_FILE_TOTAL;
									break;
			case 0 : fileName = StockConstants.NEW_SERVER_FILE_TOTAL_LOW;
									break;
		}
		DatabaseCSVHandler db = new DatabaseCSVHandler();
		boolean status = db.writeToNSEserverDB(stockListArray, fileName);
		return status;
	}
}
