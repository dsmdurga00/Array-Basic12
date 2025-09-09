package arrays;

public class Array12 {
	
	public static void duplicate(int[] arr)
	{
		for(int i=0; i<arr.length;i++)
		{
			int x = arr[i]%arr.length;
			arr[x] = arr[x] + arr.length;
		}
		
		boolean found = false;
		for(int i=0; i<arr.length; i++)
		{
			if((arr[i]/arr.length)>=2)
			{
				System.out.println("Duplicate Element is :" + i);
				found = true;
			}
		}
		if(!found)
		{
			System.out.println("No Duplicate Element Found......");
		}
	}

	public static void main(String[] args) {

          System.out.println("Program for Finding all Duplicate Element in Array, Where Array size is N but Element lies between  0 to N-1\n");
          
          int[] arr = {1,0,2,4,1,5,8,5,7};
          //int[] arr = {0,1,2,3};
          
          duplicate(arr);
         
	}

}
