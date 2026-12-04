package com.gildedrose;

class GildedRose {
    Item[] items;
    private final ItemUpdaterFactory updaterFactory = new ItemUpdaterFactory();

    public GildedRose(Item[] items) {
        this.items = items;
    }

    public void updateQuality() {
        for (Item item : items) {
            updaterFactory.updaterFor(item).update(item);
        }
    }
}
