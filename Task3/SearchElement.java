package Task3;

public class SearchElement {
    public static void main(String[] args) {
        int arr[] = {10,30,40,20,50};
        int key =40;
        boolean found=false;
        int index = -1;
        for(int i = 0; i < arr.length; i++){
            if(arr[i] == key){
                found = true;
                index = i;
                break;
            }
        }
        if(found){
            System.out.println("the index of the element:" + index);
            System.out.println("key element exists in the array:"+key);
        }    else{
                System.out.println("the key element not found");
            }
        
        
    }
}
