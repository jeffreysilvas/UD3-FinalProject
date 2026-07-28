/**
 * Represents a given reward for using the Gambling Machine
 * 
 * @author Jeffrey Silvas
 *
 **/

/* UML CLASS DIAGRAM:
-----------------------------------------
Reward
-----------------------------------------
<data, i.e. variables>
-----------------------------------------
<actions, i.e. methods>
-----------------------------------------
*/

public class WeightedRandom // don't forget to rename here and rename the file too!
{
	/***** STATIC VARIABLES *****/
    private static final String DEFAULT_NAME = "Nothing";
    private static final float DEFAULT_WEIGHT = 0f;
    private static final float DEFAULT_PAYOUT = 0f;

	/***** INSTANCE VARIABLES *****/
    private String name;
    private float weight;
    private float payout;

	/***** CONSTRUCTORS *****/
    public WeightedRandom() {
        this(DEFAULT_NAME, DEFAULT_WEIGHT, DEFAULT_PAYOUT);
    }

    public WeightedRandom(String name, float weight, float payout) {
        setName(name);
        setWeight(weight);
        setPayout(payout);
    }

	/***** ACCESSORS *****/
    public String getName() {
        return name;
    }

    public float getWeight() {
        return weight;
    }

    public float getPayout() {
        return payout;
    }
    /***** MUTATORS *****/
    public boolean setName(String name) {
        this.name = name;
        return true;
    }

    public boolean setWeight(float weight) {
        if (weight >= 0f && weight <= 1f) {
            this.weight = weight;
            return true;
        }
        else  {
            return false;
        }
    }

    public boolean setPayout(float payout) {
        this.payout = payout;
        return true;
    }


    /***** OTHER REQUIRED METHODS *****/
    public boolean equals(WeightedRandom other) {
        if (other == null) {
            return false;
        }
        return (this.name.equals(other.name)) && this.payout == other.payout && this.weight == other.weight;
    }
    /***** HELPER METHODS *****/

}