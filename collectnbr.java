import java.util.Scanner;
public class collectnbr {
    int x;
    public collectnbr(int x){
        this.x =x;
    }
    public void verifnbr () {
        if (x % 2 == 0 ) System.out.println( x + " in even");
        else System.out.println(x + " in odd ");
    }
    public static void main(String[] args) {
        Scanner sc =new Scanner (System.in);
        System.out.println(" Give a number");
        int x = sc.nextInt();
        collectnbr p3 = new collectnbr(x);
        p3.verifnbr();

        sc.close();
    }
}
