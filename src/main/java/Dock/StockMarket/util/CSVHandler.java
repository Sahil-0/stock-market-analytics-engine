package Dock.StockMarket.util;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.opencsv.CSVReader;
import com.opencsv.CSVWriter;
import com.opencsv.exceptions.CsvException;

public class CSVHandler {
	
	private static CSVHandler csvInstance;
	
	private CSVHandler(){
	}
	public static CSVHandler getInstance() {
		if(csvInstance == null)
			csvInstance = new CSVHandler();
		
		return csvInstance;
	}

	public boolean writeData(List<String[]> data,File file) {
		
		try {
			FileWriter outputFile = new FileWriter(file);
			CSVWriter writer = new CSVWriter(outputFile);
			
			writer.writeAll(data, false);
			writer.close();
			
		} catch (IOException e) {
			System.out.println("Unable to write file!");
			e.printStackTrace();
			return false;
		}
		
		return true;
	}
	
	public List<String[]> readData(File file) {
		
		List<String[]> dataFetched = new ArrayList<String[]>();
		try {
			FileReader inputFile = new FileReader(file);
			CSVReader reader = new CSVReader(inputFile);

			dataFetched = reader.readAll();
			reader.close();
			
		} catch (FileNotFoundException e) {
			System.out.println("Unable to read file/ file not found in Download Folder!");
			e.printStackTrace();
		} catch (IOException e) {
			System.out.println("I/O exception raised while reading file!");
			e.printStackTrace();
		} catch (CsvException e) {
			System.out.println("CSV exception raised while reading file!");
			e.printStackTrace();
		}
		
		return dataFetched;
	}
}
