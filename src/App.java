public class App {
    public static void main(String[] args) throws Exception {
        int numEntero = 0;
        int digito = 0;
        boolean correcto = false;
        while (!correcto) {
            try {
                numEntero = Integer.parseInt(System.console().readLine("Introduzca un número entero: "));
                digito = Integer.parseInt(System.console().readLine("Introduzca un dígito: "));
                correcto = true;
            } catch (NumberFormatException ex) {
                System.out.println("Introduce un número");
            } catch (Exception e) {
                System.out.println("Ha ocurrido un error inesperado");
            }
        }
        System.out.print("Contando de izquierda a derecha, el " + digito + " aparece dentro de " + numEntero
                + " en las siguientes posiciones: ");
        long numero = numEntero;
        numero = numero * 10 + 1;
        
        long volteado = 0;
        int posicion = 1;

        while (numero > 0){
            volteado = (volteado*10)+(numero % 10);
            numero /=10;
        }
        while (volteado !=1){
            if ((volteado % 10) == digito){
                System.out.println(posicion+" ");
            }
            volteado/=10;
            posicion++;
        } System.out.println();
    }
}
