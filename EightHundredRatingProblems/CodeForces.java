package EightHundredRatingProblems;

import java.util.Scanner;

    /* CodeForces 800 Rated Problems  */

    /* 1 . WaterMelon */

    /* ====================================== */

    /* 2 . WayTooLongWords */

    // public class CodeForces {
    //     public static void main(String[] args) {

    //         Scanner sc = new Scanner(System.in);
    //         int len=0;
    //         int t = sc.nextInt();
    //         while(t>=0) {

    //         String str = sc.nextLine();

    //         len = str.length();

    //         if(str.length() > 10) System.out.println("" +str.charAt(0) + (len-2)+ str.charAt(str.length()-1));
    //         else System.out.println(str);
    //         t--;
    //     }
    //         sc.close();
    //     }
    // }

    /* ====================================== */

    /* 3 . Team */

    // public class CodeForces {
    //     public static void main(String[] args) {
    //         Scanner sc = new Scanner(System.in);
    //         int t = sc.nextInt();
    //         int a[] = new int[3];
    //         int count = 0 , sum =0;   
    //         while(t>0) {
    //             for(int i = 0 ; i < 3 ; i++) {
    //                 a[i] = sc.nextInt();
    //             }
    //             for(int i : a) {
    //                 sum += i;
    //             }

    //             if(sum >=2) count++;
    //             t--;
    //             sum = 0;
    //         }
    //         System.out.println(count);
    //         sc.close();
    //     }
    // }

    /* ====================================== */

    /* 4 . Bit++ */

    // public class CodeForces {
    //     public static void main(String[] args) {
    //         Scanner sc = new Scanner(System.in);
    //         int t = sc.nextInt();
    //         int x = 0;
    //         while(t>0) {
    //             String str = sc.next();
    //             if(str.equals("X++"))  x++; 
    //             else if(str.equals("++X")) ++x;
    //             else if(str.equals( "X--")) x--;
    //             else --x;
    //             t--;
                
    //         }
            
    //         System.out.println(x);
    //         sc.close();
    //     }
    // }

    /* ====================================== */

    /* 5 . Next Round */

    // public class CodeForces {
    //     public static void main(String[] args) {
    //         Scanner sc = new Scanner(System.in);
    //         int n,k,count = 0;
    //         n = sc.nextInt();
    //         k = sc.nextInt();
    //         int a[] = new int[n];
    //         for(int i = 0 ; i < n ; i++) {
    //             a[i] = sc.nextInt();
    //         }
    //         for(int i = 0 ; i < n ; i++) {
    //             if(a[i] > 0 && a[i] >= a[k-1] ) count++;
    //         }
    //         System.out.println(count);
            
            
            
    //         sc.close();
    //     }
    // }


    /* ====================================== */

    /* 6 . Beautiful Matrix */ 

    // public class CodeForces {
    //     public static void main(String[] args) {
    //         Scanner sc = new Scanner(System.in);
    //         int[][] matrix = new int[5][5];
    //         int moves = 0;
    //         for(int i = 0 ; i < 5 ; i++) {
    //             for(int j = 0 ; j < 5 ; j++) {
    //                 matrix[i][j] = sc.nextInt();
    //             }
    //         }
    //         for(int i = 0 ; i < 5 ; i++) {
    //             for(int j = 0 ; j < 5 ; j++) {
    //                 if(matrix[i][j] == 1) {
    //                   moves = Math.abs(i-2) + Math.abs(j-2);
    //                 }
    //             }
                
    //         }

    //         System.out.println(moves);
    //         sc.close();

    //     }
    // }

    /* ====================================== */

    /* 7 . Word Capitalization */
     
    //public class CodeForces {
    //    public static void main(String[] args) {
    //        Scanner sc = new Scanner(System.in);
    //        String str = sc.next();
    //        char first = Character.toUpperCase(str.charAt(0));
    //        System.out.println(first + str.substring(1));
    
    //        sc.close();
    //    }
    //} 

    /* ====================================== */
    
    /* 8 . Domino Piling  */

    // public class CodeForces {
    //     public static void main(String[] args) {
    //         Scanner sc = new Scanner(System.in);
    //         int m = sc.nextInt();
    //         int n = sc.nextInt();
    //         System.out.println((int) Math.floor(m*n/2));
    //         sc.close();
    //     }
    // }

    /* ====================================== */

    /* 9 . Petya Strings */

    // public class CodeForces {
    //     public static void main(String[] args) {
    //         Scanner sc = new Scanner(System.in);
    //         int flag = 0;
    //         String str1 = sc.next();
    //         String str2 = sc.next();
    //         str1 = str1.toLowerCase();
    //         str2 = str2.toLowerCase();
    //         char[] s1 = str1.toCharArray();
    //         char[] s2 = str2.toCharArray();
    //         for(int i = 0 ; i< str1.length();i++ ) {
    //             if(s1[i] < s2[i]) {
    //                 flag = -1;
    //                 break;
    //             }
    //             else if(s1[i] > s2[i]) {
    //                 flag = 1;
    //                 break;
    //             }
                
    //         }
    //         if(flag == 1) System.out.println(1);
    //         else if(flag == -1) System.out.println(-1);
    //         else System.out.println(0);
    //         sc.close();
    //     }
    // }

    /* ====================================== */

    /* 10 . Boy or Girl */

    // public class CodeForces {
    //     public static void main(String[] args) {
    //         Scanner sc = new Scanner(System.in);
    //         HashMap<Character , Integer > map = new HashMap<>();
    //         String name = sc.next();
    //         char[] arr = name.toCharArray();
    //         for(char key : arr) {
    //             map.put(key , map.getOrDefault(key, 0) +1 );
    //         }
    //         if(map.size()%2==1) System.out.println("IGNORE HIM!");
    //         else System.out.println("CHAT WITH HER!");
    //         sc.close();
    //     }
    // }

    /* ====================================== */

    /* 11 . Bear and Big Brother */
   
    // public class CodeForces {
    //     public static void main(String[] args) {
    //         Scanner sc = new Scanner(System.in);
    //         int w1 = sc.nextInt();
    //         int w2 = sc.nextInt();
    //         int yrs = 0 ;
    //         while(w1 <= w2) {
    //             yrs++;
    //             w1 = w1*3;
    //             w2 = w2*2;
    //         }
    //         System.out.println(yrs);
    //         sc.close();
    //     }
    // }

    /* ======================================= */

    /* 12 .Elephant */
    
    // public class CodeForces {
    //     public static void main(String[] args) {
    //         Scanner sc = new Scanner(System.in);
    //         int[] arr = new int[]{5,4,3,2,1};
    //         int distance = sc.nextInt();
    //         int moves = 0;
    //         for(int a : arr) {
    //             while(distance >= a) {
    //                 distance -= a ;
    //                 moves++;
    //             }
    //         }
    //         System.out.println(moves);

           
    //         sc.close();

    //     }
    // }



    /* ======================================= */

    /* 13 . Soilder and Bananas */

    // public class CodeForces {
    //     public static void main(String[] args) {
    //         Scanner sc = new Scanner(System.in);
    //         int k = sc.nextInt();
    //         int n = sc.nextInt();
    //         int w = sc.nextInt();
    //         int amt = 0;
    //         for(int i = 1; i <= w ; i++) {
    //            amt += i * k;
    //         }
    //         if(amt > n)System.out.println(amt - n);
    //         else System.out.println(0);
    //         sc.close();

    //     }
    // }

    /* ======================================= */

    /* 14 . Word */

    // public class CodeForces {
    //     public static void main(String[] args) {
    //         Scanner sc = new Scanner(System.in);
    //         String word = sc.next();
    //         int cap=0 , low=0;
    //         char[] arr = word.toCharArray();
    //         for(char ch : arr) {
    //             if(ch < 97) {
    //                 cap++;
    //             }else {
    //                 low++;
    //             }
    //         }
    //        if(cap > low) System.out.println(word.toUpperCase());
    //        else System.out.println(word.toLowerCase());
    //         sc.close();
    //     }
    // }

    /* ======================================= */

    /* 15 . Wrong Substraction */ 

    // public class CodeForces {
    //     public static void main(String[] args) {
    //         Scanner sc = new Scanner(System.in);
    //         int n = sc.nextInt();
    //         int k = sc.nextInt();
    //         int ld = 0;
    //         while(k>0) { 
    //             ld = n%10;
    //             if(ld == 0 ) n = n/10;
    //             else n = n-1;
    //             k--;
    //         }

    //         System.out.println(n);
    //         sc.close();
    //     }
    // }

    /* ======================================= */

    /* 16 . Nearly Lucky Number */

    // public class CodeForces {
    //     public static void main(String args[]) {
    //         Scanner sc = new Scanner(System.in);
    //         long n = sc.nextLong();boolean res = false;
    //         long ld = 0 ;
    //         int num=0 ;
    //         while(n>0) {
    //             ld = n%10;
    //             if(ld == 4 || ld == 7) num++;
    //             n = n/10;
    //         }
            
    //         while(num>0) {
    //             ld = num%10;
    //             if(ld != 4 && ld!=7) {res = false; break; }
               
    //             else res = true;
    //             num = num/10;
    //         }
    //          if(res) System.out.println("YES");
    //          else System.out.println("NO");
    //         sc.close();
    //     }
    // }

   

    /* ======================================= */

    /* 17 . A.Anton Or Danik */

    // public class CodeForces {
    //     public static void main(String[] args) {
    //         Scanner sc = new Scanner(System.in);
    //         int n = sc.nextInt();
    //         String str = sc.next();
    //         char[] arr = str.toCharArray(); 
    //         int a = 0 , d = 0 ;
    //         for(char ch : arr) {
    //             if(ch == 'A') a++;
    //             else d++;
    //         }
    //         if(a>d) System.out.println("Anton");
    //         else if(a<d) System.out.println("Danik");
    //         else System.out.println("Friendship");
            
    //         sc.close();
    //     }
    // }

    /* ======================================= */

    /* 18 .Beautiful Year */ 

    // public class CodeForces {
    //     public static boolean unique(int year) {
    //         HashMap<Integer,Integer> map = new HashMap<>();
    //         while(year > 0) {
    //             map.put(year%10 ,map.getOrDefault(year%10,0) +1);
    //             year = year/10;
    //         }
    //         for(Map.Entry<Integer,Integer> entry : map.entrySet()) {
    //             if(entry.getValue() > 1) return false;
    //         }
    //         return true;

    //     }
    //     public static void main(String[] args) {
    //         Scanner sc = new Scanner(System.in);
    //         int year = sc.nextInt();
    //         year++;
    //         while(true) {
    //             if(unique(year)) {
    //                 System.out.println(year);
    //                 break;
    //             }else{
    //                 year++;
    //             }
    //         }
    //         sc.close();
    //     }
    // }

    /* ======================================= */

    /* 19 . A. Tram */

    // public class CodeForces {
    //     public static void main(String[] args) {
    //         Scanner sc = new Scanner(System.in);
    //         int t = sc.nextInt();int a,b,max=0,c=0;
    //         while(t-- > 0) {
    //             a = sc.nextInt();
    //             b = sc.nextInt();
    //             max-=a;
    //             c = Math.max(max,c);
    //             max+=b;
    //             c = Math.max(max ,c);
    //         }
    //         System.out.println(c);
    //         sc.close();
    //     }
    // }

    /* ======================================= */
    
    /*  20. A. In Search of an Easy Problem*/

    // public class CodeForces {
    //     public static void main(String[] args) {
    //         Scanner sc = new Scanner(System.in);
    //         int n = sc.nextInt();
    //         int[] arr = new int[n];
    //         boolean ok = false;
    //         for(int i = 0 ; i < n; i++) arr[i] = sc.nextInt();
    //         for(int i : arr) {
    //             if(i==0) ok = false;
    //             else {
    //                 ok = true;
    //                 break;
    //             }
    //         }
    //         System.out.println((ok) ? "HARD" : "EASY");
    //         sc.close();
    //     }
    // }

    /* ======================================= */

    /* 21 . A. George And Accommadation */

    // public class CodeForces {
    //     public static void main(String[] args) {
    //         Scanner sc = new Scanner(System.in);
    //         int t,a,b,c=0;
    //         t = sc.nextInt();
    //         for(int  i = 0 ; i < t;i++) {
    //             a = sc.nextInt();
    //             b = sc.nextInt();
    //             if(b-a >= 2) c++;
    //         }
    //         System.out.println(c);
    //         sc.close();
    //     }
    // }

    /* ======================================= */
    
    /* 22. A. Calculating Function */

    // public class CodeForces {
      
    //     public static void main(String[] args) {
    //         Scanner sc = new Scanner(System.in);
    //         long n = sc.nextLong();
    //         if(n%2==0) System.out.println(n/2);
    //         else System.out.println(-(n+1)/2);
    //         sc.close();
    //     }
    // }

    /* ======================================= */
    
    /* 23 . A. Insomnia Cure/

    public class CodeForces {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int k=1,l=1,m=1,n=1,d=1,cnt=0;
            k = sc.nextInt();
            l = sc.nextInt();
            m = sc.nextInt();
            n = sc.nextInt();
            d = sc.nextInt();
            for(int i = 1 ; i <= d ; i++) {
                if(i%k==0) {
                    cnt++;
                    continue;
                }
                if(i%l==0) {
                    cnt++;
                    continue;
                }
                if(i%m==0) {
                    cnt++;
                    continue;
                }
                if(i%n==0) {
                    cnt++;
                    continue;
                }
            }
            System.out.println(cnt);
            sc.close();
        }
    }

    /* ======================================= */

    /* 24 . A.Sum */
    
    // public class CodeForces {
    //     public static void main(String[] args) {
    //         Scanner sc = new Scanner(System.in);
    //         int t = sc.nextInt();
    //         int a , b, c;
    //         while(t-- > 0) {
    //             a = sc.nextInt();
    //             b = sc.nextInt();
    //             c = sc.nextInt();
    //             if(a == b+c || b == a+c || c==a+b) System.out.println("YES");
    //             else System.out.println("NO");
    //         }
    //         sc.close();
    //     }
    // }

    /* ======================================= */

    /* 25 . A.Hulk */

    // public class CodeForces {
    //     public static void main(String[] args) {
    //         Scanner sc = new Scanner(System.in);
    //         int n = sc.nextInt();
    //         String odd = "I hate";
    //         String mid = "that";
    //         String eve = "I love";
    //         String end = "it"; 
    //         String res = "";
            
    //         for(int i = 1 ; i <= n ; i++) {
    //             if(i%2==1) {
    //                 if(i==n) {
    //                 res+=odd;
    //                 res+=" ";
    //                 break;
    //                 }
    //              else { res+=odd; res+=" ";}
    //             }
                
    //             else {
    //                 if(i==n) {
    //                 res+=eve;res+=" ";
    //                 break;
    //                 } else res+=eve;res+=" ";
    //             }
    //             if(i!=n) res+=mid; res+=" ";
    //         }
    //         res+=end;
    //         System.out.println(res);
    //         sc.close();
    //     }
    // }

    /* ======================================= */

    /* 26 . A. Odd One Out */

    // public class CodeForces {
    //     public static void main(String[] args) {
    //         Scanner sc = new Scanner(System.in);
    //         int t = sc.nextInt() , s = 0;
    //         int[] ar = new int[3];
    //         while(t-- > 0) {
    //             for(int i = 0; i < 3;i++) ar[i] = sc.nextInt();
    //             for(int i = 0 ; i < 3;i++) {
    //                 s^= ar[i];
    //             }
    //             System.out.println(s);
    //             s=0;
    //         }
            
    //         sc.close();
    //     }
    // }

    /* ======================================= */

    /* 27. A.Division? */

    // public class CodeForces {
    //     public static void main(String[] args) {
    //         Scanner sc = new Scanner(System.in);
    //         int t = sc.nextInt() , rating;
    //         while(t-- > 0) {
    //             rating = sc.nextInt();
    //             if(rating <= 1399) {
    //                 System.out.println("Division 4");
    //             }
    //             else if(rating >= 1400 && rating <=1599 ){
    //                 System.out.println("Division 3");
    //             } else if(rating >= 1600 && rating <=1899 ){
    //                 System.out.println("Division 2");
    //             }
    //             else if(rating  >= 1900) {
    //                 System.out.println("Division 1");
    //             }
    //         }
    //         sc.close();
    //     }
    // }

    /* ======================================= */

    /* 28 . YES or YES? */

    // public class CodeForces {
    //     public static void main(String[] args) {
    //         Scanner sc = new Scanner(System.in);
    //         int t = sc.nextInt();
    //         String s;
    //         while(t-- >0) {
    //             s = sc.next();
    //             if(s.toLowerCase().equals("yes")) System.out.println("YES");
    //             else System.out.println("NO");
    //         }
    //         sc.close();
    //     }
    // }

    /* ======================================= */

    /* 29 . A . Anton and Polyhedrons */

    // public class CodeForces {
    //     public static void main(String[] args) {
    //         Scanner sc = new Scanner(System.in);
    //         int n = sc.nextInt(), count=0;
    //         String[] strs = new String[n];
    //         for(int i = 0; i < n; i++) strs[i] = sc.next();
    //         for(int i = 0; i < n; i++) {
    //             if(strs[i].equals("Tetrahedron")) count +=4;
    //             else if(strs[i].equals("Cube")) count +=6;
    //             else if(strs[i].equals("Octahedron")) count +=8;
    //             else if(strs[i].equals("Dodecahedron")) count +=12;
    //             else if(strs[i].equals("Icosahedron")) count +=20;     
    //         }
    //         System.out.println(count);
    //     }
    // }

    /* ======================================= */

    /* 30 . A . Lucky? */

    // public class CodeForces {
    //     public static void main(String[] args) {
    //         Scanner sc = new Scanner(System.in);
    //         String s;
    //         char[] ch;
    //         int sum1 = 0,sum2=0 , n = sc.nextInt();
    //         while(n-- > 0) {
    //              s = sc.next();
    //              ch = s.toCharArray();
    //             for(int i = 0; i< ch.length/2;i++) {
    //                 sum1 += Integer.parseInt(Character.toString(ch[i])) ;
    //             }
    //             for(int i = ch.length/2; i< ch.length;i++) {
    //                 sum2 += Integer.parseInt(Character.toString(ch[i])) ;
    //             }
    //             if(sum1 == sum2) System.out.println("YES");
    //             else System.out.println("NO");
    //             sum1=0;sum2=0;
    //         }
    //         sc.close();
    //     }
    // }   

    /* ======================================= */

    /* 31 . A. Marathon */

    // public class CodeForces {
    //     public static void main(String[] args) {
    //         Scanner sc = new Scanner(System.in);
    //         int[] a = new int[4];
    //         int cnt = 0 ,t = sc.nextInt();
    //         while( t-- > 0 ) {
    //             for(int i = 0; i <=3 ; i++) a[i] = sc.nextInt();
    //             for(int i = 1 ; i <= 3;i++) {
    //                 if(a[0] < a[i] ) cnt+=1;
    //             }
    //             System.out.println(cnt);
    //             cnt = 0;
    //         }
           
    //         sc.close();
    //     }
    // }

    /* ========================================= */

    /* 32 . A. Panoramix's Prediction */

    // public class CodeForces {

    //     public static boolean prime(int n) {
    //         if(n<2) return false;
    //         for(int i = 2 ; i*i <= n;i++) {
    //             if(n%i==0) return false;
    //         }
    //         return true;
    //     }
    //     public static void main(String[] args) {
    //         Scanner sc = new Scanner(System.in);
    //         int n = sc.nextInt(),m= sc.nextInt();
    //         n+=1;
    //         while(prime(n) == false) n++;            
    //         if(m == n) System.out.print("YES");
    //         else System.out.print("NO");

    //         sc.close();

    //     }
    // }

    /* ======================================= */

    /* 33 . A. Ultra-Fast Mathematician */ 

    public class CodeForces {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            String a = sc.next(),b = sc.next(),res = "";
            for(int i = 0;i < a.length();i++) {
                if(a.charAt(i) == b.charAt(i)) res += "0";
                else res += "1";
            }
            System.out.print(res);
            sc.close();
        }
    }

    /* ======================================= */