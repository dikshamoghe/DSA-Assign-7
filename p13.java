// Count Elements Greater Than X

// Sum of Elements at Odd Index

class Demo{
	public static void main(String[]args){
		int [] arr={1,5,3,7,3,2};
        int x=3;
		int count=0;
		int n=f(arr,0,x,count);
		System.out.println(n);
	}

	static int f(int[]arr, int index, int x,int count){
		
		if(index==arr.length){
			return count;
		}
		if(arr[index]>x){
			count++;
		}

		return f(arr,index+1,x,count);
	}
}