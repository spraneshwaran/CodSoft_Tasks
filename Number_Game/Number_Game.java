import java.util.*;
class Number_Game{
    public static void main(String []args){
        int round=1;
        int score=0;
        System.out.println("***NUMBER GAME***");
        for(int i=0;i<round && round<=3;i++){
            System.out.printf("     ROUND %d\n",round);
            Random rd = new Random();
            int num=rd.nextInt(100);
            int attempt=3;
            while(attempt !=0 ){
                System.out.println("\nYou have "+attempt+" Attempts : ");
                Scanner sc=new Scanner(System.in);
                int guess=sc.nextInt();
                if(num>guess){
                    System.out.println("Guess is too low");
                }
                else if(num<guess){
                    System.out.println("Guess is too high");
                }
                else{
                    System.out.println("\nYou Guess the Correct Value");
                    switch (round) {
                        case 1 -> score+=10;
                        case 2 -> score+=15;
                        default -> score+=25;
                    }
                    round++;
                    attempt=1;
                }
                attempt--;
                if(attempt==0){
                    // System.out.println("\n   The Answer is "+num+"\n");
                    System.out.println("Your Score : "+score+"\n");
                }
            }
        }
        if (score==50) System.out.println("\n--------YOU WIN--------");
    }
}
