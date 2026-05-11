package com.skills4it.blackjack.enums;

public enum BettingOption {
    SMALL (100),
    MEDIUM(250),
    LARGE(500),
    ALL_IN(1000);
    private final int amount;
        BettingOption(int amount){
            this.amount=amount;
        }
        public int getAmount(){
            return amount;
        }


}
