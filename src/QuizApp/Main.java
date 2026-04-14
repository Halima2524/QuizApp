package QuizApp;
import java.util.Scanner;

public class Main 
{
     public static void main(String[]args)
    {
        Scanner in = new Scanner(System.in);
        QuizManager quiz = new QuizManager();
        quiz.runQuiz(in);
 
            
    }
    
}
