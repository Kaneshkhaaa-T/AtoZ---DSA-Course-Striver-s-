package Patterns;

import java.util.*;

public class pattern {

    public static void Pattern1(int n){
        for(int i =0;i<n;i++){
            for(int j=0;j<n;j++){
                System.out.print("*"+" ");
            }
            System.out.println();
        }
    }
    public static void Pattern2(int n){
        for(int i =0;i<n;i++){
            for(int j=0;j<=i;j++){
                System.out.print("*"+" ");
            }
            System.out.println();
        }
    }
    public static void Pattern3(int n){
        for(int i =1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print(j+" ");
            }
            System.out.println();
        }
    }
    public static void Pattern4(int n){
        for(int i =1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print(i+" ");
            }
            System.out.println();
        }
    }
    public static void Pattern5(int n){
        for(int i =n;i>0;i--){
            for(int j=0;j<i;j++){
                System.out.print("*"+" ");
            }
            System.out.println();
        }
    }
    public static void Pattern6(int n){
        for(int i =n;i>0;i--){
            for(int j=1;j<=i;j++){
                System.out.print(j+" ");
            }
            System.out.println();
        }
    }
    public static void Pattern7(int n){
        for(int i =0;i<n;i++){
            for(int j=0;j<n-1-i;j++){
                System.out.print(" ");
            }
            for(int j=0;j<((2*i)+1);j++){
                System.out.print("*");
            }
            for(int j=0;j<n-1-i;j++){
                System.out.print(" ");
            }
            System.out.println();
        }
    }
    public static void Pattern8(int n){
        for(int i =0;i<n;i++){
            for(int j=0;j<i;j++){
                System.out.print(" ");
            }
            for(int j=0;j<2*n- (2*i+1);j++){ 
                System.out.print("*");
            }
            for(int j=0;j<i;j++){
                System.out.print(" ");
            }
            System.out.println();
        }
    }
    public static void Pattern9(int n){
        for(int i =1;i<=2*n-1;i++){
            int stars = i;
            if(i>n) stars = (2*n - i);
            for(int j=0;j<stars;j++)
                System.out.print("*");
            System.out.println();
        }
    }
    public static void Pattern10(int n){
        int start =0;
        for(int i=0;i<n;i++){
            if(i%2==0) start = 1;
            else start = 0;

            for(int j=0;j<=i;j++){
                System.out.print(start+" ");
                start = 1-start;
            }
            System.out.println();
        }
    }
    public static void Pattern11(int n){
        for(int i=1;i<=n;i++){
            //numbers
            for(int j=1;j<=i;j++){
                System.out.print(j);
            }
            //Space
            for(int j=0;j<2*n - (i*2);j++){
                System.out.print(" ");
            }
            //numbers
            for(int j=i;j>0;j--){
                System.out.print(j);
            }
            System.out.println();
        }
    }
    public static void Pattern12(int n){
        int num =1;
        for(int i=0;i<n;i++){
            for(int j=0;j<=i;j++){
                System.out.print(num+" ");
                num = num+1;
            }
            System.out.println();
        }
    }
    public static void Pattern13(int n){
        for(int i=0;i<n;i++){
            for(char j='A';j<='A'+i;j++){
                System.out.print(j+" ");
            }
            System.out.println();
        }
    }
     public static void Pattern14(int n){
        for(int i=0;i<n;i++){
            for(char j='A';j<'A'+n-i;j++){
                System.out.print(j+" ");
            }
            System.out.println();
        }
    }
     public static void Pattern15(int n){
        for(int i=0;i<n;i++){
            char ch = (char) ('A'+ i);
            for(char j=0;j<=i;j++){
                System.out.print(ch);
            }
            System.out.println();
        }
     }
     public static void Pattern16(int n){
        for(int i =0;i<n;i++){
            for(int j=0;j<n-1-i;j++){
                System.out.print(" ");
            }
            char ch = 'A';
            int breakpoint =(2*i+1) /2;
            for(int j=1;j<=((2*i)+1);j++){
                System.out.print(ch);
                if(j<=breakpoint) ch++;
                else ch--;
            }
            for(int j=0;j<n-1-i;j++){
                System.out.print(" ");
            }
            System.out.println();
        }
    }
     public static void Pattern17(int n){
        for(int i=n-1;i>=0;i--){
            char ch = (char) ('A'+i);
            for(int j=i;j<n;j++){
                System.out.print(ch+" ");
                ch++;
            }
            System.out.println();
        }
     }
    public static void Pattern18(int n){
        for(int i=0;i<n;i++){
            //stars
            for(int j=1;j<=n-i;j++){
                System.out.print("*");
            }
            //space
            for(int j=0;j<2*i;j++){
                System.out.print(" ");
            }
            //stars
            for(int j=1;j<=n-i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
        for(int i=n-1;i>=0;i--){
            //stars
            for(int j=1;j<=n-i;j++){
                System.out.print("*");
            }
            //space
            for(int j=0;j<2*i;j++){
                System.out.print(" ");
            }
            //stars
            for(int j=1;j<=n-i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public static void Pattern19(int n){
        int space = 2*n-2;
        for(int i=1;i<=2*n-1;i++){
            int stars = i;
            if(i>n) stars=2*n-i;

            //star
            for(int j=0;j<stars;j++){
                System.out.print("*");
            }

            //space
            for(int j=0;j<space;j++){
                System.out.print(" ");
            }
            
            //start
            for(int j=0;j<stars;j++){
                System.out.print("*");
            }
            if(i>=n) space +=2;
            else space -=2;

            System.out.println();
        }
    }
    public static void Pattern20(int n){
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(i==0 || j==0 || i==n-1 || j==n-1){
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
    public static void Pattern21(int n){
        for(int i=0;i<2*n-1;i++){
            for(int j=0;j<2*n-1;j++){
                int row=i;
                int column=j;
                int rowsub=(2*n-2)-row;
                int columnsub=(2*n-2)-column;
                System.out.print(n-Math.min(Math.min(row,column),Math.min(rowsub,columnsub)));
            }
            System.out.println();
        }
    }

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        Pattern21(5);
    }
}
