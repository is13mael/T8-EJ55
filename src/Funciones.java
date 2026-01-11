public class Funciones {
    public static String[] sinRepetir(String[] s){
        int contador = 0; 
        String[] temp = new String[s.length];

        for(int i = 0; i < s.length; i++){
            boolean repetido = false;

            for(int j = 0; j < s.length; j++){
                if (s[i].equals(temp[j])) {
                    repetido = true;
                    break; 
                }
            }
            if (!repetido) {
                temp[contador] = s[i];
                contador++;
            }
        }

        String[] resultado = new String[contador];
        for(int i = 0; i < contador; i++){
            resultado[i] = temp[i];
        }

        return resultado;
    }

    public static void imprimirArray(String[] array){
        System.out.print("{ ");
        for(int i = 0; i < array.length; i++){
            System.out.print(array[i]);
            if (i < array.length) {
                System.out.print(", ");
            }
        }
        System.out.println(" }");
    }
}
