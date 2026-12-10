package Task3;

public class Minimum {

    public static void main(String[] args) {
        int arr[] ={80,50,90,100,40};
        int min =arr[0];
        for(int i=0;i<arr.length;i++){
            if(arr[i]<min){
                min=arr[i];
            }
        }
        System.out.println("the minimum elementis:"+min);
    }
}


