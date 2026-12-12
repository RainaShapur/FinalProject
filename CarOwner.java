/**
 * CarOwner is a Citizen who has license plate and a registration month and year
 *
 * @author Raina Shapur
 * @version v1.0
 * @since 2026-12-10
 */
public class CarOwner extends Citizen
{
   private String license;
   private int month;
   private int year;

   /**
    * No-arg constructor. Sets names to "No Name", license to "Not Assigned",
    * and month and year to 0.
    */
   public CarOwner()
   {
      super();
      license = "Not Assigned";
      month = 0;
      year = 0;
   }

   /**
    * Constructor that sets all fields
    * @param inFirst the first name
    * @param inLast the last name
    * @param inLicense the license plate
    * @param inMonth the registration month
    * @param inYear the registration year
    */
   public CarOwner(String inFirst, String inLast, String inLicense, int inMonth, int inYear)
   {
      super(inFirst, inLast);
      license = inLicense;
      month = inMonth;
      year = inYear;
   }

   /**
    * Sets the license
    * @param inLicense the license plate
    */
   public void setLicense(String inLicense)
   {
      license = inLicense;
   }

   /**
    * Gets the license
    * @return the license plate
    */
   public String getLicense()
   {
      return license;
   }

   /**
    * Sets the registration month.
    * @param inMonth the registration month
    */
   public void setMonth(int inMonth)
   {
      month = inMonth;
   }

   /**
    * Gets the registration month.
    * @return the registration month
    */
   public int getMonth()
   {
      return month;
   }

   /**
    * Sets the registration year.
    * @param inYear the registration year
    */
   public void setYear(int inYear)
   {
      year = inYear;
   }

   /**
    * Gets the registration year.
    * @return the registration year
    */
   public int getYear()
   {
      return year;
   }

   /**
    * Returns the name, license, and month/ year.
    * @return the car owner info
    */
   @Override
   public String toString()
   {
      return super.toString() + "\t\t" + license + "\t\t" + month + "/" + year;
   }
}