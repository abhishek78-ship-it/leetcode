class Cashier {
    int n, discount, count ;
    Map<Integer, Integer> price;
    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n; // this calls a object n
        this.discount = discount;
        
        count = 0;
        price = new HashMap<>(); 
        for (int i = 0; i < products.length; i++) {
            price.put(products[i], prices[i]); // use put to store pair of products and prices together 
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        count++;
        double bill = 0;
        for (int i = 0; i <product.length; i++) {
            bill += (double)amount[i] * price.get(product[i]); // use get to retrieve the product price
        } 
        if (count % n == 0) {
            bill = bill * (100 - discount) / 100.0;
        }
        return bill;
    }
}
