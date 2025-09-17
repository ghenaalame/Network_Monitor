package org.example.client;

import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Client {
    private static final String SERVER_IP ="127.0.0.1";//local host
    private static final int SERVER_PORT = 5000;

    public static void main(String[] args){
        try(Socket socket = new Socket(SERVER_IP,SERVER_PORT);
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(),true);
            Scanner scanner= new Scanner(System.in)){

            System.out.println("Connected to server . Type your messsage:");

            //thread to listen for server responses
            new Thread(()->{
                try {
                    String response ;
                    while((response=in.readLine())!= null){
                        System.out.println("Server: " + response);
                    }
                }catch (IOException e){
                    System.out.println("Connection closed.");
                }
            }).start();

            //Main thread :send message
            while(true){
                String msg = scanner.nextLine();
                out.println(msg);
            }
        }catch (IOException e){
            e.printStackTrace();
        }
    }
}
