class Solution {
    public int getSecondLargest(int[] arr) {
        // code here
        int largest=-1;
        int secondLargest=-1;
        for(int i=0;i<arr.length;i++){
         if(largest<arr[i]){
             int temp=largest;
             largest=arr[i];
             secondLargest=temp;
             
         }
         if(secondLargest<arr[i] && largest!=arr[i]){
             secondLargest=arr[i];
         }
        }
        return secondLargest;
    }
}
