class CheckAllEven{
    public static void main(String[] args) {
        int[]arr={2,4,6};
        boolean check=false;
        for(int i=0;i<arr.length;i++){
            if(arr[i]%2==0){
                check=true;
            }else{
                check=false;
                break;
            }
        }
        System.out.println(check);
    }
    
}
