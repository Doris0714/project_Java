package server;

import java.net.*;
import java.util.*;

public class GameServer {

    public static List<ClientHandler> players = new ArrayList<>();

    public static void main(String[] args){

        try{

            ServerSocket server = new ServerSocket(9999);

            System.out.println("UNO SERVER STARTED");

            while(true){

                Socket socket = server.accept();

                ClientHandler client = new ClientHandler(socket);

                players.add(client);

                client.start();

                if(players.size()==4){

                    startGame();

                }

            }

        }catch(Exception e){

            e.printStackTrace();

        }

    }

    public static void startGame(){

        for(ClientHandler c : players){

            c.send("START");

        }

    }

}