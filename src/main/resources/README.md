# Blackjack - Maven Project
<img width="289" height="144" alt="Screenshot 2026-05-11 at 10 13 49 AM" src="https://github.com/user-attachments/assets/46367673-03f3-4c94-a851-baee1b124c23" />


This project is based on Module 5: Class Interactions.

It demonstrates:

* Class relationships
* Has-A relationships
* Loose coupling
* High cohesion
* ArrayList<Card>
* Object collaboration between Deck, Hand, Player, and BlackjackGame

## Project structure
<img width="491" height="525" alt="Screenshot 2026-05-11 at 10 18 24 AM" src="https://github.com/user-attachments/assets/46e7f1ec-9e72-4432-b372-9fdd84ae47d6" />



### How to run

From the project root:

mvn clean test

mvn exec:java

### OOP design

<img width="335" height="131" alt="Screenshot 2026-05-11 at 10 19 40 AM" src="https://github.com/user-attachments/assets/dfb6ae9f-c597-40ff-8bba-86fe84a0d62c" />

### Important teaching idea

The MainApp starts the application, but it does not contain the card logic.

Card knows its own suit, rank, face-up state, and point value.
Deck creates, shuffles, and deals cards.
Hand stores cards and calculates total value.
Player has a name and a hand.
BlackjackGame manages the flow of the game.

### Student extension ideas

1. Add a dealer.
2. Let players choose Hit or Stay.
3. Add betting.
5. Track wins and losses.
6. Add better Ace logic for multiple Aces.
7. Add colored console output.

## Future Improvements

    Add multiple rounds
    - After one game ends, ask if the player wants to play again
    - Reuse or reshuffle the deck