package com.disney.commerce.hkdlcommercelib.repos.database;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/repos/database/HKDLCommerceDatabase_AutoMigration_2_3_Impl;", "Lb9/b;", "<init>", "()V", "Lj9/b;", "connection", C4Constants.LogDomain.DEFAULT, "migrate", "(Lj9/b;)V", "Lb9/a;", "callback", "Lb9/a;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class HKDLCommerceDatabase_AutoMigration_2_3_Impl extends b9.b {
    public static final int $stable = 8;
    private final b9.a callback;

    public HKDLCommerceDatabase_AutoMigration_2_3_Impl() {
        super(2, 3);
        this.callback = new HKDLCommerceDatabase.QuantityMigration();
    }

    public void migrate(j9.b connection) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        j9.a.a(connection, "CREATE TABLE IF NOT EXISTS `item_option_group_entity` (`item_option_group_entity_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `basket_item_entity_id` INTEGER NOT NULL, `parent_item_id` TEXT NOT NULL, `parent_item_option_group_id` TEXT NOT NULL, FOREIGN KEY(`basket_item_entity_id`) REFERENCES `BasketItemEntity`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        j9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_item_option_group_entity_basket_item_entity_id` ON `item_option_group_entity` (`basket_item_entity_id`)");
        j9.a.a(connection, "CREATE TABLE IF NOT EXISTS `item_option_entity` (`item_option_entity_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `item_option_group_entity_id` INTEGER NOT NULL, `item_option_id` TEXT NOT NULL, FOREIGN KEY(`item_option_group_entity_id`) REFERENCES `item_option_group_entity`(`item_option_group_entity_id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        j9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_item_option_entity_item_option_group_entity_id` ON `item_option_entity` (`item_option_group_entity_id`)");
        j9.a.a(connection, "CREATE TABLE IF NOT EXISTS `_new_BasketItemEntity` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `productId` TEXT NOT NULL, `quantity` INTEGER NOT NULL, `poi` TEXT NOT NULL, `eventID` INTEGER NOT NULL, `showtime` INTEGER, `isAvailable` INTEGER NOT NULL, `listingsId` TEXT NOT NULL DEFAULT '')");
        j9.a.a(connection, "INSERT INTO `_new_BasketItemEntity` (`id`,`productId`,`quantity`,`poi`,`eventID`,`showtime`,`isAvailable`,`listingsId`) SELECT `id`,`productId`,`quantity`,`poi`,`eventID`,`showtime`,`isAvailable`,`listingsId` FROM `BasketItemEntity`");
        j9.a.a(connection, "DROP TABLE `BasketItemEntity`");
        j9.a.a(connection, "ALTER TABLE `_new_BasketItemEntity` RENAME TO `BasketItemEntity`");
        j9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_BasketItemEntity_listingsId_productId` ON `BasketItemEntity` (`listingsId`, `productId`)");
        this.callback.onPostMigrate(connection);
    }
}
