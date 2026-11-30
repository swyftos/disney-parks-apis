package com.disney.wdpro.sag.data.datasource.database.orders;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0006J\u001c\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\u0006\u0010\t\u001a\u00020\nH§@¢\u0006\u0002\u0010\u000bJ\u0016\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\nH§@¢\u0006\u0002\u0010\u000bJ\b\u0010\u000e\u001a\u00020\u000fH'ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0010À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/orders/OrdersDao;", "", "insert", "", ScanAndGoApiPathConstants.PATH_ORDER, "Lcom/disney/wdpro/sag/data/datasource/database/orders/Order;", "(Lcom/disney/wdpro/sag/data/datasource/database/orders/Order;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllUserOrders", "", "swidUser", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getOrderById", "orderId", "deleteAll", "", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public interface OrdersDao {
    int deleteAll();

    @Nullable
    Object getAllUserOrders(@NotNull String str, @NotNull Continuation<? super List<Order>> continuation);

    @Nullable
    Object getOrderById(@NotNull String str, @NotNull Continuation<? super Order> continuation);

    @Nullable
    Object insert(@NotNull Order order, @NotNull Continuation<? super Long> continuation);
}
