package Dock.StockMarket.util;

import java.util.Comparator;
import java.util.Date;
import java.util.List;

import Dock.StockMarket.Stock.Stock;

public class CompareUtil implements Comparator<Stock>{

	@Override
	public int compare(Stock o1, Stock o2) {
		// TODO Auto-generated method stub
		if(o1.getCounter() < o2.getCounter())
			return 1;
		else if(o1.getCounter() > o2.getCounter())
			return -1;
		
		//l1 = l2 case
		else {
			List<Date> l1 = o1.getDates();
			List<Date> l2 = o2.getDates();
			
			for(int i=0; i<l1.size(); i++) {
				String d1 = CommonMethods.getInstance().dbDateConverter(l1.get(i));
				String d2 = CommonMethods.getInstance().dbDateConverter(l2.get(i));

				if(!d1.equals(d2)) {
					return l2.get(i).compareTo(l1.get(i));
				}
			}
			
			//Case : date size is same, dates are same
			return 0;
		}
	}

}
