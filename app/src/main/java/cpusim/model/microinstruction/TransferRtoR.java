/**
 * author: Jinghui Yu
 * lastEditingDate: 6/7/2013
 */

package cpusim.model.microinstruction;

import cpusim.model.Machine;
import cpusim.model.Microinstruction;
import cpusim.model.Module;
import cpusim.model.module.Register;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;

/**
 * The TransferRtoR microinstruction transfers data from a register to a register.
 */
public class TransferRtoR extends Microinstruction {
    private Register source;
    private SimpleObjectProperty<Register> sourceProperty;
    private int srcStartBit;
    private SimpleIntegerProperty srcStartBitProperty;
    private Register dest;
    private SimpleObjectProperty<Register> destProperty;
    private int destStartBit;
    private SimpleIntegerProperty destStartBitProperty;
    private int numBits;
    private SimpleIntegerProperty numBitsProperty;

    /**
     * Constructor
     * creates a new Test object with input values.
     *
     * @param name name of the microinstruction.
     * @param machine the machine that the microinstruction belongs to.
     * @param source the register whose value is to be tested.
     * @param srcStartBit an integer indicting the leftmost or rightmost bit to be tested.
     * @param dest the destination register.
     * @param destStartBit an integer indicting the leftmost or rightmost bit to be changed.
     * @param numBits a non-negative integer indicating the number of bits to be tested.
     */
    public TransferRtoR(String name, Machine machine,
                Register source,
                Integer srcStartBit,
                Register dest,
                Integer destStartBit,
                Integer numBits){
        super(name, machine);
        this.source = source;
        this.sourceProperty = null;
        this.srcStartBit = srcStartBit;
        this.srcStartBitProperty = null;
        this.dest = dest;
        this.destProperty = null;
        this.destStartBit = destStartBit;
        this.destStartBitProperty = null;
        this.numBits = numBits;
        this.numBitsProperty = null;
    }

    /**
     * returns the name of the set microinstruction as a string.
     *
     * @return the name of the set microinstruction.
     */
    public Register getSource(){
        return source;
    }

    /**
     * updates the register used by the microinstruction.
     *
     * @param newSource the new selected register for the set microinstruction.
     */
    public void setSource(Register newSource){
        source = newSource;
        if (sourceProperty != null)
            sourceProperty.set(newSource);
    }

    /**
     * returns the index of the start bit of the microinstruction.
     *
     * @return the integer value of the index.
     */
    public Integer getSrcStartBit(){
        return srcStartBit;
    }

    /**
     * updates the index of the start bit of the microinstruction.
     *
     * @param newSrcStartBit the new index of the start bit for the set microinstruction.
     */
    public void setSrcStartBit(Integer newSrcStartBit){
        srcStartBit = newSrcStartBit;
        if (srcStartBitProperty != null)
            srcStartBitProperty.set(newSrcStartBit);
    }

    /**
     * returns the name of the set microinstruction as a string.
     *
     * @return the name of the set microinstruction.
     */
    public Register getDest(){
        return dest;
    }

    /**
     * updates the register used by the microinstruction.
     *
     * @param newDest the new selected register for the set microinstruction.
     */
    public void setDest(Register newDest){
        dest = newDest;
        if (destProperty != null)
            destProperty.set(newDest);
    }

    /**
     * returns the index of the start bit of the microinstruction.
     *
     * @return the integer value of the index.
     */
    public Integer getDestStartBit(){
        return destStartBit;
    }

    /**
     * updates the index of the start bit of the microinstruction.
     *
     * @param newDestStartBit the new index of the start bit for the set microinstruction.
     */
    public void setDestStartBit(Integer newDestStartBit){
        destStartBit = newDestStartBit;
        if (destStartBitProperty != null)
            destStartBitProperty.set(newDestStartBit);
    }

    /**
     * returns the number of bits of the value.
     *
     * @return the integer value of the number of bits.
     */
    public Integer getNumBits(){
        return numBits;
    }

    /**
     * updates the number of bits of the value.
     *
     * @param newNumbits the new value of the number of bits.
     */
    public void setNumBits(Integer newNumbits){
        numBits = newNumbits;
        if (numBitsProperty != null)
            numBitsProperty.set(newNumbits);
    }

    public SimpleObjectProperty<Register> sourceProperty() {
        if (sourceProperty == null) {
            sourceProperty = new SimpleObjectProperty<>(this, "source", source);
            sourceProperty.addListener((obs, old, nue) -> source = nue);
        }
        return sourceProperty;
    }

    public SimpleIntegerProperty srcStartBitProperty() {
        if (srcStartBitProperty == null) {
            srcStartBitProperty = new SimpleIntegerProperty(this, "srcStartBit", srcStartBit);
            srcStartBitProperty.addListener((obs, old, nue) -> srcStartBit = ((Number) nue).intValue());
        }
        return srcStartBitProperty;
    }

    public SimpleObjectProperty<Register> destProperty() {
        if (destProperty == null) {
            destProperty = new SimpleObjectProperty<>(this, "dest", dest);
            destProperty.addListener((obs, old, nue) -> dest = nue);
        }
        return destProperty;
    }

    public SimpleIntegerProperty destStartBitProperty() {
        if (destStartBitProperty == null) {
            destStartBitProperty = new SimpleIntegerProperty(this, "destStartBit", destStartBit);
            destStartBitProperty.addListener((obs, old, nue) -> destStartBit = ((Number) nue).intValue());
        }
        return destStartBitProperty;
    }

    public SimpleIntegerProperty numBitsProperty() {
        if (numBitsProperty == null) {
            numBitsProperty = new SimpleIntegerProperty(this, "numBits", numBits);
            numBitsProperty.addListener((obs, old, nue) -> numBits = ((Number) nue).intValue());
        }
        return numBitsProperty;
    }

    /**
     * returns the class of the microinstruction
     * @return the class of the microinstruction
     */
    @Override
    public String getMicroClass(){
        return "transferRtoR";
    }

    /**
     * duplicate the set class and return a copy of the original Set class.
     *
     * @return a copy of the Set class
     */
    public Object clone(){
        return new TransferRtoR(getName(),machine,getSource(),getSrcStartBit(),
                getDest(),getDestStartBit(),getNumBits());
    }

    /**
     * copies the data from the current micro to a specific micro
     * @param oldMicro the micro instruction that will be updated
     */
    public void copyDataTo(Microinstruction oldMicro)
    {
        assert oldMicro instanceof TransferRtoR :
                "Passed non-TransferRtoR to TransferRtoR.copyDataTo()";
        TransferRtoR newTransferRtoR = (TransferRtoR) oldMicro;
        newTransferRtoR.setName(getName());
        newTransferRtoR.setSource(getSource());
        newTransferRtoR.setSrcStartBit(getSrcStartBit());
        newTransferRtoR.setDest(getDest());
        newTransferRtoR.setDestStartBit(getDestStartBit());
        newTransferRtoR.setNumBits(getNumBits());
    }

    /**
     * execute the micro instruction from machine
     */
    public void execute()
    {
        //move the bit values of the registers to the far left end of the 64-bit long
        int srcFullShift = 64 - source.getWidth();
        int destFullShift = 64 - dest.getWidth();
        long sourceValue = source.getValue() << (srcFullShift);
        long destValue = dest.getValue() << (destFullShift);

        // get the shift amounts needed to extra the appropriate bits from src & dest
        int destRightShift;
        int destLeftShift;
        int srcRightShift;
        int srcLeftShift;
        if (machine.getIndexFromRight()) {
            destRightShift = destFullShift + destStartBit + numBits;
            destLeftShift = dest.getWidth() - destStartBit;
            srcLeftShift = source.getWidth() - srcStartBit - numBits;
            srcRightShift = dest.getWidth() - destStartBit - numBits;
        }
        else {
            destRightShift = 64 - destStartBit;
            destLeftShift = destStartBit + numBits;
            srcLeftShift = srcStartBit;
            srcRightShift = destStartBit;
        }

        // get the left and right parts of the dest register to save
        // and get the middle part of the src register to transfer.
        //NOTE: java won't allow shifts greater than 63, so if the shift is 64,
        //we bypass the actual shifting and just set the value to 0 since a
        //64 bit shift would result in 0 anyway
        long leftDestPart = 0;  // the bits in dest register's left part to save
        if(destRightShift < 64){ // zero out all but that left part
            leftDestPart = (destValue >>> destRightShift) << destRightShift;
        }

        long rightDestPart = 0; // the bits in dest register's right part to save
        if (destLeftShift < 64){ // zero out all but that right part
            rightDestPart = (destValue << destLeftShift) >>> destLeftShift;
        }

        // get the bits in the src register to be transferred
        int srcOffsetShift = 64 - numBits;
        long middlePart = (((sourceValue << srcLeftShift) >>> srcOffsetShift)
                << srcOffsetShift) >>> srcRightShift;

        long result = leftDestPart | middlePart | rightDestPart;
        result = result >> destFullShift;
        dest.setValue(result);
    }

    /**
     * returns the XML description
     * @return the XML description
     */
    public String getXMLDescription(){
        return "<TransferRtoR name=\"" + getHTMLName() +
                "\" source=\"" + getSource().getID() +
                "\" srcStartBit=\"" + getSrcStartBit() +
                "\" dest=\"" + getDest().getID() +
                "\" destStartBit=\"" + getDestStartBit() +
                "\" numBits=\"" + getNumBits() +
                "\" id=\"" + getID() + "\" />";
    }

    /**
     * returns the HTML description
     * @return the HTML description
     */
    public String getHTMLDescription(){
        return "<TR><TD>" + getHTMLName() +
                "</TD><TD>" + getSource().getHTMLName() +
                "</TD><TD>" + getSrcStartBit() +
                "</TD><TD>" + getDest().getHTMLName() +
                "</TD><TD>" + getDestStartBit() +
                "</TD><TD>" + getNumBits() +
                "</TD></TR>";
    }

    /**
     * returns true if this microinstruction uses m
     * (so if m is modified, this micro may need to be modified.
     * @param m the module that holds the microinstruction
     * @return boolean value true if this micro used the module
     */
    public boolean uses(Module m){
        return (m == source || m == dest);
    }

    public static void main(String[] args) {
        Register src = new Register("SRC", 10);
        src.setValue(21);
        System.out.println("src: " + Long.toBinaryString(src.getValue()));
        Register dst = new Register("DST", 8);
        dst.setValue(-1);
        System.out.println("dest: " + Long.toBinaryString(dst.getValue()));
        TransferRtoR micro = new TransferRtoR("milo", null, src, 4,dst,1,5);
        micro.execute();
        System.out.println("new dest: " + Long.toBinaryString(dst.getValue()));
    }
}
