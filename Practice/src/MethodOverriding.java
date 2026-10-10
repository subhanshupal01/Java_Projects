public class MethodOverriding {

    class Father {
        public void bikeStart() {
            System.out.println("Raidoot start!");
        }
    }

    class Child extends Father {
        @Override
        public void bikeStart() {
            System.out.println("Raidoot with bumper start!");
        }
    }

    class GrandChild extends Child {
        @Override
        public void bikeStart() {
            System.out.println("One seater Raidoot without bumper start!");
        }
    }

    public static void main(String[] args) {
        MethodOverriding obj = new MethodOverriding();

        Father refobj = obj.new GrandChild();
        refobj.bikeStart();
    }
}