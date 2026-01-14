import java.util.Scanner;

public class QuestionService{

    Question[] questions = new Question[5];
    String[] selection = new String[5];

    public QuestionService() {
        questions[0] = new Question(1, "Which keyword is used to inherit a class in Java?", "A) implement", "B) inherits", "C) extends", "D) super", "C) extends" ); 
        questions[1] = new Question(2, "What is the default value of an int instance variable in Java?", "A) 1", "B) 0", "C) null", "D) undefined", "B) 0" );
        questions[2] = new Question(3, "Which of the following is NOT a Java access modifier?", "A) public", "B) private", "C) protected", "D) static", "D) static" );
        questions[3] = new Question(4, "Which method is the entry point of a Java program?", "A) start()", "B) main()", "C) run()", "D) execute()", "B) main()" );
        questions[4] = new Question(5, "What does JVM stand for?", "A) Java Variable Machine", "B) Java Virtual Machine", "C) Java Visual Model", "D) Java Verified Machine", "B) Java Virtual Machine" );
    }

    public void playQuiz(){
        int i = 0;
        for(Question q : questions){
            System.out.println("Question No: " + q.getId());
            System.out.println(q.getQuestion());
            System.out.println(q.getOpt1());
            System.out.println(q.getOpt2());
            System.out.println(q.getOpt3());
            System.out.println(q.getOpt4());
            Scanner sc = new Scanner(System.in);
            selection[i] = sc.nextLine();
            i++;
        }
        // for(String s : selection){
        //     System.out.println(s);
        // }
    }

    public void showScore(){

        int score = 0;
        for (int i = 0; i < questions.length; i++){
            Question ques = questions[i];
            String actualAnswer = ques.getAnswer();
            String userAnswer = selection[i];

            if(actualAnswer.equals(userAnswer)){
                score++;

            }
        }

        System.out.println("The score is : " + score);
    }

}