
import java.util.Scanner;

public class CaseStudy {
    static char[][] seats={{'A','A','A','A','A','A','A','A','A','A'},{'A','A','A','A','A','A','A','A','A','A'},{'A','A','A','A','A','A','A','A','A','A'},{'A','A','A','A','A','A','A','A','A','A'},{'A','A','A','A','A','A','A','A','A','A'}};


    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        int choice;
        do{
            System.out.println("enter 1 to view seats \n2 to Book a Seat\n3 for display topper's details\n4 to exit");
            choice=scanner.nextInt();
            switch (choice){
                case 1:
                    CaseStudy.view();
                    break;
                case 2:
                    CaseStudy.bookSeat(scanner);
                    break;
                case 3:
                    CaseStudy.cancelSeat(scanner);
                    break;
                case 4:
                    break;
                default:
                    System.out.println("invalid input please choose from given choices");
            }
        }while (choice!=5);
    }

    private static void cancelSeat(Scanner scanner) {
        System.out.println("enter the seat's row you want to cancel ");
        int row=scanner.nextInt();
        while(!(row>0 && row<6)){
            System.out.println("invalid row please select from 1 to 5");
            row=scanner.nextInt();
        }
        row--;
        System.out.println("enter the seat's column you want to cancel");
        int column=scanner.nextInt();
        while(!(column>0 && column<11)){
            System.out.println("invalid column please select from 1 to 10");
            column=scanner.nextInt();
        }
        column--;
        if(seats[row][column]=='B'){
            seats[row][column]='A';
            System.out.println("Seat Cancelled succesfully");
        }
        else{
            System.out.println("Seat is already available");
        }
    }

    static void bookSeat(Scanner scanner) {
        System.out.println("enter the row you want for seat");
        int row=scanner.nextInt();
        while(!(row>0 && row<6)){
            System.out.println("invalid row please select from 1 to 5");
            row=scanner.nextInt();
        }
        row--;
        System.out.println("enter the column you want for seat");
        int column=scanner.nextInt();
        while(!(column>0 && column<11)){
            System.out.println("invalid column please select from 1 to 10");
            column=scanner.nextInt();
        }
        column--;
        if(seats[row][column]=='B'){
            System.out.println("the seat is already booked please view the seats and please try again");
            System.out.println("available seats are marked as A");
            CaseStudy.view();
        }
        else {
            System.out.println("your seat is booked");
            seats[row][column]='B';
        }
    }

    static void view() {
        for(int i=0;i<5;i++){
            for(int j=0;j<10;j++){
                System.out.print(seats[i][j]+" ");
            }
            System.out.println();
        }
    }
}
