import java.util.*;
public class Main{
              public static void main(String[] args){
                            Scanner  sc = new Scanner(System.in);
                            int a=sc.nextInt();
                            
                          while(a-->0){
                                        int n=sc.nextInt();
                                        String s=sc.next();
                                        int r=0;
                                        int l=0;
                                        for(int i=0;i<s.length();i++){
                                                      if(s.charAt(i)=='('){
                                                                    l++;
                                                      }
                                                      else if(s.charAt(i)==')'){
                                                                    if(l>0){
                                                                                  
                                                                                  l--;
                                                                    }
                                                                    else{
                                                                                  r++;
                                                                    }
                                                                  
                                                      }
                                        }
                                        System.out.println(r);
                          }
              }
}