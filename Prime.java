import java.io.*;
import java.util.*;
import java.lang.*;
public class Prime {
    public static void main(String[] args) {
        for(int i=1;i<=1000;i++) {
            if(prime(i))
            {
                System.out.println(" "+i);
            }
        }
    }
    public static boolean prime(int num) {
        if(num<2) {
            return false;
        }
        else {
            int x=num/2;
            for(int i=2;i<=x;i++) {
                if(num%i==0) {
                    return false;
                }
            }
            return true;
        }
    }
}