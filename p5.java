// Check if All Elements are Even

class Demo{
    public static void main(String[]args){
        int[]arr={2,4,6};
        boolean check=false;
        boolean n=f(arr,0,check);
        System.out.println(n);
    }
    static boolean f(int[]arr,int index, boolean check){
        if(index==arr.length){
            return check;
        }
        if(arr[index]%2==0){
            check=true;
        }
        return f(arr,index+1,check);
    }
}