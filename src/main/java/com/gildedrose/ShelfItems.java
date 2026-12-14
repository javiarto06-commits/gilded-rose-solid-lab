package com.gildedrose;

class ShelfItems {
    static ShelfItem of(Item item) { // static: called on the class, ShelfItems.of(item)
    if (item.name.equals("Aged Brie")) return new AgedBrie(item);
    if (item.name.equals("Backstage passes to a TAFKAL80ETC concert")) return new BackstagePass(item);
    if (item.name.startsWith("Conjured")) return new ConjuredItem(item);
    if (item.name.equals("Sulfuras, Hand of Ragnaros")) return new LegendaryItem(item);
    return new NormalItem(item);
    }
}
