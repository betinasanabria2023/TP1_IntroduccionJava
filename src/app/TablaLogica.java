package app;

public class TablaLogica {
    public static void main(String[] args) {
        boolean p, q;

        System.out.println("Tabla de verdad - AND (&&)");
        System.out.println("p\tq\tp && q");
        p = true;  q = true;   System.out.println(p + "\t" + q + "\t" + (p && q));
        p = true;  q = false;  System.out.println(p + "\t" + q + "\t" + (p && q));
        p = false; q = true;   System.out.println(p + "\t" + q + "\t" + (p && q));
        p = false; q = false;  System.out.println(p + "\t" + q + "\t" + (p && q));

        System.out.println("\nTabla de verdad - OR (||)");
        System.out.println("p\tq\tp || q");
        p = true;  q = true;   System.out.println(p + "\t" + q + "\t" + (p || q));
        p = true;  q = false;  System.out.println(p + "\t" + q + "\t" + (p || q));
        p = false; q = true;   System.out.println(p + "\t" + q + "\t" + (p || q));
        p = false; q = false;  System.out.println(p + "\t" + q + "\t" + (p || q));

        System.out.println("\nTabla de verdad - NOT (!)");
        System.out.println("p\t!p");
        p = true;   System.out.println(p + "\t" + (!p));
        p = false;  System.out.println(p + "\t" + (!p));
    }
}