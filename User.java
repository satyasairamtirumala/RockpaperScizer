
import java.util.*;

public class User{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        
        RockPaperScizer[] obj={
            new RockPaperScizer("rock"),
            new RockPaperScizer("paper"),
            new RockPaperScizer("scizer")
        };
        int p1=0,p2=0;
        int point=0;
        int count=0;
        while(p1<=10&&p2<=10){

        
            Random random=new Random();
            int opt=random.nextInt(obj.length);
            RockPaperScizer word=obj[opt];
            
            if(count==0){
                System.out.println("options 1.Rock\n2.paper\n3.scizer");
                count++;
            }
            System.out.println("Enter the player 1 input");
            String inp1=sc.next();
            // System.out.println("Enter the player 2 input");
            // String inp2=sc.nextLine();
            if((inp1.equalsIgnoreCase("rock"))&&(word.toString().equalsIgnoreCase("rock"))){
                System.out.println("TIE NO POINTS");
            }
            else if((inp1.equalsIgnoreCase("rock"))&&(word.toString().equalsIgnoreCase("paper"))){
                System.out.println("Player 2 wins");
                p2++;
            }
            else if((inp1.equalsIgnoreCase("rock"))&&(word.toString().equalsIgnoreCase("scizer"))){
                System.out.println("player 1 wins");
                p1++;
            }
            else if((inp1.equalsIgnoreCase("paper"))&&(word.toString().equalsIgnoreCase("rock"))){
                System.out.println("player 1 wins");
                p1++;
            }
            else if((inp1.equalsIgnoreCase("paper"))&&(word.toString().equalsIgnoreCase("paper"))){
                System.out.println("TIE NO POINTS");
            }
            else if((inp1.equalsIgnoreCase("paper"))&&(word.toString().equalsIgnoreCase("scizer"))){
                System.out.println("player 2 wins");
                p2++;
            }
            else if((inp1.equalsIgnoreCase("scizer"))&&(word.toString().equalsIgnoreCase("rock"))){
                System.out.println("payer 2 wins");
                p2++;
            }
            else if((inp1.equalsIgnoreCase("scizer"))&&(word.toString().equalsIgnoreCase("paper"))){
                System.out.println("player 1 wins");
                p1++;
            }
            else if((inp1.equalsIgnoreCase("scizer"))&&(word.toString().equalsIgnoreCase("scizer"))){
                System.out.println("TIE NO POINTS");
            }

         }
         if(p1==10){
            System.out.println("player 1 wins");
         }
         else{
            System.out.println("player 2 wins");
         }
    }
}
class RockPaperScizer{
    String rock,paper,scizer;

    public RockPaperScizer(String rock) {
        this.rock=rock;
        this.paper=paper;
        this.scizer=scizer;
    }
    public String toString(){
        return (this.rock);
    }
}