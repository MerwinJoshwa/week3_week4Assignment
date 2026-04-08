
class Client {
    String name;
    int riskScore;
    double balance;

    Client(String name, int riskScore, double balance) {
        this.name = name;
        this.riskScore = riskScore;
        this.balance = balance;
    }
}

public class Week3Week4Assignment {

    // Bubble Sort (ascending)
    static void bubbleSort(Client[] arr) {
        int n = arr.length;
        int swaps = 0;

        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j].riskScore > arr[j + 1].riskScore) {
                    Client temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swaps++;
                }
            }
        }
        System.out.println("Swaps: " + swaps);
    }

    // Insertion Sort (DESC + balance)
    static void insertionSort(Client[] arr) {
        for (int i = 1; i < arr.length; i++) {
            Client key = arr[i];
            int j = i - 1;

            while (j >= 0 &&
                  (arr[j].riskScore < key.riskScore ||
                  (arr[j].riskScore == key.riskScore &&
                   arr[j].balance < key.balance))) {

                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }

    static void topRisk(Client[] arr) {
        System.out.println("Top Risk Clients:");
        for (int i = 0; i < Math.min(10, arr.length); i++) {
            System.out.println(arr[i].name + " -> " + arr[i].riskScore);
        }
    }

    public static void main(String[] args) {
        Client[] arr = {
            new Client("C", 80, 1000),
            new Client("A", 20, 2000),
            new Client("B", 50, 1500)
        };

        bubbleSort(arr);
        System.out.println("Bubble Sorted:");
        for (Client c : arr)
            System.out.println(c.name + " " + c.riskScore);

        insertionSort(arr);
        System.out.println("\nInsertion Sorted (DESC):");
        for (Client c : arr)
            System.out.println(c.name + " " + c.riskScore);

        topRisk(arr);
    }
}