import java.io.File;
import java.util.Scanner;
import java.util.ArrayList;
import java.io.IOException;

public class ReadFiles {

    public static void printFirstRecord(String filename) throws IOException {

        Scanner s = new Scanner(new File(filename));

        String name = s.next();
        int score = s.nextInt();

        System.out.println(name + " scored a " + score);

        s.close();
    }


    public static void printAllLines(String filename) throws IOException {
        Scanner s = new Scanner(new File(filename));
     
        while (s.hasNext()) {
            System.out.println(s.nextLine());
        
        }
        s.close();
    }

     /* ===== CHECKPOINT 1: Searching a File =====
     * CHALLENGE:
     * Write fileContains(String filename, String target) that returns true if target
     * appears as a word anywhere in the file.
     * Example: lorem.txt, "dolor"  ->  true      lorem.txt, "cat"  ->  false
     * Tools:   hasNext(), next(), .equals(), boolean flag, close()
     * (Where can you put close() if you return as soon as you find it?)
     */

     public static boolean fileContains(String filename, String target) throws IOException {
        Scanner s = new Scanner(new File(filename));
        boolean found = false;

        while (s.hasNext()) {
            if (s.next().equals(target)) {
                found = true;
            } 
        }
        s.close();
        System.out.println(found);
        return found;
    }
    

        public static int countLines(String filename) throws IOException {
            Scanner s = new Scanner(new File(filename));
            int count = 0; 

            while (s.hasNext()) {
                s.nextLine();
                count++;
            }
            s.close();
            System.out.println(count);
            return count;
        }

        public static int countTokens(String filename) throws IOException {
            Scanner s = new Scanner(new File(filename));
            int count = 0; 

            while (s.hasNext()) {
                s.next();
                count++;
            }
            s.close();
            System.out.println(count);
            return count;
        }

        public static int countTokensLongerThan(String filename, int minLength) throws IOException {
            Scanner s = new Scanner(new File(filename));
            int count = 0; 

            while (s.hasNext()) {
                String token = s.next(); 
                if (token.length() > minLength) count++; 
            }
            s.close();
            System.out.println(count);
            return count;
        }


  /* ===== CHECKPOINT 2: Max Tracking =====
     * CHALLENGE:
     * Write topStudent(String filename) that returns the NAME of the highest score.
     * Example: [Ada 92, Grace 88, Alan 75, Katherine 97]  ->  "Katherine"
     * Tools:   next(), nextInt(), max tracking, a variable to remember the best name
     * 
     * HINTS: What is the return type you want? 
     * Store name and score in separate variables.
     * check to see if score is greater than current max score. if it is, up date the current max score.
     * also update a name variable, to store the current name of the student with the best score
     * after the while loop, return only the name
    */

 
    public static String topStudent(String filename) throws IOException {
        Scanner s = new Scanner(new File(filename));
        String best = "";
        int max = Integer.MIN_VALUE; 
        while (s.hasNext()) {
            
            String name = s.next();
            int score = s.nextInt();

            if (score > max) {
                max = score;
                best = name; 
            }

        }
        s.close();
        return best;
    }

    public static void printRecords(String filename) throws IOException {
        Scanner s = new Scanner(new File(filename));

        while (s.hasNext()) {
            String line = s.nextLine();
            String[] parts = line.split(" "); 

            String name = parts[0];
            int score = Integer.parseInt(parts[1]);
            System.out.println(name + " -> " + (score + 3) + " with curve"); 
        }
        s.close();
    }
    
    public static ArrayList<Integer> readScores(String filename) throws IOException{

            Scanner s = new Scanner(new File(filename));
            // create empty arraylist
            ArrayList<Integer> scores = new ArrayList<Integer>();

            while (s.hasNext()){
                s.next();
                scores.add(s.nextInt());
            }
            s.close();
            System.out.println(scores);
            return scores;
    }

    
    public static double averageScore(ArrayList<Integer> scores) {
        int sum = 0;

        for (int score : scores) {
            sum += score;
        }
        System.out.println((double) sum / scores.size());
        return (double) sum / scores.size();
    }

     /* ===== CHECKPOINT 3: File to Filtered List =====
     * CHALLENGE:
     * Write passing(String filename, int cutoff) that RETURNS A NEW ArrayList containing every
     * name with a score >= cutoff.
     * Example: grades.txt, 90  ->  [Ada, Katherine]
     * Tools:   hasNext(), next(), nextInt(), building a new list with add(obj)
     */

}
public static ArrayList<String> passing(String filename, int cutoff) throws IOException {
    Scanner s = new Scanner(new File(filename));
    ArrayList<String> names = new ArrayList<String>();

    while (s.hasNext()) {
        String name = s.next();
        int score = s.nextInt();

        if (score >= cutoff) {
            names.add(name);
        }
    }
    s.close();
    return names;
}

/* ===== CHECKPOINT 4: Micro Center Receipt Total =====
    - CHALLENGE:
    - Write receiptTotal(String filename) that:
      a) prints each item's line cost
      b) prints and returns the total (as a double) for the whole receipt.
    - Tools: nextLine(), split(" "), Double.parseDouble(), Integer.parseInt(), an accumulator, close()
    */
    public static double receiptTotal(String filename) throws IOException {
        Scanner s = new Scanner(new File(filename));
        double total = 0.0;

        while (s.hasNext()) {
            String line = s.nextLine();
            String[] parts = line.split(" ");

            String name = parts[0];
            double price = Double.parseDouble(parts[1]);
            int quantity = Integer.parseInt(parts[2]);

            double cost = price * quantity;
            System.out.println(name + ": " + cost);

            total += cost; // add total accumulator
        }

        /* ===== CHECKPOINT 5: Bench Test =====
    - CHALLENGE:
    - Write deadParts(String filename, String category) that:
      a) prints each part as name [category] OK or DEAD
      b) adds the name of every part whose category matches and doesn't work to an ArrayList<String>
      c) prints and returns that ArrayList
    - Tools: hasNext(), next(), nextBoolean(), equals(), ArrayList, add(), close()
    */
    public static ArrayList<String> deadParts(String filename, String category) throws IOException {
        Scanner s = new Scanner(new File(filename));
        ArrayList<String> deadList = new ArrayList<String>();

        while (s.hasNext()) {
            String name = s.next();
            String cat = s.next();
            boolean works = s.nextBoolean();

        
            String status = works ? "OK" : "DEAD";
            System.out.println(name + " [" + cat + "] " + status);

            
            if (cat.equals(category) && !works) {
                deadList.add(name);
            }
        }

        s.close();
        System.out.println("Prints and returns: " + deadList);
        return deadList;
    }

        s.close();
        System.out.println("Prints and returns: " + total);
        return total;
    }
