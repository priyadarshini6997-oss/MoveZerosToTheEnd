package com.index;

public class MoveZerosToEnd {
	public static void MoveZeros(int[] nums)
	{
		int size = nums.length;
		if(size==0||size==1) {
			return;
		}
		int nz = 0, z=0 ;
		while(nz<size) {
			if(nums[nz]!=0)
			{
				int temp = nums[nz];
				nums[nz] = nums[z];
				nums[z] = temp;
				nz++;
				z++;
			}else {
				nz++;
			}
		}
	}
	
	
	public static void main(String[] args) {
		int[] nums = {0,1,0,3,12};
		MoveZeros(nums);
		System.out.println("Array after moving zeros");
		for(int a: nums)
		{
			System.out.print(a+" ");
		}
	}
}





