class CheckNegativeEle{
    public static void main(String[] args) {
        int[]arr={1,2,-3,4};
        boolean check=false;

        for(int i=0;i<arr.length;i++){
            if(arr[i]<0){
                check=true;
            }
        }
        System.out.println(check);
    }
}