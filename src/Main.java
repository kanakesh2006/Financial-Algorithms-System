// Floor
public static int floor(int[] arr, int target) {
    int res = -1;
    for (int num : arr) {
        if (num <= target) res = num;
    }
    return res;
}

// Ceiling
public static int ceiling(int[] arr, int target) {
    int res = Integer.MAX_VALUE;
    for (int num : arr) {
        if (num >= target && num < res) res = num;
    }
    return res;
}

void main() {
}