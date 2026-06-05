public class ejemplos {
   int desEncriptacion(int num, int factor){
       int numeroEncriptado=0;
       int digitoActual=0;
       int posicion=1;
       
       while(num>0){
           digitoActual=num%10;
           digitoActual=(digitoActual+factor)%10;
           numeroEncriptado=numeroEncriptado+(digitoActual*posicion);
           posicion=posicion*10;
           num=num/10;
       }
       return numeroEncriptado;
   }
}
