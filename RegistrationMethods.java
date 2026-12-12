import java.util.Scanner;
import java.io.*;
import java.util.Arrays;

/**
 * RegistrationMethods reads car owners from the csv file, finds overdue and
 * almost-due registrations and then prints lists to the output file in /tmp/.
 *
 * @author Raina Shapur
 * @version v1.0
 * @since 2026-12-10
 */
public class RegistrationMethods
{
   private String inputFileName;
   private String outputFileName;
   public static final int REG_MONTH = 4;
   public static final int REG_YEAR = 2025;

   /**
    * Asks for the input and output file paths.
    * Keeps asking until the input file exists
    */
   public void setFileNames()
   {
      Scanner keyboard = new Scanner(System.in);

      System.out.print("Enter the path to the registrations.csv file (ie c:/tmp/registration.csv): ");
      String path = keyboard.nextLine();
      File file = new File(path);

      while (!file.exists())
      {
         System.out.print("File not found. Enter the path to the registrations.csv file: ");
         path = keyboard.nextLine();
         file = new File(path);
      }
      inputFileName = path;

      System.out.print("Enter the path where output.txt should be saved (ie c:/tmp/output.txt): ");
      outputFileName = keyboard.nextLine();
   }

   /**
    * Counts the data lines in the input file (not the header).
    * @return the number of car owners in the file
    * @throws IOException if the file cannot be read
    */
   public int getArraySize() throws IOException
   {
      File file = new File(inputFileName);
      Scanner input = new Scanner(file);
      int count = 0;

      input.nextLine();   
      while (input.hasNextLine())
      {
         input.nextLine();
         count++;
      }
      input.close();
      return count;
   }

   /**
    * Reads each line of the csv and puts a CarOwner object into the array.
    * @param inArray the array to fill
    * @throws IOException if the file cannot be read
    */
   public void processTextToArray(CarOwner[] inArray) throws IOException
   {
      File file = new File(inputFileName);
      Scanner input = new Scanner(file);
      int element = 0;

      input.nextLine();   
      while (input.hasNextLine())
      {
         String line = input.nextLine();
         String[] parts = line.split(",");
         String last = parts[0];
         String first = parts[1];
         String license = parts[2];
         int month = Integer.parseInt(parts[3]);
         int year = Integer.parseInt(parts[4]);

         inArray[element] = new CarOwner(first, last, license, month, year);
         element++;
      }
      input.close();
   }

   /**
    * Appends a header message and each car owner to the output file.
    * @param inMsg the header message
    * @param inArray the car owners to print
    * @throws IOException if the file cannot be written
    */
   public void printArrayToFile(String inMsg, CarOwner[] inArray) throws IOException
   {
      FileWriter fw = new FileWriter(outputFileName, true);
      PrintWriter output = new PrintWriter(fw);

      output.println(inMsg);
      for (int i = 0; i < inArray.length; i++)
      {
         output.println(inArray[i]);
      }
      output.println();
      output.close();
   }

   /**
    * Finds owners whose registration is over 12 months old.
    * @param inArray all car owners
    * @return an array of overdue car owners
    */
   public CarOwner[] flagOverdueOwners(CarOwner[] inArray)
   {
      int count = 0;

      for (int i = 0; i < inArray.length; i++)
      {
         if (monthsOld(inArray[i]) > 12)
         {
            count++;
         }
      }

      CarOwner[] overdue = new CarOwner[count];
      int index = 0;
      for (int i = 0; i < inArray.length; i++)
      {
         if (monthsOld(inArray[i]) > 12)
         {
            overdue[index] = inArray[i];
            index++;
         }
      }
      return overdue;
   }

   /**
    * Finds owners whose registration is 10 to 12 months old.
    * @param inArray all car owners
    * @return an array of almost-due car owners
    */
   public CarOwner[] flagAlmostDueOwners(CarOwner[] inArray)
   {
      int count = 0;

      for (int i = 0; i < inArray.length; i++)
      {
         if (monthsOld(inArray[i]) >= 10 && monthsOld(inArray[i]) <= 12)
         {
            count++;
         }
      }

      CarOwner[] almostDue = new CarOwner[count];
      int index = 0;
      for (int i = 0; i < inArray.length; i++)
      {
         if (monthsOld(inArray[i]) >= 10 && monthsOld(inArray[i]) <= 12)
         {
            almostDue[index] = inArray[i];
            index++;
         }
      }
      return almostDue;
   }

   /**
    * Calculates how many months old a registration is.
    * @param owner the car owner
    * @return the age of the registration in months
    */
   private int monthsOld(CarOwner owner)
   {
      return (REG_YEAR * 12 + REG_MONTH) - (owner.getYear() * 12 + owner.getMonth());
   }

   /**
    * Gets the output file path
    * @return the output file path
    */
   public String getOutputFileName()
   {
      return outputFileName;
   }
}