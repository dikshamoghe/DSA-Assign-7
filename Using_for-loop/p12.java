class StrictlyIncreasing{
    public static void main(String[] args) {
        int[]arr={1,2,3,3};
        boolean check=false;
        for(int i=0;i<arr.length-1;i++){
            if(arr[i]<arr[i+1]){
                check=true;
            }else{
                check=false;
            }
        }
        System.out.println("Is strictly increasing: " + check);

    }
}