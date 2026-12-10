package Task3;

public class Maximum {
    public static void main(String[] args) {
        int arr[] ={20,50,90,100,40};
        int max =arr[0];
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max){
                max=arr[i];
            }
        }
        System.out.println("the maximun elementis:"+max);
    }
}
