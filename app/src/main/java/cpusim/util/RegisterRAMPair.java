///////////////////////////////////////////////////////////////////////////////
// File:    	RegisterRAMPair.java
// Author:		Dale Skrien
// Project: 	CPU Sim
// Date:    	June, 2001
//
// Description:
//   This file contains the object that contains the info
//   for the highlighting
//   of the rows of RAM during stepping.


///////////////////////////////////////////////////////////////////////////////
// the package in which our file resides

package cpusim.util;

import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import cpusim.model.module.RAM;
import cpusim.model.module.Register;


/**
 * Holds a Register and a RAM for the purpose of highlighting.
 * The RAM cell whose address is in the register is highlighted when in Debug mode.
 */
public class RegisterRAMPair implements Cloneable {

	private Register register;
	private SimpleObjectProperty<Register> registerProperty;
	private RAM ram;
	private SimpleObjectProperty<RAM> ramProperty;

	/**
     * if true, always highlight with the current value, not just at the start of a cycle
     *         otherwise, update highlighting only at the start of a cycle
     */
	public boolean dynamic;
    private SimpleBooleanProperty dynamicProperty;
    /**
     * the value in the register at the start of the current cycle.  It is preserved
     * here as the cycle is executed.
     */
    private int addressAtStart;

    //constructor
    public RegisterRAMPair(Register theRegister, RAM theRAM, boolean dyn) {
        register = theRegister;
        registerProperty = null;
        ram = theRAM;
        ramProperty = null;
        dynamic = dyn;
        dynamicProperty = null;
        addressAtStart = 0;
    }

    //getters and setters
    public Register getRegister() {
        return register;
    }

    public RAM getRam() {
        return ram;
    }

    public boolean isDynamic() {
        return dynamic;
    }

    public int getAddressAtStart() {
        return addressAtStart;
    }

    public void setRegister(Register r) {
        register = r;
        if (registerProperty != null)
            registerProperty.set(r);
    }

    public void setRam(RAM r) {
        ram = r;
        if (ramProperty != null)
            ramProperty.set(r);
    }

    public void setDynamic(boolean d) {
        dynamic = d;
        if (dynamicProperty != null)
            dynamicProperty.set(d);
    }

    public void setAddressAtStart(int a) {
    	addressAtStart = a;
    }

    ////////////////Getters ////////////////
    public SimpleObjectProperty<Register> registerProperty() {
        if (registerProperty == null) {
            registerProperty = new SimpleObjectProperty<>(this, "register", register);
            registerProperty.addListener((obs, old, nue) -> register = nue);
        }
    	return registerProperty;
    }

    public SimpleObjectProperty<RAM> ramProperty() {
        if (ramProperty == null) {
            ramProperty = new SimpleObjectProperty<>(this, "ram", ram);
            ramProperty.addListener((obs, old, nue) -> ram = nue);
        }
    	return ramProperty;
    }

    public SimpleBooleanProperty dynamicProperty() {
        if (dynamicProperty == null) {
            dynamicProperty = new SimpleBooleanProperty(this, "dynamic", dynamic);
            dynamicProperty.addListener((obs, old, nue) -> dynamic = nue);
        }
    	return dynamicProperty;
    }

    /**
     * Gives a clone of the current
     * RegisterRAM pair. Must be casted from
     * an Object to RegisterRAMPair.
     *
     * @return a clone of the current
     * RegisterRAM pair
     */
    public RegisterRAMPair clone() {
        return new RegisterRAMPair(register, ram, dynamic);
    }

    public String getXMLDescription() {
        return "<RegisterRAMPair register=\"" + register.getID() +
                "\" ram=\"" + ram.getID() + "\" dynamic=\"" +
                (dynamic ? "true" : "false") + "\" />";
    }

}
