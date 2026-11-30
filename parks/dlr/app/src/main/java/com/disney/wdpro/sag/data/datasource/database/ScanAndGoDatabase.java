package com.disney.wdpro.sag.data.datasource.database;

import androidx.room.f0;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.datasource.database.bag.CartSessionDao;
import com.disney.wdpro.sag.data.datasource.database.orders.OrdersDao;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoDatabase;", "Landroidx/room/f0;", "<init>", "()V", "Lcom/disney/wdpro/sag/data/datasource/database/orders/OrdersDao;", "getOrdersDao", "()Lcom/disney/wdpro/sag/data/datasource/database/orders/OrdersDao;", "ordersDao", "Lcom/disney/wdpro/sag/data/datasource/database/bag/CartSessionDao;", "getCartSessionDao", "()Lcom/disney/wdpro/sag/data/datasource/database/bag/CartSessionDao;", "cartSessionDao", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public abstract class ScanAndGoDatabase extends f0 {
    public static final int $stable = 8;

    @NotNull
    public abstract CartSessionDao getCartSessionDao();

    @NotNull
    public abstract OrdersDao getOrdersDao();
}
