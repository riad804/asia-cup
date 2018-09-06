
package tech.iotait.asiacup.models.player.info;

import java.io.Serializable;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class Batting implements Serializable
{

    @SerializedName("listA")
    @Expose
    private ListA_ listA;
    @SerializedName("firstClass")
    @Expose
    private FirstClass_ firstClass;
    private final static long serialVersionUID = -6462108680161810932L;

    /**
     * No args constructor for use in serialization
     * 
     */
    public Batting() {
    }

    /**
     * 
     * @param listA
     * @param firstClass
     */
    public Batting(ListA_ listA, FirstClass_ firstClass) {
        super();
        this.listA = listA;
        this.firstClass = firstClass;
    }

    public ListA_ getListA() {
        return listA;
    }

    public void setListA(ListA_ listA) {
        this.listA = listA;
    }

    public FirstClass_ getFirstClass() {
        return firstClass;
    }

    public void setFirstClass(FirstClass_ firstClass) {
        this.firstClass = firstClass;
    }

}
