
package com.bubble.client.module;

public enum Category {

    COMBAT("Combat"),
    HUD("HUD"),
    RENDER("Render"),
    PLAYER("Player"),
    PERFORMANCE("Performance"),
    MISC("Misc");

    private final String name;

    Category(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
