/**
 * File: Field
 * Last Update: August 2013
 *
 * @author Kevin Marsteller & Dale Skrien
 */
package cpusim.model;

import cpusim.util.NamedObject;
import cpusim.xml.HtmlEncoder;
import javafx.beans.property.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.util.ArrayList;
import java.util.List;

/**
 * Class used to hold field options for each field of 
 * a machine instruction.
 */
public class Field implements NamedObject, Cloneable
{

    public enum Relativity
    {
        absolute, pcRelativePreIncr, pcRelativePostIncr
    }

    public enum Type
    {
        required, optional, ignored
    }

    // The name of the field
    private String nameField;
    private SimpleStringProperty nameProperty;
    // One of the three values of enum Type
    private Type typeField;
    private SimpleObjectProperty<Type> typeProperty;
    // The number of bits of the field
    private int numBitsField;
    private SimpleIntegerProperty numBitsProperty;
    // Absolute or pc relative
    private Relativity relativityField;
    private SimpleObjectProperty<Relativity> relativityProperty;
    // The acceptable values for this field
    private List<FieldValue> valuesField;
    private ObservableList<FieldValue> valuesProperty;
    // The value to use if optional or ignored
    private long defaultValueField;
    private SimpleLongProperty defaultValueProperty;

    // If true, allows only signed 2's complement values
    // If false, allows only unsigned binary values
    private boolean signedField;
    private SimpleBooleanProperty signedProperty;

    private String ID; //used for saving to XML


    /**
     * Constructor for Field with name "?".
     */
    public Field() {
        this("?");
    }

    /**
     * Constructor for new Field with specified Name.
     * Other values are set to defaults.
     *
     * @param name - The name of the field.
     */
    public Field(String name) {
        this(name, Type.required, 0, Relativity.absolute, new ArrayList<>(), 0, true);
    }

    /**
     * Constructor for new Field with specified values.
     *
     * @param name - Name of Field.
     * @param type - Type of Field.
     * @param length - Numbits of field.
     * @param relativity - Enum relativity type.
     * @param values - List of FieldValues.
     * @param defaultValue - The default int value.
     * @param signed - Whether or not the Field is a signed int.
     */
    public Field(String name, Type type, int length, Relativity relativity,
                 List<FieldValue> values, long defaultValue, boolean signed) {
        nameField = name;
        nameProperty = null;
        typeField = type;
        typeProperty = null;
        numBitsField = length;
        numBitsProperty = null;
        relativityField = relativity;
        relativityProperty = null;
        defaultValueField = defaultValue;
        defaultValueProperty = null;
        signedField = signed;
        signedProperty = null;
        valuesField = values;
        valuesProperty = null;

        String s = super.toString();
        int index = s.indexOf('@');
        if (index == -1) {
            this.ID = s;
        }
        else {
            this.ID = s.substring(7, index) + s.substring(index + 1);
        }
    }

    ////////////////// Setters and getters //////////////////

    public String getName() {
        return nameField;
    }

    public void setName(String name) {
        nameField = name;
        if (nameProperty != null)
            nameProperty.set(name);
    }

    public Type getType() {
        return typeField;
    }

    public void setType(Type type) {
        typeField = type;
        if (typeProperty != null)
            typeProperty.set(type);
    }

    public int getNumBits() {
        return numBitsField;
    }

    public void setNumBits(int numBits) {
        numBitsField = numBits;
        if (numBitsProperty != null)
            numBitsProperty.set(numBits);
    }

    public Relativity getRelativity() {
        return relativityField;
    }

    public void setRelativity(Relativity relativity) {
        relativityField = relativity;
        if (relativityProperty != null)
            relativityProperty.set(relativity);
    }

    public List<FieldValue> getValues() { return valuesField; }

    public void setValues(List<FieldValue> values) {
        valuesField = values;
        if (valuesProperty != null) {
            valuesProperty.setAll(values);
        }
    }

    public long getDefaultValue() {
        return defaultValueField;
    }

    public void setDefaultValue(long defaultValue) {
        defaultValueField = defaultValue;
        if (defaultValueProperty != null)
            defaultValueProperty.set(defaultValue);
    }

    public boolean isSigned() {
        return signedField;
    }

    public void setSigned(boolean signed) {
        signedField = signed;
        if (signedProperty != null)
            signedProperty.set(signed);
    }

    public SimpleBooleanProperty signedProperty() {
        if (signedProperty == null) {
            signedProperty = new SimpleBooleanProperty(this, "signed", signedField);
            signedProperty.addListener((obs, old, nue) -> signedField = nue);
        }
        return signedProperty;
    }

    public String getID() {
        return ID;
    }

    /**
     * Puts all the data in this field into
     * the specified field.
     *
     * @param newField - The specified field that
     * the data should be copied into.
     */
    public void copyDataTo(Field newField) {
        newField.setName(getName());
        newField.setType(getType());
        newField.setRelativity(getRelativity());
        newField.setNumBits(getNumBits());
        newField.setDefaultValue(getDefaultValue());
        newField.setSigned(isSigned());
        newField.setValues(getValues());
    }

    /**
     * returns the FieldValue with the given name.
     * returns null if there is no such FieldValue
     * @param name the String with the name of the value
     * @return the FieldValue with that name, or null if none exists
     */
    public FieldValue getValue(String name) {
        for (FieldValue value : getValues()) {
            if (value.getName().equals(name)) {
                return value;
            }
        }
        return null;
    }

    /**
     * Gives a string representation of this object.
     */
    public String toString() {
        return nameField;
    }

    /**
     * Returns a clone of this field.
     */
    public Object clone() {
        Field c = null;
        try {
            c = (Field) super.clone();
        } catch (CloneNotSupportedException e) {
            e.printStackTrace(); //should never happen since Fields implement Cloneable
        }
        c.nameField = nameField;
        c.nameProperty = null;
        c.typeField = typeField;
        c.typeProperty = null;
        c.numBitsField = numBitsField;
        c.numBitsProperty = null;
        c.relativityField = relativityField;
        c.relativityProperty = null;
        c.defaultValueField = defaultValueField;
        c.defaultValueProperty = null;
        c.signedField = signedField;
        c.signedProperty = null;
        c.valuesField = new ArrayList<>(valuesField);
        c.valuesProperty = null;

        String s = super.toString();
        int index = s.indexOf('@');
        if (index == -1) {
            c.ID = s;
        }
        else {
            c.ID = s.substring(7, index) + s.substring(index + 1);
        }
        return c;
    }

    /**
     * clones the list of FieldValues
     * @param values the list of FieldValues to be cloned
     * @return the new list of clones of the FieldValues
     */
    private List<FieldValue> copyOfFieldValues(List<FieldValue> values) {
        List<FieldValue> result = new ArrayList<>();
        for (FieldValue value : values) {
            result.add(new FieldValue(value.getName(), value.getValue()));
        }
        return result;
    }

    /**
     * Gives the XMLDescription of this Field.
     *
     * @param indent - amount of indent. String of spaces.
     * @return - The XML description.
     */
    public String getXMLDescription(String indent) {
        String nl = System.getProperty("line.separator");
        String result = indent + "<Field name=\"" + HtmlEncoder.sEncode(getName()) +
                "\" type=\"" + getType() + "\" numBits=\"" + getNumBits() + "\" " +
                "relativity=\"" + getRelativity() + "\" signed=\"" + isSigned() + "\" " +
                "defaultValue=\"" + getDefaultValue() + "\" id=\"" + getID() + "\">" + nl;
        for (FieldValue value : valuesField)
            result += indent + "\t" + value.getXMLDescription() + nl;
        result += indent + "</Field>";
        return result;
    }

    /**
     * Gives an HTML description of this Field.
     *
     * @return Gives an HTML description of this Field.
     */
    public String getHTMLDescription() {
        String result = "<TR><TD>" + HtmlEncoder.sEncode(nameField) + "</TD><TD>" +
                getType() + "</TD><TD>" + getNumBits() + "</TD><TD>" + getRelativity()
                + "</TD><TD>" + isSigned() +
                // "</TD><TD>" + offset +  //offset is not yet used
                "</TD><TD>" + getDefaultValue() + "</TD><TD>";
        if (valuesField.size() == 0) {
            result += HtmlEncoder.sEncode("<any>");
        }
        for (FieldValue fieldValue : valuesField) {
            result += HtmlEncoder.sEncode(fieldValue.getName() + "=") + fieldValue
                    .getValue() + "<BR>";
        }
        return result + "</TD></TR>";
    }
}