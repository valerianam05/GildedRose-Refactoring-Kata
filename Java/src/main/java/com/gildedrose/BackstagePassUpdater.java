package com.gildedrose;

class BackstagePassUpdater extends BaseItemUpdater {

    @Override
    protected void updateQuality(Item item) {
        increaseQuality(item);

        if (item.sellIn < 11) {
            increaseQuality(item);
        }

        if (item.sellIn < 6) {
            increaseQuality(item);
        }
    }

    @Override
    protected void updateQualityAfterSellDate(Item item) {
        item.quality = 0;
    }
}
