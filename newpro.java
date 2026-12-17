class newpro{
    public static void main(String[] args) {
        int [] arr = {10, 15, 20, 25, 30,35,40,45,50};
        int even = 0;
        int odd = 0;
        System.out.println("Even numbers in the array are:");
        for(int i = 0; i<arr.length; i++){
            if(arr[i]%2==0){
                System.out.println(arr[i]);
                even++;
            }
        }
        System.out.println("Total even numbers are: " + even);
        for(int i = 0; i<arr.length; i++){
            if(arr[i]%2!=0){
                System.out.println(arr[i]);
                odd++;
            }
        }
        System.out.println("Total odd numbers are: " + odd);
        System.out.println("Total even number are: " + even);
    }
}