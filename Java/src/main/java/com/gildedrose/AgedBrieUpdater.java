package com.gildedrose;

class AgedBrieUpdater extends BaseItemUpdater {

    @Override
    protected void updateQuality(Item item) {
        increaseQuality(item);
    }

    @Override
    protected void updateQualityAfterSellDate(Item item) {
        increaseQuality(item);
    }
}
