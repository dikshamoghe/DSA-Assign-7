class StriclyDecreasing{
    public static void main(String[] args) {
        int[]arr={9,7,5,2};
        boolean check=false;
        for(int i=0;i<arr.length-1;i++){
            if(arr[i]>arr[i+1]){
                check=true;
            }else{
                check=false;
            }
        }
        System.out.println(check);
    }
}
