// NAME: Isabella He
import java.util.ArrayList;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //Part A question bank
        ArrayList<String> sectionA_questions = new ArrayList<>();
        sectionA_questions.add("What are uncontrolled intersections?\n1. intersections with no signs or traffic lights\n2. intersections where police never go to\n3. intersections that are not completely constructed\n4. intersections where a lot of people usually cross");
        sectionA_questions.add("What does red circle over bicycle sign mean?\n1. no stopping\n2. no parking\n3. no bicycles allowed on road\n4. bicycled allowed on road");
        sectionA_questions.add("What does green traffic light mean?\n1. stop\n2. go\n3. slow down\n4. speed up");
        sectionA_questions.add("When coming to a railway crossing, what should you NOT do?\n1. Slow down, listen and look both ways to make sure the way is clear before crossing the tracks\n2. If a train is coming, stop at least five metres from the nearest rail or gate\n3. Don't race a train to a crossing\n4. Always make a U-turn and take another route");
        sectionA_questions.add("What does a blue background H sign mean?\n1. hotel\n2. hospital\n3. hill\n4. heliport");
        sectionA_questions.add("What color are school buses?\n1. green\n2. yellow\n3. red\n4. blue");
        sectionA_questions.add("What is a pedestrian?\n1. person who stops people from committing car-related crimes\n2. person who teaches others how to drive\n3. person walking along a road\n4. person pedalling a bike");
        sectionA_questions.add("What is another name for the Accessible Parking Permit?\n1. Disabled Person Parking Permit\n2. Special Parking Grant\n3. Unique Parking Certificate\n4. Traveller permit");
        sectionA_questions.add("What is parallel parking?\n1. parking a vehicle parallel to another car\n2. parking parallel to a building\n3. parking parallel to a sign\n4. parking a vehicle with its wheels parallel and next to the side of the road");
        sectionA_questions.add("What is the purpose of signaling?\n1. telling other drivers your destination\n2. alert other drivers to your intention to turn or stop\n3. telling other people in your car where you want to go\n4. alert other drivers of issues of your vehicle");
        ArrayList<String> sectionA_answers = new ArrayList<>();
        sectionA_answers.add("1");
        sectionA_answers.add("3");
        sectionA_answers.add("2");
        sectionA_answers.add("4");
        sectionA_answers.add("2");
        sectionA_answers.add("2");
        sectionA_answers.add("3");
        sectionA_answers.add("1");
        sectionA_answers.add("4");
        sectionA_answers.add("2");

        //Part B question bank
        ArrayList<String> sectionB_questions = new ArrayList<>();
        sectionB_questions.add("When there are no posted speed limits, what is the max speed in cities?\n1. 60 km/h\n2. 40 km/h\n3. 50 km/h\n4. 30 km/h");
        sectionB_questions.add("How many hours do you have to give your driver's license to the police after it is requested?\n1. 24\n2. 12\n3. 8\n4. immediately");
        sectionB_questions.add("What is a safe following distance behind the vehicle in front of you?\n1. at least 2 seconds\n2. at least 3 seconds\n3. at least 4 seconds\n4. at least 5 seconds");
        sectionB_questions.add("What to NOT do when turning a corner?\n1. slow down beforehand\n2. brake while turning\n3. signal well before turn\n4. check blind spots to ensure that the way is clear");
        sectionB_questions.add("What does yellow traffic light mean?\n1. slow down\n2. stop\n3. go\n4. speed up");
        sectionB_questions.add("What to NOT do when backing up your vehicle?\n1. put the gear selector in reverse\n2. turn sideways in your seat to look over your shoulder in the direction you are moving\n3. move slowly\n4. loosely hold the steering wheel");
        sectionB_questions.add("What action is NOT a part of a 3-point turn?\n1. pulling forward\n2. reversing\n3. steering to change direction\n4. U-turn");
        sectionB_questions.add("Never make a U-turn unless you can see how many metres in both directions?\n1. 100\n2. 150\n3. 120\n4. 140");
        sectionB_questions.add("What clothes should a pedestrian not wear during the night?\n1. dark clothes\n2. shiny clothes\n3. light clothes\n4. heavy clothes");
        sectionB_questions.add("When passing a cyclist, drivers of motor vehicles must maintain a minimum distance of how many centimetres?\n1. 200\n2. 150\n3. 100\n4. 50");
        ArrayList<String> sectionB_answers = new ArrayList<>();
        sectionB_answers.add("3");
        sectionB_answers.add("4");
        sectionB_answers.add("1");
        sectionB_answers.add("2");
        sectionB_answers.add("1");
        sectionB_answers.add("4");
        sectionB_answers.add("4");
        sectionB_answers.add("2");
        sectionB_answers.add("1");
        sectionB_answers.add("3");

        //greeting message
        System.out.println("What is your full name?");
        String name = sc.nextLine();
        System.out.println("Hello " + name + "! Welcome to the G1 Road Rules Test App.");

        String testerOrAdmin = "";
        //while loop allows admin to return to main menu after making changes
        while (!testerOrAdmin.equals("1")) {
            //main menu
            System.out.println("Choose an option:\n1. Write a g1 test\n2. Login as admin\nEnter the corresponding number(1 or 2):");
            testerOrAdmin = sc.nextLine();
            //handling invalid input
            while (!(testerOrAdmin.equals("1")||testerOrAdmin.equals("2"))) {
                System.out.println("Invalid input. Enter 1 or 2 according to your choice: ");
                testerOrAdmin = sc.nextLine();
            }

            if (testerOrAdmin.equals("1")) { //if user wants to write the test
                //initializing variables
                int partAWrongAnswers = 0;
                int partBWrongAnswers = 0;
                int totalWrongAnswers = 0;
                boolean pass = true;

                //make copy of Part A questions & answers
                ArrayList<String> sectionA_questions_copy = new ArrayList<>();
                for (String question : sectionA_questions) {
                    sectionA_questions_copy.add(question);
                }
                ArrayList<String> sectionA_answers_copy = new ArrayList<>();
                for (String answer : sectionA_answers) {
                    sectionA_answers_copy.add(answer);
                }

                //Ask user Part A questions
                System.out.println("\nPart A:\n");
                for (int i = 1; i <= 6; i++) { //repeats 6 times since there are 6 questions per part
                    if (pass) {
                        //randomly gets a question from Part A question bank
                        int randNum = (int) (Math.random()*sectionA_questions_copy.size());
                        System.out.println(sectionA_questions_copy.get(randNum));

                        //gets user's answer & gives feedback
                        System.out.println("Enter your answer (1-4):");
                        int answer = sc.nextInt();
                        //handling invalid input
                        while (!(1 <= answer && answer <= 4)) {
                            System.out.println("Invalid input. Enter 1, 2, 3 or 4 according to the answer option you think is correct:");
                            answer = sc.nextInt();
                        }
                        if (String.valueOf(answer).equals(sectionA_answers_copy.get(randNum))) {
                            System.out.println("Your answer is correct.");
                        } else {
                            partAWrongAnswers++;
                            totalWrongAnswers++;
                            System.out.println("Your answer is incorrect. The correct answer is "+sectionA_answers_copy.get(randNum));

                            //for each part, tester must answer at least 4 questions correctly -> stops test when this becomes impossible
                            //no need to care about 75% passing requirement yet since user will fail 1st requirement first
                            if (partAWrongAnswers > 2) {
                                System.out.println("You won't be able to correctly answer 4 questions in this section. You won't pass. The test has ended.");
                                pass = false;

                            }
                        }
                        //remove question from copy of question list to not present duplicate questions
                        sectionA_questions_copy.remove(randNum);
                        sectionA_answers_copy.remove(randNum);
                    }
                }

                //make copy of Part B questions & answers
                ArrayList<String> sectionB_questions_copy = new ArrayList<>();
                for (String question : sectionB_questions) {
                    sectionB_questions_copy.add(question);
                }
                ArrayList<String> sectionB_answers_copy = new ArrayList<>();
                for (String answer : sectionB_answers) {
                    sectionB_answers_copy.add(answer);
                }
                if (pass) {
                    //asks user Part B questions
                    System.out.println("\nPart B:\n");
                    for (int i = 1; i <= 6; i++) { //repeats 6 times since there are 6 questions per part
                        if (pass) {
                            //randomly gets a question from Part A question bank//randomly gets a question from Part A question bank
                            int randNum = (int) (Math.random() * sectionB_questions_copy.size());
                            System.out.println(sectionB_questions_copy.get(randNum));

                            //gets user's answer & gives feedback
                            System.out.println("Enter your answer (1-4):");
                            int answer = sc.nextInt();
                            //handling invalid input
                            while (!(1 <= answer && answer <= 4)) {
                                System.out.println("Invalid input. Enter 1, 2, 3 or 4 according to the answer option you think is correct:");
                                answer = sc.nextInt();
                            }
                            if (String.valueOf(answer).equals(sectionB_answers_copy.get(randNum))) {
                                System.out.println("Your answer is correct.");
                            } else {
                                partBWrongAnswers++;
                                totalWrongAnswers++;
                                System.out.println("Your answer is incorrect. The correct answer is " + sectionB_answers_copy.get(randNum));

                                //for each part, tester must answer at least 4 questions correctly -> stops test when this becomes impossible
                                if (partBWrongAnswers > 2) {
                                    System.out.println("You won't be able to correctly answer 4 questions in this section. You won't pass. The test has ended.");
                                    pass = false;
                                } else if (totalWrongAnswers > 3) {
                                    //in total, tester cannot answer more than 3 questions incorrectly (75% of quiz must be correct) -> stops test when this becomes impossible
                                    System.out.println("You won't be able to correctly answer 75% of the test. You won't pass. The test has ended.");
                                    pass = false;
                                }
                            }
                            //remove question from copy of question list to not present duplicate questions
                            sectionB_questions_copy.remove(randNum);
                            sectionB_answers_copy.remove(randNum);
                        }
                    }
                }
                //Calculates & displays the score in each section, final score and failing/passing at the end
                System.out.println("You finished the test!");
                int partACorrectAnswers = 6-partAWrongAnswers;
                int partAScore = (int) Math.round(partACorrectAnswers/6.0*100.0);
                int partBCorrectAnswers = 6-partBWrongAnswers;
                int partBScore = (int) Math.round(partBCorrectAnswers/6.0*100.0);
                int totalScore = (int) Math.round((partACorrectAnswers+partBCorrectAnswers)/12.0*100.0);
                System.out.println("Part A Score: "+partACorrectAnswers+"/6 "+partAScore+"%");
                System.out.println("Part B Score: "+partBCorrectAnswers+"/6 "+partBScore+"%");
                System.out.println("Final Score: "+(partACorrectAnswers+partBCorrectAnswers)+"/12 "+totalScore+"%");
                if (totalScore < 75 || !pass) {
                    System.out.println("YOU FAILED");
                } else {
                    System.out.println("YOU PASSED");
                }

            } if (testerOrAdmin.equals("2")) { //if user logins as admin
                //admin's correct username & password
                String username = "linda.judy";
                String password = "fam98";

                //asks for username & password until correct
                System.out.println("Enter username:");
                String usernameInput = sc.nextLine();
                while (!usernameInput.equals(username)) {
                    System.out.println("Incorrect username! Try again:");
                    usernameInput = sc.nextLine();
                }
                System.out.println("Enter password:");
                String passwordInput = sc.nextLine();
                while (!passwordInput.equals(password)) {
                    System.out.println("Incorrect password! Try again:");
                    passwordInput = sc.nextLine();
                }

                //while loop lets admin repeatedly add/remove questions
                while (true) {
                    //display question banks to admin
                    System.out.println("Here is the question bank for Part A of the G1 Test:");
                    for (int i = 0; i < sectionA_questions.size(); i++) {
                        System.out.println("Question " + (i + 1) + ": " + sectionA_questions.get(i));
                        System.out.println("Answer: " + sectionA_answers.get(i)+"\n");
                    }
                    System.out.println("Here is the question bank for Part B of the G1 Test:");
                    for (int i = 0; i < sectionB_questions.size(); i++) {
                        System.out.println("Question " + (i + 1) + ": " + sectionB_questions.get(i));
                        System.out.println("Answer: " + sectionB_answers.get(i)+"\n");
                    }

                    //asking user what they want to do
                    System.out.println("Do you want to add/remove a question? (yes/no)");
                    String continueChange = sc.nextLine().toLowerCase();
                    //handling invalid input
                    while (!(continueChange.equals("yes")||continueChange.equals("no"))) {
                        System.out.println("Invalid input. Enter yes/no according to if you want to add another question:");
                        continueChange = sc.nextLine().toLowerCase();
                    }
                    if (continueChange.equals("no")) {
                        break;
                    }

                    //admin menu
                    System.out.println("Choose an option:\n1. Add a question\n2. Remove a question\nEnter the corresponding number(1 or 2):");
                    String adminChoice = sc.nextLine();
                    //handling invalid input
                    while (!(adminChoice.equals("1") || adminChoice.equals("2"))) {
                        System.out.println("Invalid input. Enter 1 or 2 according to your choice: ");
                        adminChoice = sc.nextLine();
                    }

                    //Asking admin if they want to change Part A or Part B of the test
                    System.out.println("Which part do you want to add/remove a question? (A or B)");
                    String partToAddQuestion = sc.nextLine().toUpperCase();
                    //handling invalid input
                    while (!(partToAddQuestion.equals("A") || partToAddQuestion.equals("B"))) {
                        System.out.println("Invalid input. Enter A or B according to which part of the test you want to add the question to:");
                        partToAddQuestion = sc.nextLine().toUpperCase();
                    }

                    if (adminChoice.equals("1")) { //if admin chooses to add a question
                        //gets new question from user
                        String newQuestion = "";
                        System.out.println("Enter the question to add:");
                        newQuestion += sc.nextLine();
                        for (int i = 1; i < 5; i++) {
                            System.out.println("Enter the answer option #" + i + " (the question is multiple choice):");
                            newQuestion += "\n" + i + ". " + sc.nextLine();
                        }
                        System.out.println("What is the correct answer? Option 1, 2, 3 or 4? (Enter corresponding number only)");
                        String newAnswer = sc.nextLine();
                        //handling invalid input
                        while (!(newAnswer.equals("1") || newAnswer.equals("2") || newAnswer.equals("3") || newAnswer.equals("4"))) {
                            System.out.println("Invalid input. Enter 1, 2, 3 or 4 according to the correct answer option:");
                            newAnswer = sc.nextLine();
                        }
                        if (partToAddQuestion.equals("A")) {
                            sectionA_questions.add(newQuestion);
                            sectionA_answers.add(newAnswer);
                        } else {
                            sectionB_questions.add(newQuestion);
                            sectionB_answers.add(newAnswer);
                        }
                        System.out.println("Question successfully added!");
                    } else { //if admin chooses to remove a question
                        System.out.println("Which question from Part " + partToAddQuestion + " do you want to remove? Enter the question NUMBER:");
                        int questionToRemove = Integer.parseInt(sc.nextLine());
                        if (partToAddQuestion.equals("A")) {
                            //handling invalid input
                            while (!(1 <= questionToRemove && questionToRemove <= sectionA_questions.size())) {
                                System.out.println("There is no question with that number. Enter the question NUMBER of the question you wish to remove:");
                                questionToRemove = Integer.parseInt(sc.nextLine());
                            }
                            sectionA_questions.remove(questionToRemove - 1);
                            sectionA_answers.remove(questionToRemove - 1);
                        } else {
                            //handling invalid input
                            while (!(1 <= questionToRemove && questionToRemove <= sectionB_questions.size())) {
                                System.out.println("There is no question with that number. Enter the question NUMBER of the question you wish to remove:");
                                questionToRemove = Integer.parseInt(sc.nextLine());
                            }
                            sectionB_questions.remove(questionToRemove - 1);
                            sectionB_answers.remove(questionToRemove - 1);
                        }
                        System.out.println("Question successfully removed!");
                    }
                }
            }
        }
        sc.close();
    }
}