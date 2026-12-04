package com.gildedrose;

class DegradingItemUpdater extends BaseItemUpdater {
    private final int degradationRate;

    DegradingItemUpdater() {
        this(1);
    }

    DegradingItemUpdater(int degradationRate) {
        this.degradationRate = degradationRate;
    }

    @Override
    protected void updateQuality(Item item) {
        decreaseQuality(item, degradationRate);
    }

    @Override
    protected void updateQualityAfterSellDate(Item item) {
        decreaseQuality(item, degradationRate);
    }
}
