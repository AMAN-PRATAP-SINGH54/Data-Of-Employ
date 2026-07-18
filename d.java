import java.util.*;
class salaryOfEmy{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of employess");
        int n=sc.nextInt();
        int total=0;
        int salary[]=new int[n];

        System.out.println("Enter the salary of employess");
        for(int i=0; i<n; i++){
            salary[i]=sc.nextInt();

               }
               System.out.println("The salary of employess are");
               for(int i:salary){
                total+=i;
                System.out.println(i);
               }
               System.out.println("total salary of employess:" +total);
               System.out.println("The average of employess" +total/n);
               int max= Arrays.stream(salary).max().getAsInt();
               System.out.println("highest salary of employ:"+max);
               int min= Arrays.stream(salary).min().getAsInt();
               System.out.println("The minimum salary of employ:"+min);



    }
}
