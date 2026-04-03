class FirstOccurrence{
    public static void main(String[]args){
        int[]arr={5,2,3,2,4};
        int target=2;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==target){
                System.out.println(i);
                return;
            }
        }
    }
}