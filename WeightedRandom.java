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
-DEFAULT_NAME: String
-DEFAULT_WEIGHT: float
-DEFAULT_PAYOUT: float
-name: String
-weight: float
-payout: float
-----------------------------------------
+getName(): String
+getWeight(): float
+getPayout(): float
+setName(name: String): boolean
+setWeight(weight: float): boolean
+setPayout(payout: float): boolean
+equals(other: WeightedRandom): boolean
+toString(): String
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

    public String toString() {
        return String.format("NAME: %s, WEIGHT: %f, PAYOUT: %f", name, weight, payout);
    }
    /***** HELPER METHODS *****/

}