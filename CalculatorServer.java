import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class CalculatorServer {
    public static void main(String[] args) {
        try {
            LocateRegistry.createRegistry(1099);
            System.out.println("RMI registry started on port 1099");

            CalculatorImpl calc = new CalculatorImpl();

            Registry registry = LocateRegistry.getRegistry();
            registry.rebind("CalculatorService", calc);

            System.out.println("Calculator Service is running...");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
