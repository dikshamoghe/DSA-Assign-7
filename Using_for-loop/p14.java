class ArrayContainsTarget{
    public static void main(String[]args){
        int[]arr={1,2,3,4};
        int target=3;
        boolean check=false;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==target){
                check=true;
            }
        }
        System.out.println(check);
    }
}