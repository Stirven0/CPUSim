/**
 * Author: Jinghui Yu
 * Last Editing date: 6/6/2013
 */

package cpusim.model.microinstruction;

import cpusim.ExecutionException;
import cpusim.model.Machine;
import cpusim.model.Microinstruction;
import cpusim.model.Module;
import cpusim.model.module.ConditionBit;
import cpusim.model.module.Register;
import cpusim.util.CPUSimConstants;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;

import java.math.BigInteger;

/**
 * The arithmetic microinstruction use three registers and optionally two condition
 * bits.
 */
public class Arithmetic extends Microinstruction {
    private String type;
    private SimpleStringProperty typeProperty;
    private Register source1;
    private SimpleObjectProperty<Register> source1Property;
    private Register source2;
    private SimpleObjectProperty<Register> source2Property;
    private Register destination;
    private SimpleObjectProperty<Register> destinationProperty;
    private ConditionBit overflowBit;
    private SimpleObjectProperty<ConditionBit> overflowBitProperty;
    private ConditionBit carryBit;
    private SimpleObjectProperty<ConditionBit> carryBitProperty;

    /**
     * Constructor
     * creates a new Increment object with input values.
     *
     * @param name name of the microinstruction.
     * @param machine machine that the microinstruction belongs to.
     * @param type type of logical microinstruction.
     * @param source1 the source1 register.
     * @param source2 the source2 register.
     * @param destination the destination register.
     */
    public Arithmetic(String name, Machine machine,
                   String type,
                   Register source1,
                   Register source2,
                   Register destination,
                   ConditionBit overflowBit,
                   ConditionBit carryBit){
        super(name, machine);
        this.type = type;
        this.typeProperty = null;
        this.source1 = source1;
        this.source1Property = null;
        this.source2 = source2;
        this.source2Property = null;
        this.destination = destination;
        this.destinationProperty = null;
        this.overflowBit = overflowBit;
        this.overflowBitProperty = null;
        this.carryBit = carryBit;
        this.carryBitProperty = null;
    }

    /**
     * returns the register to be calculated.
     * @return the name of the register.
     */
    public Register getSource1(){
        return source1;
    }

    /**
     * updates the register used by the microinstruction.
     * @param newSource1 the new source register for the logical microinstruction.
     */
    public void setSource1(Register newSource1){
        source1 = newSource1;
        if (source1Property != null)
            source1Property.set(newSource1);
    }

    /**
     * returns the register to be calculated.
     * @return the name of the register.
     */
    public Register getSource2(){
        return source2;
    }

    /**
     * updates the register used by the microinstruction.
     * @param newSource2 the new source register for the logical microinstruction.
     */
    public void setSource2(Register newSource2){
        source2 = newSource2;
        if (source2Property != null)
            source2Property.set(newSource2);
    }

    /**
     * returns the register to put result.
     * @return the name of the register.
     */
    public Register getDestination(){
        return destination;
    }

    /**
     * updates the register used by the microinstruction.
     * @param newDestination the new destination for the logical microinstruction.
     */
    public void setDestination(Register newDestination){
        destination = newDestination;
        if (destinationProperty != null)
            destinationProperty.set(newDestination);
    }

    /**
     * returns the type of shift.
     * @return type of shift as a string.
     */
    public String getType(){
        return type;
    }

    /**
     * updates the type used by the microinstruction.
     * @param newType the new string of type.
     */
    public void setType(String newType){
        type = newType;
        if (typeProperty != null)
            typeProperty.set(newType);
    }

    /**
     * returns the overflowBit.
     * @return the overflowBit.
     */
    public ConditionBit getOverflowBit(){
        return overflowBit;
    }

    /**
     * updates the overflowBit value.
     * @param newOverflowBit the new value
     */
    public void setOverflowBit(ConditionBit newOverflowBit){
        overflowBit = newOverflowBit;
        if (overflowBitProperty != null)
            overflowBitProperty.set(newOverflowBit);
    }

    /**
     * returns the carryBit value.
     * @return the carryBit
     */
    public ConditionBit getCarryBit(){
        return carryBit;
    }

    /**
     * updates the carryBit
     * @param newCarryBit the new carry bit
     */
    public void setCarryBit(ConditionBit newCarryBit){
        carryBit = newCarryBit;
        if (carryBitProperty != null)
            carryBitProperty.set(newCarryBit);
    }

    public SimpleStringProperty typeProperty() {
        if (typeProperty == null) {
            typeProperty = new SimpleStringProperty(this, "type", type);
            typeProperty.addListener((obs, old, nue) -> type = nue);
        }
        return typeProperty;
    }

    public SimpleObjectProperty<Register> source1Property() {
        if (source1Property == null) {
            source1Property = new SimpleObjectProperty<>(this, "source1", source1);
            source1Property.addListener((obs, old, nue) -> source1 = nue);
        }
        return source1Property;
    }

    public SimpleObjectProperty<Register> source2Property() {
        if (source2Property == null) {
            source2Property = new SimpleObjectProperty<>(this, "source2", source2);
            source2Property.addListener((obs, old, nue) -> source2 = nue);
        }
        return source2Property;
    }

    public SimpleObjectProperty<Register> destinationProperty() {
        if (destinationProperty == null) {
            destinationProperty = new SimpleObjectProperty<>(this, "destination", destination);
            destinationProperty.addListener((obs, old, nue) -> destination = nue);
        }
        return destinationProperty;
    }

    public SimpleObjectProperty<ConditionBit> overflowBitProperty() {
        if (overflowBitProperty == null) {
            overflowBitProperty = new SimpleObjectProperty<>(this, "overflowBit", overflowBit);
            overflowBitProperty.addListener((obs, old, nue) -> overflowBit = nue);
        }
        return overflowBitProperty;
    }

    public SimpleObjectProperty<ConditionBit> carryBitProperty() {
        if (carryBitProperty == null) {
            carryBitProperty = new SimpleObjectProperty<>(this, "carryBit", carryBit);
            carryBitProperty.addListener((obs, old, nue) -> carryBit = nue);
        }
        return carryBitProperty;
    }

    /**
     * execute the micro instruction from machine
     */
    public void execute()
    {
        long value1 = source1.getValue();
        long value2 = source2.getValue();
        BigInteger op1 = BigInteger.valueOf(value1);
        BigInteger op2 = BigInteger.valueOf(value2);
        int width = destination.getWidth();
        BigInteger twoToWidthMinusOne = BigInteger.valueOf(2).pow(width-1);
        BigInteger result = null;

        if (type.equals("ADD"))
            result = op1.add(op2);
        else if (type.equals("SUBTRACT"))
            result = op1.subtract(op2);
        else if (type.equals("MULTIPLY"))
            result = op1.multiply(op2);
        else if (type.equals("DIVIDE"))
            if (op2.compareTo(BigInteger.ZERO) == 0)
                throw new ExecutionException("There was an " +
                        "attempt to divide by 0.");
            else
                result = op1.divide(op2);

        //set overflow bit if necessary
        if (result.compareTo(twoToWidthMinusOne) >= 0 ||
                result.compareTo(twoToWidthMinusOne.negate()) < 0)
            overflowBit.set(1);
        else
            overflowBit.set(0);

        //set the carry bit if necessary
        if (type.equals("ADD") &&
                ((value1 < 0 && value2 < 0) ||
                        (value1 < 0 && value2 >= -value1) ||
                        (value2 < 0 && value1 >= -value2)))
            carryBit.set(1);
        else
            carryBit.set(0);

        //save the result
        long longResult = result.longValue();
        destination.setValue((longResult << (64 - width)) >> (64 - width));
    }

    /**
     * returns the class of the microinstruction
     * @return the class of the microinstruction
     */
    @Override
    public String getMicroClass() {
        return "arithmetic";
    }

    /**
     * duplicate the set class and return a copy of the original Set class.
     * @return a copy of the Set class
     */
    public Object clone(){
        return new Arithmetic(getName(), machine, getType(), getSource1(),getSource2(),
                getDestination(),getOverflowBit(),getCarryBit());
    }

    /**
     * copies the data from the current micro to a specific micro
     * @param oldMicro the micro instruction that will be updated
     */
    public void copyDataTo(Microinstruction oldMicro)
    {
        assert oldMicro instanceof Arithmetic :
                "Passed non-Arithmetic to Arithmetic.copyDataTo()";
        Arithmetic newArithmetic = (Arithmetic) oldMicro;
        newArithmetic.setName(getName());
        newArithmetic.setType(getType());
        newArithmetic.setSource1(getSource1());
        newArithmetic.setSource2(getSource2());
        newArithmetic.setDestination(getDestination());
        newArithmetic.setOverflowBit(getOverflowBit());
        newArithmetic.setCarryBit(getCarryBit());
    }

    /**
     * returns the XML description
     * @return the XML description
     */
    public String getXMLDescription(){
        return "<Arithmetic name=\"" + getHTMLName() +
                "\" type=\"" + getType() +
                "\" source1=\"" + getSource1().getID() +
                "\" source2=\"" + getSource2().getID() +
                "\" destination=\"" + getDestination().getID() +
                (overflowBit != CPUSimConstants.NO_CONDITIONBIT ?
                        "\" overflowBit=\"" + getOverflowBit().getID() : "") +
                (carryBit != CPUSimConstants.NO_CONDITIONBIT ?
                        "\" carryBit=\"" + getCarryBit().getID() : "") +
                "\" id=\"" + getID() + "\" />";
    }

    /**
     * returns the HTML description
     * @return the HTML description
     */
    public String getHTMLDescription(){
        return "<TR><TD>" + getHTMLName() + "</TD><TD>" + getType() +
                "</TD><TD>" + getSource1().getHTMLName() + "</TD><TD>" +
                getSource2().getHTMLName() +
                "</TD><TD>" + getDestination().getHTMLName() + "</TD><TD>" +
                getOverflowBit().getHTMLName() +
                "</TD><TD>" + getCarryBit().getHTMLName() + "</TD></TR>";
    }

    /**
     * returns true if this microinstruction uses m
     * (so if m is modified, this micro may need to be modified.
     * @param m the module that holds the microinstruction
     * @return boolean value true if this micro used the module
     */
    public boolean uses(Module m){
        return (m == source1 || m == source2 || m == destination
                || m == carryBit || m == overflowBit);
    }
}
