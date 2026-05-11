package com.skills4it.blackjack.model;

import com.skills4it.blackjack.enums.PlayRank;

public class Player {
    private final String name;
    private final Hand hand;
    private PlayRank rank;
    private int chips;
    private int currentBet;
    public Player(String name) {
        if (name == null || name.isBlank()) {
            this.name = "Unknown Player";
        } else {
            this.name = name.trim();
        }

        this.hand = new Hand();
        this.rank= PlayRank.SILVER;
        this.chips = 1000;
        this.currentBet = 0;
    }

    public String getName() {
        return name;
    }

    public Hand getHand() {
        return hand;
    }

    public void receiveCard(Card card) {
        hand.deal(card);
    }

    public int getScore() {
        return hand.getValue();
    }

    public boolean isBust() {
        return hand.isBust();
    }

    public PlayRank getRank() {
        return rank;
    }

    public void setRank(PlayRank rank) {
        this.rank = rank;
    }

    public int getChips() {
        return chips;
    }

    public int getCurrentBet() {
        return currentBet;
    }

    @Override
    public String toString() {
        return name + " - " + hand.display();
    }
}

