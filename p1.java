// Find First Occurrence

class Demo{
	public static void main(String[]args){
		int [] arr={5,2,3,2,4};
		int target=2;
		int n=f(arr,0,target);
		System.out.println(n);
	}
	static int f(int []arr, int index,int target){
		if(index==arr.length){
			return -1;
		}
		if(arr[index]==target){
			return index;
		}

	
		return f(arr, index+1,target);
	}
}