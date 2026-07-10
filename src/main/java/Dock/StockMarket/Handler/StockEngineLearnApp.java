package Dock.StockMarket.Handler;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import Dock.StockMarket.Actions.Generator;
import Dock.StockMarket.Database.DatabaseCSVHandlerLearnApp;
import Dock.StockMarket.Stock.Stock;
import Dock.StockMarket.util.CommonMethods;
import Dock.StockMarket.util.CompareUtil;
import Dock.StockMarket.util.StockConstants;

public class StockEngineLearnApp {

	private static StockEngineLearnApp engineInstance;
	private static List<Stock> stockList;
	
	private StockEngineLearnApp(){
	}
	public static StockEngineLearnApp getInstance() {
		if(engineInstance == null)
			engineInstance = new StockEngineLearnApp();
		
		return engineInstance;
	}
	
	public void run() {
		
		System.out.println("");
		boolean dbStatus = initDatabase();
		boolean finalFileStatus = false;
		int currSize =0, updatedSize=0;
		
		if(!dbStatus) {
			System.out.println("Could not find LearnApp server!");
			System.out.println("Please load LearnApp server first.");
			
			System.exit(0);
		}
		else {
			List<String> currFile = getUserList();
			if(currFile.isEmpty()) {
				System.out.println("52 week high LearnApp file is missing");
			}
			else {
				
				//load stockList with NSE server database
				stockList = Generator.loadLearnAppServerDB();
				currSize = stockList.size();
				
				stockList = Generator.merge52(stockList, currFile, StockConstants.LEARNAPP_SERVER_FILE);
				updatedSize = stockList.size();
				System.out.println("");
				
				CommonMethods.getInstance().printStockListDiff(currSize, updatedSize, 50);
				System.out.println("");
				
				//sort the final List
				Collections.sort(stockList,new CompareUtil());
				
				//Convert to File format
				List<String[]> updatedData = Generator.convertToFileFormat(stockList);
				
				//write to file
				finalFileStatus = writeToNewFiledb(updatedData);
			}
		}
		
		if(finalFileStatus) {
			System.out.println("New File Generated Successfully");
			int diff = updatedSize-currSize;
			System.out.println("Number of new stocks added this week : " + diff);
			System.out.println("Please rename new file as \"" + StockConstants.LEARNAPP_SERVER_FILE + "\" for next iteration");
		}
		else {
			System.out.println("Unable to generate new file");
		}
		
		System.exit(0);			
	}
	
	public boolean initDatabase() {
		
		DatabaseCSVHandlerLearnApp db = new DatabaseCSVHandlerLearnApp();
		return db.fetchLearnAppserverDB();
	}
	
	public List<String> getUserList(){
		
		List<String> userStockList = new ArrayList<>();
		
		DatabaseCSVHandlerLearnApp db = new DatabaseCSVHandlerLearnApp();
		List<String[]> data = db.fetch52HighUserList();
		
		for(String[] stkData : data) 
			userStockList.add(stkData[0]);
		
		return userStockList;
	}
	
	public boolean writeToNewFiledb(List<String[]> stockListArray) {
		
		DatabaseCSVHandlerLearnApp db = new DatabaseCSVHandlerLearnApp();
		boolean status = db.writeToNSEserverDB(stockListArray);
		return status;
	}
}
