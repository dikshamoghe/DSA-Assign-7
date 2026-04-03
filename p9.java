// Sum of Elements at Odd Index

class Demo{
	public static void main(String[]args){
		int [] arr={10,20,30,40,50};
		
		int totalSum=f(arr,0);
		System.out.println(totalSum);
	}

	static int f(int[]arr, int index){
		

		if(index==arr.length){
			return 0;
		}
		int sum=0;
		if(index%2!=0){
			sum=arr[index];
		}
		return sum + f(arr,index+1);
	}
}