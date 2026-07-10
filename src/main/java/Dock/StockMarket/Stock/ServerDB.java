package Dock.StockMarket.Stock;

import java.util.List;

public class ServerDB {

	private static List<String[]> LearnAppserverDb;

	private static List<String[]> NSEserverDb100;
	private static List<String[]> NSEserverDb500;
	private static List<String[]> NSEserverDbTotal;
	private static List<String[]> NSEserverDbTotalLow;
	
	public static List<String[]> getLearnAppserverDb() {
		return LearnAppserverDb;
	}
	public static void setLearnAppserverDb(List<String[]> learnAppserverDb) {
		LearnAppserverDb = learnAppserverDb;
	}
	public static List<String[]> getNSEserverDb100() {
		return NSEserverDb100;
	}
	public static void setNSEserverDb100(List<String[]> nSEserverDb100) {
		NSEserverDb100 = nSEserverDb100;
	}
	public static List<String[]> getNSEserverDb500() {
		return NSEserverDb500;
	}
	public static void setNSEserverDb500(List<String[]> nSEserverDb500) {
		NSEserverDb500 = nSEserverDb500;
	}
	public static List<String[]> getNSEserverDbTotal() {
		return NSEserverDbTotal;
	}
	public static void setNSEserverDbTotal(List<String[]> nSEserverDbTotal) {
		NSEserverDbTotal = nSEserverDbTotal;
	}
	public static List<String[]> getNSEserverDbTotalLow() {
		return NSEserverDbTotalLow;
	}
	public static void setNSEserverDbTotalLow(List<String[]> nSEserverDbTotalLow) {
		NSEserverDbTotalLow = nSEserverDbTotalLow;
	}

	
}
