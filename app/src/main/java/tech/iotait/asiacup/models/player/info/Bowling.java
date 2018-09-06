
package tech.iotait.asiacup.models.player.info;

import java.io.Serializable;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class Bowling implements Serializable
{

    @SerializedName("listA")
    @Expose
    private ListA listA;
    @SerializedName("firstClass")
    @Expose
    private FirstClass firstClass;
    private final static long serialVersionUID = -7588121629889904186L;

    /**
     * No args constructor for use in serialization
     * 
     */
    public Bowling() {
    }

    /**
     * 
     * @param listA
     * @param firstClass
     */
    public Bowling(ListA listA, FirstClass firstClass) {
        super();
        this.listA = listA;
        this.firstClass = firstClass;
    }

    public ListA getListA() {
        return listA;
    }

    public void setListA(ListA listA) {
        this.listA = listA;
    }

    public FirstClass getFirstClass() {
        return firstClass;
    }

    public void setFirstClass(FirstClass firstClass) {
        this.firstClass = firstClass;
    }

}
