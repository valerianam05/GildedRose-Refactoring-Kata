package com.gildedrose;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

class ItemUpdaterFactory {
    private static final String AGED_BRIE = "Aged Brie";
    private static final String BACKSTAGE_PASSES = "Backstage passes to a TAFKAL80ETC concert";
    private static final String SULFURAS = "Sulfuras, Hand of Ragnaros";
    private static final String CONJURED_PREFIX = "Conjured";

    private final ItemUpdater defaultUpdater = new DegradingItemUpdater();
    private final ItemUpdater conjuredUpdater = new DegradingItemUpdater(2);
    private final Map<String, ItemUpdater> updatersByName = createUpdaters();

    ItemUpdater updaterFor(Item item) {
        Objects.requireNonNull(item, "item");
        Objects.requireNonNull(item.name, "item name");

        ItemUpdater updater = updatersByName.get(item.name);
        if (updater != null) {
            return updater;
        }

        return item.name.startsWith(CONJURED_PREFIX) ? conjuredUpdater : defaultUpdater;
    }

    private Map<String, ItemUpdater> createUpdaters() {
        Map<String, ItemUpdater> updaters = new HashMap<>();
        updaters.put(AGED_BRIE, new AgedBrieUpdater());
        updaters.put(BACKSTAGE_PASSES, new BackstagePassUpdater());
        updaters.put(SULFURAS, new SulfurasUpdater());
        return updaters;
    }
}
