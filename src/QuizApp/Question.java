package QuizApp;

public class Question 
{
    private String question;
    private String answer;

    public Question(String question, String answer)
    {
        this.question=question;
        this.answer=answer;
    }
    public String getAnswer()
    {
        return this.answer;
    }
    public String getQuestion()
    {
        return this.question;
    }
    public boolean isCorrect(String ans)
    {
        return (answer.equalsIgnoreCase(ans));
        
    }
    public void display(int number)
    {

        System.out.print("Question " + number +": "+ this.question);

    }



    
}
