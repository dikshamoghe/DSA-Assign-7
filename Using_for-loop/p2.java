class LastOccurrence{
    public static void main(String[]args){
        int[]arr={5,2,3,2,4};
        int target=2;
        int n=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==target){
                n=i;
            }
        }

        System.out.println(n);
    }

}