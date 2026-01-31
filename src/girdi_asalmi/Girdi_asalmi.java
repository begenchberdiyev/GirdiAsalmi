
package girdi_asalmi;

import java.util.Scanner;

public class Girdi_asalmi {

   
    public static void main(String[] args) {
        // TODO code application logic here
         Scanner scanner = new Scanner(System.in);
        System.out.print("bir sayi girin: ");
        int sayi=scanner.nextInt();
        int i=2; 
        if(sayi<0){
            System.out.println("bu sayi asal degildir....");
        }
        else if(sayi==2){
            System.out.println("bu sayi asaldir....");
        }
        else if(i*i<=sayi){
            i++;
           
            System.out.println("bu sayi asal degildir.....");
        }
        else if(i*i>sayi){
            i++;
            System.out.println("asal....");
        }
        else{
            System.out.println("bu sayi asaldir....");
        }
        
        
        
       
        
    }
    
}
