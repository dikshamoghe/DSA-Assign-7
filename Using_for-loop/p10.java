class CheckPalindrome{
    public static void main(String[] args) {
        int[]arr={1,2,3,2,1};
        boolean check=false;
        
        for(int i=0; i<arr.length;i++){

                if(arr[i]==arr[arr.length-(i+1)]){
                    check=true;
                }else{
                    check=false;
                }
                

        }
        System.out.println(check);
    }
}