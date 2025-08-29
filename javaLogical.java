public class javaLogical {
    public static void main(String[] args) {
            
        int a = 10;
        int  b =  5;
        int c = 10;
          //LOGICAL OPERATORS -
          // && (AND) - BOTH SIDES MUST BE TRUE  THEN RETURN TRUE
        

           System.out.println(a > b &&  a == c);//true
           System.out.println(a < b &&  a == c);//false
           System.out.println(a < b &&  a != c);//false


             //  ||(OR) - ANYONE OF THE SIDES MUST BE TURE 
              

           System.out.println(a > b ||  a == c);//true
           System.out.println(a < b ||  a == c);//true
           System.out.println(a < b &&  a != c);//false
             
          // !(NOT)  - TRUE <-> FALSE
           System.out.println(!(a > b &&  a == c));//false
           System.out.println(!(a < b &&  a == c));//true
           System.out.println(!(a < b &&  a != c));//true

    }
}
