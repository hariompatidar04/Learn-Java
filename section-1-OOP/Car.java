class Car{ 
    //Car is the name of class
    //data variable
    private String name;
    private Double price;

    // data Methods
    public String modelName(String modelName){
        this.name=modelName;
        return name;
    }
    public Double modelPrice(Double modelPrice){
        this.price=modelPrice;
        return price;
    }
    public void getAllDetails()
    {
        System.out.println("car Specification and price detials**");
        System.out.println("carModel: "+name);
        System.out.println("carPrice: "+price);
    
    }
}