package com.driver;

public class Pizza {

    private int price;
    private Boolean isVeg;
    private String bill = "";

    private boolean extraCheeseAdded = false;
    private boolean extraToppingAdded = false;
    private boolean takeAwayAdded = false;

    private final int extraCheesePrice = 80;
    private final int vegToppingsPrice = 70;
    private final int nonVegToppingsPrice = 120;
    private final int takeawayPrice = 20;

    public Pizza(Boolean isVeg) {
        this.isVeg = isVeg;
        if (isVeg) {
            this.price = 300;
        } else {
            this.price = 400;
        }
        bill = "Base Price Of The Pizza: " + this.price + "\n";
    }

    public int getPrice() {
        return this.price;
    }

    public void addExtraCheese() {
        if (!extraCheeseAdded) {
            price += extraCheesePrice;
            extraCheeseAdded = true;
        }
    }

    public void addExtraToppings() {
        if (!extraToppingAdded) {
            if (isVeg) {
                price += vegToppingsPrice;
            } else {
                price += nonVegToppingsPrice;
            }
            extraToppingAdded = true;
        }
    }

    public void addTakeaway() {
        if (!takeAwayAdded) {
            price += takeawayPrice;
            takeAwayAdded = true;
        }
    }

    public String getBill() {
        if (extraCheeseAdded) {
            bill += "Extra cheese Added: 80\n";
        }
        if (extraToppingAdded) {
            if (isVeg) {
                bill += "Extra Toppings Added: 70\n";
            } else {
                bill += "Extra Topping Added: 120\n";
            }
        }
        if (takeAwayAdded) {
            bill += "PaperBag Added: 20\n";
        }
        bill += "Total Price: " + price;
        return this.bill;
    }
}
