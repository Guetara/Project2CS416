import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.HashMap;

public class Router {
    public static void main(String[] args) throws IOException {
        String macAddress = args[0];
        System.out.println("Mac Address: " + macAddress);
        File config = new File("Project 2/src/config.txt");
        Parser parser = new Parser(config);
        String routerElements = parser.parseHostOrRouter(macAddress);
        String[] routerElementsList = routerElements.split(" ");
        Port routerPort = new Port(Integer.parseInt(routerElementsList[1]), InetAddress.getByName(routerElementsList[2]));
        String leftPortIp = routerElementsList[3];
        String leftPortSubnet = leftPortIp.split(".")[0];
        String rightPortIp = routerElementsList[4];
        String rightPortSubnet = leftPortIp.split(".")[0];
        HashMap<String, Port> neighbors = parser.getNeighbors(macAddress);
        HashMap<String, String> routerTable = parser.getRouterTable(macAddress);
        printRouterTable(routerTable);
        DatagramSocket socket = new DatagramSocket(routerPort.getUdpPort());
        DatagramPacket incoming = new DatagramPacket(new byte[1024], 1024);

        while(true) {
            socket.receive(incoming);
            String frame = new String(incoming.getData(), 0, incoming.getLength());
            Packet incomingPacket;
            try {
                incomingPacket = new Packet(frame);
            } catch (Exception e) {
                continue;
            }

            String subnet = incomingPacket.getDestinationIPAddress().split(".")[0];
            String nextHopOrPort = routerTable.get(subnet);
            for (String mac : neighbors.keySet()) {
                if (neighbors.get(mac).getFullPort().equals(nextHopOrPort)) {
                    incomingPacket.setDestinationMacAddress(mac);
                    if (subnet.equals(leftPortSubnet))
                }
            }
        }



    }

    public static void printRouterTable(HashMap<String, String> routerTable) {
        System.out.println("Router Table:");
        System.out.println("Subnet Prefix\t\tNext Hop or Exit Port");
        for (String subnet : routerTable.keySet()) {
            System.out.println(subnet +"\t\t\t\t" + routerTable.get(subnet));
        }
    }
}
