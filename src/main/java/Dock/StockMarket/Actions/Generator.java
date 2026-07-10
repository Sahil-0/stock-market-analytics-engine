package Dock.StockMarket.Actions;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import Dock.StockMarket.Stock.ServerDB;
import Dock.StockMarket.Stock.Stock;
import Dock.StockMarket.util.CommonMethods;

public class Generator {

	public static List<Stock> merge52(List<Stock> stockList, List<String> currData, String sectorName) {
		
		List<String> newStockListPrinter = new ArrayList<>();
		List<String> currStockListPrinter = new ArrayList<>();
		
		for(String stk : currData) {
			
			Stock shellStock = new Stock(stk);
			
			Date today = new Date();
			//Date today = CommonMethods.getInstance().setCustomDate();
			
			if(stockList.contains(shellStock)) {
				
				int index = stockList.lastIndexOf(shellStock);
				Stock stock = stockList.get(index);
				
				List<Date> updateDates = stock.getDates();
				updateDates.add(0, today);
				stock.setDates(updateDates);
				currStockListPrinter.add(stock.getSymbol());
				
			}else {

				List<Date> dateList = new ArrayList<>();
				dateList.add(today);
				Stock newStock = new Stock(shellStock.getSymbol(), dateList);
				stockList.add(newStock);
				newStockListPrinter.add(newStock.getSymbol());
			}
		}
		
		if(!currStockListPrinter.isEmpty())
			CommonMethods.getInstance().printStockList(currStockListPrinter, false, sectorName);
		if(!newStockListPrinter.isEmpty())
			CommonMethods.getInstance().printStockList(newStockListPrinter, true, sectorName);
		
		return stockList;
	}
	
	public static ArrayList<Stock> loadNSEserverDB(int sector){
		
		ArrayList<Stock> serverStock = new ArrayList<Stock>();
		List<String[]> data = new ArrayList<>();
		
		switch(sector) {
			case 100 : data = ServerDB.getNSEserverDb100();
						break;
			case 500 : data = ServerDB.getNSEserverDb500();
						break;
			case 751 : data = ServerDB.getNSEserverDbTotal();
						break;
			case 0 : data = ServerDB.getNSEserverDbTotalLow();
						break;
		}
		
		for(String[] rawStk : data) {
			List<Date> dateList = CommonMethods.getInstance().generateDateList(rawStk[2]);
			Stock stock = new Stock(rawStk[1],dateList);
			
			serverStock.add(stock);
		}
		
		return serverStock;
	}
	
	public static ArrayList<Stock> loadLearnAppServerDB(){
		ArrayList<Stock> serverStock = new ArrayList<Stock>();
		List<String[]> data = ServerDB.getLearnAppserverDb();
		
		for(String[] rawStk : data) {
			List<Date> dateList = CommonMethods.getInstance().generateDateList(rawStk[2]);
			Stock stock = new Stock(rawStk[1],dateList);
			
			serverStock.add(stock);
		}
		
		return serverStock;
	}

	public static List<String[]> convertToFileFormat(List<Stock> stockList) {
		
		List<String[]> stockListArray = new ArrayList<>();
		
		for(Stock stk : stockList) {
			String counter = String.valueOf(stk.getCounter());
			String stockName = stk.getSymbol();
			String dateList = stk.getDateAsString();
			
			String[] data = {counter,stockName,dateList};
			stockListArray.add(data);
		}
		
		return stockListArray;	
	}
}
