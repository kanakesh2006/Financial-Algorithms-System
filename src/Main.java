// Linear Search
public static int linearSearch(String[] arr, String key) {
    for (int i = 0; i < arr.length; i++) {
        if (arr[i].equals(key)) return i;
    }
    return -1;
}

// Binary Search
public static int binarySearch(String[] arr, String key) {
    Arrays.sort(arr);
    int l = 0, r = arr.length - 1;

    while (l <= r) {
        int mid = (l + r) / 2;
        int cmp = arr[mid].compareTo(key);

        if (cmp == 0) return mid;
        else if (cmp < 0) l = mid + 1;
        else r = mid - 1;
    }
    return -1;
}

void main() {
}