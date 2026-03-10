public class Card {
    private String name;
    private Category[] categoryArray = new Category[5]; //each card 5 categories, each with name and value.

    public Card(String name, int speed, int weight, int era, int legs, int wings)
    {
        this.name = name;
        categoryArray[0] = new Category("Speed", speed);
        categoryArray[1] = new Category("Weight", weight);
        categoryArray[2] = new Category("Era", era);
        categoryArray[3] = new Category("Legs", legs);
        categoryArray[4] = new Category("Wings", wings);
    }

    public String getName() {return name; }
    
    public Category getCategory(String str) 
    {
        for (int i = 0; i < categoryArray.length; i++) {
            if (categoryArray[i] != null && str.equalsIgnoreCase(categoryArray[i].getName())) {
                return categoryArray[i];
            }
        }
        return null;
    }

    public boolean isBetterThan(Card c, String catName) 
    {
        /*
         * Return True if the card's value for the given category is higher than the equivalent Card given as a parameter.
                * int categoryNum = getCategory[catName];
                if (categoryNum > c.getCategory[catName]) {return True;}
                return False
        */
        Category thisCategory = this.getCategory(catName);
        Category opposingCategory = c.getCategory(catName);

        // checks if a miss input is entered e.g. speeeed or leg, as don't exist in category array.
        if (thisCategory == null || opposingCategory == null) {return false; }

        if (thisCategory.getValue() > opposingCategory.getValue()) {
            return true;
        }
        return false;
    }
}
