package Restaurant;

import java.util.ArrayList;

public class SearchUtil {

    // Binary Search by item name
    public static int binarySearch(ArrayList<MenuItem> items, String target) {

        int low = 0;
        int high = items.size() - 1;
        target = target.toLowerCase();

        while (low <= high) {
            int mid = (low + high) / 2;
            String midName = items.get(mid).getName().toLowerCase();

            if (midName.equals(target)) {
                return mid;
            } else if (midName.compareTo(target) < 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1;
    }
}



