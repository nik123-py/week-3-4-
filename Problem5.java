// Problem 5: Account ID Lookup
class Problem5 {
    static int linearSearch(String[] arr,String key){
        for(int i=0;i<arr.length;i++)
            if(arr[i].equals(key)) return i;
        return -1;
    }
}
