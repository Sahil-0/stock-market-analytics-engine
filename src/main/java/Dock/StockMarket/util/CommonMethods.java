package Dock.StockMarket.util;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import Dock.StockMarket.Database.DatabaseCSVHandler;

public class CommonMethods {

	private static CommonMethods commonMethods;
	private static List<String> stockSubsetListHandler = new ArrayList<String>();
	
	private CommonMethods(){}
	
	public static CommonMethods getInstance() {
		
		if(commonMethods == null)
			commonMethods = new CommonMethods();
		
		return commonMethods;
	}
	
	public List<String> shrink(List<String[]> stk52List, List<String> sector) {
		
		List<String> filterdList = new ArrayList<>();
		
		for(String[] stkData : stk52List) {
			
			String stkName = stkData[0];
			if(sector.contains(stkName) && (!stockSubsetListHandler.contains(stkName))) {
				
				filterdList.add(stkName);
				stockSubsetListHandler.add(stkName);
			}
		}
		return filterdList;
	}
	
	public String dbDateConverter(Date d) {
		
		SimpleDateFormat sdf = new SimpleDateFormat(StockConstants.DATE_FORMAT);
		return sdf.format(d);
	}

	public ArrayList<Date> generateDateList(String rawStk) {

		ArrayList<Date> dateList = new ArrayList<Date>();
		SimpleDateFormat sdf = new SimpleDateFormat(StockConstants.DATE_FORMAT);
		
		StringBuilder stb = new StringBuilder(rawStk);
		stb.deleteCharAt(0);
		stb.deleteCharAt(stb.length()-1);
		String[] dateArr = stb.toString().split("\\|");
		
		for(String s : dateArr ) {
			
			try {
				Date d = sdf.parse(s);
				dateList.add(d);
			} catch (ParseException e) {
				e.printStackTrace();
			}
		}
		
		return dateList;
	}

	public Date setCustomDate() {

		Calendar myCal = Calendar.getInstance();
		myCal.set(Calendar.YEAR, 2024);
		myCal.set(Calendar.MONTH, Calendar.NOVEMBER);
		myCal.set(Calendar.DAY_OF_MONTH, 22);
		return myCal.getTime(); 
	}

	public void printStockList(List<String> newStockListPrinter, boolean isNewStock, String sectorName) {
		
		int i = 0;
		int length = newStockListPrinter.size();
		System.out.println("");
		
		if(isNewStock)
			System.out.println("New stocks joined in " + sectorName + " : ");
		else
			System.out.println("Buffed Stocks in " + sectorName + " : ");
		
		while(i<length) {
			
			if(i+10 > length) {
				List<String> printList = newStockListPrinter.subList(i, length);
				System.out.println(printList);
			}
			else {
				List<String> printList = newStockListPrinter.subList(i, i+10);
				System.out.println(printList);
			}
			
			//iteration
			i = i + 10;
		}
	}

	public List<String> shrinkForLow(List<String[]> stk52List, List<String> sector) {
		
		List<String> filterdList = new ArrayList<>();
		
		for(String[] stkData : stk52List) {
			
			String stkName = stkData[0];
			if(sector.contains(stkName))
				filterdList.add(stkName);
		}
		return filterdList;
	}
	
	public List<String> getFilterAndFix(int sector) {

		DatabaseCSVHandler db = new DatabaseCSVHandler();		
		List<String[]> data =  db.fetchFilter(sector);
		
		//remove header + Nifty index
		data.remove(0);
		data.remove(0);
		
		List<String> stkList = new ArrayList<>();
		
		for(String[] stkData : data)
			stkList.add(stkData[0]);
		
		return stkList;
	}

	public void printStockListDiff(int currSize, int updatedSize, int i) {

		int diff = updatedSize - currSize;
		
		switch(i) {
		
		case 100 : 	if(diff == 0)
						System.out.println("No Change in Nifty100 stockList");
					else
						System.out.println("Nifty100 stockList size changed " + currSize + " -> " + updatedSize);
					break;
		case 500 : 	if(diff == 0)
						System.out.println("No Change in Nifty500 only stockList");
					else
						System.out.println("Nifty500 only stockList size changed " + currSize + " -> " + updatedSize);
					break;
		case 751 : 	if(diff == 0)
						System.out.println("No Change in NiftyTotal only stockList");
					else
						System.out.println("NiftyTotal only stockList size changed " + currSize + " -> " + updatedSize);
					break;
		case 0 : 	if(diff == 0)
						System.out.println("No Change in NiftyTotalLow stockList");
					else
						System.out.println("NiftyTotalLow stockList size changed " + currSize + " -> " + updatedSize);
					break;
		//LearnApp case
		case 50 : 	if(diff == 0)
						System.out.println("No Change in LearnApp stockList");
					else
						System.out.println("LearnApp stockList size changed " + currSize + " -> " + updatedSize);		
		}

	}
	
}
