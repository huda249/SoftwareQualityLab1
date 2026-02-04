package com.ontariotechu.sofe3980U;

import org.joda.time.LocalTime;

/**
 * Hello world!
 *
 */
public class App 
{
    /**
     * Main program:  The entry point of the program. The local time will be printed first,
     *      Then it will create two binary variables, perform operations and print the results.
     *
     * @param args: not used
     */
    public static void main( String[] args )
    {
        LocalTime currentTime = new LocalTime();
        System.out.println("The current local time is: " + currentTime);
        
        // Create two binary numbers
        Binary binary1 = new Binary("1010");
        Binary binary2 = new Binary("1100");
        
        System.out.println("\nFirst binary number is: " + binary1.getValue());
        System.out.println("Second binary number is: " + binary2.getValue());
        
        // Perform and display all operations
        System.out.println("\n--- Binary Operations ---");
        
        Binary sum = Binary.add(binary1, binary2);
        System.out.println("Addition: " + binary1.getValue() + " + " + binary2.getValue() + " = " + sum.getValue());
        
        Binary orResult = Binary.or(binary1, binary2);
        System.out.println("Bitwise OR: " + binary1.getValue() + " | " + binary2.getValue() + " = " + orResult.getValue());
        
        Binary andResult = Binary.and(binary1, binary2);
        System.out.println("Bitwise AND: " + binary1.getValue() + " & " + binary2.getValue() + " = " + andResult.getValue());
        
        Binary multiplyResult = Binary.multiply(binary1, binary2);
        System.out.println("Multiplication: " + binary1.getValue() + " * " + binary2.getValue() + " = " + multiplyResult.getValue());
        
        // Additional example with different numbers
        System.out.println("\n--- Additional Example ---");
        Binary binary3 = new Binary("111");
        Binary binary4 = new Binary("101");
        
        System.out.println("Third binary number is: " + binary3.getValue());
        System.out.println("Fourth binary number is: " + binary4.getValue());
        
        System.out.println("Multiplication: " + binary3.getValue() + " * " + binary4.getValue() + " = " + Binary.multiply(binary3, binary4).getValue());
    }
}