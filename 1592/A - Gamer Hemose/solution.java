import java.util.*;
public class Main{
              public static void main(String [] args){
                            Scanner sc = new Scanner(System.in);
                            int a=sc.nextInt();
                            while(a-->0){
                                          int n=sc.nextInt();
                                          long t=sc.nextLong();
                                          long nums[]=new long[n];
                                      
                                             long m1 = 0, m2 = 0;
            for (int i = 0; i < n; i++) {
                long x = sc.nextLong();
                if (x >= m1) {
                    m2 = m1;
                    m1 = x;
                } else if (x > m2) {
                    m2 = x;
                }
            }
                                          long sum=m1+m2;
                                          long count=2*(t/sum);
                                          long r=t%sum;
                                          if(r>0){
                                                        if(r<=m1){
                                                                      count+=1;
                                                        }
                                                        else{
                                                                count+=2;      
                                                        }
                                          }
                                                     
                                          
                                          System.out.println(count);
                            }
              }
}