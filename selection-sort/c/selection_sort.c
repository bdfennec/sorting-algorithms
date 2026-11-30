
#include <stdio.h>

void afficher(int T[], int n)
{
    int i;

    printf("\nLes elements du tableau :\n");

    for (i = 0; i < n; i++)
    {
        printf("T[%d] = %d\n", i, T[i]);
    }
}

void echanger(int *a, int *b)
{
    int temp = *a;
    *a = *b;
    *b = temp;
}

void trie_selection(int T[], int n)
{
    int i, j, min;

    for (i = 0; i < n - 1; i++)
    {
        min = i;

        for (j = i + 1; j < n; j++)
        {
            if (T[j] < T[min])
            {
                min = j;
            }
        }

        if (min != i)
        {
            echanger(&T[min], &T[i]);
        }
    }
}

int main(void)
{
    int T[] = {3, -5, 10, 0, 1, -7};
    int n = sizeof(T) / sizeof(T[0]);

    printf("Before sorting:\n");
    afficher(T, n);

    trie_selection(T, n);

    printf("\nAfter sorting:\n");
    afficher(T, n);

    return 0;
}
