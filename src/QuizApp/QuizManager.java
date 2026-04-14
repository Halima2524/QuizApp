package QuizApp;
import java.io.File;
import java.util.Scanner;
import java.util.ArrayList;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.FileWriter;

public class QuizManager
{
    public QuizManager()
    {
        loadQuestion("src\\QuizApp\\question.txt");
    }
    private ArrayList<Question> que = new ArrayList<Question>();

    private void loadQuestion(String fileName)
    {
        try 
        {
            File infile= new File(fileName);
            Scanner reader = new Scanner(infile);
            while(reader.hasNextLine())
            {
                String question= reader.nextLine().trim();
                String answer= reader.nextLine().trim();
                que.add(new Question(question,answer));
            }
            reader.close();  
        } 
        catch (FileNotFoundException e) 
        {
            
            System.out.println("File not found"+ e.getMessage());
        }

    }
    
    public void runQuiz(Scanner in)
    {
        int score=0;
        for (int i=0; i<que.size(); i++)
        {
            Question q = que.get(i);
            
            q.display(i+1);
            String ans = in.nextLine();
            
            if(q.isCorrect(ans))
            {
                System.out.println("correct"); 
                score++;
            }
            else
            {
                System.out.println("Wrong. The correct answer is: " + q.getAnswer());
            }
            
        }
         System.out.println("you scored " + score +" out of " + que.size());
         //asking user if they want to add their own question
         System.out.println("Do you want to add your own question? Enter 1 for yes or 0 for no: ");
         int userQ=-1;
         while (userQ!=0 && userQ!=1) 
         {
        
             userQ = in.nextInt();
             in.nextLine(); 
             if(userQ!=0 && userQ!=1)
             {
            System.out.println("Please enter either 0 or 1 only");
             }
         }
        
         if(userQ==1)
         {
            System.out.print("Enter your Question: ");
            String newQ = in.nextLine();
            System.out.print("Enter the answer: ");
            String newA = in.nextLine();
            que.add(new Question(newQ,newA));
            try 
            {
                FileWriter writer= new FileWriter("src\\QuizApp\\question.txt",true);
                writer.write("\n"+newQ);
                writer.write("\n" + newA);
                writer.close();
   
            } 
            catch (IOException e) 
            {
                System.out.println("Error Saving question: " + e.getMessage());
            }
            System.out.println("Your question has been added to the quiz");

          
         }
         else if(userQ==0)
        {
            System.out.println("Alright we'll pass");
        }

         // asking them if they want to play again
         System.out.println("Want to play again? press 1 for yes or 0 for no: ");
         int rematch = -1;
         while (rematch!=0 && rematch!=1) 
         {
        
             rematch = in.nextInt();
             if(rematch!=0 && rematch!=1)
             {
            System.out.println("Please enter either 0 or 1 only");
             }
         }
        
         if(rematch==1)
         {
            in.nextLine();
            runQuiz(in);
         }
         else if(rematch==0)
        {
            System.out.println("Byeee");
        }
      

    }

}