// Problem 6: Risk Threshold Lookup
class Problem6 {
    static int binarySearch(int[] arr,int key){
        int l=0,h=arr.length-1;
        while(l<=h){
            int m=(l+h)/2;
            if(arr[m]==key) return m;
            else if(arr[m]<key) l=m+1;
            else h=m-1;
        }
        return -1;
    }
}
