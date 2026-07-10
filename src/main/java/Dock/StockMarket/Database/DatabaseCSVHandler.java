package Dock.StockMarket.Database;

import java.io.File;
import java.util.Date;
import java.util.List;

import Dock.StockMarket.Stock.ServerDB;
import Dock.StockMarket.util.CSVHandler;
import Dock.StockMarket.util.CommonMethods;
import Dock.StockMarket.util.StockConstants;

public class DatabaseCSVHandler {
	
	private Date d = new Date();

	public boolean fetchAllNSEserverDB() {
				
		/***100***/
		String fileName = StockConstants.SERVER_FILE_100;
		File file = new File(StockConstants.NSE_SERVER_PATH+fileName);
		List<String[]> data = CSVHandler.getInstance().readData(file);
		
		if(data.isEmpty())
			return false;
		else 
			ServerDB.setNSEserverDb100(data);
		
		/***500***/
		fileName = StockConstants.SERVER_FILE_500;
		file = new File(StockConstants.NSE_SERVER_PATH+fileName);
		data = CSVHandler.getInstance().readData(file);
		
		if(data.isEmpty())
			return false;
		else 
			ServerDB.setNSEserverDb500(data);
		
		/***Total***/
		fileName = StockConstants.SERVER_FILE_TOTAL;
		file = new File(StockConstants.NSE_SERVER_PATH+fileName);
		data = CSVHandler.getInstance().readData(file);
		
		if(data.isEmpty())
			return false;
		else 
			ServerDB.setNSEserverDbTotal(data);
		
		/***TotalLow***/
		fileName = StockConstants.SERVER_FILE_TOTAL_LOW;
		file = new File(StockConstants.NSE_SERVER_PATH+fileName);
		data = CSVHandler.getInstance().readData(file);
		
		if(data.isEmpty())
			return false;
		else 
			ServerDB.setNSEserverDbTotalLow(data);
		
		return true;
	}
	
	public List<String[]> fetch52High() {
		
		String fileName = StockConstants.HIGH_FILE;
		File file = new File(StockConstants.SERVER_PATH+fileName);
		List<String[]> data = CSVHandler.getInstance().readData(file);

		return data;
	}
	
	public List<String[]> fetch52Low() {
		
		String fileName = StockConstants.LOW_FILE;
		File file = new File(StockConstants.SERVER_PATH+fileName);
		List<String[]> data = CSVHandler.getInstance().readData(file);

		return data;
	}
	
	public boolean writeToNSEserverDB(List<String[]> stockListArray, String fileName) {
		
		File file = new File(StockConstants.NSE_SERVER_PATH+fileName);
		
		boolean status = CSVHandler.getInstance().writeData(stockListArray, file);
		
		return status;
	}

	public List<String[]> fetchFilter(int sector) {

		String today = CommonMethods.getInstance().dbDateConverter(d);
		String fileName = "";
		
		switch(sector) {
			case 100 :  fileName = StockConstants.NIFTY100 + today + ".csv";
						break;
			case 500 :  fileName = StockConstants.NIFTY500 + today + ".csv";
						break;
			case 751 :  fileName = StockConstants.NIFTYTOTAL + today + ".csv";
		}
		
		File file = new File(StockConstants.SERVER_PATH+fileName);	
		List<String[]> data = CSVHandler.getInstance().readData(file);
		
		return data;
	
	}
	
}
