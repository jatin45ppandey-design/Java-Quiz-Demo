import java.util.Scanner;
public class QuestionService 
{
    
    Question[] Que= new Question[4];
    String[] selection = new String[4];

    public  QuestionService()
    {
      Que[0]= new Question(1, "What is size of (Int) Data Type in Java in Bytes? ", "2", "4", "1", "8","4");
      Que[1]= new Question(2, "What is size of (Float) Data Type in Java in Bytes? ", "2", "4", "1", "8","4");
      Que[2]= new Question(3, "What is size of (Char) Data Type in Java in Bytes ?", "2", "4", "1", "8","2");
      Que[3]= new Question(4, "What is size of (Double) Data Type in Java in Bytes? ", "2", "4", "1", "8","8");
    }
    @SuppressWarnings("resource")
    public void playQuiz()
    {
        int i=0 ;
        Scanner inp = new Scanner(System.in);

        for (Question q: Que)
        {
           System.out.println("Question no. " + q.getId());
           System.out.println(q.getQuestion());
           System.out.println("Option 1 : " + q.getOption1());
           System.out.println("Option 2 : " + q.getOption2());
           System.out.println("Option 3 : " + q.getOption3());
           System.out.println("Option 4 : " + q.getOption4());
           selection[i] = inp.nextLine();
           i++;
          
        }
        System.out.println("--- Quiz Results ---");
        System.out.println();
        
       for (int j = 0; j < Que.length; j++) 
        {
            System.out.println("Your Answer: " + selection[j]);
            System.out.println("Actual answer: " + Que[j].getAnswer());
        }
    
    }

    public void calculate()
    {
        int score =0;
        for(int i=0 ; i<Que.length;i++)
        {
         Question Quee = Que[i]; 
         String ActualAnswer= Quee.getAnswer();
         String UserAnswer = selection[i];
         if ( UserAnswer.equals(ActualAnswer))
         {
             score++;
         }
        }
            System.out.println("Your Score: " + score);

    }


}


