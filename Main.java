/********************************************
*	AUTHORS:	Jeffrey Silvas
* COLLABORATORS: N/A
*	LAST MODIFIED:	7/23/2026
********************************************/

/********************************************
*	Let's Go Gambling!
*********************************************
*	PROGRAM DESCRIPTION:
*	A fictional gambling game so you can indulge without spending real money
*********************************************
*	ALGORITHM:
*	while(isPlaying) {
 *	  game = getInput()
 *	  run(game)
 *	}
*********************************************
*	STATIC METHODS:
* +getPennyReward(): WeightedRandom
 * +playPenny(): void
 * +playLuckyNumber(): void
 * +playDNB(betAmount: float): void
 * +entryPoint(): void
 * +exitPoint(): void
 * +gameSelection(): void
*********************************************
*	ALL IMPORTED PACKAGES NEEDED AND PURPOSE:
 *	Not used for UD1
*	Random=used for randomness in gambling games
 *Scanner=Used for user input (though UtilityBelt is relied on unless I specifically needed to parse a float)
*********************************************/

// <IMPORTS GO HERE - Not used for UD1>
import java.util.Random;
import java.util.Scanner;

public class Main 
{
  /***** CONSTANT SECTION *****/
  static final float STARTING_MONEY = 10f;

  static final Random RANDOM = new Random();
  static final Scanner SCANNER = new Scanner(System.in);

  static final WeightedRandom[] PENNYSTOCK_LOOT_TABLE = {
          new WeightedRandom("Nothingburger", 0.5f, 0f),
          new WeightedRandom("Nickel and Dime", 0.15f, 0.15f),
          new WeightedRandom("Pennies!", 0.5f, 0.01f),
          new WeightedRandom("~Break Even~", 0.1f, 0.25f),
          new WeightedRandom("I SEE $", 0.01f, 1),
  };

  static float lootTableWeightTotal = 0f;
  static boolean active = false;
  static float balance = STARTING_MONEY;

  public static void main(String[] args) {
    /***** DECLARATION SECTION *****/
    boolean isPlaying = false;

    /***** INITIALIZATION SECTION *****/
    for(WeightedRandom weightedRandom : PENNYSTOCK_LOOT_TABLE) {
      lootTableWeightTotal += weightedRandom.getWeight();
    }

    /***** INTRO SECTION *****/
    entryPoint();
    /***** INPUT SECTION *****/

    /***** PROCESSING SECTION *****/
    while(active) {
      int currentGameID = gameSelection();
      switch(currentGameID) {
        case 0:
          active = false;
          break;
        case 1:
          playPenny();
          break;
        case 2:
          playLuckyNumber();
          break;
        case 3:
          float betAmount = 0f;
          while(betAmount > balance || betAmount == 0f) {
            System.out.printf("This is our riskiest game, but also the most rewarding.%n");
            System.out.printf("");
            System.out.print("How much you wanna bet? (will be rounded to 2 decimal places): ");
            betAmount = SCANNER.nextFloat();
            betAmount = Math.round(betAmount * 100f) / 100f;
            if(betAmount == 0f) {
              System.out.println("You can't bet nothing.");
            }
            if(betAmount > balance) {
              System.out.println("You can't bet more than you have!");
            }
          }
          playDNB(betAmount);
          break;
      }
    }

    /***** OUTPUT SECTION *****/
    exitPoint();
  }
  /***** STATIC METHODS *****/

  static WeightedRandom getPennyReward() {
    float randValue = RANDOM.nextFloat() * lootTableWeightTotal;
    float cumulativeWeight = 0;
    for(WeightedRandom weightedRandom : PENNYSTOCK_LOOT_TABLE) {
      cumulativeWeight += weightedRandom.getWeight();
      if(cumulativeWeight > randValue) {
        return weightedRandom;
      }
    }
    return null;
  }

  static void playPenny() {
    boolean playing = true;
    char isPlay = 'y';
    while(playing && balance >= 0.25f) {
      System.out.printf("Entering a quarter... (-0.25$)%n");
      WeightedRandom weightedRandom = getPennyReward();
      balance = balance - 0.25f + weightedRandom.getPayout();
      System.out.printf("You got '%s' and now have %.2f$ (+%.2f$)%n", weightedRandom.getName(), balance, weightedRandom.getPayout());
      if(balance >= 0.25f) {
        isPlay = UtilityBelt.readChar("Do you want to try one more time? [y/n]: ", "yn");
      } else {
        System.out.printf("Looks like you can't afford this game anymore! Better fun next time!%n");
        playing = false;
        return;
      }
      if(isPlay == 'n' || balance < 0.25f) {
        playing = false;
      }
    }
  }

  static void playLuckyNumber() {
    boolean playing = true;
    char isPlay = 'y';
    char[] symbols = { '@', '!', 'X', '0', '9' };
    char[] slots = new char[3];

    while(playing && balance >= 1f) {
      System.out.printf("Entering a dollar... (-1$)%n");
      balance -= 1f;

      for(int i = 0; i < slots.length; i++) {
        slots[i] = symbols[RANDOM.nextInt(symbols.length)];
      }
      System.out.printf("---[%c][%c][%c]---%n", slots[0], slots[1], slots[2]);

      if(slots[0] == slots[1] && slots[1] == slots[2]) {
        System.out.printf("A Match! Three '%c' in a row!%n", slots[0]);
        switch(slots[0]) {
          case '@':
            System.out.printf("Atta' boy: +2$!%n");
            balance += 2f;
            break;
          case '!':
            System.out.printf("Heart attack: -1$!%n");
            balance -= 1f;
            break;
          case 'X':
            System.out.printf("X marks the spot: +5$!%n");
            balance += 5f;
            break;
          case '0':
            System.out.printf("Empty Space: go broke!%n");
            balance = 0f;
            break;
          case '9':
            System.out.printf("Lucky Number 9: +100$!%n");
            balance += 100f;
            break;
        }
      } else {
        System.out.printf("Yipes! No Match!%n");
      }

      if(balance >= 1f) {
        isPlay = UtilityBelt.readChar("Do you want to try one more time? [y/n]: ", "yn");
      } else {
        System.out.printf("Looks like you can't afford this game anymore! Better fun next time!%n");
        playing = false;
        return;
      }
      if(isPlay == 'n' || balance < 0.25f) {
        playing = false;
      }
    }
  }

  static void playDNB(float betAmount) {
    System.out.printf("Putting in %.2f$...%n", betAmount);
    balance -= betAmount;
    int selection = RANDOM.nextInt(0,3);
    switch(selection) {
      case 0:
        System.out.printf("The machine gladly accepts your sacrifice! (+0$)%n");
        break;
      case 1:
        System.out.printf("DOUBLE DOUBLE TIME TIME!! (+%.2f$)%n", betAmount * 2);
        balance += betAmount * 2;
        break;
      case 2:
        System.out.printf("OUCH! The Machine is hungry! (-%.2f$)%n)", betAmount);
        balance -= betAmount;
        break;
    }
  }

  static void entryPoint() {
    System.out.printf("╔════════════════════════════════════════════════╗%n");
    System.out.printf("║%8s%32s%8s║%n", "", "LET'S GO GAMBLING SIMULATOR v1.0", "");
    System.out.printf("╚════════════════════════════════════════════════╝%n");
    UtilityBelt.printCentered(50, "\"VICE is NICE every once in a while!\"\n");

    char isPlay = UtilityBelt.readChar("Are you ready to FUN the day away? [y/n]: ", "yn");
    if(isPlay == 'y') {
      System.out.printf("%nThen. Let's. PLAY!!!!!%n%n");
      active = true;
    }
    else {
      System.out.printf("%nWell, we can't all be WINNERS...%n");
      active = false;
    }
  }

  static void exitPoint() {
    if(balance >= 0f) {
      System.out.println("FUN You Next Time!");
      System.exit(0);
    }
    else {
      System.out.printf("Wow! %.2f$? You went negative!%n", balance);
      System.out.println("...");
      System.out.println("You'll be sleeping with the fishes tonight.");
      System.exit(66);
    }
  }

  static int gameSelection() {
    System.out.printf("┌───────────────────────────────────────────────┐%n");
    System.out.printf("│              --Choose your FUN--              │%n");
    System.out.printf("├──────────────────────┬────────────────────────┤%n");
    System.out.printf("│[1] PENNY STOCKS      │ Cost: 25¢/game         │%n");
    System.out.printf("├──────────────────────┼────────────────────────┤%n");
    System.out.printf("│[2] LUCKY NUMBER 9    │ Cost: 1$/game          │%n");
    System.out.printf("├──────────────────────┼────────────────────────┤%n");
    System.out.printf("│[3] D-N-B             │ Cost: You decide!      │%n");
    System.out.printf("└──────────────────────┴────────────────────────┘%n");
    System.out.printf("Current Balance: $%.2f%n", balance);
    return UtilityBelt.readInt("What FUN are we having today? [0 to quit]: ", 0, 3);
  }
}
