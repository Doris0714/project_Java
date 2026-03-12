package model;

public class Card {

    private String color;
    private String value;

    public Card(String color, String value) {
        this.color = color;
        this.value = value;
    }

    public String getColor() {
        return color;
    }

    public String getValue() {
        return value;
    }

    public boolean canPlay(Card topCard){

        if(color.equals(topCard.color)) return true;

        if(value.equals(topCard.value)) return true;

        if(color.equals("wild")) return true;

        return false;

    }

}