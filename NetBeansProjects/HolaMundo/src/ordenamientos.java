public class ordenamientos {
    void bubbleSort(){
        int aux=0;
        int numeros[]={5,6,1,2,4};
        System.out.println("Arreglo sin ordenar: ");
        
        /*Impresion del arreglo inicial*/
        for(int i=0; i<numeros.length;i=i+1){
            System.out.print(numeros[i]+"|");
        }
        
        /*Ordenamiento del arreglo*/
        for(int p=0;p<numeros.length;p=p+1){
            for(int q=0;q<numeros.length-1;q=q+1){
                if(numeros[q]>numeros[q+1]){
                    aux=numeros[q];//almacenamiento del numero mayor en la variable auxiliar
                    numeros[q]=numeros[q+1];//Intercambio de posiciones
                    numeros[q+1]=aux;
                }
            }
        }
        System.out.println("");
        /*Impresion del arreglo ordenado*/
        System.out.println("Arreglo ordenado: ");
        for(int i=0; i<numeros.length;i=i+1){
            System.out.print(numeros[i]+"|");
        }
        System.out.println("");
    }
}
