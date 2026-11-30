package com.disney.wdpro.sag.data.datasource.database.orders.converter;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.datasource.database.BaseTypeConverter;
import com.disney.wdpro.sag.data.datasource.database.orders.OrderPaymentMethod;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0007J\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\n\u001a\u00020\u0005H\u0007¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/orders/converter/OrderPaymentMethodTypeConverter;", "Lcom/disney/wdpro/sag/data/datasource/database/BaseTypeConverter;", "<init>", "()V", "fromOrderPaymentMethodListToString", "", "orderPaymentMethods", "", "Lcom/disney/wdpro/sag/data/datasource/database/orders/OrderPaymentMethod;", "toOrderPaymentMethodListFromString", "joinedOrderItemListString", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@Instrumented
public final class OrderPaymentMethodTypeConverter extends BaseTypeConverter {
    public static final int $stable = 8;

    @NotNull
    public final String fromOrderPaymentMethodListToString(@NotNull List<OrderPaymentMethod> orderPaymentMethods) {
        Intrinsics.checkNotNullParameter(orderPaymentMethods, "orderPaymentMethods");
        Gson gson = getGson();
        String json = gson == null ? gson.toJson(orderPaymentMethods) : GsonInstrumentation.toJson(gson, orderPaymentMethods);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    @NotNull
    public final List<OrderPaymentMethod> toOrderPaymentMethodListFromString(@NotNull String joinedOrderItemListString) {
        Intrinsics.checkNotNullParameter(joinedOrderItemListString, "joinedOrderItemListString");
        Gson gson = getGson();
        Object objFromJson = gson == null ? gson.fromJson(joinedOrderItemListString, OrderPaymentMethod[].class) : GsonInstrumentation.fromJson(gson, joinedOrderItemListString, OrderPaymentMethod[].class);
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        return ArraysKt.toList((Object[]) objFromJson);
    }
}
