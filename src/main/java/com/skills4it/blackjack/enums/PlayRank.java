package com.skills4it.blackjack.enums;

public enum PlayRank {
        GOLD("Gold"),
        SILVER("Silver"),
        BRONZE("Bronze");
        private final String displayName;


        PlayRank(String displayName){
            this.displayName=displayName;
        }

        public String getDisplayName(){
            return displayName;
        }
    }

