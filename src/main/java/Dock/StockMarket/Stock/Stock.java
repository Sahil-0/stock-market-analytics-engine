package Dock.StockMarket.Stock;

import java.util.Date;
import java.util.List;

import Dock.StockMarket.util.CommonMethods;

public class Stock {

	private Integer counter;
	private String symbol;
	private List<Date> dates;

	public Stock(String symbol, List<Date> dates) {
		this.counter = dates.size();
		this.symbol = symbol;
		this.dates = dates;
	}
	
	public Stock(String symbol) {
		this.symbol = symbol;
	}
	
	@Override
	public String toString() {
		
		StringBuilder dateStringBuilder = new StringBuilder();
		for(Date d : dates) {
			dateStringBuilder.append(CommonMethods.getInstance().dbDateConverter(d)).append("|");
		}
		
		dateStringBuilder.deleteCharAt(dateStringBuilder.length()-1);
		dateStringBuilder.insert(0, "[");
		dateStringBuilder.insert(dateStringBuilder.length(), "]");
		
		return counter+","+symbol +","+ dateStringBuilder.toString();
	}
	
	@Override
	public boolean equals(Object o) {
		
		if(o == this)
			return true;
		
		if(!(o instanceof Stock))
			return false;
		
		Stock s = (Stock)o;
		
		return this.symbol.equals(s.getSymbol());
	}
	
	public String getSymbol() {
		return symbol;
	}
	public void setSymbol(String symbol) {
		this.symbol = symbol;
	}
	
	public List<Date> getDates() {
		return dates;
	}
	public void setDates(List<Date> dates) {
		this.dates = dates;
		this.counter = dates.size();
	}

	public Integer getCounter() {
		return counter;
	}
	
	public String getDateAsString() {
		
		StringBuilder dateStringBuilder = new StringBuilder();
		for(Date d : dates) {
			dateStringBuilder.append(CommonMethods.getInstance().dbDateConverter(d)).append("|");
		}
		
		dateStringBuilder.deleteCharAt(dateStringBuilder.length()-1);
		dateStringBuilder.insert(0, "[");
		dateStringBuilder.insert(dateStringBuilder.length(), "]");
		
		return dateStringBuilder.toString();
	}
	
}
