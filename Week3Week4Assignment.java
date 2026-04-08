import java.util.*;

class Asset {
    String name;
    double returnRate;
    double volatility;

    Asset(String name, double r, double v) {
        this.name = name;
        this.returnRate = r;
        this.volatility = v;
    }
}

public class Week3Week4Assignment {

    static void mergeSort(List<Asset> list, int l, int r) {
        if (l < r) {
            int m = (l + r) / 2;
            mergeSort(list, l, m);
            mergeSort(list, m + 1, r);
            merge(list, l, m, r);
        }
    }

    static void merge(List<Asset> list, int l, int m, int r) {
        List<Asset> temp = new ArrayList<>();
        int i = l, j = m + 1;

        while (i <= m && j <= r) {
            if (list.get(i).returnRate <= list.get(j).returnRate)
                temp.add(list.get(i++));
            else
                temp.add(list.get(j++));
        }

        while (i <= m) temp.add(list.get(i++));
        while (j <= r) temp.add(list.get(j++));

        for (int k = 0; k < temp.size(); k++)
            list.set(l + k, temp.get(k));
    }

    public static void main(String[] args) {
        List<Asset> list = new ArrayList<>();
        list.add(new Asset("AAPL", 12, 5));
        list.add(new Asset("TSLA", 8, 7));
        list.add(new Asset("GOOG", 15, 4));

        mergeSort(list, 0, list.size() - 1);

        for (Asset a : list)
            System.out.println(a.name + " " + a.returnRate);
    }
}