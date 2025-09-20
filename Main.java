import java.util.*;
import java.math.BigInteger;

public class Main {
    public static void main(String[] args) {
        Scanner inputScanner = new Scanner(System.in);
        StringBuilder buffer = new StringBuilder();

        // KEEP THIS PROMPT EXACTLY AS IN ORIGINAL
        System.out.println("Paste JSON input (type END in a new line when done):");
        while (inputScanner.hasNextLine()) {
            String line = inputScanner.nextLine();
            if (line.trim().equalsIgnoreCase("END")) break;
            buffer.append(line).append("\n");
        }

        String jsonInput = buffer.toString();

        try {
            // extract n
            String[] splitForN = jsonInput.split("\"n\":");
            if (splitForN.length < 2) throw new IllegalArgumentException("Missing \"n\" in input");
            String nPart = splitForN[1].split(",")[0].trim();
            int parsedN = Integer.parseInt(nPart);

            // extract k
            String[] splitForK = jsonInput.split("\"k\":");
            if (splitForK.length < 2) throw new IllegalArgumentException("Missing \"k\" in input");
            String kPart = splitForK[1].split("}")[0].trim();
            int parsedK = Integer.parseInt(kPart);

            java.util.ArrayList<BigInteger> rootsList = new java.util.ArrayList<>();
            String[] braceParts = jsonInput.split("\\{");
            for (String bracePart : braceParts) {
                if (bracePart.contains("\"base\"") && bracePart.contains("\"value\"")) {
                    String baseSection = bracePart.split("\"base\":")[1].split(",")[0].replace("\"", "").trim();
                    String valueSection = bracePart.split("\"value\":")[1].split("}")[0].replace("\"", "").trim();

                    int parsedBase = Integer.parseInt(baseSection);
                    BigInteger parsedValue = new BigInteger(valueSection, parsedBase);
                    rootsList.add(parsedValue);
                }
            }

            if (rootsList.isEmpty()) {
                throw new IllegalStateException("No roots parsed from input");
            }

            BigInteger c = rootsList.get(0);

            // KEEP THIS OUTPUT BEHAVIOR EXACTLY AS ORIGINAL
            System.out.println(c);
        } catch (Exception e) {
            // Preserve the typical Java error output format by printing the stack trace.
            e.printStackTrace();
        } finally {
            inputScanner.close();
        }
    }
}




TEST CASE1:
  Paste JSON input (type END in a new line when done):
{
    "keys": {
        "n": 4,
        "k": 3
    },
    "1": {
        "base": "10",
        "value": "4"
    },
    "2": {
        "base": "2",
        "value": "111"
    },
    "3": {
        "base": "10",
        "value": "12"
    },
    "6": {
        "base": "4",
        "value": "213"
    }
}
END
4

  

TEST CASE2:

Paste JSON input (type END in a new line when done):
{
"keys": {
    "n": 10,
    "k": 7
  },
  "1": {
    "base": "6",
    "value": "13444211440455345511"
  },
  "2": {
    "base": "15",
    "value": "aed7015a346d635"
  },
  "3": {
    "base": "15",
    "value": "6aeeb69631c227c"
  },
  "4": {
    "base": "16",
    "value": "e1b5e05623d881f"
  },
  "5": {
    "base": "8",
    "value": "316034514573652620673"
  },
  "6": {
    "base": "3",
    "value": "2122212201122002221120200210011020220200"
  },
  "7": {
    "base": "3",
    "value": "20120221122211000100210021102001201112121"
  },
  "8": {
    "base": "6",
    "value": "20220554335330240002224253"
  },
  "9": {
    "base": "12",
    "value": "45153788322a1255483"
  },
  "10": {
    "base": "7",
    "value": "1101613130313526312514143"
  }
}
END
995085094601491
