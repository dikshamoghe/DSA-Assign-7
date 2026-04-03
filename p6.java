// Check if Any Element is Negative

class Demo{
	public static void main(String[]args){
		int [] arr={1,2,-3,4};
		boolean check=false;
		boolean n=f(arr,0,check);
		System.out.println(n);
	}
	static boolean f(int []arr, int index, boolean check){
		if(index==arr.length){
			return check;
		}
		if(arr[index]<0){
			return check=true;
		}

	
		return f(arr, index+1, check);
	}
}