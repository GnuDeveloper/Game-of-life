package eletjatek.util;

import java.io.IOException;
import java.io.PrintWriter;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class File_Manager {
		
		private static final String SAVE_PATH = "savegame.json";

	    public static void save(SaveFile sf) {
	        try (PrintWriter out = new PrintWriter(new FileWriter(SAVE_PATH))) {
	            out.println("{");
	            out.println("\"rows\":" + sf.rows + ",");
	            out.println("\"cols\":" + sf.cols + ",");
	            out.println("\"iteration\":" + sf.iteration + ",");
	            out.println("\"speed\":" + sf.speed + ",");
	            out.println("\"cells\":[");

	            for (int r = 0; r < sf.rows; r++) {
	                out.print("  [");
	                for (int c = 0; c < sf.cols; c++) {
	                    out.print(sf.cells[r][c]);
	                    if (c < sf.cols - 1) out.print(",");
	                }
	                out.print("]");
	                if (r < sf.rows - 1) out.print(",");
	                out.println();
	            }

	            out.println("]");
	            out.println("}");
	        } catch (IOException e) {
	            e.printStackTrace();
	        }
	    }

	    public static SaveFile load() {
	        try {
	            String json = new String(java.nio.file.Files.readAllBytes(
	                    java.nio.file.Paths.get(SAVE_PATH)));

	            // Egyszerű kézi JSON beolvasás
	            return parseJson(json);

	        } catch (IOException e) {
	            return null;
	        }
	    }
	    
	    public static SaveFile parseJson(String json) {

	        json = json.replace(" ", "").replace("\n", "");

	        int rows = getInt(json, "\"rows\":");
	        int cols = getInt(json, "\"cols\":");
	        int iteration = getInt(json, "\"iteration\":");
	        int speed = getInt(json, "\"speed\":");

	        // Cellák tömbje
	        int[][] cells = new int[rows][cols];

	        String cellsBlock = json.substring(json.indexOf("\"cells\":[") + 9, json.lastIndexOf("]"));
	        cellsBlock = cellsBlock
	                .replace("\n", "")
	                .replace("\r", "")
	                .replace(" ", "")
	                .replace("],[", "]#[")   // Jelöljük a sorhatárt
	                .replace("[[", "[")      // Normalizálás
	                .replace("]]", "]");     // Normalizálás

	        String[] rowStrings = cellsBlock.split("#");
	        for (int r = 0; r < rows; r++) {
			        	 String row = rowStrings[r]
			                     .replace("[", "")
			                     .replace("]", "");
		
				     String[] vals = row.split(",");
			
				     for (int c = 0; c < cols; c++) {
				         cells[r][c] = Integer.parseInt(vals[c]);
				     }
	        }

	        return new SaveFile(rows, cols, iteration, speed, cells);
	    }

	    private static int getInt(String json, String key) {
	        int start = json.indexOf(key) + key.length();
	        int end = json.indexOf(",", start);
	        if (end == -1) end = json.indexOf("}", start);
	        return Integer.parseInt(json.substring(start, end));
	    }
	
	public String readFile(File file) throws IOException {
	    StringBuilder sb = new StringBuilder();
	    try (BufferedReader br = new BufferedReader(new FileReader(file))) {
	        String line;
	        while ((line = br.readLine()) != null) {
	            sb.append(line.trim());
	        }
	    }
	    return sb.toString();
	}
	
	
	
}
