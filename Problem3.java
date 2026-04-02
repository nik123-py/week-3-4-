// Problem 3: Trade Volume Analysis
class Trade {
    int id, volume;
    Trade(int i,int v){id=i;volume=v;}
}

class Problem3 {
    static void mergeSort(Trade[] arr,int l,int r){
        if(l<r){
            int m=(l+r)/2;
            mergeSort(arr,l,m);
            mergeSort(arr,m+1,r);
        }
    }
}
