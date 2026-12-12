import java.io.*;

/**
 * RegistrationDemo runs the Looney Tunes DMV registration program
 *
 * @author Raina Shapur
 * @version v1.0
 * @since 2026-12-10
 */
public class RegistrationDemo
{
   /**
    * Main method that runs the program.
    * @param args not used
    * @throws IOException if a file cannot be read or written
    */
   public static void main(String[] args) throws IOException
   {
      RegistrationMethods dmv = new RegistrationMethods();
      dmv.setFileNames();

      int size = dmv.getArraySize();
      CarOwner[] ltState = new CarOwner[size];
      dmv.processTextToArray(ltState);
      dmv.printArrayToFile("List of Car Owners", ltState);

      CarOwner[] overdue = dmv.flagOverdueOwners(ltState);
      dmv.printArrayToFile("Owners with Expired Registration", overdue);

      CarOwner[] almostDue = dmv.flagAlmostDueOwners(ltState);
      dmv.printArrayToFile("Owners with registration expiring in three months or less", almostDue);

      System.out.println("The output file can be found at: " + dmv.getOutputFileName());
   }
}