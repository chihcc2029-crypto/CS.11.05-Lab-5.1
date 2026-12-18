public class ArrayUtility {

    public static void print(int[] array) {
        System.out.println(toString(array));
    }

    public static int sum(int[] array) {
        int total = 0;
        for (int value : array) {
            total += value;
        }
        return total;
    }

    public static double average(int[] array) {
        long hundredths = sum(array) * 100L / array.length;
        return hundredths / 100.0;
    }

    public static int minimum(int[] array) {
        int smallest = array[0];
        for (int value : array) {
            if (value < smallest) {
                smallest = value;
            }
        }
        return smallest;
    }

    public static int maximum(int[] array) {
        int largest = array[0];
        for (int value : array) {
            if (value > largest) {
                largest = value;
            }
        }
        return largest;
    }

    public static int evenCount(int[] array) {
        int count = 0;
        for (int value : array) {
            if (value % 2 == 0) {
                count++;
            }
        }
        return count;
    }

    public static int[] reverseOne(int[] array) {
        int[] reversed = new int[array.length];
        for (int i = 0; i < array.length; i++) {
            reversed[i] = array[array.length - 1 - i];
        }
        return reversed;
    }

    public static void reverseTwo(int[] array) {
        for (int i = 0; i < array.length / 2; i++) {
            int opposite = array.length - 1 - i;
            int temp = array[i];
            array[i] = array[opposite];
            array[opposite] = temp;
        }
    }

    public static boolean linearSearchInt(int[] array, int num) {
        for (int value : array) {
            if (value == num) {
                return true;
            }
        }
        return false;
    }

    public static boolean linearSearchString(String[] array, String str) {
        for (String word : array) {
            if (word.equals(str)) {
                return true;
            }
        }
        return false;
    }

    public static void multiplyByTwo(int[] array) {
        multiplyByN(array, 2);
    }

    public static void multiplyByN(int[] array, int n) {
        for (int i = 0; i < array.length; i++) {
            array[i] *= n;
        }
    }

    public static String toString(int[] array) {
        String result = "";
        for (int i = 0; i < array.length; i++) {
            if (i > 0) {
                result += ", ";
            }
            result += array[i];
        }
        return result;
    }

    public static boolean twoSum(int[] array, int num) {
        for (int i = 0; i < array.length; i++) {
            for (int j = i + 1; j < array.length; j++) {
                if (array[i] + array[j] == num) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void shiftRight(int[] array) {
        if (array.length < 2) {
            return;
        }
        int last = array[array.length - 1];
        for (int i = array.length - 1; i > 0; i--) {
            array[i] = array[i - 1];
        }
        array[0] = last;
    }

    public static void shiftLeft(int[] array) {
        if (array.length < 2) {
            return;
        }
        int first = array[0];
        for (int i = 0; i < array.length - 1; i++) {
            array[i] = array[i + 1];
        }
        array[array.length - 1] = first;
    }

    public static void shiftRightNTimes(int[] array, int n) {
        if (array.length < 2) {
            return;
        }
        for (int i = 0; i < n % array.length; i++) {
            shiftRight(array);
        }
    }

    public static void shiftLeftNTimes(int[] array, int n) {
        if (array.length < 2) {
            return;
        }
        for (int i = 0; i < n % array.length; i++) {
            shiftLeft(array);
        }
    }


}
