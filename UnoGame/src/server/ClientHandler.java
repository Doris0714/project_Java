package server;

import java.net.*;
import java.io.*;

public class ClientHandler extends Thread{

    Socket socket;

    BufferedReader in;

    PrintWriter out;

    public ClientHandler(Socket socket){

        this.socket = socket;

        try{

            in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            out = new PrintWriter(socket.getOutputStream(),true);

        }catch(Exception e){
            e.printStackTrace();
        }

    }

    public void send(String msg){
        out.println(msg);
    }

    public void run(){

        try{

            while(true){

                String msg = in.readLine();

                System.out.println(msg);

            }

        }catch(Exception e){

            e.printStackTrace();

        }

    }

}