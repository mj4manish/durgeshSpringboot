package LearnJava;

public class LearnConstructors {
    public static void main(String[] args) {
        complex comp = new complex(2, 3);

        complex comp2 = new complex(4, 5);
        System.out.println("adding two nummbers");
        complex c3 = comp.add(comp2);
        c3.print();
    }
}

class complex {
    int a;
    int b;

    public complex(int a, int b) {
        this.a = a;
        this.b = b;
    }

    void print() {
        System.out.println(a + " +" + " i" + b);
    }

    complex add(complex comp2) {
        System.out.println(a+"  dddddddddddd  "+b);

        print();
        return new complex(a + comp2.a, b + comp2.b);
    }
}