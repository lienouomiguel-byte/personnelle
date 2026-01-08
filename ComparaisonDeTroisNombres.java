import java.util.Scanner;
public class ComparaisonDeTroisNombres{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("CE PROGRAMME COMPARE 03 ENTIERS NATURELS");
        System.out.println("Entrer le premier nombre :");
        int a = sc.nextInt();
        System.out.println("Entrer le deuxieme nombre :");
        int b = sc.nextInt();
        System.out.println("Entreer le troisieme nombre :");
        int c = sc.nextInt();
        int max = 0;
        int min = 0;
        if (a<b) {
             max = b ;
            min = a ;
        }else{
            max = a;
            min = b;
        }
        if (c>max) {
            c = max;
        } else {
            if (min > c) {
                min = c ;
            }
        }
        System.out.println("Le plus grand nombre est : " +max+ " et le plus petit nombre est : " +min);
        sc.close();
    }
}