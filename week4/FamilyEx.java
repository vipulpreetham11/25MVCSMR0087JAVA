package week4;

class Ammama {
    void chubby() {
        System.out.println("so cute");
    }
}

class Amma extends Ammama {

}

class daughter extends Amma {
    void engineer() {
        System.out.println("Iam an engineer");
    }

}

public class FamilyEx {
    public static void main(String[] args) {

//        daughter obj = new daughter();
//        obj.chubby();
//        obj.engineer();
        Ammama obj = new Ammama();
        obj.chubby();

    }
}