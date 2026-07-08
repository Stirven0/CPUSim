/**
 * auther: Jinghui Yu
 * last editing date: 6/5/2013
 */

package cpusim.model.microinstruction;

import cpusim.model.Machine;
import cpusim.model.Microinstruction;
import cpusim.model.Module;
import cpusim.model.module.Register;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleLongProperty;
import javafx.beans.property.SimpleObjectProperty;

/**
 * The Set microinstruction allows the computer to set the contents
 * of any contiguous set of bits in any register to any fixed value.
 */
public class CpusimSet extends Microinstruction{

    private Register register;
    private SimpleObjectProperty<Register> registerProperty;
    private int start;
    private SimpleIntegerProperty startProperty;
    private int numBits;
    private SimpleIntegerProperty numBitsProperty;
    private long value;
    private SimpleLongProperty valueProperty;

    /**
     * Constructor
     * creates a new Set object with input values.
     *
     * @param name name of the microinstruction.
     * @param register the register whose bits are to be set.
     * @param machine the machine that the microinstruction belongs to.
     * @param start the leftmost or rightmost bit of the register that is to be set.
     * @param numBits the number of consecutive bits in the register to be set.
     * @param value the base-10 value to which the bits are to be set.
     */
    public CpusimSet(String name, Machine machine,
                     Register register,
                     Integer start,
                     Integer numBits,
                     Long value){
        super(name, machine);
        this.register = register;
        this.registerProperty = null;
        this.start = start;
        this.startProperty = null;
        this.numBits = numBits;
        this.numBitsProperty = null;
        this.value = value;
        this.valueProperty = null;
    }


    /**
     * @return the Register in the set microinstruction.
     */
    public Register getRegister(){
        return register;
    }

    /**
     * updates the register used by the microinstruction.
     * @param newRegister the new selected Register for the set microinstruction.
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

    public SimpleLongProperty valueProperty() {
        if (valueProperty == null) {
            valueProperty = new SimpleLongProperty(this, "value", value);
            valueProperty.addListener((obs, old, nue) -> value = ((Number) nue).longValue());
        }
        return valueProperty;
    }

    /**
     * returns the class of the microinstruction
     * @return the class of the microinstruction
     */
    @Override
    public String getMicroClass(){
        return "set";
    }

    /**
     * duplicate the set class and return a copy of the original Set class.
     * @return a copy of the Set class
     */
    public Object clone(){
        return new CpusimSet(getName(),machine,getRegister(),getStart(),getNumBits(),getValue());
    }

    /**
     * execute the micro instruction from machine
     */
    public void execute()
    {
        //shift all the bits in the register to the leftmost bits possible
        int fullShift = 64 - register.getWidth();
        long registerValue = register.getValue() << (fullShift);

        //set certain shift values depending on whether we are indexing from the
        //right or the left
        int rightOffsetShift;
        int leftOffsetShift;
        int valueRightShift;
        if (!machine.getIndexFromRight()){
            rightOffsetShift = 64 - start;
            leftOffsetShift = start + numBits;
            valueRightShift = start;
        }
        else{
            rightOffsetShift = fullShift + numBits + start;
            leftOffsetShift = register.getWidth() - start;
            valueRightShift = register.getWidth() - start - numBits;
        }

        //NOTE: java doesn't allow shifts of greater than 63, so we manually set
        //the values of left and right part if the shift is 64

        //clear the right bits of the register
        long leftPart = 0;
        if (rightOffsetShift != 64)
            leftPart = (registerValue >>> rightOffsetShift) << rightOffsetShift;

        //put the value bits in the correct place
        long middlePart = (value << (64 - numBits)) >>> valueRightShift;

        //clear the left bits of the register
        long rightPart = 0;
        if(leftOffsetShift != 64)
            rightPart = (registerValue << leftOffsetShift) >>> leftOffsetShift;

        //fromRootController the resulting value and puit it in the register
        long result = (leftPart | middlePart | rightPart) >> (fullShift);
        register.setValue(result);
    }

    /**
     * copies the data from the current micro to a specific micro
     * @param oldMicro the micro instruction that will be updated
     */
    public void copyDataTo(Microinstruction oldMicro){
        assert oldMicro instanceof CpusimSet :
                "Passed non-Set to Set.copyDataTo()";
        CpusimSet newSet = (CpusimSet) oldMicro;
        newSet.setName(getName());
        newSet.setRegister(getRegister());
        newSet.setStart(getStart());
        newSet.setNumBits(getNumBits());
        newSet.setValue(getValue());
    }

    /**
     * returns the XML description
     * @return the XML description
     */
    public String getXMLDescription(){
        return "<Set name=\"" + getHTMLName() +
                "\" register=\"" + getRegister().getID() +
                "\" start=\"" + getStart() +
                "\" numBits=\"" + getNumBits() +
                "\" value=\"" + getValue() +
                "\" id=\"" + getID() + "\" />";
    }

    /**
     * returns the HTML description
     * @return the HTML description
     */
    public String getHTMLDescription(){
        return "<TR><TD>" + getHTMLName() + "</TD><TD>" + getRegister().getHTMLName() +
                "</TD><TD>" + getStart() + "</TD><TD>" + getNumBits() +
                "</TD><TD>" + getValue() + "</TD></TR>";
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
