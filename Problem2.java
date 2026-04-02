// Problem 2: Client Risk Score Ranking
class Client {
    String name;
    int riskScore;
    double balance;

    Client(String n, int r, double b) {
        name = n; riskScore = r; balance = b;
    }
}

class Problem2 {
    static void bubbleSort(Client[] arr) {
        for (int i=0;i<arr.length-1;i++) {
            for (int j=0;j<arr.length-i-1;j++) {
                if (arr[j].riskScore > arr[j+1].riskScore) {
                    Client t = arr[j]; arr[j]=arr[j+1]; arr[j+1]=t;
                }
            }
        }
    }
}
