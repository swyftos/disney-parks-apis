package com.disney.commerce.hkdlcommercelib.repos.database;

import androidx.room.m0;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.constants.CommerceConstants;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\u0003J)\u0010\u000f\u001a\u001c\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\u000e0\fH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00120\r0\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J1\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u000e2\u001a\u0010\u0015\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00120\r\u0012\u0004\u0012\u00020\u00120\fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00190\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/repos/database/HKDLCommerceDatabase_Impl;", "Lcom/disney/commerce/hkdlcommercelib/repos/database/HKDLCommerceDatabase;", "<init>", "()V", "Landroidx/room/m0;", "createOpenDelegate", "()Landroidx/room/m0;", "Landroidx/room/r;", "createInvalidationTracker", "()Landroidx/room/r;", C4Constants.LogDomain.DEFAULT, "clearAllTables", C4Constants.LogDomain.DEFAULT, "Lkotlin/reflect/KClass;", C4Constants.LogDomain.DEFAULT, "getRequiredTypeConverterClasses", "()Ljava/util/Map;", C4Constants.LogDomain.DEFAULT, "Lb9/a;", "getRequiredAutoMigrationSpecClasses", "()Ljava/util/Set;", "autoMigrationSpecs", "Lb9/b;", "createAutoMigrations", "(Ljava/util/Map;)Ljava/util/List;", "Lcom/disney/commerce/hkdlcommercelib/repos/database/BasketDao;", "basketDao", "()Lcom/disney/commerce/hkdlcommercelib/repos/database/BasketDao;", "Lkotlin/Lazy;", "_basketDao", "Lkotlin/Lazy;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class HKDLCommerceDatabase_Impl extends HKDLCommerceDatabase {
    public static final int $stable = 8;
    private final Lazy<BasketDao> _basketDao = LazyKt.lazy(new Function0() { // from class: com.disney.commerce.hkdlcommercelib.repos.database.c0
        public final Object invoke() {
            return HKDLCommerceDatabase_Impl._basketDao$lambda$0(this.a);
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final BasketDao_Impl _basketDao$lambda$0(HKDLCommerceDatabase_Impl hKDLCommerceDatabase_Impl) {
        return new BasketDao_Impl(hKDLCommerceDatabase_Impl);
    }

    @Override // com.disney.commerce.hkdlcommercelib.repos.database.HKDLCommerceDatabase
    public BasketDao basketDao() {
        return (BasketDao) this._basketDao.getValue();
    }

    public void clearAllTables() {
        super.performClear(true, new String[]{"BasketItemEntity", "item_option_group_entity", "item_option_entity"});
    }

    public List<b9.b> createAutoMigrations(Map<KClass<? extends b9.a>, ? extends b9.a> autoMigrationSpecs) {
        Intrinsics.checkNotNullParameter(autoMigrationSpecs, "autoMigrationSpecs");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new HKDLCommerceDatabase_AutoMigration_1_2_Impl());
        arrayList.add(new HKDLCommerceDatabase_AutoMigration_2_3_Impl());
        arrayList.add(new HKDLCommerceDatabase_AutoMigration_3_4_Impl());
        arrayList.add(new HKDLCommerceDatabase_AutoMigration_4_5_Impl());
        arrayList.add(new HKDLCommerceDatabase_AutoMigration_5_6_Impl());
        return arrayList;
    }

    protected androidx.room.r createInvalidationTracker() {
        return new androidx.room.r(this, new LinkedHashMap(), new LinkedHashMap(), new String[]{"BasketItemEntity", "item_option_group_entity", "item_option_entity"});
    }

    public Set<KClass<? extends b9.a>> getRequiredAutoMigrationSpecClasses() {
        return new LinkedHashSet();
    }

    protected Map<KClass<?>, List<KClass<?>>> getRequiredTypeConverterClasses() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(BasketDao.class), BasketDao_Impl.INSTANCE.getRequiredConverters());
        return linkedHashMap;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: createOpenDelegate, reason: merged with bridge method [inline-methods] */
    public m0 m243createOpenDelegate() {
        return new m0() { // from class: com.disney.commerce.hkdlcommercelib.repos.database.HKDLCommerceDatabase_Impl$createOpenDelegate$_openDelegate$1
            {
                super(6, "a083722f5306caceaf453bb8cccde51f", "f4afb77d3b544ef8069a659e14962beb");
            }

            public void createAllTables(j9.b connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
                j9.a.a(connection, "CREATE TABLE IF NOT EXISTS `BasketItemEntity` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `productId` TEXT NOT NULL, `quantity` INTEGER NOT NULL, `poi` TEXT NOT NULL, `eventID` INTEGER NOT NULL, `showtime` INTEGER, `showtimeTo` INTEGER, `isAvailable` INTEGER NOT NULL, `listingsId` TEXT NOT NULL DEFAULT '', `isMarkAsDeleted` INTEGER NOT NULL DEFAULT 0, `isReady` INTEGER NOT NULL DEFAULT 0, `referenceId` TEXT)");
                j9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_BasketItemEntity_listingsId_productId_isMarkAsDeleted` ON `BasketItemEntity` (`listingsId`, `productId`, `isMarkAsDeleted`)");
                j9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_BasketItemEntity_listingsId_isAvailable` ON `BasketItemEntity` (`listingsId`, `isAvailable`)");
                j9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_BasketItemEntity_listingsId_isReady` ON `BasketItemEntity` (`listingsId`, `isReady`)");
                j9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_BasketItemEntity_listingsId_isMarkAsDeleted` ON `BasketItemEntity` (`listingsId`, `isMarkAsDeleted`)");
                j9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_BasketItemEntity_isMarkAsDeleted` ON `BasketItemEntity` (`isMarkAsDeleted`)");
                j9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_BasketItemEntity_referenceId` ON `BasketItemEntity` (`referenceId`)");
                j9.a.a(connection, "CREATE TABLE IF NOT EXISTS `item_option_group_entity` (`item_option_group_entity_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `basket_item_entity_id` INTEGER NOT NULL, `parent_item_id` TEXT NOT NULL, `parent_item_option_group_id` TEXT NOT NULL, `parent_item_option_entity_id` INTEGER, FOREIGN KEY(`basket_item_entity_id`) REFERENCES `BasketItemEntity`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
                j9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_item_option_group_entity_basket_item_entity_id` ON `item_option_group_entity` (`basket_item_entity_id`)");
                j9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_item_option_group_entity_parent_item_option_entity_id` ON `item_option_group_entity` (`parent_item_option_entity_id`)");
                j9.a.a(connection, "CREATE TABLE IF NOT EXISTS `item_option_entity` (`item_option_entity_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `item_option_group_entity_id` INTEGER NOT NULL, `item_option_id` TEXT NOT NULL, FOREIGN KEY(`item_option_group_entity_id`) REFERENCES `item_option_group_entity`(`item_option_group_entity_id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
                j9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_item_option_entity_item_option_group_entity_id` ON `item_option_entity` (`item_option_group_entity_id`)");
                j9.a.a(connection, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                j9.a.a(connection, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'a083722f5306caceaf453bb8cccde51f')");
            }

            public void dropAllTables(j9.b connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
                j9.a.a(connection, "DROP TABLE IF EXISTS `BasketItemEntity`");
                j9.a.a(connection, "DROP TABLE IF EXISTS `item_option_group_entity`");
                j9.a.a(connection, "DROP TABLE IF EXISTS `item_option_entity`");
            }

            public void onCreate(j9.b connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
            }

            public void onOpen(j9.b connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
                j9.a.a(connection, "PRAGMA foreign_keys = ON");
                this.this$0.internalInitInvalidationTracker(connection);
            }

            public void onPostMigrate(j9.b connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
            }

            public void onPreMigrate(j9.b connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
                f9.c.a(connection);
            }

            public m0.a onValidateSchema(j9.b connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put(MethodChannelParams.ID, new f9.t.a(MethodChannelParams.ID, "INTEGER", true, 1, (String) null, 1));
                linkedHashMap.put("productId", new f9.t.a("productId", "TEXT", true, 0, (String) null, 1));
                linkedHashMap.put("quantity", new f9.t.a("quantity", "INTEGER", true, 0, (String) null, 1));
                linkedHashMap.put(CommerceConstants.DEEPLINK_PARAM_POI, new f9.t.a(CommerceConstants.DEEPLINK_PARAM_POI, "TEXT", true, 0, (String) null, 1));
                linkedHashMap.put("eventID", new f9.t.a("eventID", "INTEGER", true, 0, (String) null, 1));
                linkedHashMap.put("showtime", new f9.t.a("showtime", "INTEGER", false, 0, (String) null, 1));
                linkedHashMap.put("showtimeTo", new f9.t.a("showtimeTo", "INTEGER", false, 0, (String) null, 1));
                linkedHashMap.put("isAvailable", new f9.t.a("isAvailable", "INTEGER", true, 0, (String) null, 1));
                linkedHashMap.put("listingsId", new f9.t.a("listingsId", "TEXT", true, 0, "''", 1));
                linkedHashMap.put("isMarkAsDeleted", new f9.t.a("isMarkAsDeleted", "INTEGER", true, 0, "0", 1));
                linkedHashMap.put("isReady", new f9.t.a("isReady", "INTEGER", true, 0, "0", 1));
                linkedHashMap.put("referenceId", new f9.t.a("referenceId", "TEXT", false, 0, (String) null, 1));
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                linkedHashSet2.add(new f9.t.d("index_BasketItemEntity_listingsId_productId_isMarkAsDeleted", false, CollectionsKt.listOf(new String[]{"listingsId", "productId", "isMarkAsDeleted"}), CollectionsKt.listOf(new String[]{"ASC", "ASC", "ASC"})));
                linkedHashSet2.add(new f9.t.d("index_BasketItemEntity_listingsId_isAvailable", false, CollectionsKt.listOf(new String[]{"listingsId", "isAvailable"}), CollectionsKt.listOf(new String[]{"ASC", "ASC"})));
                linkedHashSet2.add(new f9.t.d("index_BasketItemEntity_listingsId_isReady", false, CollectionsKt.listOf(new String[]{"listingsId", "isReady"}), CollectionsKt.listOf(new String[]{"ASC", "ASC"})));
                linkedHashSet2.add(new f9.t.d("index_BasketItemEntity_listingsId_isMarkAsDeleted", false, CollectionsKt.listOf(new String[]{"listingsId", "isMarkAsDeleted"}), CollectionsKt.listOf(new String[]{"ASC", "ASC"})));
                linkedHashSet2.add(new f9.t.d("index_BasketItemEntity_isMarkAsDeleted", false, CollectionsKt.listOf("isMarkAsDeleted"), CollectionsKt.listOf("ASC")));
                linkedHashSet2.add(new f9.t.d("index_BasketItemEntity_referenceId", false, CollectionsKt.listOf("referenceId"), CollectionsKt.listOf("ASC")));
                f9.t tVar = new f9.t("BasketItemEntity", linkedHashMap, linkedHashSet, linkedHashSet2);
                f9.t.b bVar = f9.t.e;
                f9.t tVarA = bVar.a(connection, "BasketItemEntity");
                if (!tVar.equals(tVarA)) {
                    return new m0.a(false, "BasketItemEntity(com.disney.commerce.hkdlcommercelib.models.database.BasketItemEntity).\n Expected:\n" + tVar + "\n Found:\n" + tVarA);
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.put("item_option_group_entity_id", new f9.t.a("item_option_group_entity_id", "INTEGER", true, 1, (String) null, 1));
                linkedHashMap2.put("basket_item_entity_id", new f9.t.a("basket_item_entity_id", "INTEGER", true, 0, (String) null, 1));
                linkedHashMap2.put("parent_item_id", new f9.t.a("parent_item_id", "TEXT", true, 0, (String) null, 1));
                linkedHashMap2.put("parent_item_option_group_id", new f9.t.a("parent_item_option_group_id", "TEXT", true, 0, (String) null, 1));
                linkedHashMap2.put("parent_item_option_entity_id", new f9.t.a("parent_item_option_entity_id", "INTEGER", false, 0, (String) null, 1));
                LinkedHashSet linkedHashSet3 = new LinkedHashSet();
                linkedHashSet3.add(new f9.t.c("BasketItemEntity", "CASCADE", "NO ACTION", CollectionsKt.listOf("basket_item_entity_id"), CollectionsKt.listOf(MethodChannelParams.ID)));
                LinkedHashSet linkedHashSet4 = new LinkedHashSet();
                linkedHashSet4.add(new f9.t.d("index_item_option_group_entity_basket_item_entity_id", false, CollectionsKt.listOf("basket_item_entity_id"), CollectionsKt.listOf("ASC")));
                linkedHashSet4.add(new f9.t.d("index_item_option_group_entity_parent_item_option_entity_id", false, CollectionsKt.listOf("parent_item_option_entity_id"), CollectionsKt.listOf("ASC")));
                f9.t tVar2 = new f9.t("item_option_group_entity", linkedHashMap2, linkedHashSet3, linkedHashSet4);
                f9.t tVarA2 = bVar.a(connection, "item_option_group_entity");
                if (!tVar2.equals(tVarA2)) {
                    return new m0.a(false, "item_option_group_entity(com.disney.commerce.hkdlcommercelib.models.database.ItemOptionGroupEntity).\n Expected:\n" + tVar2 + "\n Found:\n" + tVarA2);
                }
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                linkedHashMap3.put("item_option_entity_id", new f9.t.a("item_option_entity_id", "INTEGER", true, 1, (String) null, 1));
                linkedHashMap3.put("item_option_group_entity_id", new f9.t.a("item_option_group_entity_id", "INTEGER", true, 0, (String) null, 1));
                linkedHashMap3.put("item_option_id", new f9.t.a("item_option_id", "TEXT", true, 0, (String) null, 1));
                LinkedHashSet linkedHashSet5 = new LinkedHashSet();
                linkedHashSet5.add(new f9.t.c("item_option_group_entity", "CASCADE", "NO ACTION", CollectionsKt.listOf("item_option_group_entity_id"), CollectionsKt.listOf("item_option_group_entity_id")));
                LinkedHashSet linkedHashSet6 = new LinkedHashSet();
                linkedHashSet6.add(new f9.t.d("index_item_option_entity_item_option_group_entity_id", false, CollectionsKt.listOf("item_option_group_entity_id"), CollectionsKt.listOf("ASC")));
                f9.t tVar3 = new f9.t("item_option_entity", linkedHashMap3, linkedHashSet5, linkedHashSet6);
                f9.t tVarA3 = bVar.a(connection, "item_option_entity");
                if (tVar3.equals(tVarA3)) {
                    return new m0.a(true, (String) null);
                }
                return new m0.a(false, "item_option_entity(com.disney.commerce.hkdlcommercelib.models.database.ItemOptionEntity).\n Expected:\n" + tVar3 + "\n Found:\n" + tVarA3);
            }
        };
    }
}
