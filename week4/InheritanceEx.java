package week4;

class SaiDad{
    float height(){
        return 6.0f;
    }
}
class Sai extends SaiDad{
    float height(){
        return 5.7f ;
    }

}

public class InheritanceEx {
    public static void main(String[] args) {

        Sai obj = new Sai();
        System.out.println(obj.height());

    }
}

/*
Inheritance
acquiring properties & methods from 1 class to another class

total 5

single
Multi level
Hierarchical

java does not support Multiple & Hybrid
 */