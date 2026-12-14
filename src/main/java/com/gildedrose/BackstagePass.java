package com.gildedrose;


public class BackstagePass extends ShelfItem {
    BackstagePass(Item item) { super(item); }
    private int backstagePassIncrease(int daysToConcert) {
        if (daysToConcert <= BACKSTAGE_TRIPLE_INCREASE_DAYS) {
            return 3;
        }
        if (daysToConcert <= BACKSTAGE_DOUBLE_INCREASE_DAYS) {
            return 2;
        }
        return 1;
    }
    private void updateBackstagePass(Item item) {
        if (hasPassedSellByDate()) {
            item.quality = MIN_QUALITY;
            return;
        }
        increaseQuality(backstagePassIncrease(item.sellIn));
    }
    @Override
    protected void updateQuality() {
        updateBackstagePass(item);
    }

    
}
