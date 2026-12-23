package week4;

class mom{
    int height(){
        return 6;
    }
}
class sister extends mom{

}
class brother extends mom{
    int height(){
        return 7;
    }
}

public class HierarEx {
    public static void main(String[] args) {
        mom obj = new mom();
        System.out.println(obj.height());
        sister obj1 = new sister();
        System.out.println(obj1.height());
        brother obj2 = new brother();
        System.out.println(obj2.height());

    }
}