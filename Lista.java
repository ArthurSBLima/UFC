
import java.util.Arrays;

public class Lista {
    public int indiceEspecifico(int[] L, int x){
        for (int i = 0; i < L.length; i++){
            if(L[i] == x){
                return i;
            }
        }
        return -1;
    }

    public int obter(int [] L, int x){
        if(x >= 0 && x < L.length){
            return L[x];
        }
        else{
            return -1;
        }

    }

    public int[] create(int[] L, int x){
        if(x < 0) { x = 0; }
        int[] arra = new int[L.length + x]; 
        for(int i = 0; i < L.length; i++){
            arra[i] = L[i];
        }
        return arra;
    }

    public int[] insert(int[] L, int x){
        int[] Arra = create(L, 1);
        Arra[Arra.length-1] = x;
        return Arra;
    }

    public int[]  insertAQ(int[] L, int i, int x){
        if(i < 0){i = 0;}
        int[] Arra = create(L, 1);
        int Aq = Arra[i];
        Arra[i] = x;
        Arra[Arra.length-1] = Aq;
        return Arra;
    }

    public int[] Add_shif(int[] L, int i, int x){
        if(i > L.length){
            throw new IllegalArgumentException("deu bosta fi");
        }
        int[] Arra = create(L, 1);
        for(int j = L.length; j > i; j--){
            Arra[j+1] = Arra[j];
            Arra[i] = x;
        }
        return Arra;
    }

    public int[] pop(int[] L, int i){
        L[i] = L[L.length-1];
        int[] poped = new int[L.length-1];

        for(int j = 0; j < poped.length; j++){ 
            poped[j] = L[j];
        }
        return poped;
    }

    public int[] delALL(int[] L, int x){
        int j = 0;

        while (j < L.length){
            if (L[j] == x){
                L = pop(L, j);
            }
            else{
                j++;
            }
        }
        return L;
    }

    public static void main(String[] args){
        Lista lista = new Lista();
        int[] arr = {10, 20, 30, 40};
        int sizas = arr.length;
        System.out.println("tamanho:" + sizas);
        System.out.println("Índice do item 10:" + lista.indiceEspecifico(arr, 30));
        System.out.println("Índice do item λ:" +lista.indiceEspecifico(arr, 90));

        System.out.println("Valor do índice 2:" + lista.obter(arr, 2));
        System.out.println("Valor do índice 5:" + lista.obter(arr, 5));
        
        int[] arreio = lista.create(arr, 1);

        System.out.println("Array normal:" + Arrays.toString(arr));
        System.out.println("Array 'novo:' " + (Arrays.toString(arreio)));
        System.out.println("Inserção:" + Arrays.toString(lista.insert(arreio, 3)));
        System.out.println("Inserção Ali:" + Arrays.toString(lista.insertAQ(arr, 2, 5)));

        
        System.out.println("Array pré-pop " + (Arrays.toString(arr)));
        System.out.println("Array pós-pop" + (Arrays.toString(lista.pop(arr, 2))));
        int[] model = {2, 2, 3, 4, 5, 2, 2, 7, 8, 2};
        System.err.println("Array pré-pop em massa:" + (Arrays.toString(model)));
        System.err.println("Array pós-pop em massa:" + (Arrays.toString(lista.delALL(model, 2))));

    }
}
