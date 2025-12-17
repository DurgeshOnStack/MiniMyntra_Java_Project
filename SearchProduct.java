package com.Myntra;
class SearchProduct{
public static void searchProduct(Product[] products, String productName) {
    if (productName == null || productName.isEmpty()) {
        System.out.println("Invalid product name.");
        return;
    }
    boolean isFound = false;

    System.out.println("Searching for: " + productName);

    for (Product product : products) {
        if (product != null && product.name.equalsIgnoreCase(productName)) {
            if (!isFound) {
                System.out.println("Matching products found:");
                System.out.println("==============================");
            }
            System.out.println(product);  //print each matching product
            isFound = true;
        }
    }

    if (!isFound) {
        System.out.println(productName +
            " is not available. You will be notified once it is available.");
    }
}

}