package Task3;

public class CountEvenOrOdd {
    public static void main(String[] args) {
        int arr[] = {10,333,69,27,50};
        int even=0;
        int odd=0;
        for(int x:arr){
            if(x%2==0){
                even++;
            }
            else{
                odd++;
            }
        }
        System.out.println("the count of even elements:"+even);
        System.out.println("the count of odd elements is:"+odd);

    }
}
