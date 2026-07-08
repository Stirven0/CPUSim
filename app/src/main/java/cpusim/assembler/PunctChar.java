/*
 * File: PunctChar.java
 * Author: Dale Skrien
 * Date: Aug 23, 2007
 */
package cpusim.assembler;

import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import cpusim.xml.HtmlEncoder;

/**
 * This class stores the role or use of each punctuation character in the
 * assembly language. The characters involved include 30 characters:
 *  !@#$%^&*()_-+={}[]|\:;"',.?/~`
 */
public class PunctChar {
    public enum Use {symbol, label, comment, pseudo, token, illegal}

    private String chField;
    private SimpleStringProperty chProperty;
    private Use useField;
    private SimpleObjectProperty<Use> useProperty;

    public PunctChar(char c, Use u) {
        chField = String.valueOf(c);
        chProperty = null;
        useField = u;
        useProperty = null;
    }

    public char getChar() {
        return chField.charAt(0);
    }

    public Use getUse() {
        return useField;
    }

    public void setUse(Use u) {
    	useField = u;
    	if (useProperty != null)
    	    useProperty.set(u);
    }

    public String getXMLDescription(String indent) {
        return indent + "<PunctChar char=\"" + HtmlEncoder.sEncode(getChar() + "") +
                "\" use=\"" + useField + "\" />";
    }

    public String getHTMLDescription() {
        return "<TR><TD>" + HtmlEncoder.sEncode(getChar() + "") + "</TD><TD>" +
                useField + "</TD></TR>";
    }
    
    public SimpleStringProperty CharProperty() {
        if (chProperty == null) {
            chProperty = new SimpleStringProperty(this, "char", chField);
            chProperty.addListener((obs, old, nue) -> chField = nue);
        }
    	return chProperty;
    }
    
    public SimpleObjectProperty<Use> UseProperty() {
        if (useProperty == null) {
            useProperty = new SimpleObjectProperty<>(this, "use", useField);
            useProperty.addListener((obs, old, nue) -> useField = nue);
        }
    	return useProperty;
    }
    
    public PunctChar copy() {
    	return new PunctChar(getChar(), getUse());
    }
}
