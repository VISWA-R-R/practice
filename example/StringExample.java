package example;

public class StringExample {
    public static void main(String[] args) {
        // String: immutable; each change creates a new String
        String text = "Hello";
        text = text + " world";
        System.out.println(text); // Hello world

        // StringBuffer: mutable and synchronized (thread-safe)
        StringBuffer buffer = new StringBuffer("Hello");
        buffer.append(" world");
        buffer.append("!");
        System.out.println(buffer); // Hello world!

        // StringBuilder: mutable and not synchronized (usually faster)
        StringBuilder builder = new StringBuilder("Hello");
        builder.append(" world");
        builder.append("!");
        System.out.println(builder); // Hello world!
    }
}