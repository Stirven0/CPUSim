package cpusim.model.microinstruction;

import cpusim.model.Machine;
import cpusim.model.Microinstruction;
import cpusim.model.Module;
import cpusim.model.module.Register;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;

/**
 * The logical microinstructions perform the bit operations of AND, OR, NOT, NAND,
 * NOR, or XOR on the specified registers.
 */
public class Logical extends Microinstruction {
    private String type;
    private SimpleStringProperty typeProperty;
    private Register source1;
    private SimpleObjectProperty<Register> source1Property;
    private Register source2;
    private SimpleObjectProperty<Register> source2Property;
    private Register destination;
    private SimpleObjectProperty<Register> destinationProperty;

    /**
     * Constructor
     * creates a new Increment object with input values.
     *
     * @param name name of the microinstruction.
     * @param machine the machine that the microinstruction belongs to.
     * @param type type of logical microinstruction.
     * @param source1 the source1 register.
     * @param source2 the source2 register.
     * @param destination the destination register.
     */
    public Logical(String name, Machine machine,
                   String type,
                   Register source1,
                   Register source2,
                   Register destination){
        super(name, machine);
        this.type = type;
        this.typeProperty = null;
        this.source1 = source1;
        this.source1Property = null;
        this.source2 = source2;
        this.source2Property = null;
        this.destination = destination;
        this.destinationProperty = null;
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

    /**
     * returns the class of the microinstruction
     * @return the class of the microinstruction
     */
    @Override
    public String getMicroClass(){
        return "logical";
    }

    /**
     * duplicate the set class and return a copy of the original Set class.
     * @return a copy of the Set class
     */
    public Object clone(){
        return new Logical(getName(),machine,getType(), getSource1(),getSource2(),getDestination());
    }

    /**
     * copies the data from the current micro to a specific micro
     * @param oldMicro the micro instruction that will be updated
     */
    public void copyDataTo(Microinstruction oldMicro)
    {
        assert oldMicro instanceof Logical :
                "Passed non-Logical to Logical.copyDataTo()";
        Logical newLogical = (Logical) oldMicro;
        newLogical.setName(getName());
        newLogical.setType(getType());
        newLogical.setSource1(getSource1());
        newLogical.setSource2(getSource2());
        newLogical.setDestination(getDestination());
    }

    /**
     * execute the micro instruction from machine
     */
    public void execute()
    {
        long op1 = source1.getValue();
        long op2 = source2.getValue();
        long result = 0;

        if (type.equals("AND"))
            result = op1 & op2;
        else if (type.equals("OR"))
            result = op1 | op2;
        else if (type.equals("NAND"))
            result = ~(op1 & op2);
        else if (type.equals("NOR"))
            result = ~(op1 | op2);
        else if (type.equals("XOR"))
            result = op1 ^ op2;
        else if (type.equals("NOT"))
            result = ~op1;

        destination.setValue(result);
    }

    /**
     * returns the XML description
     * @return the XML description
     */
    public String getXMLDescription(){
        return "<Logical name=\"" + getHTMLName() +
                "\" type=\"" + getType() +
                "\" source1=\"" + getSource1().getID() +
                "\" source2=\"" + getSource2().getID() +
                "\" destination=\"" + getDestination().getID() +
                "\" id=\"" + getID() + "\" />";
    }

    /**
     * returns the HTML description
     * @return the HTML description
     */
    public String getHTMLDescription(){
        return "<TR><TD>" + getHTMLName() + "</TD><TD>" + getType() +
                "</TD><TD>" + getSource1().getHTMLName() + "</TD><TD>" + getSource2().getHTMLName() +
                "</TD><TD>" + getDestination().getHTMLName() + "</TD></TR>";
    }

    /**
     * returns true if this microinstruction uses m
     * (so if m is modified, this micro may need to be modified.
     * @param m the module that holds the microinstruction
     * @return boolean value true if this micro used the module
     */
    public boolean uses(Module m){
        return (m == source1 || m == source2 || m == destination);
    }

}
