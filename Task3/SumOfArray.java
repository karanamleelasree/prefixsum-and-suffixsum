package Task3;

public class SumOfArray {
    public static void main(String[] args) {
        int arr[] ={10,20,30,40};
        int sum =0;
        for(int x:arr){
            sum = sum+x;
        }
        System.out.println("the sum of array:"+sum);
    }
}
