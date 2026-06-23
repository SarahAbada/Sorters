package JUnitPackage;

public class Sorters {
    public char[] result;

    // Ensures that char array is valid input
    public static boolean checkInput(char[] values){
        if (values == null) return false;
        for (char value : values) {
            if (!isLetterOrDigit(value)) return false;
        }
        return true;
    }

    //method that sorts a char array into its reverse alphabetical order
    public static char[] reverseSort(char[] values) {
        if(checkInput(values)) {
            boolean switches = true;
            while (switches) {
                switches = false;
                for (int i = 0; i < values.length - 1; i++) {
                    if (values[i] < values[i + 1]) {
                        char save = values[i];
                        values[i] = values[i + 1];
                        values[i + 1] = save;
                        switches = true;
                    }
                }
            }
            return values;
        }
        else return null;
    }

    public static char[] bubbleSort(char[] values){
        if(checkInput(values)){
            int n = values.length;
            char temp;
            boolean swapped;
            for (int i = 0; i < n - 1; i++) {
                swapped = false;
                for (int j = 0; j < n - i - 1; j++) {
                    if (values[j] > values[j + 1]) {

                        // Swap arr[j] and arr[j+1]
                        temp = values[j];
                        values[j] = values[j + 1];
                        values[j + 1] = temp;
                        swapped = true;
                    }
                }

                // If no two elements were
                // swapped by inner loop, then break
                if (!swapped) break;
            }
            return values;
        }
        else return null;
    }


    // Source - https://stackoverflow.com/a/32242065
    // Posted by mr5, modified by community. See post 'Timeline' for change history
    // Retrieved 2026-06-05, License - CC BY-SA 3.0

    private static boolean isLetterOrDigit(char c) {
        return (c >= 'a' && c <= 'z') ||
                (c >= 'A' && c <= 'Z') ||
                (c >= '0' && c <= '9');
    }

}