
package com.zen.client.modules;

public class StorageESP extends Module {

    public boolean chests = true;
    public boolean trappedChests = true;
    public boolean barrels = true;
    public boolean hoppers = true;
    public boolean shulkerBoxes = true;
    public boolean spawners = true;
    public boolean furnaces = true;
    public boolean otherStorage = true;

    public StorageESP() {
        super("Storage ESP", Category.RENDER);
    }

    public void toggleChests() {
        chests = !chests;
    }

    public void toggleBarrels() {
        barrels = !barrels;
    }

    public void toggleHoppers() {
        hoppers = !hoppers;
    }

    public void toggleSpawners() {
        spawners = !spawners;
    }
}

