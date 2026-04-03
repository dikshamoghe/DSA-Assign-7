class SumOfDigit{
    public static void main(String[] args) {
        int[]arr={12,34,5};
        int sum=0;
        for(int i=0;i<arr.length;i++){
            int n=arr[i];

            while(n!=0){
                int digit=n%10;
                sum=sum+digit;
                n=n/10;
            }
        }
        System.out.println(sum);
    }
    
}
