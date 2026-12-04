package com.gildedrose;

class DegradingItemUpdater extends BaseItemUpdater {

    @Override
    protected void updateQuality(Item item) {
        decreaseQuality(item);
    }

    @Override
    protected void updateQualityAfterSellDate(Item item) {
        decreaseQuality(item);
    }
}
