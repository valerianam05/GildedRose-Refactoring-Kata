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

    protected final void increaseQuality(Item item) {
        if (item.quality < MAX_QUALITY) {
            item.quality++;
        }
    }

    protected final void decreaseQuality(Item item) {
        if (item.quality > 0) {
            item.quality--;
        }
    }
}
