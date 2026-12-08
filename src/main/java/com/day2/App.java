package com.day2;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args ) {

        IO.println("------WELCOME TO CHATBOT");
        IO.println("Start onversation with Chatbot....");
        IO.println(
        """
              press any time 'quite' to exit
                """);
        IO.println("");

        while (true) {
            String readln = IO.readln("YOU:");
            if (readln.trim().equalsIgnoreCase("quite")) {
                IO.println("Exiting Chatbot");
                IO.println("Thank You for Using Chatbot!");
                break;
            }
            IO.println("Chatbot:" + readln);

            String response = ChatHelper.getResponse(readln);
            IO.println("Chatbot:" + response);
            IO.println();
        }

    }
}
