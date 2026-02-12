package BasicMath;

import java.util.Scanner;

public class math {

    public static void countDigit(int n){
        int count=0;
        while(n>0){
            n=n/10;
            count++;
        }
        System.out.print(count);
    }

    public static void reverseNumber(int n){
        int reverseNumber=0;
        while(n>0){
            int mod=n%10;
            n=n/10;
            reverseNumber = (reverseNumber*10)+mod;
        }
        System.out.print(reverseNumber);
    }

    public static void checkPalindrome(int n){
        int original = n;
        int reverseNumber=0;
        while(n>0){
            int mod=n%10;
            n=n/10;
            reverseNumber = (reverseNumber*10)+mod;
        }
        System.out.print(reverseNumber==original);
    }

    public static void checkAmstrongNumber(int n){
        int amstrong=0;
        int original = n;
        while(n>0){
            int mod=n%10;
            n=n/10;
            amstrong = amstrong+(mod*mod*mod);
        }
        System.out.print(amstrong==original);
    }

    public static void allDivisor(int n){
        for(int i=1;i*i<=n;i++){
            if(n%i==0){
                System.out.print(i+" ");
                if(n/i!=i)   System.out.print(n/i+" ");
            }
        }
    }

    public static void checkPrime(int n){
        int count=0;
        for(int i=1;i*i<=n;i++){
            if(n%i==0){
                count++;
                if(n/i!=i)  count++;
            }
        }
        System.out.print(count==2?true:false);
    }

    public static void findGCD(int n1,int n2){
        while(n1!=0&&n2!=0){
            if(n1>n2) n1=n1-n2;
            else n2=n2-n1;
        }
        System.out.print(n1==0?n2:n1);
    }


     public static void main(String[] args) throws Exception {
        countDigit(370);
    }
}
