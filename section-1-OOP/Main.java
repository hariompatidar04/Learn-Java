class Main{
    // main method 
    // without it we can't access properties and behaviours of class
    public static void main(String[] args) {
        //we create class Object
        //new key is one of the way to create Object in java
        Car car=new Car();
        //we can see car - it's an reference variable
        //by the help of this ref variable we can access all the public data of Object class
        //way of access- refVar then - dot operator - then name of method or data variable
        
        String modelName=car.modelName("Maruti Sizuki");
        double modelPrice=car.modelPrice(899999.50);
        System.out.println("modelName: "+modelName);
        System.out.println("modelPrice: "+modelPrice);
        car.getAllDetails();

    }
}