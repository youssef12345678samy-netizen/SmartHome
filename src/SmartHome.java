public class SmartHome {
    static class Device {
        private String model;
        private double price;
        private static int count;
        public Device(String model , double price){
            this.model = model;
            this.price  = price;
            count++;
        }
        public void setPrice(double price){
            this.price = price;
        }
        public double getPrice(){
            return price;
        }
        public String getModel(){
            return model;
        }
        public static int getCounter(){
            return count;
        }
    }
    //Smartphone
    static class Smartphone extends Device{
     private String operatingSystem;
     public Smartphone(String model, double price, String operatingSystem){
        super(model, price);
        this.operatingSystem = operatingSystem;
        }
        public String getOperatingSystem(){
            return operatingSystem;
        }
            public void setOperatingSystem(String operatingSystem){
                this.operatingSystem = operatingSystem;
             } 
        }
        //tablet
        static class Tablet extends Device{
            private double screenSize;
            public Tablet(String model, double price, double screenSize){
                super(model, price);
                this.screenSize = screenSize;
            }
            public double getScreenSize(){
                return screenSize;
            }
                public void setScreenSize(double screenSize){
                    this.screenSize = screenSize;
                }
            }
        //Smartwatch
        static class Smartwatch extends Device{
            private boolean hasHealthSensors;
            public Smartwatch(String model, double price, boolean hasHealthSensors){
                super(model, price);
                this.hasHealthSensors = hasHealthSensors;
            }
            public boolean hasHealthSensors(){
                return hasHealthSensors;
            }
                public void setHasHealthSensors(boolean hasHealthSensors){
                    this.hasHealthSensors = hasHealthSensors;
                }
            }
        //SmartTV
        static class SmartTV extends Device{
            private String resolution;
            public SmartTV(String model, double price, String resolution){
                super(model,price);
                this.resolution = resolution;
            }
            public String getResolution(){
                return resolution;
            }
    public void setResolution(String resolution){
        this.resolution = resolution;
    }
}
    public static void main(String[] args) throws Exception {
         Smartphone phone = new Smartphone("iPhone 14", 999.99, "iOS");
        Tablet tablet = new Tablet("Galaxy Tab S7", 649.99, 11.0);
        Smartwatch watch = new Smartwatch("Fitbit Versa 3", 229.95, true);
        SmartTV tv = new SmartTV("LG OLED CX", 1499.99, "4K");
        System.out.println("Smartphone: " + phone.getModel() + " $" + phone.getPrice() + " OS: " + phone.getOperatingSystem());
        System.out.println("Tablet: " + tablet.getModel() + " $" + tablet.getPrice() + " Screen: " + tablet.getScreenSize());
        System.out.println("Smartwatch: " + watch.getModel() + " $" + watch.getPrice() + " Health Sensors: " + watch.hasHealthSensors());
        System.out.println("Smart TV: " + tv.getModel() + " $" + tv.getPrice() + " Resolution: " + tv.getResolution());
        System.out.println("Total Devices: " + Device.getCounter());
    }
}
