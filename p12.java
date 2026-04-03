// Check Strictly Increasing

class Demo{
	public static void main(String[]args){
		int[]arr={1,2,3,3};
		boolean check=true;
		boolean n=f(arr,0,check);
		System.out.println(n);
	}
	static boolean f(int[]arr, int index, boolean check){
		int i=index+1;
		if(index==arr.length){
			return check;
		}
		if(arr[index]!=i){
			return check=false;
		}
		return f(arr,index+1,check);
	}
}