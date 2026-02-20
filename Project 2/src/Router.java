import java.io.File;
import java.io.FileNotFoundException;
import java.net.UnknownHostException;
import java.util.HashMap;

public class Router {
    public static void main(String[] args) throws UnknownHostException, FileNotFoundException {
        String macAddress = args[0];
        System.out.println("Mac Address: " + macAddress);
        File config = new File("Project 1/src/config.txt");
        Parser parser = new Parser(config);
        HashMap<String, Port> neighbors = parser.getNeighbors(macAddress);
        HashMap<String, String> routerTable = parser.getRouterTable(macAddress);


    }

    public static void printRouterTable(HashMap<String, String> routerTable) {
        System.out.println("Router Table:");
        System.out.println("Subnet Prefix\t\tNext Hop or Exit Port");
        for (String subnet : routerTable.keySet()) {
            
        }
    }
}
