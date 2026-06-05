public class main {
    public static void main(String args[]){
        int res=0;
        String bloque="";
        System.out.println("Hola mundo");
        ordenamientos ord = new ordenamientos();
        ejemplos ej=new ejemplos();
        
        System.out.println("/////Ordenamientos/////");
        ord.bubbleSort();
        
        System.out.println("/////Ejemplo Desencriptacion/////");
        res=ej.desEncriptacion(523698, 3);
        bloque="""
               Numero Inicial: %d
               Numero Desencriptado: %d
               """.formatted(523698,res);
        System.out.println(bloque);
    }
}

