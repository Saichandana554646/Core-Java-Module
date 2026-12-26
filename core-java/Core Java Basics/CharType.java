public class CharType {
    public static void main(String[] args){
        char ch = 'c';
        if(ch >= 'A' && ch <= 'Z'){
            System.out.println("Uppaer Case Character");
        }
        else if(ch >= 'a' && ch <= 'z'){
            System.out.println("Lower Case Character");
        }
        else if(ch >= 0 && ch <= 9){
            System.out.println("Character is a Digit");
        }
        else{
            System.out.println("It is a Special Character");
        }
    }
}
