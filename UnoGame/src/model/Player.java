package model;

import java.util.*;

public class Player {

    private String username;

    private List<Card> hand = new ArrayList<>();

    public Player(String username){
        this.username = username;
    }

    public void drawCard(Card card){
        hand.add(card);
    }

    public void removeCard(Card card){
        hand.remove(card);
    }

    public List<Card> getHand(){
        return hand;
    }

}