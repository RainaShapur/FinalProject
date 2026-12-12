/**
 * Citizen stores a person's first and last name
 *
 * @author Raina Shapur
 * @version v1.0
 * @since 2026-12-10
 */
public class Citizen
{
   private String firstName;
   private String lastName;

   /**
    * No-arg constructor, sets first and last name to No Name.
    */
   public Citizen()
   {
      firstName = "No Name";
      lastName = "No Name";
   }

   /**
    * Constructor that sets first and last name
    * @param inFirst the first name
    * @param inLast the last name
    */
   public Citizen(String inFirst, String inLast)
   {
      firstName = inFirst;
      lastName = inLast;
   }

   /**
    * Sets the first name.
    * @param inFirst the first name
    */
   public void setFirstName(String inFirst)
   {
      firstName = inFirst;
   }

   /**
    * Gets the first name
    * @return the first name
    */
   public String getFirstName()
   {
      return firstName;
   }

   /**
    * Sets the last name.
    * @param inLast the last name
    */
   public void setLastName(String inLast)
   {
      lastName = inLast;
   }

   /**
    * Gets the last name.
    * @return the last name
    */
   public String getLastName()
   {
      return lastName;
   }

   /**
    * Returns first name, space, and last name.
    * @return the full name
    */
   @Override
   public String toString()
   {
      return firstName + " " + lastName;
   }
}