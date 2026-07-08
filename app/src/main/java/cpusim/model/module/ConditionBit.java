///////////////////////////////////////////////////////////////////////////////
// File:    	ConditionBit.java
// Type:    	java application file
// Author:		Josh Ladieu
// Project: 	CPU Sim
// Date:    	March, 1999
//
// Description:
//   This file contains the code for the ConditionBit module.


///////////////////////////////////////////////////////////////////////////////
// the package in which our project resides

package cpusim.model.module;

import cpusim.model.Machine;
import cpusim.model.Module;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;


/**
 * A condition bit is a specific bit of a register.
 * The bit can be set to 0 or 1 by a SetCondBit microinstruction
 * or it can be set to 1 if an overflow or carry out occurs in an
 * Arithmetic or Increment microinstruction.
 */
public class ConditionBit extends Module
{

    private Register registerField;  //the register containing the bit
    private SimpleObjectProperty<Register> registerProperty;
    private int bitField;    //the index of the bit in the register, bit = 0
    private SimpleIntegerProperty bitProperty;
    //means the left-most or rightmost bit depending on the indexFromRight field in the machine.
    private boolean haltField;  //should machine halt when this bit is set to 1?
    private SimpleBooleanProperty haltProperty;

    /**
     * Constructor
     * @param name name of the condition bit
     * @param machine the machine that contains this condition bit
     * @param register the register that contains the condition bit
     * @param bit the bit of the register that is the condition bit.
     * @param halt  a boolean value.
     *              If this value is true, then the machine will halt
     *              and display a message after the execution of any
     *              microinstruction that causes the bit's value to
     *              be set to 1.
     */
    public ConditionBit(String name, Machine machine, Register register, int bit, boolean halt)
    {
        super(name, machine);
        registerField = register;
        registerProperty = null;
        bitField = bit;
        bitProperty = null;
        haltField = halt;
        haltProperty = null;
    }

    /**
     * getter for the register
     * @return the register object
     */
    public Register getRegister()
    {
        return registerField;
    }

    /**
     * setter for the register
     * @param r new one that will replace the old register
     */
    public void setRegister(Register r)
    {
        registerField = r;
        if (registerProperty != null)
            registerProperty.set(r);
    }

    /**
     * getter for the bit
     * @return the bit value
     */
    public int getBit()
    {
        return bitField;
    }

    /**
     * setter for the bit
     * @param newBit the new value that replaces the old one
     */
    public void setBit(int newBit)
    {
        bitField = newBit;
        if (bitProperty != null)
            bitProperty.set(newBit);
    }

    /**
     * getter for the Halt
     * @return a boolean value if the machine will halt
     */
    public boolean getHalt()
    {
        return haltField;
    }

    /**
     * setter for the Halt
     * @param newHalt the new value that replaces the old one
     */
    public void setHalt(boolean newHalt)
    {
        haltField = newHalt;
        if (haltProperty != null)
            haltProperty.set(newHalt);
    }

    /**
     * get the simple property object
     * @return the simple property object of halt
     */
    public SimpleBooleanProperty haltProperty(){
        if (haltProperty == null) {
            haltProperty = new SimpleBooleanProperty(this, "halt", haltField);
            haltProperty.addListener((obs, old, nue) -> haltField = nue);
        }
        return haltProperty;
    }

    /**
     * return the property for register
     */
    public SimpleObjectProperty<Register> registerProperty() {
        if (registerProperty == null) {
            registerProperty = new SimpleObjectProperty<>(this, "register", registerField);
            registerProperty.addListener((obs, old, nue) -> registerField = nue);
        }
        return registerProperty;
    }

    /**
     * return the property for bit
     */
    public SimpleIntegerProperty bitProperty() {
        if (bitProperty == null) {
            bitProperty = new SimpleIntegerProperty(this, "bit", bitField);
            bitProperty.addListener((obs, old, nue) -> bitField = ((Number) nue).intValue());
        }
        return bitProperty;
    }

    /**
     * clone the whole object
     * @return a clone of this object
     */
    public Object clone()
    {
        return new ConditionBit(getName(), machine, registerField, bitField, haltField);
    }

    /**
     * copies the data from the current module to a specific module
     * @param newConditionBit the micro instruction that will be updated
     */
    public void copyDataTo(Module newConditionBit)
    {
        assert newConditionBit instanceof ConditionBit :
                "Passed non-ConditionBit to ConditionBit.copyDataTo()";
        ConditionBit newBit = (ConditionBit) newConditionBit;
        newBit.setName(getName());
        newBit.setRegister(getRegister());
        newBit.setBit(getBit());
        newBit.setHalt(getHalt());
    }

    /**
     * sets the bit to the given bit value (0 or 1)
     * @param bitValue a given bit value
     */
    public void set(int bitValue)
    {
        assert bitValue == 0 || bitValue == 1 : "Illegal argument: " + bitValue +
                " to ConditionBit.set().";
        int leftShift;
        if (machine.getIndexFromRight()) {
            leftShift = bitField;
        }
        else {
            leftShift = registerField.getWidth() - bitField - 1;
        }
        long mask = 1L << (leftShift);
        long value = registerField.getValue();
        if (bitValue == 1)
            value = value | mask;
        else
            value = value & ~mask;
        //value may be too big for register, so convert it to a negative by shifting
        value = (value << (64 - registerField.getWidth())) >> (64 - registerField.getWidth());
        registerField.setValue(value);
    }

    /**
     * returns true if the bit has value 1
     * @return true if the bit has value 1
     */
    public boolean isSet()
    {
        long registerValue = registerField.getValue();
        
        int leftShift;
        if (machine.getIndexFromRight()) {
            leftShift = 64 - bitField - 1;
        }
        else {
            leftShift = 64 - registerField.getWidth() + bitField;
        }

        registerValue = registerValue << leftShift;
        return registerValue < 0;
    }

    /**
     * returns the XML description
     * @return the XML description
     */
    public String getXMLDescription()
    {
        return "<ConditionBit name=\"" + getHTMLName() +
                "\" bit=\"" + getBit() +
                "\" register=\"" + getRegister().getID() +
                "\" halt=\"" + getHalt() +
                "\" id=\"" + getID() + "\" />";
    }

    /**
     * returns the HTML description
     * @return the HTML description
     */
    public String getHTMLDescription()
    {
        return "<TR><TD>" + getHTMLName() + "</TD><TD>" + getRegister().getHTMLName() +
                "</TD><TD>" + getBit() + "</TD><TD>" + getHalt() + "</TD></TR>";
    }

} // end class ConditionBit
