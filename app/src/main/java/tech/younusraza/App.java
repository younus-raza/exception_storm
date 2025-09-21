
package tech.younusraza;
import java.security.InvalidParameterException;
import java.util.ArrayList;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class App {
    private static final Logger logger = LogManager.getLogger(App.class);

    private static List<String> giganticValidInput() {
        // Returns a list of 100,000 valid strings
        List<String> list = new ArrayList<>();
        for (int i = 0; i < 100_000; i++) {
            list.add(String.format("%d: VALID INPUT", i));
        }
        return list;
    }
    private static List<String> giganticInValidInput() {
        // Returns a list of 100,000 valid strings
        List<String> list = new ArrayList<>();
        for (int i = 0; i < 100_000; i++) {
            list.add(String.format("%d: INVALID INPUT", i));
        }
        return list;
    }

    private void processInput(String input) throws InvalidParameterException {
        if (input.contains("INVALID")) {
            throw new InvalidParameterException("Input cannot be Invalid");
        }
  
    }
    
    private void simulateWorkload(boolean shouldCauseExceptionStorm) {
        List<String> inputs;
        if (shouldCauseExceptionStorm) {
            inputs = giganticInValidInput();
        } else {
            inputs = giganticValidInput();
        }
        for(String input: inputs) {
            try {
                processInput(input);
            } catch (InvalidParameterException e) {
                logger.error("Found Invalid input", e);
            }
        }
    }
    public static void main(String[] args) {
        App app = new App();
        logger.info("Application started!");
        boolean shouldCauseExceptionStorm = (args.length == 1) && "WithExceptionStorm".equals(args[0]);

        app.simulateWorkload(shouldCauseExceptionStorm);
        logger.info("Application completed"); 
    }
}
