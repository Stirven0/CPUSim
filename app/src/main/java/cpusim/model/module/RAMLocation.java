/**
 * RAMData.java
 * Description: a simple class that just has the two fields address and value that
 * 
 * Last Modified: 6/4/13
 * 
 * @author: Ben Borchard
 */

package cpusim.model.module;

import cpusim.util.SourceLine;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleLongProperty;
import javafx.beans.property.SimpleStringProperty;

/**
 * A lind of address and data in the RAM
 */
public class RAMLocation{
    private long addressField;
    private SimpleLongProperty addressProperty;
    private long valueField;
    private SimpleLongProperty valueProperty;
    private RAM ram;
    private boolean breakPointField;
    private SimpleBooleanProperty breakPointProperty;
    private String commentField;
    private SimpleStringProperty commentProperty;
    private SourceLine sourceLine;

    /**
     * Constructor
     * @param addr address of data
     * @param val value store in that line
     * @param ram the ram that stores the data
     * @param breakPoint tell if it's a breakPoint
     * @param comment comment from assmebled instruction
     * @param sourceLine sourceline from the assembled instruction
     */
    public RAMLocation(int addr, long val, RAM ram, boolean breakPoint, String comment,
            SourceLine sourceLine){
        this.addressField = addr;
        this.ram = ram;
        this.valueField = val;
        this.breakPointField = breakPoint;
        this.commentField = comment;
        this.sourceLine = sourceLine;
    }
    
    /**
     * accessor method for value field
     * @return the value
     */
    public long getValue(){
        return valueField;
    }
    
    /**
     * sets the value of a ram location
     * @param val new value
     */
    public void setValue(long val){
        valueField = val;
        if (valueProperty != null)
            valueProperty.set(val);
    }

    /**
     * getter for the value property object
     * @return the value property
     */
    public SimpleLongProperty valueProperty() {
        if (valueProperty == null) {
            valueProperty = new SimpleLongProperty(valueField);
            valueProperty.addListener((obs, old, newVal) -> valueField = newVal.longValue());
        }
        return valueProperty;
    }
    
    /**
     * accessor method for address field
     * @return the address
     */
    public long getAddress(){
        return addressField;
    }

    /**
     * getter the address property
     * @return the address property object
     */
    public SimpleLongProperty addressProperty() {
        if (addressProperty == null) {
            addressProperty = new SimpleLongProperty(addressField);
            addressProperty.addListener((obs, old, newVal) -> addressField = newVal.longValue());
        }
        return addressProperty;
    }

    /**
     * getter of the breakPoint value
     * @return the breakPoint value
     */
    public boolean getBreak(){
        return breakPointField;
    }

    /**
     * set the breakPoint property
     * @param breakPoint the new value of breakPoint
     */
    public void setBreak(boolean breakPoint){
        this.breakPointField = breakPoint;
        if (breakPointProperty != null)
            breakPointProperty.set(breakPoint);
    }

    /**
     * get the breakPoint property
     * @return the breakPoint property object
     */
    public SimpleBooleanProperty breakProperty() {
        if (breakPointProperty == null) {
            breakPointProperty = new SimpleBooleanProperty(breakPointField);
            breakPointProperty.addListener((obs, old, newVal) -> breakPointField = newVal.booleanValue());
        }
        return breakPointProperty;
    }

    /**
     * get the comment as a string
     * @return the string of the comment
     */
    public String getComment(){
        return commentField;
    }

    /**
     * set the comment the new value
     * @param comment new string of comment
     */
    public void setComment(String comment){
        this.commentField = comment;
        if (commentProperty != null)
            commentProperty.set(comment);
    }

    /**
     * get the comment property
     * @return the comment property object
     */
    public SimpleStringProperty commentProperty() {
        if (commentProperty == null) {
            commentProperty = new SimpleStringProperty(commentField);
            commentProperty.addListener((obs, old, newVal) -> commentField = newVal);
        }
        return commentProperty;
    }

    /**
     * get the sourceline
     * @return the source line
     */
    public SourceLine getSourceLine(){
        return sourceLine;
    }

    /**
     * set the source line
     * @param sourceLine the new sourceline to replace
     */
    public void setSourceLine(SourceLine sourceLine){
        this.sourceLine = sourceLine;
    }

    /**
     * get the ram object that stores the object
     * @return a ram object
     */
    public RAM getRam(){
        return ram;
    }
}