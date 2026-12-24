package com.example;

public class ItemRegistry {

    public static void main(String[] args) {

        var item1 = StoreItem.StoreItemBuilder.builder("Pretzel", 2.0)
                .setShortDescription("A tasty snack")
                .setStockAvailable(7)
                .build();

        var item2 = StoreItem.StoreItemBuilder.builder("Soup", 1.5)
                .setLongDescription("A meal that you can warm up at home. It can come in different flavours including tomato, chicken, and vegetable")
                .setPackagingType("Can")
                .build();

        addToItemRegistry(item1);
        addToItemRegistry(item2);
    }

    private static void addToItemRegistry(StoreItem storeItem) {
        System.out.println("A new item was added to the registry: \n" + storeItem);
    }

}
