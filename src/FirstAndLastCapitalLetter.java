public class FirstAndLastCapitalLetter {
    static char firstCapitalLetter = '\u0000';
    static char lastCapitalLetter = '\u0000';

    public static void FirstAndLastCapitalLetter(String inputLetter) {
        if (inputLetter == null || inputLetter.isEmpty()) {
            System.out.println("Empty String");
            return;
        }

        for (int i = 0; i < inputLetter.length(); i++) {
            char character = inputLetter.charAt(i);

            if (Character.isUpperCase(character)) {
                if (firstCapitalLetter == '\u0000'){
                    firstCapitalLetter = character;
                }
                lastCapitalLetter = character;
            }
        }
        if (firstCapitalLetter == '\u0000'){
            System.out.println("No captial letter found");
        }else {
            System.out.println("first Capital Letter is = " + firstCapitalLetter);
            System.out.println("last Capital Letter is = " + lastCapitalLetter);
        }
    }
}
