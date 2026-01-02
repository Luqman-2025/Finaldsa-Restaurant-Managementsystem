package Restaurant;
import java.util.ArrayList;
public class SortUtil {

    // Bubble Sort by item name
    public static void sortByName(ArrayList<MenuItem> items) {
        int n = items.size();

        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {

                String name1 = items.get(j).getName().toLowerCase();
                String name2 = items.get(j + 1).getName().toLowerCase();

                if (name1.compareTo(name2) > 0) {
                    MenuItem temp = items.get(j);
                    items.set(j, items.get(j + 1));
                    items.set(j + 1, temp);
                }
            }
        }
    }
}


