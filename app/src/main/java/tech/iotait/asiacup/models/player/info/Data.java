
package tech.iotait.asiacup.models.player.info;

import java.io.Serializable;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class Data implements Serializable
{

    @SerializedName("bowling")
    @Expose
    private Bowling bowling;
    @SerializedName("batting")
    @Expose
    private Batting batting;
    private final static long serialVersionUID = -8239504835113570466L;

    /**
     * No args constructor for use in serialization
     * 
     */
    public Data() {
    }

    /**
     * 
     * @param batting
     * @param bowling
     */
    public Data(Bowling bowling, Batting batting) {
        super();
        this.bowling = bowling;
        this.batting = batting;
    }

    public Bowling getBowling() {
        return bowling;
    }

    public void setBowling(Bowling bowling) {
        this.bowling = bowling;
    }

    public Batting getBatting() {
        return batting;
    }

    public void setBatting(Batting batting) {
        this.batting = batting;
    }

}
