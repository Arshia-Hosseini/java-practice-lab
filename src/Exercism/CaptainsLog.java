package Exercism;

import java.util.Random;

public class CaptainsLog {
    private static final char[] PLANET_CLASSES = new char[]{'D', 'H', 'J', 'K', 'L', 'M', 'N', 'R', 'T', 'Y'};

    private Random random;

    CaptainsLog(Random random) {
        this.random = random;
    }

    char randomPlanetClass() {
        return PLANET_CLASSES[random.nextInt(PLANET_CLASSES.length-1)];
    }

    String randomShipRegistryNumber() {
       String code = "NCC-";
       int number = random.nextInt(9999)+1000;
       return code+number;
    }

    double randomStardate() {
      return  41000 + random.nextDouble() * 1000;
    }

    public static void main (String[] args){
        Random r = new Random();
        CaptainsLog c = new CaptainsLog(r);
        System.out.println(c.randomPlanetClass());
        System.out.println(c.randomShipRegistryNumber());
    }
}
