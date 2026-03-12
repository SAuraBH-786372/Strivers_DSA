public class StockBuySell {
    public static void main(String[] args) {
        int[] prices = {7,6,5,4,3,1};
        System.out.println(buysell(prices));
        System.out.println(buysellopt(prices));
    }
    static int buysell(int[] arr){
        int maxProfit=0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i+1; j < arr.length; j++) {

                int profit = arr[j] - arr[i];

                if(profit>maxProfit){
                    maxProfit=profit;
                }
            }
        }
        return maxProfit;
    }
    static int buysellopt(int[] arr){
        int min=arr[0];
        int maxProfit=0;
        for (int i = 1; i <arr.length ; i++) {
            if(arr[i]<min){
                min=arr[i];
            }
            int profit=arr[i]-min;
            if(profit>maxProfit){
                maxProfit=profit;
            }
        }
        return maxProfit;
    }
}
