/**
 * Person keeps track of a single person's name. It is the parent class
 * of Athlete in the Olympics final exam.
 *
 * @author Luis Castillo
 * @since 12/19/2026
 * @version v1.0
 */
public class Person {

    /** The person's name. */
    private String name;

    /**
     * Default no-arg constructor. Sets the name to "TBD".
     */
    public Person() {
        name = "TBD";
    }

    /**
     * Constructor that sets the name to the value passed in.
     *
     * @param inName the name to store in the name instance field
     */
    public Person(String inName) {
        name = inName;
    }

    /**
     * Setter for the name instance field.
     *
     * @param inName the new name for this person
     */
    public void setName(String inName) {
        name = inName;
    }

    /**
     * Getter for the name instance field.
     *
     * @return the name of this person
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the name instance field as the String form of a Person.
     *
     * @return the name of this person
     */
    public String toString() {
        return name;
    }
}