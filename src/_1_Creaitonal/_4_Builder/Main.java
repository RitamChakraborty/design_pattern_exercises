package _1_Creaitonal._4_Builder;

import java.util.StringJoiner;

enum MainCourse {
    VEG_BURGER("Veg Burger"),
    PANEER_WRAP("Paneer Wrap");

    private final String name;

    MainCourse(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "\tMain Course: %s".formatted(name);
    }
}

enum Side {
    FRIES("Fries");

    private final String name;

    Side(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Side: %s".formatted(name);
    }
}

enum Drink {
    COLD_DRINK("Cold Drink"),
    COLD_COFFEE("Cold Coffee");

    private final String name;

    Drink(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Drink: %s".formatted(name);
    }
}

class MealOrderBuilder {
    private MainCourse mainCourse;
    private Side side;
    private Drink drink;
    private boolean extraCheese;

    public void setMainCourse(MainCourse mainCourse) {
        this.mainCourse = mainCourse;
    }

    public void setSide(Side side) {
        this.side = side;
    }

    public void setDrink(Drink drink) {
        this.drink = drink;
    }

    public void setExtraCheese(boolean extraCheese) {
        this.extraCheese = extraCheese;
    }

    public static MealOrderBuilder builder() {
        return new MealOrderBuilder();
    }

    public MealOrderBuilder mainCourse(MainCourse mainCourse) {
        setMainCourse(mainCourse);
        return this;
    }

    public MealOrderBuilder side(Side side) {
        setSide(side);
        return this;
    }

    public MealOrderBuilder drink(Drink drink) {
        setDrink(drink);
        return this;
    }

    public MealOrderBuilder extraCheese(boolean addExtraCheese) {
        setExtraCheese(addExtraCheese);
        return this;
    }

    public MealOrder build() {
        validateMainCourse();
        return new MealOrder(mainCourse, side, drink, extraCheese);
    }

    private void validateMainCourse() {
        if (mainCourse == null) throw new IllegalArgumentException("Main Course is required");
    }
}

class MealOrder {
    private final MainCourse mainCourse;
    private final Side side;
    private final Drink drink;
    private final boolean extraCheese;

    MealOrder(MainCourse mainCourse, Side side, Drink drink, boolean extraCheese) {
        this.mainCourse = mainCourse;
        this.side = side;
        this.drink = drink;
        this.extraCheese = extraCheese;
    }

    @Override
    public String toString() {
        StringJoiner stringJoiner = new StringJoiner(",\n\t", "Order:\n", "\n------------------------");

        if (mainCourse != null) stringJoiner.add(mainCourse.toString());
        if (side != null) stringJoiner.add(side.toString());
        if (drink != null) stringJoiner.add(drink.toString());
        if (extraCheese) stringJoiner.add("Note: Add extra cheese");

        return stringJoiner.toString();
    }
}

public class Main {
    static void main() {
        MealOrder mealOrder = MealOrderBuilder
                .builder()
                .mainCourse(MainCourse.VEG_BURGER)
                .side(Side.FRIES)
                .drink(Drink.COLD_COFFEE)
                .extraCheese(true)
                .build();
        IO.println(mealOrder);
    }
}
