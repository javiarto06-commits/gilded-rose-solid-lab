package com.gildedrose;

public abstract class ShelfItem {
    protected static final int MIN_QUALITY = 0;
    private static final int MAX_QUALITY = 50;
    protected  static final int BACKSTAGE_DOUBLE_INCREASE_DAYS = 10;
    protected static final int BACKSTAGE_TRIPLE_INCREASE_DAYS = 5;
    protected final Item item; // the goblin's Item, untouched, inside
    protected  static final String AGED_BRIE = "Aged Brie";
    protected  static final String BACKSTAGE_PASS = "Backstage passes to a TAFKAL80ETC concert";
    protected  static final String SULFURAS = "Sulfuras, Hand of Ragnaros";
    protected  static final String CONJURED = "Conjured Mana Cake";
    ShelfItem(Item item) { this.item = item; }
    void endOfDay() {
    updateQuality();
    item.sellIn = item.sellIn - 1;
    }
    protected abstract void updateQuality();
    
    protected  boolean hasPassedSellByDate() {
        return item.sellIn <= 0;
    }

    protected void increaseQuality(int amount) {
        item.quality = Math.min(MAX_QUALITY, item.quality + amount);
    }

    protected  void decreaseQuality(int amount) {
        item.quality = Math.max(MIN_QUALITY, item.quality - amount);
    }
}

