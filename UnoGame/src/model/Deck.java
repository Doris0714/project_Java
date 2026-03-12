package model;

import java.util.*;

public class Deck {

    private List<Card> cards = new ArrayList<>();

    String[] colors = {"red","blue","green","yellow"};

    public Deck(){

        for(String c : colors){

            for(int i=0;i<=9;i++){

                cards.add(new Card(c,String.valueOf(i)));

            }

        }

        cards.add(new Card("wild","wild"));

        Collections.shuffle(cards);

    }

    public Card draw(){

        if(cards.size()==0) return null;

        return cards.remove(0);

    }

}