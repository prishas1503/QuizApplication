import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Scanner;
public class QuizApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
           Scanner sc=new Scanner(System.in);
           System.out.println("Welcome...");
           System.out.print("Enter name:");
           String username=sc.nextLine();
           Connection con=DatabaseConnection.getConnection();
           ArrayList<Question> questions=new ArrayList<>();
           try {
        	   Statement stmt=con.createStatement();
        	   ResultSet  rs= stmt.executeQuery("SELECT * FROM questions");
        	   while(rs.next()) {
        		   Question q=new Question(
        				   rs.getString("question_text"),
        				   rs.getString("option_a"),
        				   rs.getString("option_b"),
        				   rs.getString("option_c"),
        				   rs.getString("option_d"),
        				   rs.getString("correct_answer"));
        		   questions.add(q);
        		   
        	   }
           }catch(Exception e) {
        	   System.out.print("error"+e.getMessage());
           }
           int score=0;
           for(int i=0;i<questions.size();i++) {
        	   Question q=questions.get(i);
        	   System.out.println("Question "+(i+1)+":"+q.questionText);
        	   System.out.println("A."+q.optionA);
        	   System.out.println("B."+q.optionB);
        	   System.out.println("C."+q.optionC);
        	   System.out.println("D."+q.optionD);
        	   System.out.print("Your ans:");
        	   String a=sc.nextLine();
        	   if(a.equalsIgnoreCase(q.correctAnswer)) {
        		   score++;
        	   }
        	   else {
        		   System.out.println("Wrong ans");
        	   }
           }
           int total=questions.size();
           System.out.println("===================");
           System.out.println("Quiz Completed.....");
           System.out.println("Your score:"+score+"/"+questions.size());
           System.out.println("===================");
           try {
        	   Statement stmt2=con.createStatement();
        	   String query="INSERT INTO RESULTS(user_name,score,total_questions,attempt_date) VALUES ('"+username+"',"+score+" , "+total+",NOW())";
        	   stmt2.executeUpdate(query);
        	   
           }catch(Exception e) {
        	   System.out.println("Error:"+e.getMessage());
           }
           sc.close();

}
}
