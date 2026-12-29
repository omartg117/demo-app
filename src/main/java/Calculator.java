public class Calculator {
    public int add(int a, int b) {
        return a + b;
    }
        public static void main(String[] args) throws InterruptedException {
        System.out.println("Backend started");
        Thread.currentThread().join(); // keeps the container running
    }
}
