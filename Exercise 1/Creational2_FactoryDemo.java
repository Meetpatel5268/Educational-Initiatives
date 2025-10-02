interface Transport {
    void deliver();
}

class Truck implements Transport {
    public void deliver() {
        System.out.println("Delivery by Truck");
    }
}

class Ship implements Transport {
    public void deliver() {
        System.out.println("Delivery by Ship");
    }
}

class TransportFactory {
    public static Transport create(String type) {
        if (type.equals("Truck")) return new Truck();
        if (type.equals("Ship")) return new Ship();
        return null;
    }
}

public class Creational2_FactoryDemo {
    public static void main(String[] args) {
        Transport t1 = TransportFactory.create("Truck");
        t1.deliver();
        Transport t2 = TransportFactory.create("Ship");
        t2.deliver();
    }
}

// A factory creates transport objects (Truck/Ship) without exposing the creation logic to the client.