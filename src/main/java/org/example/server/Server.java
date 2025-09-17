package org.example.server;

import org.example.common.LoggerUtil;
import java.io.*;
import java.net.*;

public class Server {
    private static final int PORT = 5000;
    public static void main(String[] args){
        System.out.println("Starting server on port "+ PORT);
        try(ServerSocket serverSocket = new ServerSocket(PORT)){
            while(true){
                Socket clientSocket = serverSocket.accept();
                String clientInfo = clientSocket.getInetAddress().getHostAddress() + ":" +clientSocket.getPort();
                System.out.println("New client connected: " + clientInfo);

                new Thread(new ClientHandler(clientSocket,clientInfo)).start();
            }
        }catch (IOException e){
            e.printStackTrace();
        }
    }
}
class ClientHandler implements Runnable{
    private final Socket socket ;
    private final String clientInfo;
    public ClientHandler(Socket socket,String clientInfo){
        this.clientInfo=clientInfo;
        this.socket=socket;
    }
    public void run(){
        try(BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(),true)){

            String message ;
            while((message = in.readLine()) !=null){

                LoggerUtil.log(clientInfo,message);
                out.println("Server received: " +message);//echo back
            }
        }catch (IOException e){
            System.out.println("Client disconnected");
        }
    }
}
