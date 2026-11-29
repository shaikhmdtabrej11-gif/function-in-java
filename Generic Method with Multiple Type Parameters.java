public class Main {

    static <K, V> void printData(K key, V value) {

        System.out.println("Key: " + key);
        System.out.println("Value: " + value);
    }

    public static void main(String[] args) {

        printData(101, "Java");
        printData("Language", "Programming");
        printData(10.5, true);
    }
}
