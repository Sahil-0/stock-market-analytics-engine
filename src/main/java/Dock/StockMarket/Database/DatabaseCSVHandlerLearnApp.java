package Dock.StockMarket.Database;

import java.io.File;
import java.util.List;

import Dock.StockMarket.Stock.ServerDB;
import Dock.StockMarket.util.CSVHandler;
import Dock.StockMarket.util.StockConstants;

public class DatabaseCSVHandlerLearnApp {

	public boolean fetchLearnAppserverDB() {
		
		String fileName = StockConstants.LEARNAPP_SERVER_FILE;
		File file = new File(StockConstants.SERVER_PATH+fileName);
		List<String[]> data = CSVHandler.getInstance().readData(file);
		
		if(data.isEmpty()) {
			return false;
		}
		else {
			ServerDB.setLearnAppserverDb(data);
			return true;
		}
	}
	
	public List<String[]> fetch52HighUserList() {
		
		String fileName = StockConstants.LEARNAPP_USER;
		File file = new File(StockConstants.SERVER_PATH+fileName);
		List<String[]> data = CSVHandler.getInstance().readData(file);

		return data;
	}
	
	public boolean writeToNSEserverDB(List<String[]> stockListArray) {
		
		String fileName = StockConstants.NEW_LEARNAPP_SERVER_FILE;
		File file = new File(StockConstants.SERVER_PATH+fileName);
		
		boolean status = CSVHandler.getInstance().writeData(stockListArray, file);
		
		return status;
	}
}
