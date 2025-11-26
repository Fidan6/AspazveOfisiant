//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
                final Object orderBook = new Object();
               final Object kitchenDoor = new Object();
                // Aşpaz Thread
                Thread chef = new Thread(() -> {
                    synchronized (kitchenDoor) {
                        System.out.println("Aşpaz: Mətbəx qapısını tutdum");
                        try { Thread.sleep(100); } catch (InterruptedException e) {}

                        System.out.println("Aşpaz: Sifariş kitabçasını götürmək istəyirəm");
                        synchronized (orderBook) {
                            System.out.println("Aşpaz: Sifariş kitabçasını götürdüm");
                        }
                    }
                });

                // Ofisiant Thread
                Thread waiter = new Thread(() -> {
                    synchronized (orderBook) {
                        System.out.println("Ofisiant: Sifariş kitabçasını tutdum");
                        try { Thread.sleep(100); } catch (InterruptedException e) {}

                        System.out.println("Ofisiant: Mətbəx qapısını götürmək istəyirəm");
                        synchronized (kitchenDoor) {
                            System.out.println("Ofisiant: Mətbəx qapısını götürdüm");
                        }
                    }
                });

                chef.start();
                waiter.start();
            }
}