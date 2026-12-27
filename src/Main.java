import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;

class Main{

    public static Scanner sc = new Scanner(System.in);

    /*
    Lets create a number guessing game.
    where you code will generate a random number from 0-100 and then  it will ask the user to guess the number.
    if user is guess is smaller then the number then print (Too low)
    if user guess is larger then  the actual number then print (too high)
    else print you guessed Successfully
    *
    Note! MAx 10 guess
     */

     public static int random(){

         int randomNum = (int)(Math.random() * 101); // generating a random num between 0-100
        // System.out.println(num);

         return randomNum;
    }

    public static int startGame(){

         int actualNumber = random();
         int guessnumber;

         boolean Iswinner = false;

         int score=0;
         int counter =10;
         for(int x = 0; x < 10; x++){

             System.out.println(" Please guess a num from 1-100 you have " +counter +" guess left >> ");
             guessnumber = sc.nextInt();
             if(guessnumber == actualNumber){
                  score  = counter * 10;

                 Iswinner = true;
                 System.out.println(" You have guessed correctly! ");
                 System.out.println("your score is "+score);
                 break;

             } else if (guessnumber < actualNumber){
                 System.out.println(" The actual number is higher, try again ");
             }else if (guessnumber > actualNumber) {
                 System.out.println(" The actual number is lower, try again ");
             }

             counter--;
         }

          if (Iswinner == false){
            System.out.println(" You've lost!");

        }
          return score;

    }

    public static void sortPlayers(Players[] arr){
         //I'm going to sort data based on score

        for(int  x =0; x < arr.length; x++){

            for(int y= x+1; y < arr.length; y ++){

                if(arr[x].score < arr[y].score){
                    //swap

                    Players temp =arr[x];
                    arr[x] = arr[y];
                    arr[y] = temp;

                }

            }
        }


    }


    /*
    Please make a function that will accept name and score of user and write in file
     */

    public static void arrinitialize(Players [] arr) throws FileNotFoundException {

        File file = new File("Leaderboard.txt");

        Scanner fileReader = new Scanner(file);

        int index =0;

        while(fileReader.hasNextLine()){
            String line = fileReader.nextLine();
            String[] data = line.split(",");

            arr[index].id =data[0];
            arr[index].score = Integer.parseInt(data[1]);

            index++;
        }




    }


    /*
    Please  ake a function taht will accept array and print id ad score of each palyer
     */

    public static void printarray(Players [] arr){

        for(int x = 0; x < arr.length; x++){
            System.out.println("Player ID: " + arr[x].id + " Score: " + arr[x].score);
        }
    }

    public static void savedata(String name, int score) throws IOException {

        FileWriter writer1 = new FileWriter("Leaderboard.txt", true);
        writer1.write(name+","+score+"\n");

        writer1.close();
    }

    public static void lowestscore(Players [] arr) {

        int lowest = arr[0].score;
        int minindex = 0;
        for(int x = 0; x < arr.length; x++){
            if(arr[x].score < lowest){
                lowest = arr[x].score;
                minindex =x;
            }
        }
        System.out.println(" The player with the lowest score is " + arr[minindex].id + " and their score is " + arr[minindex].score);
    }

    public static void highestscore(Players [] arr) {

        int highest = -arr[0].score;
        int maxindex = 0;
        for(int x = 0; x < arr.length; x++){
            if(arr[x].score > highest){
                highest = arr[x].score;
                maxindex =x;
            }
        }
        System.out.println(" The player with highest score is " + arr[maxindex].id + " and their score is " + arr[maxindex].score);

    }

    public static void avgscore(Players [] arr){

    int average;
    int sum =0;
    for(int x = 0; x < arr.length; x++){
         sum += arr[x].score;

    }
        average = (sum/arr.length);

        System.out.println(" The avg score is " + average);
    }

    /*
    Please make a function that will accept the array of pa,yers information and then write the data in txt file.
     */

    public static void filewrite(Players [] arr) throws IOException {
        FileWriter writer = new FileWriter("Leaderboard.txt");


        for(int x = 0; x < arr.length; x++){
            writer.write(arr[x].id+","+arr[x].score+"\n");
        }
        writer.close();


    }


    public static void menu(Players [] arr) throws IOException {

        int userinput = -1;
        while (userinput != 0) {
            System.out.println(" Please enter 1) Start Game. 2) Leaderboard. 3) Highest Score. 4) Lowest score. 5) Avg score 0) Exit ");
            userinput = sc.nextInt();

            if (userinput == 1) {
               // startGame();
               // sortPlayers(arr);

            } else if (userinput == 2) {

                printarray(arr);

            } else if (userinput == 3) {

                highestscore(arr);

            } else if (userinput == 4) {

                lowestscore(arr);

            } else if (userinput == 5) {

                avgscore(arr);

            } else if(userinput ==0) {
                System.out.println(" Menu exited sucessfully ");
                filewrite(arr);
            }
            else{
                System.out.println("Invalid Selection!");
            }
        }
    }

    /*
    Make a function that will accept arr of data  , and id
    then  return true if id does exist in the array otherwise return false.
     */

    public static boolean loginfunction(Players [] arr, String ID){

        boolean isfound = false;

        for(int x = 0; x < arr.length; x++){
            if(arr[x].id.equals(ID)) {
                isfound = true;
                break;
            }

        }


        return isfound;
    }


    public static void userlogin(Players[] arr) throws IOException {


        System.out.println(" Please enter user ID ");
        String ID = sc.next();

        if(loginfunction(arr,ID) == true){
            System.out.println(" Welcome  "+ID);
            menu(arr);

        }
        else {
            System.out.println( " User login invalid / not found! ");
        }



    }



    public static void main(String[] args) throws IOException {

            Players[] arr = new Players[5];
            for (int x = 0; x < arr.length; x++) {
                arr[x] = new Players();
            }



        arrinitialize(arr);
        userlogin(arr);












    }

}