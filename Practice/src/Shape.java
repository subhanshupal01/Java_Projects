 class Shape {
    static int area(int a){
        return a * a;
    }

    static int area(int a, int b){
        return a * b;
    }

    static float area(float r){
        return 3.14f * r * r;
    }

    public static void main(String[] args) {
        int a = 12;
        int b = 14;
        float r = 6;

        System.out.println("area of square = " + area(a));
        System.out.println("area of rectangle = " + area(a, b));
        System.out.println("area of square = " + area(r));
    }
}
