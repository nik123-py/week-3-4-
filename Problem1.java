// Problem 1: Transaction Fee Sorting
import java.util.*;

class Transaction {
    String id;
    double fee;
    String timestamp;

    Transaction(String id, double fee, String timestamp) {
        this.id = id;
        this.fee = fee;
        this.timestamp = timestamp;
    }
}

class Problem1 {
    static void bubbleSort(List<Transaction> list) {
        for (int i = 0; i < list.size()-1; i++) {
            for (int j = 0; j < list.size()-i-1; j++) {
                if (list.get(j).fee > list.get(j+1).fee) {
                    Collections.swap(list, j, j+1);
                }
            }
        }
    }
}
