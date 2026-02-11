package TowerOfHanoi;

/**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
 *<pre>
 * Class         InvalidDiskException
 * File          InvalidDiskException.java
 * Description   A custom exception class used to handle disk-related errors,
 * such as input values outside the range of 1 to MAX_DISKS.
 * @author       <i>Young Min Kim</i>
 * Environment   PC, Windows 11, jdk 25, NetBeans 28
 * Date          2/3/2026
 * History log   2/3/2026
 * @version      1.0.0
 * @see          java.lang.Exception
 * </pre>
 *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
public class InvalidDiskException extends Exception 
{
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Constructor   InvalidDiskException()
     * Description   Default constructor that passes a generic error message
     * to the parent Exception class.
     * @author       <i>Young Min Kim</i>
     * Date          2/3/2026
     *</pre>
     *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public InvalidDiskException() 
    {
        super("Invalid number of disks entered.");
    }

    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Constructor   InvalidDiskException()
     * Description   Overloaded constructor that accepts a custom error message.
     * @param        message String
     * @author       <i>Young Min Kim</i>
     * Date          2/3/2026
     *</pre>
     *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public InvalidDiskException(String message) 
    {
        super(message);
    }
}