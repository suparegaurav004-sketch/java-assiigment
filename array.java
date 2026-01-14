public class array {
  public static void main(String[] args) {
    int arr[]={10,15,15,171,78};
    for(int i=0; i<arr.length; i++)
    {
          System.out.println(arr[i]);
    }
    System.out.println("using for eachloop");
    //using foreachloop
    for(int val:arr)
    {
      System.out.println(val);;
    }
  }
  
}
