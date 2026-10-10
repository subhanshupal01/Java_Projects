public class Student {
    static void main(String[] args) {
        throw new InvalidAgeRuntimeException("kuch bhi");
    }
}

class InvalidAgeException extends Exception{
    public InvalidAgeException(){
        super();
    }
}

class InvalidAgeRuntimeException extends RuntimeException{
    public InvalidAgeRuntimeException(){
        super();
    }
    public InvalidAgeRuntimeException(String message){
        super(message);
    }
}
