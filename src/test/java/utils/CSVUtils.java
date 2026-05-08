package utils;

import java.io.FileReader;

import java.util.List;

import com.opencsv.CSVReader;

public class CSVUtils {

    public static List<String[]> readCSV(
            String filePath)
            throws Exception {

        CSVReader reader =
                new CSVReader(
                new FileReader(filePath));

        List<String[]> data =
                reader.readAll();

        reader.close();

        return data;
    }
}