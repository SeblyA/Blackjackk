package com.skills4it.blackjack.enums;

public enum Suit {
    HEARTS("Hearts"),
    SPADES("Spadees"),
    DIAMONDS("Diamonds"),
    CLUBS("Clubs");;
    private final String displayName;
    Suit(String displayName){
        this.displayName=displayName;
    }
    public String getDisplayName(){
        return displayName;
    }
}
