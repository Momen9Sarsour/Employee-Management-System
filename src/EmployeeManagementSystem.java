
//  Momen Bassam Sarsour  && Mhammed Said Abo Akkar :المشاركين  

import java.util.Scanner;

/**
 *
 * @author PTC
 */
public class FinalProject {
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        // Get user input using scanner
        Scanner input = new Scanner(System.in);
        // Enter the number of employees
        System.out.print("Enter the number of employees : ");
        int num = input.nextInt();
        input.nextLine();
                
        String[] names=new String[num];
        // Enter name employees
        for(int i=0;i<num;i++){
            System.out.print("Enter the Employee ' "+(i+1)+" ' name : ");
            names[i]=input.nextLine();
        }
                
        String[] days = {"Sunday","Monday","Tuesday","Wednesday","Thursday","Friday","Saturday"};
        int[][] workHours=new int[num][7];
        // Enter work hours
        for(int i=0;i<num;i++){   
            System.out.println("Enter work hours for Employee,");
            for(int j=0;j<7;j++){
                System.out.print("Enter the work hours of "+ names[i] + " in " + days[j]+" : ");
                workHours[i][j]=input.nextInt();
            }
            input.nextLine();
        }
                
        
        // Get total work hours
        int[] totalWorkHours = calTotalHrs(workHours);
        // Get total wages
        double[] wages = calWages(totalWorkHours);
                
        int choice = 0;
        // Loop until user exits
        while(choice!=7){
            System.out.println();
            choice=displayMenu(input);
            switch(choice){
                            
                case 1:
                    System.out.print("Enter search of employee name : ");
                    String empName=input.nextLine();
                    System.out.println("    ");
                    int index=searchEmployee(empName, names);
                    if(index!=-1){
                        System.out.println("Employee name : "+names[index]);
                        System.out.println("Wage the " + names[index] + " : "+wages[index]);
                        System.out.println("Total Hours Worked the " + names[index] + " : "+totalWorkHours[index]);
                    }
                    else{
                        System.out.println("Employee not found!\n");
                        }
                        break;
                                
                    case 2:
                        sortByWageAndHours(totalWorkHours, wages, names);
                        System.out.println("\nList of Employees with wage and hours in descending order : ");
                        printStr(totalWorkHours, wages , names);
                        break;
                                
                    case 3:
                        System.out.println("\nThe most active employee : "+names[0]);
                        System.out.println("Wage the " + names[0] + " : "+wages[0]);
                        System.out.println("Total Hours Worked the " + names[0] + " : "+totalWorkHours[0]);
                        break;
                                
                    case 4:
                        double avg=avgWage(wages);
                        System.out.println("\nAverage wage : "+avg);
                        System.out.println("Number of employees above average : "+aboveAvg(wages, avg));
                        break;
                                
                    case 5:
                        int[] dist=hoursDist(totalWorkHours);
                        barChart(dist);
                        break;
                          
                    case 6:
                        System.out.println("Thank you!");
                        break;
                        
                              
            }
        }
   
    }
        // Displays menu to user and returns choice
        private static int displayMenu(Scanner input ){
            System.out.println("Menu\n"
                    + "1. Display employee 'Search for an Employee'\n"
                    + "2. Display employees\n"
                    + "3. Display most active employee\n"
                    + "4. Display average wage and number of employees above average\n"
                    + "5. Display work statistics\n"
                    + "6. Quit");
            System.out.print("Enter your choice: ");
            int choice=input.nextInt();
            System.out.println("    ");
            input.nextLine();
            return choice;
        }
        
        // Returns array fo total hours
        private static int[] calTotalHrs(int[][] hrs){
            int[] totalWorkHours=new int[hrs.length];
            for(int i=0;i<hrs.length;i++){
                for(int j=0;j<hrs[i].length;j++){
                    totalWorkHours[i]+=hrs[i][j];
                }
            }
            return totalWorkHours;
        }
        
        //Returns array of wages
        private static double[] calWages(int[] tHrs){
            int regularHourPrice=20;
            double[] wages=new double[tHrs.length];
            for(int i=0;i<tHrs.length;i++){
                if(tHrs[i]>40){
                    int OTHrs=tHrs[i]-40;
                    wages[i]=40*regularHourPrice+(OTHrs*1.2*regularHourPrice);
                }
                else{
                    wages[i]=tHrs[i]*regularHourPrice;
                }
            }
            return wages;
        }
        
        //Searches employee name and returns its index
        private static int searchEmployee(String empName,String[] names){
            for(int i=0;i<names.length;i++){
                if(names[i]!=null && empName.equalsIgnoreCase(names[i]))
                    return i;
            }
            return -1;
        }
        
        //Sort the employees in descending order of wages and hours
        private static void sortByWageAndHours(int[] tHrs,double [] wages,String[] names){
            int tempHrs=0;
            double tempWage=0;
            String tempName=null;
                
            for(int i=0;i<tHrs.length;i++){
                for(int j=i+1;j<tHrs.length;j++){
                    if(tHrs[i]<tHrs[j]){
                        //swap to sort
                        tempHrs=tHrs[i];
                        tempWage=wages[i];
                        tempName=names[i];
                        tHrs[i]=tHrs[j];
                        wages[i]=wages[j];
                        names[i]=names[j];
                        tHrs[j]=tempHrs;
                        wages[j]=tempWage;
                        names[j]=tempName;
                                        
                    }
                }
            }
        }
        
        //Print names
        private static void printStr(int[] tHrs, double [] wages, String[] names){
            for(int i = 0 ; i < names.length ; i++){
                System.out.print("nanes is : " + names[i]);
                System.out.print("    ,wages is : " + wages[i]);
                System.out.println("    ,total hours is : " + tHrs[i]);
            }
        }
        
        //Returns average wage
        private static double avgWage(double[] wages){
            double sum=0;
            for(double wage:wages){
                sum+=wage;
            }
            return sum/wages.length;
        }
        
        //Returns of employees above average
        private static int aboveAvg(double [] wages,double avg){
            int count=0;
            for(double wage:wages){
                if(wage>=avg)
                    count++;
            }
            return count;
        }
        
        //Counts and returns hours distribution
        private static int[] hoursDist(int[] tHrs){
            int[] dist=new int[4];
            int i=0;
            for(int hours:tHrs){
                if(hours>=0 && hours<20)
                    dist[0]+=1;
                else if(hours>=20 && hours<40)
                    dist[1]+=1;
                else if(hours>=40 && hours<50)
                    dist[2]+=1;
                else if(hours>=50)
                    dist[3]+=1;
            }
            return dist;
        }
        
        //Displays histogram
        private static void barChart(int[] dist){
            String[] range= {"0-19","20-39","40-49",">=50"};
            for(int i=0;i<4;i++){
                System.out.print(range[i]+" ");
                printStars(dist[i]);
                System.out.println();
            }
        }
        
        private static void printStars(int n){
            for(int i=0;i<n;i++){
                System.out.print("*");
            }
        }

    
}