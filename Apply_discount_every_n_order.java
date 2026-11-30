class Cashier {
    int n,c,d;
    Map<Integer,Integer>a;
    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n =n;
        this.d =discount;
        c=0;
        a=new HashMap<>();
        for(int i=0;i<products.length;i++){
            a.put(products[i],prices[i]);
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        c++;
        double b=0;
        for(int i =0;i<product.length;i++){
            b+= a.get(product[i])*amount[i];
        }
        if (c%n==0){
            b=b*(100 - d) / 100;
        }
        return b;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */
