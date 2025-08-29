public class PracticeQuestion {
    public static void main(String[] args) {
        // 1. predict output
        int x = 2 , y = 5;
        int exp1 = x* y / x; //5
        int exp2 = x *( y / x);  //4
        System.out.print(exp1 + " , ");
        System.out.println(exp2);
            // output- 5 , 4  -corrrect

            // 2.
          int a = 200, b = 50, c = 100;
          if(a > b && b > c) //false
          {
            System.out.println("Hello");
        }
          if(c > b && c < a){ //true
            System.out.println("Java"); //print
        
        }
        if((b+200) < a && (b+150) < c){ //false
            System.out.println("Hello Java");


        }
        //output will be java
       


    }
}
