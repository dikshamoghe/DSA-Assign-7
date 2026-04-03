// Find Minimum Element

class Demo{
	public static void main(String[]args){
        int []arr={3,9,1,7};
        int min=f(arr,0);
        System.out.println(min);
    }
    static int f(int[]arr,int index){
        if(index==arr.length-1){
            return arr[index];
        }
        int min=f(arr,index+1);
        if(arr[index]<min){
            return arr[index];
        }
        else{
            return min;
        }
    }
}