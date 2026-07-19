// // QUESTION 1 PRINTING NO. FROM 1 TO THE ENTERED NUMBER
// import java.util.Scanner;
// class ASSIGNMENT_I { 
//     public static void numlist(int n){

//     for(int i=1;i<=n;i++){
//         if (i%2!=0){
//             System.out.println(i +"=> ODD");
//         }
//         else{
//             System.out.println(i +"=> EVEN");
//         }
//     }}
// public static void main(String[] args){
//     Scanner sc= new Scanner(System.in);
//     int n=sc.nextInt();
//     numlist(n);
// }}
// // 1=> ODD
// // 2=> EVEN
// // 3=> ODD         OUTPUT
// // 4=> EVEN
// // 5=> ODD

// // ***************************************************

// //QUETION 2 MULTIPLICATION TAKE AN INTEGER AND PRINT TABLES FROM 1 TO THAT NUMBER
// import java.util.Scanner;
// class ASSIGNMENT_I {
//     public static void tabletill(int n){
//         for (int j=1;j<=n;j++){
//            System.out.println();
//            System.out.println("TABLE OF "+ j);
//         for (int i=1 ; i<=10 ;i++){
//             System.out.println(j + " X " + i + " = " + i*j);
             
//         }}
//     }
//     public static void main(String[] args){
//         System.out.println("ENTER THE NUMBER YOU WANT TABLE TILL:");
//         Scanner sc =new Scanner(System.in);
//         int n=sc.nextInt();
//         tabletill(n);
// }}
// // OUTPUT-----
// // ENTER THE NUMBER YOU WANT TABLE TILL:
// // 3

// // TABLE OF 1
// // 1 X 1 = 1
// // 1 X 2 = 2
// // 1 X 3 = 3
// // 1 X 4 = 4
// // 1 X 5 = 5
// // 1 X 6 = 6
// // 1 X 7 = 7
// // 1 X 8 = 8
// // 1 X 9 = 9
// // 1 X 10 = 10

// // TABLE OF 2
// // 2 X 1 = 2
// // 2 X 2 = 4
// // 2 X 3 = 6
// // 2 X 4 = 8
// // 2 X 5 = 10
// // 2 X 6 = 12
// // 2 X 7 = 14
// // 2 X 8 = 16
// // 2 X 9 = 18
// // 2 X 10 = 20

// // TABLE OF 3
// // 3 X 1 = 3
// // 3 X 2 = 6
// // 3 X 3 = 9
// // 3 X 4 = 12
// // 3 X 5 = 15
// // 3 X 6 = 18
// // 3 X 7 = 21
// // 3 X 8 = 24
// // 3 X 9 = 27
// // 3 X 10 = 30

//*********************************************

// //QUETION 3 PRIME NUMBERS TAKE A RANGE OF NUMBERS STARTING AND ENDING NUMBER AND PRINT ALL THE PRIME NUMBERS IN THAT RANGE.
// import java.util.Scanner;
// public class asgn1{
//     public static void main(String[] args){
//         Scanner sc=new Scanner(System.in);
//         System.out.print("ENTER THE STARTING DIGIT OF THE RANGE: ");
//         int start=sc.nextInt();
//         System.out.print("ENTER THE ENDING DIGIT OF THE RANGE: ");
//         int end=sc.nextInt();
    
//         for (int i=start;i<=end;i++){
//             int count=0;
//             for(int j=2;j<=i/2;j++){
//                 if(i%j==0){
//                     count+=1;
//                 }
//             }
//             if(count==0){
//                 System.out.println(i);
//             }
//         }
//     }
// }

// //OUTPUT-------------
// // ENTER THE STARTING DIGIT OF THE RANGE: 20
// // ENTER THE ENDING DIGIT OF THE RANGE: 40
// // 23
// // 29
// // 31
// // 37

// // ***************************************************


// //QUETION 4 MYSTERY NUMBER GAME 5 CHANCES SECRET NUMBER IS STORED IN BACKEND.
// import java.util.Scanner;
// public class asgn1{
//     public static void main(String[] args){
//         Scanner sc=new Scanner(System.in);
//         System.out.print("TRY YOUR LUCK WITH SOME STRATEGY : ");
//         int secret_num=88;
//         boolean flag=false;
//         for(int i=0;i<5;i++){
//             int a= 5 - i;
//             if(a<5){
//                 System.out.println();
//                 System.out.print("TRY AGAIN YOU STILL HAVE "+ a +" ATTEMPTS : ");}
//             int n=sc.nextInt();
            
//             if(n < secret_num){
//                 System.out.println("Too Low !!...");}
            
//             else if(n == secret_num){
//                 System.out.println();
//                 System.out.println("Congratualtions! You guessed it .");
//                 System.out.println("********************************");
//                 flag=true;
//                 break;
//             }
//             else if(n > secret_num){
//                 System.out.println("Too High !!..");
//             }
            
//         }
//         if(flag==false){
//             System.out.println("Better Luck Next Time!");
//             System.out.println();
//         }
//     }
// }


// // QUESTION 5 Strong Numbers in a Range
import java.util.Scanner;
public class asgn1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("ENTER THE STARTING DIGIT OF THE RANGE: ");
        int start = sc.nextInt();

        System.out.print("ENTER THE ENDING DIGIT OF THE RANGE: ");
        int end = sc.nextInt();
        for (int i = start; i <= end; i++) {
            int temp = i;
            int fsum = 0;
            while (temp > 0) {
                int digit = temp % 10;
                int fact = 1;
                for (int j = 1; j <= digit; j++) {
                    fact = fact * j;
                }
                fsum += fact;
                temp = temp / 10;
            }
            if (fsum == i) {
                System.out.println("Strong Number: " + i);
            }
        }
        sc.close();
    }
}
// // OUTPUT-------------------------------
// // ENTER THE STARTING DIGIT OF THE RANGE: 1
// // ENTER THE ENDING DIGIT OF THE RANGE: 222
// // Strong Number: 1
// // Strong Number: 2
// // Strong Number: 145
