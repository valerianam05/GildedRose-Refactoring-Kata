package com.gildedrose;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GildedRoseTest {

    @ParameterizedTest(name = "{0}, sellIn={1}, quality={2}")
    @CsvSource({
            "'foo', 10, 20, 9, 19",
            "'foo', 0, 10, -1, 8",
            "'foo', 0, 0, -1, 0",
            "'Aged Brie', 2, 0, 1, 1",
            "'Aged Brie', 0, 0, -1, 2",
            "'Aged Brie', 2, 50, 1, 50",
            "'Backstage passes to a TAFKAL80ETC concert', 11, 20, 10, 21",
            "'Backstage passes to a TAFKAL80ETC concert', 10, 20, 9, 22",
            "'Backstage passes to a TAFKAL80ETC concert', 6, 20, 5, 22",
            "'Backstage passes to a TAFKAL80ETC concert', 5, 20, 4, 23",
            "'Backstage passes to a TAFKAL80ETC concert', 0, 20, -1, 0",
            "'Backstage passes to a TAFKAL80ETC concert', 5, 49, 4, 50",
            "'Sulfuras, Hand of Ragnaros', 0, 80, 0, 80",
            "'Sulfuras, Hand of Ragnaros', -1, 80, -1, 80",
            "'Conjured Mana Cake', 10, 10, 9, 8",
            "'Conjured Mana Cake', 0, 10, -1, 6",
            "'Conjured Mana Cake', 10, 1, 9, 0"
    })
    void updateQualityFollowsItemRules(
            String name,
            int initialSellIn,
            int initialQuality,
            int expectedSellIn,
            int expectedQuality) {
        Item[] items = { new Item(name, initialSellIn, initialQuality) };
        GildedRose app = new GildedRose(items);

        app.updateQuality();

        assertEquals(expectedSellIn, items[0].sellIn, "sellIn");
        assertEquals(expectedQuality, items[0].quality, "quality");
    }
}
