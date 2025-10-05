import java.util.Arrays;
public class Vec {
    int[] elements;
    int size = 0;
    int capacity = 0;

    public void INs(int[] L){
        elements = new int[L.length];
        for(int i = 0; i < L.length; i++){
            elements[i] = L[i];
        }
        size = L.length;
        capacity = L.length;
    }

    public void Index(int[] L, int x){
        INs(L);
            if (x < size){
                System.out.println("O número no index: " + x  + ", é: " + elements[x]);
            }
            else{
                System.err.println("λ");
            }
        }
    
    public void Insert(int[] L, int x){
        INs(L);
        if(size < capacity){
            elements[size] = x;
            size++;
        }
        else{
            int[] elementsN = new int[size++];
            for(int i = 0; i < size; i++){
                elementsN[i] = elements[i]; 
            }
            elementsN[size] = x; 
            INs(elementsN);
        }
        
    }

    public static void main(String[] args) {
        Vec vetor = new Vec();

        int[] Lista = {0, 2, 1, 5, 6, 7};
        int[] Edido = {0, 4, 5, 6, 7 ,8 ,9};
        int[] Bacanaba = {10, 24, 55, 5536, 7896 ,812131 ,5789};
        int[] GeGud = {01, 41, 51, 42, 17 ,1237217398 ,91908};
        int[] Gualalá = {07, 46, 55, 64 , 73 ,82 ,91};

        System.out.println("Elementos: " + Arrays.toString(vetor.elements));
        System.out.println("Tamanho: " + vetor.size);
        System.out.println("Capacidade: " + vetor.capacity);

        vetor.Index(Lista, 4);
        vetor.Index(Edido, 5);
    }
}
