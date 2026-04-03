class Demo{
	public static void main(String[]args){
		int[]arr={1,2,3,2,1};
		boolean check=false;
		boolean n=f(arr,0,check);
		System.out.println();
		System.out.println(check);
	}
	static boolean f(int[]arr,int index,boolean check){
		if(index==arr.length){
			return check;
		}
		
		boolean g=f(arr,index+1,check);
		if(arr[index]==)
		return g;
	}
}