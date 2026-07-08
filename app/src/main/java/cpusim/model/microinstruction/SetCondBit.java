/**
 * Author: Jinghui Yu
 * Last editing date: 6/6/2013
 */

package cpusim.model.microinstruction;

import cpusim.model.Machine;
import cpusim.model.Microinstruction;
import cpusim.model.Module;
import cpusim.model.module.ConditionBit;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;

/**
 * The branch microinstruction is identical to the Test microinstruction except
 * that it is an unconditional jump.
 */
public class SetCondBit extends Microinstruction {
    private String value;
    private SimpleStringProperty valueProperty;
    private ConditionBit bit;
    private SimpleObjectProperty<ConditionBit> bitProperty;

    /**
     * Constructor
     * creates a new Branch object with input values.
     *
     * @param name name of the microinstruction.
     * @param machine the machine that the microinstruction belongs to.
     * @param bit set the conditional bit.
     * @param value size of the relative jump.
     */
    public SetCondBit(String name, Machine machine, ConditionBit bit, String value){
        super(name, machine);
        this.value = value;
        this.valueProperty = null;
        this.bit = bit;
        this.bitProperty = null;
    }

    /**
     * returns the fixed value stored in the set microinstruction.
     *
     * @return the integer value of the field.
     */
    public ConditionBit getBit(){
        return bit;
    }

    /**
     * updates the fixed value stored in the set microinstruction.
     *
     * @param newBit the new value for the field.
     */
    public void setBit(ConditionBit newBit){
        bit = newBit;
        if (bitProperty != null)
            bitProperty.set(newBit);
    }

    /**
     * returns the fixed value stored in the set microinstruction.
     *
     * @return the integer value of the field.
     */
    public String getValue(){
        return value;
    }

    /**
     * updates the fixed value stored in the set microinstruction.
     *
     * @param newValue the new value for the field.
     */
    public void setValue(String newValue){
        value = newValue;
        if (valueProperty != null)
            valueProperty.set(newValue);
    }

    public SimpleStringProperty valueProperty() {
        if (valueProperty == null) {
            valueProperty = new SimpleStringProperty(this, "value", value);
            valueProperty.addListener((obs, old, nue) -> value = nue);
        }
        return valueProperty;
    }

    public SimpleObjectProperty<ConditionBit> bitProperty() {
        if (bitProperty == null) {
            bitProperty = new SimpleObjectProperty<>(this, "bit", bit);
            bitProperty.addListener((obs, old, nue) -> bit = nue);
        }
        return bitProperty;
    }

    /**
     * returns the class of the microinstruction
     * @return the class of the microinstruction
     */
    @Override
    public String getMicroClass(){
        return "setCondBit";
    }

    /**
     * duplicate the set class and return a copy of the original Set class.       *
     * @return a copy of the Set class
     */
    public Object clone(){
        return new SetCondBit(getName(),machine,getBit(),getValue());
    }

    /**
     * copies the data from the current micro to a specific micro
     * @param oldMicro the micro instruction that will be updated
     */
    public void copyDataTo(Microinstruction oldMicro)
    {
        assert oldMicro instanceof SetCondBit :
                "Passed non-SetCondBit to SetCondBit.copyDataTo()";
        SetCondBit newSetCondBit = (SetCondBit) oldMicro;
        newSetCondBit.setName(getName());
        newSetCondBit.setBit(getBit());
        newSetCondBit.setValue(getValue());
    }

    /**
     * execute the micro instruction from machine
     */
    public void execute()
    {
        bit.set((value.equals("0") ? 0 : 1));
    }

    /**
     * returns the XML description
     * @return the XML description
     */
    public String getXMLDescription(){
        return "<SetCondBit name=\"" + getHTMLName() +
                "\" bit=\"" + getBit().getID() +
                "\" value=\"" + getValue() +
                "\" id=\"" + getID() + "\" />";
    }

    /**
     * returns the HTML description
     * @return the HTML description
     */
    public String getHTMLDescription(){
        return "<TR><TD>" + getHTMLName() +
                "</TD><TD>" + getBit().getHTMLName() +
                "</TD><TD>" + getValue() +
                "</TD></TR>";
    }

    /**
     * returns true if this microinstruction uses m
     * (so if m is modified, this micro may need to be modified.
     * @param m the module that holds the microinstruction
     * @return boolean value true if this micro used the module
     */
    public boolean uses(Module m){
        return (m == bit);
    }
}
