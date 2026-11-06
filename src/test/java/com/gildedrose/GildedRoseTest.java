package com.gildedrose;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class GildedRoseTest {

    private Item updateOnce(String name, int sellIn, int quality) {
        Item item = new Item(name, sellIn, quality);
        GildedRose app = new GildedRose(new Item[] { item });
        app.updateQuality();
        return item;
    }

    @Test
    void givenNormalItem_whenUpdate_thenSellInAndQualityDecrease() {
        Item item = updateOnce("Elixir of the Mongoose", 5, 7);
        assertThat(item.sellIn).isEqualTo(4);
        // absichtlich falsch: Was liefert der Code wirklich?
        assertThat(item.quality).isEqualTo(-999);
    }
}
