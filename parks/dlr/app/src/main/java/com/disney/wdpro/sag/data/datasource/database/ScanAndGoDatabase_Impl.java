package com.disney.wdpro.sag.data.datasource.database;

import androidx.room.m0;
import androidx.room.r;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.datasource.database.bag.CartSessionDao;
import com.disney.wdpro.sag.data.datasource.database.bag.CartSessionDao_Impl;
import com.disney.wdpro.sag.data.datasource.database.orders.OrdersDao;
import com.disney.wdpro.sag.data.datasource.database.orders.OrdersDao_Impl;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import m9.c;
import m9.t;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\u0003J)\u0010\u000f\u001a\u001c\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\u000e0\fH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00120\r0\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J1\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u000e2\u001a\u0010\u0015\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00120\r\u0012\u0004\u0012\u00020\u00120\fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR\u0014\u0010!\u001a\u00020\u001a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0014\u0010$\u001a\u00020\u001d8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoDatabase_Impl;", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoDatabase;", "<init>", "()V", "Landroidx/room/m0;", "createOpenDelegate", "()Landroidx/room/m0;", "Landroidx/room/r;", "createInvalidationTracker", "()Landroidx/room/r;", "", "clearAllTables", "", "Lkotlin/reflect/KClass;", "", "getRequiredTypeConverterClasses", "()Ljava/util/Map;", "", "Li9/a;", "getRequiredAutoMigrationSpecClasses", "()Ljava/util/Set;", "autoMigrationSpecs", "Li9/b;", "createAutoMigrations", "(Ljava/util/Map;)Ljava/util/List;", "Lkotlin/Lazy;", "Lcom/disney/wdpro/sag/data/datasource/database/orders/OrdersDao;", "_ordersDao", "Lkotlin/Lazy;", "Lcom/disney/wdpro/sag/data/datasource/database/bag/CartSessionDao;", "_cartSessionDao", "getOrdersDao", "()Lcom/disney/wdpro/sag/data/datasource/database/orders/OrdersDao;", "ordersDao", "getCartSessionDao", "()Lcom/disney/wdpro/sag/data/datasource/database/bag/CartSessionDao;", "cartSessionDao", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class ScanAndGoDatabase_Impl extends ScanAndGoDatabase {
    public static final int $stable = 8;

    @NotNull
    private final Lazy<OrdersDao> _ordersDao = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.sag.data.datasource.database.a
        public final Object invoke() {
            return ScanAndGoDatabase_Impl._ordersDao$lambda$0(this.a);
        }
    });

    @NotNull
    private final Lazy<CartSessionDao> _cartSessionDao = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.sag.data.datasource.database.b
        public final Object invoke() {
            return ScanAndGoDatabase_Impl._cartSessionDao$lambda$0(this.a);
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final CartSessionDao_Impl _cartSessionDao$lambda$0(ScanAndGoDatabase_Impl scanAndGoDatabase_Impl) {
        return new CartSessionDao_Impl(scanAndGoDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OrdersDao_Impl _ordersDao$lambda$0(ScanAndGoDatabase_Impl scanAndGoDatabase_Impl) {
        return new OrdersDao_Impl(scanAndGoDatabase_Impl);
    }

    public void clearAllTables() {
        super.performClear(false, new String[]{"order_table", "cart_table"});
    }

    @NotNull
    public List<i9.b> createAutoMigrations(@NotNull Map<KClass<? extends i9.a>, ? extends i9.a> autoMigrationSpecs) {
        Intrinsics.checkNotNullParameter(autoMigrationSpecs, "autoMigrationSpecs");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ScanAndGoDatabase_AutoMigration_2_3_Impl());
        arrayList.add(new ScanAndGoDatabase_AutoMigration_3_4_Impl());
        return arrayList;
    }

    @NotNull
    protected r createInvalidationTracker() {
        return new r(this, new LinkedHashMap(), new LinkedHashMap(), new String[]{"order_table", "cart_table"});
    }

    @Override // com.disney.wdpro.sag.data.datasource.database.ScanAndGoDatabase
    @NotNull
    public CartSessionDao getCartSessionDao() {
        return (CartSessionDao) this._cartSessionDao.getValue();
    }

    @Override // com.disney.wdpro.sag.data.datasource.database.ScanAndGoDatabase
    @NotNull
    public OrdersDao getOrdersDao() {
        return (OrdersDao) this._ordersDao.getValue();
    }

    @NotNull
    public Set<KClass<? extends i9.a>> getRequiredAutoMigrationSpecClasses() {
        return new LinkedHashSet();
    }

    @NotNull
    protected Map<KClass<?>, List<KClass<?>>> getRequiredTypeConverterClasses() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(OrdersDao.class), OrdersDao_Impl.INSTANCE.getRequiredConverters());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(CartSessionDao.class), CartSessionDao_Impl.INSTANCE.getRequiredConverters());
        return linkedHashMap;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @NotNull
    /* JADX INFO: renamed from: createOpenDelegate, reason: merged with bridge method [inline-methods] */
    public m0 m164createOpenDelegate() {
        return new m0() { // from class: com.disney.wdpro.sag.data.datasource.database.ScanAndGoDatabase_Impl$createOpenDelegate$_openDelegate$1
            {
                super(4, "d99e71c1781dd6ee5516bbc5a8e98f1a", "39891fa791f9626ee7cd124c7dd3ba0c");
            }

            public void createAllTables(q9.b connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
                q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `order_table` (`orderId` TEXT NOT NULL, `total` REAL NOT NULL, `subTotal` REAL NOT NULL, `taxes` REAL NOT NULL, `purchase_date` INTEGER NOT NULL, `items` TEXT NOT NULL, `totalDiscount` REAL NOT NULL, `originalPrice` REAL NOT NULL, `paymentMethods` TEXT NOT NULL, `confirmationId` TEXT NOT NULL, `orderStore` TEXT NOT NULL, `swidUser` TEXT NOT NULL, `discounts` TEXT, `fees` TEXT, PRIMARY KEY(`orderId`))");
                q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `cart_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `storeId` TEXT, `swidUser` TEXT NOT NULL, `signedCart` TEXT NOT NULL, `isDisneyVisaCardDiscountApplied` INTEGER, `isDisneyVisaCardAffiliation` INTEGER, `savedDate` INTEGER NOT NULL)");
                q9.a.a(connection, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                q9.a.a(connection, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'd99e71c1781dd6ee5516bbc5a8e98f1a')");
            }

            public void dropAllTables(q9.b connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
                q9.a.a(connection, "DROP TABLE IF EXISTS `order_table`");
                q9.a.a(connection, "DROP TABLE IF EXISTS `cart_table`");
            }

            public void onCreate(q9.b connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
            }

            public void onOpen(q9.b connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
                this.this$0.internalInitInvalidationTracker(connection);
            }

            public void onPostMigrate(q9.b connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
            }

            public void onPreMigrate(q9.b connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
                c.a(connection);
            }

            public m0.a onValidateSchema(q9.b connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("orderId", new t.a("orderId", "TEXT", true, 1, (String) null, 1));
                linkedHashMap.put("total", new t.a("total", "REAL", true, 0, (String) null, 1));
                linkedHashMap.put("subTotal", new t.a("subTotal", "REAL", true, 0, (String) null, 1));
                linkedHashMap.put("taxes", new t.a("taxes", "REAL", true, 0, (String) null, 1));
                linkedHashMap.put("purchase_date", new t.a("purchase_date", "INTEGER", true, 0, (String) null, 1));
                linkedHashMap.put("items", new t.a("items", "TEXT", true, 0, (String) null, 1));
                linkedHashMap.put("totalDiscount", new t.a("totalDiscount", "REAL", true, 0, (String) null, 1));
                linkedHashMap.put("originalPrice", new t.a("originalPrice", "REAL", true, 0, (String) null, 1));
                linkedHashMap.put("paymentMethods", new t.a("paymentMethods", "TEXT", true, 0, (String) null, 1));
                linkedHashMap.put("confirmationId", new t.a("confirmationId", "TEXT", true, 0, (String) null, 1));
                linkedHashMap.put("orderStore", new t.a("orderStore", "TEXT", true, 0, (String) null, 1));
                linkedHashMap.put("swidUser", new t.a("swidUser", "TEXT", true, 0, (String) null, 1));
                linkedHashMap.put("discounts", new t.a("discounts", "TEXT", false, 0, (String) null, 1));
                linkedHashMap.put("fees", new t.a("fees", "TEXT", false, 0, (String) null, 1));
                t tVar = new t("order_table", linkedHashMap, new LinkedHashSet(), new LinkedHashSet());
                t.b bVar = t.e;
                t tVarA = bVar.a(connection, "order_table");
                if (!tVar.equals(tVarA)) {
                    return new m0.a(false, "order_table(com.disney.wdpro.sag.data.datasource.database.orders.Order).\n Expected:\n" + tVar + "\n Found:\n" + tVarA);
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.put("id", new t.a("id", "INTEGER", true, 1, (String) null, 1));
                linkedHashMap2.put("storeId", new t.a("storeId", "TEXT", false, 0, (String) null, 1));
                linkedHashMap2.put("swidUser", new t.a("swidUser", "TEXT", true, 0, (String) null, 1));
                linkedHashMap2.put("signedCart", new t.a("signedCart", "TEXT", true, 0, (String) null, 1));
                linkedHashMap2.put("isDisneyVisaCardDiscountApplied", new t.a("isDisneyVisaCardDiscountApplied", "INTEGER", false, 0, (String) null, 1));
                linkedHashMap2.put("isDisneyVisaCardAffiliation", new t.a("isDisneyVisaCardAffiliation", "INTEGER", false, 0, (String) null, 1));
                linkedHashMap2.put("savedDate", new t.a("savedDate", "INTEGER", true, 0, (String) null, 1));
                t tVar2 = new t("cart_table", linkedHashMap2, new LinkedHashSet(), new LinkedHashSet());
                t tVarA2 = bVar.a(connection, "cart_table");
                if (tVar2.equals(tVarA2)) {
                    return new m0.a(true, (String) null);
                }
                return new m0.a(false, "cart_table(com.disney.wdpro.sag.data.datasource.database.bag.CartSessionRoom).\n Expected:\n" + tVar2 + "\n Found:\n" + tVarA2);
            }
        };
    }
}
