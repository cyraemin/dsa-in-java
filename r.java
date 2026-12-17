public class r{
  public static void reverse(int numbers[])
  {
    int start=0, end=numbers.length-1;
    while(start<end){
      int temp=numbers[start];
      numbers[start]=numbers[end];
      numbers[end]=temp;

      start++;
      end--;
    }
  }

  public static void main(String [] args){

    int numbers[]={2,3,4,5,6,7};
    reverse(numbers);
    System.out.print("Reversed array is : [ ");
    for(int i=0;i<numbers.length;i++)
    {
      System.out.print( numbers[i] + ", ");
    }
    System.out.print("]");
  }
  
}