package week2;

class students {
    int roll_no = 25;
    int age = 20 ;

    void study(){
        System.out.println("student is studying");
    }

    void display(){
        System.out.println("student is " + age + "old");
        System.out.println("student roll is : " + roll_no) ;

    }
}

public class obj_class {
    public static void main(String[] arg) {
        students obj = new students() ;
        obj.display();
        obj.study();

    }
}