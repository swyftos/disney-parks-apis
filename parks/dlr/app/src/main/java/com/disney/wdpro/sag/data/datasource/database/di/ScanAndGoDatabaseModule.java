package com.disney.wdpro.sag.data.datasource.database.di;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.datasource.database.ScanAndGoDatabase;
import com.disney.wdpro.sag.data.datasource.database.bag.CartSessionDao;
import com.disney.wdpro.sag.data.datasource.database.orders.OrdersDao;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/di/ScanAndGoDatabaseModule;", "", "<init>", "()V", "provideOrdersDao", "Lcom/disney/wdpro/sag/data/datasource/database/orders/OrdersDao;", "database", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoDatabase;", "provideCartSessionDao", "Lcom/disney/wdpro/sag/data/datasource/database/bag/CartSessionDao;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class ScanAndGoDatabaseModule {
    public static final int $stable = 0;

    @Singleton
    @NotNull
    public final CartSessionDao provideCartSessionDao(@NotNull ScanAndGoDatabase database) {
        Intrinsics.checkNotNullParameter(database, "database");
        return database.getCartSessionDao();
    }

    @Singleton
    @NotNull
    public final OrdersDao provideOrdersDao(@NotNull ScanAndGoDatabase database) {
        Intrinsics.checkNotNullParameter(database, "database");
        return database.getOrdersDao();
    }
}
