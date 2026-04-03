
// Find Maximum Element

class Demo{
	public static void main(String[]args){
        int []arr={3,9,1,7};
        int max=f(arr,0);
        System.out.println(max);
    }
    static int f(int[]arr, int index){
        if(index==arr.length-1){
            return arr[index];
        }
        int max=f(arr, index+1);
        return Math.max(arr[index], max);
    }

}