import java.rmi.*;
public class bs {
  public static int bin(int numbers[], int key){
    int start=0,end=numbers.length-1;
    while(start<=end){
      int mid=(start+end)/2;
      if(numbers[mid]==key)
        return mid;
      else if(numbers[mid]<key)
        start=mid+1;
      else
        end=mid-1;
    }
     return -1;
  }
  public static void main(String args[]){
    int numbers[]={2,3,4,5,6,11,14};
    int key=2;
    System.out.println("Number found at index: "+bin(numbers,key));
  }
}
