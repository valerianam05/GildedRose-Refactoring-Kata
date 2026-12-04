package com.gildedrose;

abstract class BaseItemUpdater implements ItemUpdater {
    private static final int MAX_QUALITY = 50;

    @Override
    public final void update(Item item) {
        updateQuality(item);

        if (decreasesSellIn()) {
            item.sellIn--;
        }

        if (item.sellIn < 0) {
            updateQualityAfterSellDate(item);
        }
    }

    protected abstract void updateQuality(Item item);

    protected void updateQualityAfterSellDate(Item item) {
    }

    protected boolean decreasesSellIn() {
        return true;
    }

    protected final void decreaseQuality(Item item) {
        decreaseQuality(item, 1);
    }

    protected final void decreaseQuality(Item item, int amount) {
        item.quality = Math.max(0, item.quality - amount);
    }

    protected final void increaseQuality(Item item, int amount) {
        item.quality = Math.min(MAX_QUALITY, item.quality + amount);
    }

    protected final void increaseQuality(Item item) {
        increaseQuality(item, 1);
    }
}
