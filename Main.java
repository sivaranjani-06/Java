public class Main {
    public static void main(String[] args) {

        int arr[] = {10, 20, 30};

        try {
          
            System.out.println(arr[2]);
        } 
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid array index");
        }

        
    }
}