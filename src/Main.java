static class Client {
    String name;
    int risk;
    int balance;

    Client(String name, int risk, int balance) {
        this.name = name;
        this.risk = risk;
        this.balance = balance;
    }
}

// Bubble Sort
public static void sortRiskAsc(Client[] arr) {
    for (int i = 0; i < arr.length - 1; i++) {
        for (int j = 0; j < arr.length - i - 1; j++) {
            if (arr[j].risk > arr[j + 1].risk) {
                Client temp = arr[j];
                arr[j] = arr[j + 1];
                arr[j + 1] = temp;
            }
        }
    }
}

// Insertion Sort DESC
public static void sortRiskDesc(Client[] arr) {
    for (int i = 1; i < arr.length; i++) {
        Client key = arr[i];
        int j = i - 1;

        while (j >= 0 && arr[j].risk < key.risk) {
            arr[j + 1] = arr[j];
            j--;
        }
        arr[j + 1] = key;
    }
}

void main() {
}
