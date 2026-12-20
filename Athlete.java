import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;
/**
 * Athlete is a Person who competes in an event at the Olympics. It can read
 * a list of athletes from a csv file into an array and append that array to
 * a text file.
 *
 * @author Luis Castillo
 * @since 12/19/2026
 * @version v1.0
 */

public class Athlete extends Person {

    /** Number of Athletes in the csv file and in the array. */
    public static final int ARRAY_SIZE = 4;

    /** The event this athlete is competing in. */
    private String eventName;

    /** Path of the csv file the athletes are read from. */
    private String inputFile;

    /** Path of the text file the athletes are written to. */
    private String outputFile;

    /**
     * Default no-arg constructor. Sets both the name and the event name
     * to "TBD".
     */
    public Athlete() {
        super("TBD");
        eventName = "TBD";
    }

    /**
     * Constructor that sets the name and the event name to the values
     * passed in.
     *
     * @param inName      the name of the athlete
     * @param inEventName the event the athlete is competing in
     */
    public Athlete(String inName, String inEventName) {
        super(inName);
        eventName = inEventName;
    }

    /**
     * Asks the user for the path of athletes.csv and keeps asking until the
     * path points to an existing file. Then asks for the path of the output
     * file. Both answers are stored in the inputFile and outputFile
     * instance fields.
     */
    public void setFileNames() {
        Scanner keyboard = new Scanner(System.in);
        File check;

        do {
            System.out.print("Enter the path to athletes.csv: ");
            inputFile = keyboard.nextLine().trim();
            check = new File(inputFile);
            if (!check.isFile()) {
                System.out.println("That file was not found, try again.");
            }
        } while (!check.isFile());

        System.out.print("Enter the path for the output file (final.txt): ");
        outputFile = keyboard.nextLine().trim();
    }

    /**
     * Reads the csv file in the inputFile instance field (two columns, four
     * rows, no header row) and creates one Athlete for each line.
     *
     * @return an Athlete array of ARRAY_SIZE elements filled from the file
     * @throws IOException if the file cannot be read
     */
    public Athlete[] csv2Array() throws IOException {
        Athlete[] athletes = new Athlete[ARRAY_SIZE];
        Scanner fileScan = new Scanner(new File(inputFile));
        int index = 0;

        while (fileScan.hasNextLine() && index < ARRAY_SIZE) {
            String line = fileScan.nextLine();
            if (!line.trim().isEmpty()) {
                String[] parts = line.split(",");
                athletes[index] = new Athlete(parts[0].trim(), parts[1].trim());
                index++;
            }
        }

        fileScan.close();
        return athletes;
    }

    /**
     * Setter for the eventName instance field.
     *
     * @param newEventName the new event for this athlete
     */
    public void setEventName(String newEventName) {
        eventName = newEventName;
    }

    /**
     * Appends a message, a column header, and every Athlete in the array to
     * the file in the outputFile instance field. Tabs are used to line up
     * the columns.
     *
     * @param inArray the Athletes to write out
     * @param inMsg   the message written above the header
     * @throws IOException if the output file cannot be written
     */
    public void printArray2File(Athlete[] inArray, String inMsg) throws IOException {
        PrintWriter out = new PrintWriter(new FileWriter(outputFile, true));

        out.println(inMsg);
        out.println("Athlete\t\tEvent Name");
        for (int i = 0; i < inArray.length; i++) {
            out.println(inArray[i].toString());
        }
        out.println();

        out.close();
    }

    /**
     * Returns the athlete's name, a tab, and then the event name.
     *
     * @return the name and event name separated by a tab
     */
    public String toString() {
        return super.toString() + "\t" + eventName;
    }
}