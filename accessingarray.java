public class accessingarray {
    public static void main(String[] args) {
        //declare an array
        int[] arr;
        // allocating memory
        arr = new int[5];
        // initialize aaray
        arr[0] =1;
        arr[1] = 2;
        arr[2] = 3;
        arr[3] = 4;
        arr[4] = 5;
      

        // accessing the elements of the specified array
        for(int i=0; i< arr.length; i++){
            System.out.println("elements at index"+ i+ " : "+arr[i]);
        }
    }
    
}
