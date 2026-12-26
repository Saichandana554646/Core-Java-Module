public class MinElement{
    public static void main(String[] args) {
        
        int arr[] = {12, 45, 7, 89, 23, 56};
        int min = arr[0];

        for(int i = 0; i<arr.length; i++)
        {
            if(arr[i] < min)
            {
                min = arr[i];
            }
        }
        System.out.println("Minimum element: "+min);

    }
}