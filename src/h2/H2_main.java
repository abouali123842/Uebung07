package h2;

public class H2_main {

    public static void main(String[] args) {

        int[] r1 = change(new int[]{2,7,1,9}, new int[]{5,6,7}, 2, 4);
        int[] r2 = change(new int[]{2,7,1,9}, new int[]{2,7,1,9}, 2, 4);
        int[] r3 = change(new int[]{2,7,1,9}, new int[]{2,7,1,9}, 3, 2);

        
        System.out.println(arrayToString(r1));
        System.out.println(arrayToString(r2));
        System.out.println(arrayToString(r3));
    }

    public static int[] change(int[] a, int[] b, int start, int end) {

        
        if (end <= start) {
            return new int[0];
        }

        
        boolean identisch = true;
        if (a.length != b.length) {
            identisch = false;
        } else {
            for (int i = 0; i < a.length; i++) {
                if (a[i] != b[i]) {
                    identisch = false;
                    break;
                }
            }
        }

        // 3. wenn NICHT identisch → Kopie von a zurückgeben
        if (!identisch) {
            int[] kopie = new int[a.length];
            for (int i = 0; i < a.length; i++) {
                kopie[i] = a[i];
            }
            return kopie;
        }

        // 4. identisch → sortieren (eigener Bubble Sort direkt hier)
        int[] sortiertes = new int[a.length];
        for (int i = 0; i < a.length; i++) {
            sortiertes[i] = a[i];
        }

        for (int i = 0; i < sortiertes.length - 1; i++) {
            for (int j = 0; j < sortiertes.length - 1 - i; j++) {
                if (sortiertes[j] > sortiertes[j + 1]) {
                    int tmp = sortiertes[j];
                    sortiertes[j] = sortiertes[j + 1];
                    sortiertes[j + 1] = tmp;
                }
            }
        }

        
        int neueLaenge = end - start;
        int[] ergebnis = new int[neueLaenge];

        for (int i = 0; i < neueLaenge; i++) {
            ergebnis[i] = sortiertes[start + i];
        }

        return ergebnis;
    }

    
    static String arrayToString(int[] arr) {
        String s = "[";
        for (int i = 0; i < arr.length; i++) {
            s += arr[i];
            if (i < arr.length - 1) s += ",";
        }
        return s + "]";
    }
}
	
	


