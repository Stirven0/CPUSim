/**
 * auther: Jinghui Yu
 * last edit date: 6/4/2013
 */

package cpusim.model.microinstruction;

import cpusim.model.Machine;
import cpusim.model.Microinstruction;
import cpusim.model.Module;
import cpusim.model.module.Register;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleLongProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;

/**
 * The Test microinstruction allows the computer to jump to other microinstructions
 * within the current fetch or execute sequence.
 */

public class Test extends Microinstruction {
    private Register register;
    private SimpleObjectProperty<Register> registerProperty;
    private int start;
    private SimpleIntegerProperty startProperty;
    private int numBits;
    private SimpleIntegerProperty numBitsProperty;
    private String comparison;
    private SimpleStringProperty comparisonProperty;
    private long value;
    private SimpleLongProperty valueProperty;
    private int omission;
    private SimpleIntegerProperty omissionProperty;

    /**
     * Constructor
     * creates a new Test object with input values.
     *
     * @param name name of the microinstruction.
     * @param machine the machine that the microinstruction belongs to.
     * @param register the register whose value is to be tested.
     * @param start an integer indicating the leftmost or rightmost bit to be tested.
     * @param numBits a non-negative integer indicating the number of bits to be tested.
     * @param comparison the type of comparison be done.
     * @param value the integer to be compared with the part of the register.
     * @param omission an integer indicating the size of the relative jump.
     */
    public Test(String name, Machine machine,
               Register register,
               Integer start,
               Integer numBits,
               String comparison,
               Long value,
               Integer omission){
        super(name, machine);
        this.register = register;
        this.registerProperty = null;
        this.start = start;
        this.startProperty = null;
        this.numBits = numBits;
        this.numBitsProperty = null;
        this.comparison = comparison;
        this.comparisonProperty = null;
        this.value = value;
        this.valueProperty = null;
        this.omission = omission;
        this.omissionProperty = null;
    }

    /**
     * returns the name of the set microinstruction as a string.
     * @return the name of the set microinstruction.
     */
    public Register getRegister(){
        return register;
    }

    /**
     * updates the register used by the microinstruction.
     * @param newRegister the new selected register for the set microinstruction.
     */
    public void setRegister(Register newRegister){
        register = newRegister;
        if (registerProperty != null)
            registerProperty.set(newRegister);
    }

    /**
     * returns the index of the start bit of the microinstruction.
     * @return the integer value of the index.
     */
    public Integer getStart(){
        return start;
    }

    /**
     * updates the index of the start bit of the microinstruction.
     * @param newStart the new index of the start bit for the set microinstruction.
     */
    public void setStart(Integer newStart){
        start = newStart;
        if (startProperty != null)
            startProperty.set(newStart);
    }

    /**
     * returns the number of bits of the value.
     * @return the integer value of the number of bits.
     */
    public Integer getNumBits(){
        return numBits;
    }

    /**
     * updates the number of bits of the value.
     * @param newNumbits the new value of the number of bits.
     */
    public void setNumBits(Integer newNumbits){
        numBits = newNumbits;
        if (numBitsProperty != null)
            numBitsProperty.set(newNumbits);
    }

    /**
     * returns the type of comparison of the test instruction.
     * @return the type of comparison of the test instruction as string.
     */
    public String getComparison(){
        return comparison;
    }

    /**
     * updates the type of comparison.
     * @param newComparison the new type of the comparison.
     */
    public void setComparison(String newComparison){
        comparison = newComparison;
        if (comparisonProperty != null)
            comparisonProperty.set(newComparison);
    }

    /**
     * returns the fixed value stored in the set microinstruction.
     * @return the integer value of the field.
     */
    public Long getValue(){
        return value;
    }

    /**
     * updates the fixed value stored in the set microinstruction.
     * @param newValue the new value for the field.
     */
    public void setValue(Long newValue){
        value = newValue;
        if (valueProperty != null)
            valueProperty.set(newValue);
    }

    /**
     * returns the number of bits to jump.
     * @return the integer value of omission.
     */
    public Integer getOmission(){
        return omission;
    }

    /**
     * update the integer indicating the size of the relative jump.
     * @param newOmission the new number of bits to jump.
     */
    public void setOmission(Integer newOmission){
        omission = newOmission;
        if (omissionProperty != null)
            omissionProperty.set(newOmission);
    }

    public SimpleObjectProperty<Register> registerProperty() {
        if (registerProperty == null) {
            registerProperty = new SimpleObjectProperty<>(this, "register", register);
            registerProperty.addListener((obs, old, nue) -> register = nue);
        }
        return registerProperty;
    }

    public SimpleIntegerProperty startProperty() {
        if (startProperty == null) {
            startProperty = new SimpleIntegerProperty(this, "start", start);
            startProperty.addListener((obs, old, nue) -> start = ((Number) nue).intValue());
        }
        return startProperty;
    }

    public SimpleIntegerProperty numBitsProperty() {
        if (numBitsProperty == null) {
            numBitsProperty = new SimpleIntegerProperty(this, "numBits", numBits);
            numBitsProperty.addListener((obs, old, nue) -> numBits = ((Number) nue).intValue());
        }
        return numBitsProperty;
    }

    public SimpleStringProperty comparisonProperty() {
        if (comparisonProperty == null) {
            comparisonProperty = new SimpleStringProperty(this, "comparison", comparison);
            comparisonProperty.addListener((obs, old, nue) -> comparison = nue);
        }
        return comparisonProperty;
    }

    public SimpleLongProperty valueProperty() {
        if (valueProperty == null) {
            valueProperty = new SimpleLongProperty(this, "value", value);
            valueProperty.addListener((obs, old, nue) -> value = ((Number) nue).longValue());
        }
        return valueProperty;
    }

    public SimpleIntegerProperty omissionProperty() {
        if (omissionProperty == null) {
            omissionProperty = new SimpleIntegerProperty(this, "omission", omission);
            omissionProperty.addListener((obs, old, nue) -> omission = ((Number) nue).intValue());
        }
        return omissionProperty;
    }

    /**
     * duplicate the set class and return a copy of the original Set class.
     * @return a copy of the Set class
     */
    public Object clone(){
        return new Test(getName(),machine,getRegister(),getStart(),getNumBits(),
                getComparison(),getValue(),getOmission());
    }

    /**
     * returns the class of the microinstruction
     * @return the class of the microinstruction
     */
    @Override
    public String getMicroClass(){
        return "test";
    }

    /**
     * execute the micro instruction from machine
     */
    public void execute()
    {
        String comparison = this.comparison;
        long registerValue = register.getValue();
        int width = register.getWidth();
        int leftShift;
        int rightShift = 64 - numBits;

        //set leftShift differently depending on whether we are indexing from the
        //right or the left
        if (!machine.getIndexFromRight()){
            leftShift = 64 - width + start;
        }
        else{
            leftShift = 64 - start - numBits;
        }
        //compare both the signed and unsigned values of the segment
        //of the register?  Does that make sense for GT, LT, GE, LE?
        //Just use both values for EQ and NE?
        long signedSegment =
                (registerValue << leftShift) >> (rightShift);
        long unsignedSegment = signedSegment;
        if (numBits < 64 && signedSegment < 0)
            unsignedSegment = signedSegment + (1L << numBits);
        if (comparison.equals("EQ")) {
            if (signedSegment == value || unsignedSegment == value)
                machine.getControlUnit().incrementMicroIndex(omission);
        }
        else if (comparison.equals("NE")) {
            if (signedSegment != value && unsignedSegment != value)
                machine.getControlUnit().incrementMicroIndex(omission);
        }
        else if (comparison.equals("LT")) {
            if (signedSegment < value)
                machine.getControlUnit().incrementMicroIndex(omission);
        }
        else if (comparison.equals("GT")) {
            if (signedSegment > value)
                machine.getControlUnit().incrementMicroIndex(omission);
        }
        else if (comparison.equals("LE")) {
            if (signedSegment <= value)
                machine.getControlUnit().incrementMicroIndex(omission);
        }
        else {
            assert comparison.equals("GE") : "Illegal comparison in " +
                    "Test microinstruction " + getName();
            if (signedSegment >= value)
                machine.getControlUnit().incrementMicroIndex(omission);
        }
    }

    /**
     * copies the data from the current micro to a specific micro
     * @param oldMicro the micro instruction that will be updated
     */
    public void copyDataTo(Microinstruction oldMicro)
    {
        assert oldMicro instanceof Test :
                "Passed non-Test to Test.copyDataTo()";
        Test newTest = (Test) oldMicro;
        newTest.setName(getName());
        newTest.setRegister(getRegister());
        newTest.setStart(getStart());
        newTest.setNumBits(getNumBits());
        newTest.setComparison(getComparison());
        newTest.setValue(getValue());
        newTest.setOmission(getOmission());
    }

    /**
     * returns the XML description
     * @return the XML description
     */
    public String getXMLDescription(){
        return "<Test name=\"" + getHTMLName() +
                "\" register=\"" + getRegister().getID() +
                "\" start=\"" + getStart() +
                "\" numBits=\"" + getNumBits() +
                "\" comparison=\"" + getComparison() +
                "\" value=\"" + getValue() +
                "\" omission=\"" + getOmission() +
                "\" id=\"" + getID() + "\" />";
    }

    /**
     * returns the HTML description
     * @return the HTML description
     */
    public String getHTMLDescription(){
        return "<TR><TD>" + getHTMLName() + "</TD><TD>" + getRegister().getHTMLName() +
                "</TD><TD>" + getStart() + "</TD><TD>" + getNumBits() +
                "</TD><TD>" + getComparison() + "</TD><TD>" + getValue() +
                "</TD><TD>" + getOmission() + "</TD></TR>";
    }

    /**
     * returns true if this microinstruction uses m
     * (so if m is modified, this micro may need to be modified.
     * @param m the module that holds the microinstruction
     * @return boolean value true if this micro used the module
     */
    public boolean uses(Module m){
        return (m == register);
    }

}
