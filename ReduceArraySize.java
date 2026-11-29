
import java.util.*;
public class ReduceArraySize {
    public static int minSetSize(int[] arr) {
        int n = arr.length;
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int num : arr) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        ArrayList<Integer> list = new ArrayList<>(map.values());
        Collections.sort(list, Collections.reverseOrder());
        int removed = 0;
        int count = 0;
        for (int freq : list) {
            removed += freq;
            count++;
            if (removed >= n / 2) {
                break;
            }
        }
        return count;
    }
    public static void main(String[] args) {
        int[] arr = {3, 3, 3, 3, 5, 5, 5, 2, 2, 7};
        System.out.println("Minimum number of elements to remove: "
                + minSetSize(arr));
    }
}
