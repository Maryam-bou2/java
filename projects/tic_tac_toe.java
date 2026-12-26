import java.util.InputMismatchException;
import java.util.Scanner;

public class tic_tac_toe{
    public static void main(String[] args) {
        
        char[][] output= new char[3][3];
        output[0][0] = '1';
        output[0][1] = '2';
        output[0][2] = '3';
        output[1][0] = '4';
        output[1][1] = '5';
        output[1][2] = '6';
        output[2][0] = '7';
        output[2][1] = '8';
        output[2][2] = '9';

        int[] input = new int[9];
        boolean isNotEmpty = false;

        display_matrix(output);
        try(Scanner scanner = new Scanner(System.in);) {
            int i = -1;
            int j = 0;
            boolean stop = false;
    
            while (true) { 
                
                //user1 input
                System.out.println("User 1 enter the position to put the x in: ");
                int user1_input = scanner.nextInt();
                int k = 1;
                while(j<input.length && isNotEmpty == false){
                    if(input[j] ==user1_input){
                        isNotEmpty = true;
                    }
                    else{
                        j++;
                    }
                }
                input[i+1] = user1_input;
                if(0<user1_input && user1_input<=3&&isNotEmpty ==false){
                    output[0][user1_input-1] = 'x';
                }
                else if(user1_input<=6&&isNotEmpty ==false){
                    output[1][user1_input-4] = 'x';
                }
                else if(user1_input<=9&&isNotEmpty ==false){
                    output[2][user1_input-7] = 'x';
                }
    
                display_matrix(output);

                stop = winner(output, stop);
                
                if(stop == true){
                    break;
                }
    


                //user2 input
                System.out.println("User 2 enter the position to put the o in: ");
                int user2_input = scanner.nextInt();         
                    isNotEmpty = false;
                    j = 0;
                    while(j<input.length && isNotEmpty == false){
                        if(input[j] ==user2_input){
                            isNotEmpty = true;
                        }
                        else{
                            j++;
                        }
                    }
                input[i+1] = user2_input;
    
                if(0<user2_input && user2_input<=3&&isNotEmpty ==false){
                    output[0][user2_input-1] = 'o';
                }
                else {
                    if(user2_input<=6&&isNotEmpty ==false){
                        output[1][user2_input-4] = 'o';
                    }
                    else {
                        if(user2_input<=9&&isNotEmpty ==false){
                            output[2][user2_input-7] = 'o';
                        }
                    }
                }
    
                display_matrix(output);
                stop = winner(output, stop);
                
                if(stop == true){
                    break;
                }

                k++;
                if(k == 9){
                    break;
                }
               
            }
            scanner.close();
        } catch (InputMismatchException e) {
            System.out.println("Type missmatch! Enter an integer next time!");
        } catch(Exception e){
            System.out.println("Error");
        }
    }


    public static void display_matrix(char[][] matrix){
        for (int i = 0; i < 3; i++) {
            System.out.println("|---|---|---|");
            for(int j = 0; j< 3; j++){
                System.out.print("| "+matrix[i][j]+" ");
            }
            System.out.println("|");
        }
        System.out.println("|---|---|---|");
    }
    public static boolean  winner(char[][] output, boolean stop){
        //first row
        if(output[0][0] == 'x' &&output[0][1] == 'x'&&output[0][2] == 'x'){
            System.out.println("Congratulation! The x won!");
            stop = true;
        }
        if(output[0][0] == 'o' &&output[0][1] == 'o'&&output[0][2] == 'o'){
            System.out.println("Congratulation! The o won!");
            stop = true;
        }
        //second row
        if(output[1][0] == 'x' &&output[1][1] == 'x'&&output[1][2] == 'x'){
            System.out.println("Congratulation! The x won!");
            stop = true;
        }
        if(output[1][0] == 'o' &&output[1][1] == 'o'&&output[1][2] == 'o'){
            System.out.println("Congratulation! The o won!");
            stop = true;
        }
        //third row
        if(output[2][0] == 'x' &&output[2][1] == 'x'&&output[2][2] == 'x'){
            System.out.println("Congratulation! The x won!");
            stop = true;
        }
                if(output[2][0] == 'o' &&output[2][1] == 'o'&&output[2][2] == 'o'){
            System.out.println("Congratulation! The o won!");
            stop = true;
        }

        //first colomn
        if(output[0][0] == 'x' &&output[1][0] == 'x'&&output[2][0] == 'x'){
            System.out.println("Congratulation! The x won!");
            stop = true;
        }
        if(output[0][0] == 'o' &&output[1][0] == 'o'&&output[2][0] == 'o'){
            System.out.println("Congratulation! The o won!");
            stop = true;
        }


        //second column
        if(output[0][1] == 'x' &&output[1][1] == 'x'&&output[2][1] == 'x'){
            System.out.println("Congratulation! The x won!");
            stop = true;
        }
        if(output[0][1] == 'o' &&output[1][1] == 'o'&&output[2][1] == 'o'){
            System.out.println("Congratulation! The o won!");
            stop = true;
        }

        //third column 
        if(output[0][2] == 'x' &&output[1][2] == 'x'&&output[2][2] == 'x'){
            System.out.println("Congratulation! The x won!");
            stop = true;
        }
        if(output[0][2] == 'o' &&output[1][2] == 'o'&&output[2][2] == 'o'){
            System.out.println("Congratulation! The o won!");
            stop = true;
        }

        
        //diagonals 
        if(output[0][0] == 'x' &&output[1][1] == 'x'&&output[2][2] == 'x'){
            System.out.println("Congratulation! The x won!");
            stop = true;
        }
        if(output[0][0] == 'o' &&output[1][1] == 'o'&&output[2][2] == 'o'){
            System.out.println("Congratulation! The o won!");
            stop = true;
        }

                
        if(output[0][2] == 'x' &&output[1][1] == 'x'&&output[2][0] == 'x'){
            System.out.println("Congratulation! The x won!");
            stop = true;
        }
        if(output[0][2] == 'o' &&output[1][1] == 'o'&&output[2][0] == 'o'){
            System.out.println("Congratulation! The o won!");
            stop = true;
        }
        
        return stop;
    }

}