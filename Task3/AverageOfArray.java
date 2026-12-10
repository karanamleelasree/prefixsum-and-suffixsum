package Task3;

public class AverageOfArray {
    public static void main(String[] args) {
        int arr[] = {10,20,30,40,50};
        int sum=0;
        for(int x:arr){
            sum+=x;
        }
        double average = (double)sum/arr.length;
        System.out.println("the average of the array is:"+average);
    }
}
