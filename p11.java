class Demo{
	public static void main(String[]args){
		int[]arr={10,1,8,20,15};
		int minIndex=f(arr,0);
		System.out.println(minIndex);
	}
	static int f(int[]arr, int index){
		if(index==arr.length){
			return arr[index];
		}
		int minmum=f(arr,index+1);
		return Math.min(arr[index],minmum);
		
	}
}