import java.util.*;
public class A{
  public static int largest(int numbers[])
  {
    int max=Integer.MIN_VALUE;
    for(int i=0; i<numbers.length; i++)
    {
      if(numbers[i]>max)
      {
        max=numbers[i];
      }
    }
    return max;

  }
  public static int smallest(int numbers[])
  {
    int min=Integer.MAX_VALUE;
    for(int i=0; i<numbers.length; i++)
    {
      if(numbers[i]<min)
      {
        min=numbers[i];
      }
    }
    return min;

  }


  
  public static void main( String args[])
  {
    int numbers []={2,4,6,0,28,99,1000,9,9,8,9,2000};
    System.out.println("Largest element : " + largest(numbers));
    System.out.println("Smallest element : " + smallest(numbers));
    
  }
}