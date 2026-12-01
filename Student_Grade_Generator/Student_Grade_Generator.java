import java.util.*;
class Student_Grade_Generator{
    public static void main(String[] args) {
        System.out.println("-----STUDENT GRADE GENERATOR-----\n");
        Scanner sc=new Scanner(System.in);
        System.out.print("Number of Subjects : ");
        int n=sc.nextInt();
        System.out.println("\nEnter the Marks (Out of 100) : ");
        float marks[]=new float[n];
        float total=0;
        for(int i=0;i<n;i++){
            System.out.printf("Subject %d : ",i+1);
            marks[i]=sc.nextFloat();
            while(marks[i]<0 || marks[i]>100){
                while(marks[i]<0) {
                System.out.println("Entered Negative Mark So Re-Enter the Mark ");
                System.out.printf("Subject %d : ",i+1);
                marks[i]=sc.nextFloat();
                }
                while(marks[i]>100) {
                    System.out.println("Entered Above 100 So Re-Enter the Mark ");
                    System.out.printf("Subject %d : ",i+1);
                    marks[i]=sc.nextFloat();
                }
            }
            total+=marks[i];
        }
        // System.out.println("\n"+Arrays.toString(marks));
        float avg=total/n;
        System.out.println("\nTotal   : "+total);
        System.out.printf("Average : %.2f\nGrade   : ",avg);
        if(avg>=90) System.out.println("O");
        else if(avg>=80) System.out.println("A+");
        else if(avg>=70) System.out.println("A");
        else if(avg>=60) System.out.println("B+");
        else if(avg>=50) System.out.println("B");
        else System.out.println("c");
    }
}
