
package tech.iotait.asiacup.models.player.info;

import java.io.Serializable;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class PlayerInfo implements Serializable
{

    @SerializedName("pid")
    @Expose
    private Integer pid;
    @SerializedName("country")
    @Expose
    private String country;
    @SerializedName("profile")
    @Expose
    private String profile;
    @SerializedName("imageURL")
    @Expose
    private String imageURL;
    @SerializedName("battingStyle")
    @Expose
    private String battingStyle;
    @SerializedName("bowlingStyle")
    @Expose
    private String bowlingStyle;
    @SerializedName("majorTeams")
    @Expose
    private String majorTeams;
    @SerializedName("currentAge")
    @Expose
    private String currentAge;
    @SerializedName("born")
    @Expose
    private String born;
    @SerializedName("fullName")
    @Expose
    private String fullName;
    @SerializedName("name")
    @Expose
    private String name;
    @SerializedName("playingRole")
    @Expose
    private String playingRole;
    @SerializedName("v")
    @Expose
    private String v;
    @SerializedName("data")
    @Expose
    private Data data;
    @SerializedName("ttl")
    @Expose
    private Integer ttl;
    @SerializedName("provider")
    @Expose
    private Provider provider;
    @SerializedName("creditsLeft")
    @Expose
    private Integer creditsLeft;
    private final static long serialVersionUID = 167811608364572763L;

    /**
     * No args constructor for use in serialization
     * 
     */
    public PlayerInfo() {
    }

    /**
     * 
     * @param born
     * @param majorTeams
     * @param creditsLeft
     * @param data
     * @param provider
     * @param pid
     * @param ttl
     * @param country
     * @param v
     * @param bowlingStyle
     * @param battingStyle
     * @param name
     * @param playingRole
     * @param fullName
     * @param currentAge
     * @param imageURL
     * @param profile
     */
    public PlayerInfo(Integer pid, String country, String profile, String imageURL, String battingStyle, String bowlingStyle, String majorTeams, String currentAge, String born, String fullName, String name, String playingRole, String v, Data data, Integer ttl, Provider provider, Integer creditsLeft) {
        super();
        this.pid = pid;
        this.country = country;
        this.profile = profile;
        this.imageURL = imageURL;
        this.battingStyle = battingStyle;
        this.bowlingStyle = bowlingStyle;
        this.majorTeams = majorTeams;
        this.currentAge = currentAge;
        this.born = born;
        this.fullName = fullName;
        this.name = name;
        this.playingRole = playingRole;
        this.v = v;
        this.data = data;
        this.ttl = ttl;
        this.provider = provider;
        this.creditsLeft = creditsLeft;
    }

    public Integer getPid() {
        return pid;
    }

    public void setPid(Integer pid) {
        this.pid = pid;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getProfile() {
        return profile;
    }

    public void setProfile(String profile) {
        this.profile = profile;
    }

    public String getImageURL() {
        return imageURL;
    }

    public void setImageURL(String imageURL) {
        this.imageURL = imageURL;
    }

    public String getBattingStyle() {
        return battingStyle;
    }

    public void setBattingStyle(String battingStyle) {
        this.battingStyle = battingStyle;
    }

    public String getBowlingStyle() {
        return bowlingStyle;
    }

    public void setBowlingStyle(String bowlingStyle) {
        this.bowlingStyle = bowlingStyle;
    }

    public String getMajorTeams() {
        return majorTeams;
    }

    public void setMajorTeams(String majorTeams) {
        this.majorTeams = majorTeams;
    }

    public String getCurrentAge() {
        return currentAge;
    }

    public void setCurrentAge(String currentAge) {
        this.currentAge = currentAge;
    }

    public String getBorn() {
        return born;
    }

    public void setBorn(String born) {
        this.born = born;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPlayingRole() {
        return playingRole;
    }

    public void setPlayingRole(String playingRole) {
        this.playingRole = playingRole;
    }

    public String getV() {
        return v;
    }

    public void setV(String v) {
        this.v = v;
    }

    public Data getData() {
        return data;
    }

    public void setData(Data data) {
        this.data = data;
    }

    public Integer getTtl() {
        return ttl;
    }

    public void setTtl(Integer ttl) {
        this.ttl = ttl;
    }

    public Provider getProvider() {
        return provider;
    }

    public void setProvider(Provider provider) {
        this.provider = provider;
    }

    public Integer getCreditsLeft() {
        return creditsLeft;
    }

    public void setCreditsLeft(Integer creditsLeft) {
        this.creditsLeft = creditsLeft;
    }

}
