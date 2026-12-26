import java.util.*;
import java.io.*;

public class Dataset {

    public static ArrayList<Object[]> readDataset() throws IOException {

        ArrayList<Object[]> data = new ArrayList<>();

        BufferedReader br = new BufferedReader(new FileReader("forecast_shape_apogee.csv"));

        String line;
        br.readLine();

        while ((line = br.readLine()) != null) {

            String[] values = line.split(",");

            String geometry = values[0].trim();
            double apogee = Double.parseDouble(values[1].trim());

            data.add(new Object[]{geometry, apogee});
        }

        br.close();

        return data;
    }
}