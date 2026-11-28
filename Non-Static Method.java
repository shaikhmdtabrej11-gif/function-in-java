public class Main {

    void display() {

        System.out.println("Non Static Method");
    }

    public static void main(String[] args) {

        Main obj = new Main();

        obj.display();
    }
}
