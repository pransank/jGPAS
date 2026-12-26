import java.util.*;
import java.io.*;

public class GradDes {

    public static void main(String[] args) throws IOException {

        ArrayList<Object[]> data = Dataset.readDataset();
        
        /*
        for (Object[] row : data) {

            String geometry = (String) row[0];
            double apogee = (double) row[1];

            System.out.println("Geometry: " + geometry + " | Apogee: " + apogee);
        }
        */

       //model params
       double weight = 0.0;
       double bias = 0.0;

       //training settings
       double learningRate = 0.01;
       int iters = 1000;

       int n = data.size();

       for (int iter = 0; iter < iters; iter++){
        //der is derivative
        double derWeight = 0;
        double derBias = 0;

        for (Object[] row : data) {
            String geometry = (String) row[0];
            double apogee = (double) row[1];
            double x = 0.0;
            if (geometry.equals("circular")){x=0.0;}
            else if (geometry.equals("square")){x=1.0;}
            else {
                System.out.println("Category not recognized. Exit 1");
            }
            // linear regression w/ mx + b
            double prediction = weight * x + bias;
            double error = prediction - apogee;

            derWeight += error * x;
            derBias += error;
        }
        // average gardients
        derWeight = (2.0 / n) * derWeight;
        derBias = (2.0 / n) * derBias;

        // Update parameters
        weight -= learningRate * derWeight;
        bias -= learningRate * derBias;
       }

        // final weights
        System.out.println("Final w: " + weight);
        System.out.println("Final b: " + bias);

        for (Object[] row : data) {

            String geometry = (String) row[0];
            double apogee = (double) row[1];

            double x = 0.0;
            if (geometry.equals("circular")){x=0.0;}
            else if (geometry.equals("square")){x=1.0;}
            else {
                System.out.println("Category not recognized. Exit 1");
            }

            double prediction = weight * x + bias;

            System.out.println(geometry + " | Actual: " + apogee + " | Predicted: " + prediction);
        }

        if (weight > 0) {
            System.out.println("Model recommends: SQUARE");
        }
        else if (weight < 0) {
            System.out.println("Model recommends: CIRCULAR");
        }
        else {
            System.out.println("Model predicts equal apogee.");
        }
    }
}