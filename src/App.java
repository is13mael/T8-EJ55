public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("¿Cúantas palabras deseas que haya en el array?");
        int n = Integer.parseInt(System.console().readLine());

        String[] a = new String[n];
        for(int i = 0; i < n; i++){
            System.out.print("Introduce la palabra: ");
            a[i] = System.console().readLine();
        }

        System.out.print("Array introducido: ");
        for(String palabra : a){
            System.out.print(palabra + " ");
        }
    }
}
