// Count Occurrences

class Demo{
	public static void main(String[]args){
        int []arr={1,2,2,3,2};
        int count=0;
        int target=2;
        int ans=f(arr,0,target,count);
        System.out.println(ans);
    }
    static int f(int[]arr,int index,int target,int count){
        
        if(index==arr.length){
            return count;
        }
        if(arr[index]==target){
            count++;
        }
        return f(arr,index+1,target,count);
    }
}