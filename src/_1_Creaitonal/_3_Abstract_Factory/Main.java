package _1_Creaitonal._3_Abstract_Factory;

interface Component {
    String draw();
}

abstract class Button implements Component {
}

abstract class Checkbox implements Component {
}

class LightButton extends Button {
    @Override
    public String draw() {
        return "Drawing Light Button";
    }
}

class DarkButton extends Button {
    @Override
    public String draw() {
        return "Drawing Dark Button";
    }
}

class LightCheckbox extends Checkbox {
    @Override
    public String draw() {
        return "Drawing Light Checkbox";
    }
}

class DarkCheckBox extends Checkbox {
    @Override
    public String draw() {
        return "Drawing Dark CheckBox";
    }
}

abstract class ThemeFactory {
    abstract Button getButton();

    abstract Checkbox getCheckBox();

    public void buildLayout() {
        String drawButton = getButton().draw();
        String drawCheckbox = getCheckBox().draw();

        String layout = """
                %s
                %s
                """.formatted(drawButton, drawCheckbox);

        IO.println(layout);
    }
}

class LightThemeFactory extends ThemeFactory {
    @Override
    Button getButton() {
        return new LightButton();
    }

    @Override
    Checkbox getCheckBox() {
        return new LightCheckbox();
    }
}

class DarkThemeFactory extends ThemeFactory {
    @Override
    Button getButton() {
        return new DarkButton();
    }

    @Override
    Checkbox getCheckBox() {
        return new DarkCheckBox();
    }
}

public class Main {
    static void main() {
        ThemeFactory themeFactory = new DarkThemeFactory();
        themeFactory.buildLayout();
    }
}
