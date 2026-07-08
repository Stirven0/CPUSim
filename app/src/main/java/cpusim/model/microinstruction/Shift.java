/**
 * Author: Jinghui Yu
 * last editing date: 6/6/2013
 */

/*
 * Michael Goldenberg, Ben Borchard, and Jinghui Yu made the following changes in 11/6/13
 * 
 * 1.) Modified the getMicroClass() method so that it returns "shift" instead of "clone"
 * 
 */

package cpusim.model.microinstruction;

import cpusim.model.Machine;
import cpusim.model.Microinstruction;
import cpusim.model.Module;
import cpusim.model.module.Register;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;

/**
 * The shift microinstruction performs a bit-wise shift of the contents of the
 * specified source register to either the left ot the right and places the result
 * in the destination register.
 */
public class Shift extends Microinstruction{
    private Register source;
    private SimpleObjectProperty<Register> sourceProperty;
    private Register destination;
    private SimpleObjectProperty<Register> destinationProperty;
    private String type;
    private SimpleStringProperty typeProperty;
    private String direction;
    private SimpleStringProperty directionProperty;
    private int distance;
    private SimpleIntegerProperty distanceProperty;

    /**
     * Constructor
     * creates a new Increment object with input values.
     *
     * @param name name of the microinstruction.
     * @param machine the machine that the microinstruction belongs to.
     * @param source the source register.
     * @param destination the destination register.
     * @param type type of shift.
     * @param direction left or right shift.
     * @param distance number of bits to be shifted.
     */
    public Shift(String name, Machine machine,
                 Register source,
                 Register destination,
                 String type,
                 String direction,
                 Integer distance){
        super(name, machine);
        this.source = source;
        this.sourceProperty = null;
        this.destination = destination;
        this.destinationProperty = null;
        this.type = type;
        this.typeProperty = null;
        this.direction = direction;
        this.directionProperty = null;
        this.distance = distance;
        this.distanceProperty = null;
    }

    /**
     * returns the register to be incremented.
     * @return the name of the register.
     */
    public Register getSource(){
        return source;
    }

    /**
     * updates the register used by the microinstruction.
     * @param newSource the new source register for the shift microinstruction.
     */
    public void setSource(Register newSource){
        source = newSource;
        if (sourceProperty != null)
            sourceProperty.set(newSource);
    }

    /**
     * returns the register to be incremented.
     * @return the name of the register.
     */
    public Register getDestination(){
        return destination;
    }

    /**
     * updates the register used by the microinstruction.
     * @param newDestination the new destination for the shift microinstruction.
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
     * returns the type of shift.
     * @return type of shift as a string.
     */
    public String getDirection(){
        return direction;
    }

    /**
     * updates the type used by the microinstruction.
     * @param newDirection the new string of type.
     */
    public void setDirection(String newDirection){
        direction = newDirection;
        if (directionProperty != null)
            directionProperty.set(newDirection);
    }

    /**
     * returns the value of distance.
     * @return the distance as an integer.
     */
    public Integer getDistance(){
        return distance;
    }

    /**
     * updates the value of distance.
     * @param newDistance the new integer of distance.
     */
    public void setDistance(Integer newDistance){
        distance = newDistance;
        if (distanceProperty != null)
            distanceProperty.set(newDistance);
    }

    public SimpleObjectProperty<Register> sourceProperty() {
        if (sourceProperty == null) {
            sourceProperty = new SimpleObjectProperty<>(this, "source", source);
            sourceProperty.addListener((obs, old, nue) -> source = nue);
        }
        return sourceProperty;
    }

    public SimpleObjectProperty<Register> destinationProperty() {
        if (destinationProperty == null) {
            destinationProperty = new SimpleObjectProperty<>(this, "destination", destination);
            destinationProperty.addListener((obs, old, nue) -> destination = nue);
        }
        return destinationProperty;
    }

    public SimpleStringProperty typeProperty() {
        if (typeProperty == null) {
            typeProperty = new SimpleStringProperty(this, "type", type);
            typeProperty.addListener((obs, old, nue) -> type = nue);
        }
        return typeProperty;
    }

    public SimpleStringProperty directionProperty() {
        if (directionProperty == null) {
            directionProperty = new SimpleStringProperty(this, "direction", direction);
            directionProperty.addListener((obs, old, nue) -> direction = nue);
        }
        return directionProperty;
    }

    public SimpleIntegerProperty distanceProperty() {
        if (distanceProperty == null) {
            distanceProperty = new SimpleIntegerProperty(this, "distance", distance);
            distanceProperty.addListener((obs, old, nue) -> distance = ((Number) nue).intValue());
        }
        return distanceProperty;
    }

    /**
     * returns the class of the microinstruction
     * @return the class of the microinstruction
     */
    @Override
    public String getMicroClass(){
        return "shift";
    }

    /**
     * duplicate the set class and return a copy of the original Set class.
     * @return a copy of the Set class
     */
    public Object clone(){
        return new Shift(getName(),machine,getSource(),getDestination(),getType(),getDirection(),getDistance());
    }

    /**
     * copies the data from the current micro to a specific micro
     * @param oldMicro the micro instruction that will be updated
     */
    public void copyDataTo(Microinstruction oldMicro)
    {
        assert oldMicro instanceof Shift :
                "Passed non-Shift to Shift.copyDataTo()";
        Shift newShift = (Shift) oldMicro;
        newShift.setName(getName());
        newShift.setSource(getSource());
        newShift.setDestination(getDestination());
        newShift.setDirection(getDirection());
        newShift.setDistance(getDistance());
        newShift.setType(getType());
    }

    /**
     * execute the micro instruction from machine
     */
    public void execute()
    {
        long width = source.getWidth();
        long value = source.getValue() << (64 - width);

        if (type.equals("logical") && direction.equals("left")) {
            value = value << distance;
            value = value >> (64 - width);
        }
        else if (type.equals("logical") && direction.equals("right")) {
            value = value >>> (64 - width);
            value = value >>> distance;
        }
        else if (type.equals("arithmetic") && direction.equals("left")) {
            value = value << distance;
            value = value >> (64 - width);
        }
        else if (type.equals("arithmetic") && direction.equals("right")) {
            value = value >> (64 - width);
            value = value >> distance;
        }
        else if (type.equals("cyclic") && direction.equals("left")) {
            long temp = value;
            value = value << distance;
            temp = temp >>> (width - distance);
            value = value | temp;
            value = value >> (64 - width);
        }
        else {
            assert type.equals("cyclic") &&
                    direction.equals("right") : "Illegal type " +
                    "or direction in Shift micro " +
                    getName();
            long temp = value;
            value = value >>> distance;
            temp = temp << (width - distance);
            value = value | temp;
            value = value >> (64 - width);
        }
        destination.setValue(value);
    }

    /**
     * returns the XML description
     * @return the XML description
     */
    public String getXMLDescription(){
        return "<Shift name=\"" + getHTMLName() +
                "\" type=\"" + getType() +
                "\" source=\"" + getSource().getID() +
                "\" destination=\"" + getDestination().getID() +
                "\" direction=\"" + getDirection() +
                "\" distance=\"" + getDistance() +
                "\" id=\"" + getID() + "\" />";
    }

    /**
     * returns the HTML description
     * @return the HTML description
     */
    public String getHTMLDescription(){
        return "<TR><TD>" + getHTMLName() + "</TD><TD>" + getSource().getHTMLName() +
                "</TD><TD>" + getDestination().getHTMLName() + "</TD><TD>" + getType() +
                "</TD><TD>" + getDirection() +
                "</TD><TD>" + getDistance() + "</TD></TR>";
    }

    /**
     * returns true if this microinstruction uses m
     * (so if m is modified, this micro may need to be modified.
     * @param m the module that holds the microinstruction
     * @return boolean value true if this micro used the module
     */
    public boolean uses(Module m){
        return (m == source || m == destination);
    }
}
