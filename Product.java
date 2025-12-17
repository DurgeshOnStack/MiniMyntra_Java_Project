package com.Myntra;
class Product{
String name;
String productId;
double price;
Product(){
this.name = "Unknown";
this.productId = "Unknown";
}
Product(String name,String productId,double price){
setName(name);
setProductId(productId);
setPrice(price);
}
public void setName(String name){
if(name!=null && name.isEmpty()==false){
this.name = name;
}
else{
System.out.println("Invalid input. Setting the name as Unknown.");
this.name = "Unknown";
}
}
public void setProductId(String productId){
if(productId!=null && productId.length()>=6){
this.productId = productId;
}
else{
System.out.println("Invalid input. Setting the productId as Unknown.");
this.productId = "Unknown";
}
}
public void setPrice(double price){
if(price>0.0){
this.price = price;
}
else{
System.out.println("Invalid input. Setting the price as 0.0.");
this.price = 0.0;
}
}
@Override
public String toString(){
return "Name: "+name+
       "\nProductId: "+productId+
       "\nPrice: Rs. "+price;
}
}
