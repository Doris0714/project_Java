package client;

import java.net.*;
import java.io.*;

public class ClientConnection extends Thread{

    Socket socket;

    BufferedReader in;

    PrintWriter out;

    public ClientConnection(){

        try{

            socket = new Socket("localhost",9999);

            in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            out = new PrintWriter(socket.getOutputStream(),true);

        }catch(Exception e){

            e.printStackTrace();

        }

    }

    public void run(){

        try{

            while(true){

                String msg = in.readLine();

                if(msg.equals("START")){

                    new GameFrame().setVisible(true);

                }

            }

        }catch(Exception e){

            e.printStackTrace();

        }

    }

}