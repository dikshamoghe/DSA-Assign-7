class SecondMax{
    public static void main(String[] args) {
        int[]arr={10,5,8,20,15};
        int max=arr[0];
        int secMax=0;

        for(int i=0; i<arr.length;i++){
             if(max<arr[i]){
                secMax=max;
                max=arr[i];
            }
            if(secMax<arr[i] && arr[i]<max){
                secMax=arr[i];
            }
        }
        System.out.println("Max : "+max);
        System.out.println("Second Max : "+secMax);
    }
}