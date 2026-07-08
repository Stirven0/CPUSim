/**
 * Author: Jinghui Yu
 * LastEditingDate: 6/7/2013
 */

/**
 * Edit by Jinghui Yu, Ben Borchard, and Michael Goldenberg on Nov 11, 2013.
 *
 * 1.) Edited execute(), so that it checks if the destination register is read-only at run time,
 * and an exception will be thrown to console if the destination register is immutable
 */

package cpusim.model.microinstruction;

import cpusim.ExecutionException;
import cpusim.model.Machine;
import cpusim.model.Microinstruction;
import cpusim.model.Module;
import cpusim.model.module.Register;
import cpusim.model.module.RegisterArray;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;

/**
 * The TransferRtoA microinstruction transfers data from a register to a register array.
 */
public class TransferRtoA extends Microinstruction {
    private Register source;
    private SimpleObjectProperty<Register> sourceProperty;
    private int srcStartBit;
    private SimpleIntegerProperty srcStartBitProperty;
    private RegisterArray dest;
    private SimpleObjectProperty<RegisterArray> destProperty;
    private int destStartBit;
    private SimpleIntegerProperty destStartBitProperty;
    private int numBits;
    private SimpleIntegerProperty numBitsProperty;
    private Register index;
    private SimpleObjectProperty<Register> indexProperty;
    private int indexStart;
    private SimpleIntegerProperty indexStartProperty;
    private int indexNumBits;
    private SimpleIntegerProperty indexNumBitsProperty;

    /**
     * Constructor
     * creates a new Test object with input values.
     *
     * @param name name of the microinstruction.
     * @param source the register whose value is to be tested.
     * @param srcStartBit an integer indicting the leftmost or rightmost bit to be tested.
     * @param dest the destination register.
     * @param destStartBit an integer indicting the leftmost or rightmost bit to be changed.
     * @param numBits a non-negative integer indicating the number of bits to be tested.
     */
    public TransferRtoA(String name, Machine machine,
                        Register source,
                        Integer srcStartBit,
                        RegisterArray dest,
                        Integer destStartBit,
                        Integer numBits,
                        Register index,
                        Integer indexStart,
                        Integer indexNumBits){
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
        this.index = index;
        this.indexProperty = null;
        this.indexStart = indexStart;
        this.indexStartProperty = null;
        this.indexNumBits = indexNumBits;
        this.indexNumBitsProperty = null;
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
    public RegisterArray getDest(){
        return dest;
    }

    /**
     * updates the register used by the microinstruction.
     *
     * @param newDest the new selected register for the set microinstruction.
     */
    public void setDest(RegisterArray newDest){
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

    /**
     * returns the name of the set microinstruction as a string.
     *
     * @return the name of the set microinstruction.
     */
    public Register getIndex(){
        return index;
    }

    /**
     * updates the register used by the microinstruction.
     *
     * @param newIndex the new selected register for the set microinstruction.
     */
    public void setIndex(Register newIndex){
        index = newIndex;
        if (indexProperty != null)
            indexProperty.set(newIndex);
    }

    /**
     * returns the index of the start bit of the microinstruction.
     *
     * @return the integer value of the index.
     */
    public Integer getIndexStart(){
        return indexStart;
    }

    /**
     * updates the index of the start bit of the microinstruction.
     *
     * @param newIndexStart the new index of the start bit for the set microinstruction.
     */
    public void setIndexStart(Integer newIndexStart){
        indexStart = newIndexStart;
        if (indexStartProperty != null)
            indexStartProperty.set(newIndexStart);
    }

    /**
     * returns the number of bits of the value.
     *
     * @return the integer value of the number of bits.
     */
    public Integer getIndexNumBits(){
        return indexNumBits;
    }

    /**
     * updates the number of bits of the value.
     *
     * @param newIndexNumBits the new value of the number of bits.
     */
    public void setIndexNumBits(Integer newIndexNumBits){
        indexNumBits = newIndexNumBits;
        if (indexNumBitsProperty != null)
            indexNumBitsProperty.set(newIndexNumBits);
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

    public SimpleObjectProperty<RegisterArray> destProperty() {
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

    public SimpleObjectProperty<Register> indexProperty() {
        if (indexProperty == null) {
            indexProperty = new SimpleObjectProperty<>(this, "index", index);
            indexProperty.addListener((obs, old, nue) -> index = nue);
        }
        return indexProperty;
    }

    public SimpleIntegerProperty indexStartProperty() {
        if (indexStartProperty == null) {
            indexStartProperty = new SimpleIntegerProperty(this, "indexStart", indexStart);
            indexStartProperty.addListener((obs, old, nue) -> indexStart = ((Number) nue).intValue());
        }
        return indexStartProperty;
    }

    public SimpleIntegerProperty indexNumBitsProperty() {
        if (indexNumBitsProperty == null) {
            indexNumBitsProperty = new SimpleIntegerProperty(this, "indexNumBits", indexNumBits);
            indexNumBitsProperty.addListener((obs, old, nue) -> indexNumBits = ((Number) nue).intValue());
        }
        return indexNumBitsProperty;
    }

    /**
     * returns the class of the microinstruction
     * @return the class of the microinstruction
     */
    @Override
    public String getMicroClass(){
        return "transferRtoA";
    }

    /**
     * duplicate the set class and return a copy of the original Set class.
     *
     * @return a copy of the Set class
     */
    public Object clone(){
        return new TransferRtoA(getName(),machine,getSource(),getSrcStartBit(),
                getDest(),getDestStartBit(),getNumBits(),
                getIndex(),getIndexStart(),getIndexNumBits());
    }

    /**
     * copies the data from the current micro to a specific micro
     * @param oldMicro the micro instruction that will be updated
     */
    public void copyDataTo(Microinstruction oldMicro)
    {
        assert oldMicro instanceof TransferRtoA :
                "Passed non-TransferRtoA to TransferRtoA.copyDataTo()";
        TransferRtoA newTransferRtoA = (TransferRtoA) oldMicro;
        newTransferRtoA.setName(getName());
        newTransferRtoA.setSource(getSource());
        newTransferRtoA.setSrcStartBit(getSrcStartBit());
        newTransferRtoA.setDest(getDest());
        newTransferRtoA.setIndex(getIndex());
        newTransferRtoA.setDestStartBit(getDestStartBit());
        newTransferRtoA.setNumBits(getNumBits());
        newTransferRtoA.setIndexStart(getIndexStart());
        newTransferRtoA.setIndexNumBits(getIndexNumBits());
    }

    /**
     * execute the micro instruction from machine
     */
    public void execute()
    {
        //manipulate variables depending on the indexing scheme
        int indexLeftShift;
        int indexRightShift = 64 - indexNumBits;
        if (!machine.getIndexFromRight()){
            indexLeftShift = 64 - index.getWidth() + indexStart;
        }
        else{
            indexLeftShift = 64 - indexNumBits - indexStart;
        }

        //trim the index register to the proper bits
        long indexValue = index.getValue();
        indexValue = (indexValue << indexLeftShift) >>> indexRightShift;

        //if indexValue is negative or too large, throw an exception.
        if (indexValue < 0 || indexValue >= dest.getLength())
            throw new ExecutionException("Index value: " + indexValue +
                    " is out of range for choosing a register\nfrom array: " +
                    dest + " in the transferRtoA microinstruction: " +
                    getName());

        //validate the ability to write to the destination register
        Register destination = dest.registers().get((int) indexValue);
        if (destination.getReadOnly() == true)
            throw new ExecutionException("Attempt to write to read-only Register " +
                    destination.getName() + " in the transferRtoA " +
                    "microinstruction: " + getName());

        //transfer the data from the registers

        int srcFullShift = 64 - source.getWidth();
        int destFullShift = 64 - destination.getWidth();

        //move the bit value of the register to the far left end of memory
        long sourceValue = source.getValue() << (srcFullShift);
        long destValue = destination.getValue() << (destFullShift);

        //manipulate variables depending on the indexing scheme
        int destRightShift;
        int destLeftShift;
        int srcRightShift;
        int srcLeftShift;
        int srcOffsetShift = 64 - numBits;
        if(!machine.getIndexFromRight()){
            destRightShift = 64 - destStartBit;
            destLeftShift = destStartBit + numBits;
            srcLeftShift = srcStartBit;
            srcRightShift = destStartBit;
        }
        else{
            destRightShift = srcFullShift + destStartBit + numBits;
            destLeftShift = destination.getWidth() - destStartBit;
            srcLeftShift = source.getWidth() - srcStartBit - numBits;
            srcRightShift = destination.getWidth() - destStartBit - numBits;
        }

        //shave of the middle part of the destination register by getting rid of
        //bits on either side.
        //NOTE: java won't allow shifts greater than 63, so if the shift is 64,
        //we bypass the actual shifting and just set the value to 0 since a
        //64 bit shift would result in 0 anyway
        long leftDestPart = 0;
        if(destRightShift != 64){
            leftDestPart = (destValue >>> (destRightShift))
                                << (destRightShift);
        }
        long rightDestPart = 0;
        if (destLeftShift != 64){
            rightDestPart = (destValue << (destLeftShift))
                                >>> (destLeftShift);
        }

        //trim the sides of the source register as dictated by the numbits and
        //startbit fields (also the indexing scheme)
        long middlePart = (((sourceValue << srcLeftShift) >>> (srcOffsetShift))
                        << (srcOffsetShift)) >>> srcRightShift;
        long result = leftDestPart | middlePart | rightDestPart;
        result = result >> destFullShift;
        destination.setValue(result);
    }

    /**
     * returns the XML description
     * @return the XML description
     */
    public String getXMLDescription(){
        return "<TransferRtoA name=\"" + getHTMLName() +
                "\" source=\"" + getSource().getID() +
                "\" srcStartBit=\"" + getSrcStartBit() +
                "\" dest=\"" + getDest().getID() +
                "\" destStartBit=\"" + getDestStartBit() +
                "\" numBits=\"" + getNumBits() +
                "\" index=\"" + getIndex().getID() +
                "\" indexStart=\"" + getIndexStart() +
                "\" indexNumBits=\"" + getIndexNumBits() +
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
                "</TD><TD>" + getIndex().getHTMLName() +
                "</TD><TD>" + getIndexStart() +
                "</TD><TD>" + getIndexNumBits() +
                "</TD></TR>";
    }

    /**
     * returns true if this microinstruction uses m
     * (so if m is modified, this micro may need to be modified.
     * @param m the module that holds the microinstruction
     * @return boolean value true if this micro used the module
     */
    public boolean uses(Module m){
        return (m == source || m == dest || m == index);
    }

}
