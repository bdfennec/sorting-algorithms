
public class Trie_Selection {

    // Display array elements
    public static void afficher(int[] tab) {
        for (int i = 0; i < tab.length; i++) {
            System.out.println("T[" + i + "] = " + tab[i]);
        }
    }

    // Swap two elements
    public static void echanger(int[] tab, int a, int b) {
        int temp = tab[a];
        tab[a] = tab[b];
        tab[b] = temp;
    }

    // Selection Sort
    public static void trie_selection(int[] tab) {

        for (int i = 0; i < tab.length - 1; i++) {

            int min = i;

            // Find the minimum element
            for (int j = i + 1; j < tab.length; j++) {
                if (tab[j] < tab[min]) {
                    min = j;
                }
            }

            // Swap only if necessary
            if (i != min) {
                echanger(tab, i, min);
            }
        }
    }

    public static void main(String[] args) {

        int[] tab = {3, -5, 10, 0, 1, -7};

        System.out.println("Tableau avant le tri :");
        afficher(tab);

        trie_selection(tab);

        System.out.println("\nTableau apres le tri :");
        afficher(tab);
    }
}
