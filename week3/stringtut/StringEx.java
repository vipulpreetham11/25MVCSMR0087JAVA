package week3.stringtut;

public class StringEx {
    public static void main(String[] args) {
        String s="harry";

        String a= new String("harry");
        String b= new String("harry");
        System.out.println(a==b);
        System.out.println(s.equals(a));


    }
}
/*string is immutable,it creates new object
2 ways to create object

1.String Literal
2.new keywordw

==checks address refernce
.equals checks content value
 */