package cpusim.assembler;

import cpusim.util.*;
import cpusim.xml.*;

//import java.beans.*;
import java.io.*;
import javafx.beans.property.SimpleLongProperty;
import javafx.beans.property.SimpleStringProperty;

//for Serializable and StreamTokenizer

public class EQU implements Cloneable, Serializable, NamedObject {
	private static final long serialVersionUID = 1L;
	// instance variables
    private String nameField;
    private SimpleStringProperty nameProperty;
    private long valueField;
    private SimpleLongProperty valueProperty;

    public EQU(String name, long value) {
        nameField = name;
        nameProperty = null;
        valueField = value;
        valueProperty = null;
    }
    
    //////////////////// Setters and Getters ////////////////////
    public void setName(String newName) {
        nameField = newName;
        if (nameProperty != null)
            nameProperty.set(newName);
    }

    public String getName() {
        return nameField;
    }
    
    public SimpleStringProperty nameProperty() {
        if (nameProperty == null) {
            nameProperty = new SimpleStringProperty(this, "name", nameField);
            nameProperty.addListener((obs, old, nue) -> nameField = nue);
        }
    	return nameProperty;
    }

    public void setValue(long newValue) {
        valueField = newValue;
        if (valueProperty != null)
            valueProperty.set(newValue);
    }

    public long getValue() {
        return valueField;
    }
    
    public SimpleLongProperty valueProperty() {
        if (valueProperty == null) {
            valueProperty = new SimpleLongProperty(this, "value", valueField);
            valueProperty.addListener((obs, old, nue) -> valueField = ((Number) nue).longValue());
        }
        return valueProperty;
    }

    //////////////////// Other Helpful Methods ////////////////////
    
    public Object clone() {
        return new EQU(getName(), getValue());
    } 

    public void copyDataTo(EQU newEQU) {
        newEQU.setName(getName());
        newEQU.setValue(getValue());

    }

    public String getXMLDescription() {
        return "<EQU name=\"" + HtmlEncoder.sEncode(getName()) +
                "\" value=\"" + getValue() + "\" />";
    }

    public String getHTMLDescription() {
        return "<TR><TD>" + HtmlEncoder.sEncode(getName()) + "</TD><TD>" +
                getValue() + "</TD></TR>";
    }

//    public static EQU createEQUFromDescription(StreamTokenizer tokenizer)
//            throws IOException {
//        String name = tokenizer.sval;
//        tokenizer.nextToken();  //read the value
//        long value = (long) tokenizer.nval;
//
//        return new EQU(name, value);
//    }
    
} 
