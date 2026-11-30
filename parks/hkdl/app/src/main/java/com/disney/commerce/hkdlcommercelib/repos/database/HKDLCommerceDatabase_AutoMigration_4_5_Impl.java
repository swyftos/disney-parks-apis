package com.disney.commerce.hkdlcommercelib.repos.database;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/repos/database/HKDLCommerceDatabase_AutoMigration_4_5_Impl;", "Lb9/b;", "<init>", "()V", "Lj9/b;", "connection", C4Constants.LogDomain.DEFAULT, "migrate", "(Lj9/b;)V", "Lb9/a;", "callback", "Lb9/a;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class HKDLCommerceDatabase_AutoMigration_4_5_Impl extends b9.b {
    public static final int $stable = 8;
    private final b9.a callback;

    public HKDLCommerceDatabase_AutoMigration_4_5_Impl() {
        super(4, 5);
        this.callback = new HKDLCommerceDatabase.QuantityMigrationV2();
    }

    public void migrate(j9.b connection) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        j9.a.a(connection, "CREATE TABLE IF NOT EXISTS `_new_BasketItemEntity` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `productId` TEXT NOT NULL, `quantity` INTEGER NOT NULL, `poi` TEXT NOT NULL, `eventID` INTEGER NOT NULL, `showtime` INTEGER, `isAvailable` INTEGER NOT NULL, `listingsId` TEXT NOT NULL DEFAULT '', `isMarkAsDeleted` INTEGER NOT NULL DEFAULT 0, `isReady` INTEGER NOT NULL DEFAULT 0, `referenceId` TEXT)");
        j9.a.a(connection, "INSERT INTO `_new_BasketItemEntity` (`id`,`productId`,`quantity`,`poi`,`eventID`,`showtime`,`isAvailable`,`listingsId`,`isMarkAsDeleted`,`isReady`) SELECT `id`,`productId`,`quantity`,`poi`,`eventID`,`showtime`,`isAvailable`,`listingsId`,`isMarkAsDeleted`,`isReady` FROM `BasketItemEntity`");
        j9.a.a(connection, "DROP TABLE `BasketItemEntity`");
        j9.a.a(connection, "ALTER TABLE `_new_BasketItemEntity` RENAME TO `BasketItemEntity`");
        j9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_BasketItemEntity_listingsId_productId_isMarkAsDeleted` ON `BasketItemEntity` (`listingsId`, `productId`, `isMarkAsDeleted`)");
        j9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_BasketItemEntity_listingsId_isAvailable` ON `BasketItemEntity` (`listingsId`, `isAvailable`)");
        j9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_BasketItemEntity_listingsId_isReady` ON `BasketItemEntity` (`listingsId`, `isReady`)");
        j9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_BasketItemEntity_listingsId_isMarkAsDeleted` ON `BasketItemEntity` (`listingsId`, `isMarkAsDeleted`)");
        j9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_BasketItemEntity_isMarkAsDeleted` ON `BasketItemEntity` (`isMarkAsDeleted`)");
        j9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_BasketItemEntity_referenceId` ON `BasketItemEntity` (`referenceId`)");
        j9.a.a(connection, "CREATE TABLE IF NOT EXISTS `_new_item_option_group_entity` (`item_option_group_entity_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `basket_item_entity_id` INTEGER NOT NULL, `parent_item_id` TEXT NOT NULL, `parent_item_option_group_id` TEXT NOT NULL, `parent_item_option_entity_id` INTEGER, FOREIGN KEY(`basket_item_entity_id`) REFERENCES `BasketItemEntity`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        j9.a.a(connection, "INSERT INTO `_new_item_option_group_entity` (`item_option_group_entity_id`,`basket_item_entity_id`,`parent_item_id`,`parent_item_option_group_id`) SELECT `item_option_group_entity_id`,`basket_item_entity_id`,`parent_item_id`,`parent_item_option_group_id` FROM `item_option_group_entity`");
        j9.a.a(connection, "DROP TABLE `item_option_group_entity`");
        j9.a.a(connection, "ALTER TABLE `_new_item_option_group_entity` RENAME TO `item_option_group_entity`");
        j9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_item_option_group_entity_basket_item_entity_id` ON `item_option_group_entity` (`basket_item_entity_id`)");
        j9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_item_option_group_entity_parent_item_option_entity_id` ON `item_option_group_entity` (`parent_item_option_entity_id`)");
        f9.c.c(connection, "item_option_group_entity");
        this.callback.onPostMigrate(connection);
    }
}
