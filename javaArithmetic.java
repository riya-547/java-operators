public class javaArithmetic{
public static void main(String[] args) {
     // ARITHMETIC OPERATORS
      // 1. BINARY 
     int A = 10;
     int B = 5;
     System.out.println("add = " + (A + B ));
     System.out.println("SUBTRACT = " + (A - B) );
     System.out.println("MULTIPLY = " + (A * B) );
     System.out.println("DIVIDE = " + (A / B) );
     System.out.println("MUDULO (REMAINDER) = " + (A % B) );

         //2. UNARY
                          //INCREMENT
                      
         //pre-increment
             // value chnage adn then assign
     int c = 10;
     int d = ++c; // 11
         System.out.println(" PRE-INCREMENT = " + d  );
           System.out.println(" PRE-INCREMENT = " + c );

           //post-increment
                    // value assign and hten changes
             int e = 10;
     int f = e++;
      System.out.println(" POST-INCREMENT = " + e  );//11
           System.out.println(" POST-INCREMENT = " + f );//10

                          //DECREMENT
          //POST DECREMENT
         int G = 10;
         int H = G--;
      System.out.println(" POST-DECREMENT = " + G );//9
      System.out.println(" POST-DECREMENT = " + H );//10
             // PRE-DECREMENT
                 int I = 10;
                 int J = --I;
      System.out.println(" PRE-DECREMENT = " + I);//9
      System.out.println(" PRE-DECREMENT = " + J );//9
     
}
}