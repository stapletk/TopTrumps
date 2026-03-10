public class Player {
    //array of card objects as an attribute
    private String name;
    private Card[] cardDeck;
    private int currentCardIndex;

    //constructor matching the expectation of its use in the TopTrumps Class.
    public Player(String name, int sizeOfDeck) 
    {
        this.name = name;
        this.cardDeck = new Card[sizeOfDeck];
        this.currentCardIndex = 0;
    }

    //addCard Method --> takes a single (Card) only paramter.
          //should be added to the first available non-null slot in the array.
    public void addCard(Card card) 
    {
        for (int i = 0; i<cardDeck.length; i++) {
            if (cardDeck[i] == null) {
                cardDeck[i] = card;
                return;
            } 
        }
        System.out.println("Deck is full!"); //cant add card as deck is full 
    }

    //removeCard Method --> Single Card parameter.
        //  if present in the array, remove card from array and replaced by a null value.
    public void removeCard(Card card)
    {
        for (int i=0; i<cardDeck.length; i++) {
            if (cardDeck[i] == card) {
                cardDeck[i] = null;
                return; //added card so return back 
            }  
        }
        System.out.println("Card not in deck!"); //card doesn't exist so cant remove
    }

    //Accessor methods:
    //getCardCount --> returns the number of non-null cards in the array.
    public int getCardCount() 
    {
        int nonNullCount = 0; //counter for amount of actual cards in the deck

        for (int i=0; i<cardDeck.length; i++) {
            if (cardDeck[i] != null) {
                nonNullCount++; //increment asa real card exists
            }
        }
        return nonNullCount; //return this count
    }

    //getPlayerName --> returns the name of the player.
    public String getPlayerName() {return name; }

    //nextCard Method --> NO parameters, selects the next non-null card from the player's deck.
                        //if the end of the array is reached, reset index back to start.
    public Card nextCard()
    {
        if (getCardCount() == 0) {
            return null; //player has no cards remaining in their deck.
        }

        for (int i=0; i<cardDeck.length; i++) {
            currentCardIndex++;
            if (currentCardIndex >= cardDeck.length) {currentCardIndex = 0; } //reset back to 0 if end of array is reached.
            if (cardDeck[currentCardIndex] != null) {return cardDeck[currentCardIndex]; }
        }
        return null; 
    }

    //getCurrentCard Method --> NO parameters, RETURNS the Card that is currently being used by the player.
    public Card getCurrentCard() {return cardDeck[currentCardIndex]; }

    //boolean hasWon Method --> returns true if the current cards count the player has is equal to the total cards count.
                                //otherwise return false
    public boolean hasWon()
    {
        if (getCardCount() == cardDeck.length) {
            return true;
        }
        return false;
    }
}
