import java.util.Scanner;

public class Javapedia {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("\n**********Javapedia**********");
        System.out.println("How many historical figures will you register?");
        int historicFighure = scan.nextInt();         
        String[][] datas = new String[historicFighure][3];
        scan.nextLine();
        for (int i =0;i<datas.length;i++){
            System.out.println("\n\tFigure " + (i+1));      
            System.out.print("\t - Name: ");
            datas[i][0]=scan.nextLine();  

            System.out.print("\t - Date of birth: ");
            datas[i][1] = scan.nextLine();

            System.out.print("\t - Occupation: ");
            datas [i][2]= scan.nextLine(); 

            System.out.print("\n");
        }
        System.out.println("These are the values you stored: ");
        print2dArray(datas);
        System.out.print("\nWho do you want information on: ");
        String name = scan.nextLine();
        for (int i=0;i<datas.length;i++){
            if (datas[i][0].equals(name)){
                System.out.println("\tName: "+ datas[i][0]);
                System.out.println("\tDate of Birth: "+ datas[i][1]);
                System.out.println("\tOccupation : "+ datas[i][2]);
            }
        }
        scan.close();
    }
        public static void print2dArray(String[][] array){
            for (int i = 0;i<array.length;i++){
                System.out.print("\t");
                for (int j =0;j<array[i].length;j++){
                    System.out.println(array[i][j]+ " ");
                }
            }
    }
}    