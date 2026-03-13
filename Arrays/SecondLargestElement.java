// Problem: Second Largest Element
// Platform: GeeksforGeeks
// Pattern: Array traversal
// Time Complexity: O(n)

class Solution {
    public int getSecondLargest(int[] arr) {
       
        int large=largest(arr);
        int slarge=-1;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>slarge && arr[i]!=large){
                slarge=arr[i];
            }
        }
        return slarge;
        
        
    }
        public int largest(int[] arr1)
        {
              int n=arr1.length;
        
        int large=arr1[0];
        for(int i=0;i<n;i++)
        {
            if(arr1[i]>large)
            {
                large=arr1[i];
            }
        }
        return large;
        }
        
    
}
