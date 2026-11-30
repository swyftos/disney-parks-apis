package com.disney.wdpro.sag.data.datasource.database.orders.converter;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.datasource.database.BaseTypeConverter;
import com.disney.wdpro.sag.data.datasource.database.orders.OrderFee;
import com.disney.wdpro.sag.data.service.metadata.util.ServicesConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0007J\u0018\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005H\u0007¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/orders/converter/OrderFeeTypeConverter;", "Lcom/disney/wdpro/sag/data/datasource/database/BaseTypeConverter;", "<init>", "()V", "fromOrderFeeList", "", ServicesConstants.VALUE, "", "Lcom/disney/wdpro/sag/data/datasource/database/orders/OrderFee;", "toOrderFeeList", "", "joinerOrderFeesString", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@Instrumented
public final class OrderFeeTypeConverter extends BaseTypeConverter {
    public static final int $stable = 8;

    @NotNull
    public final String fromOrderFeeList(@NotNull List<OrderFee> value) {
        Intrinsics.checkNotNullParameter(value, ServicesConstants.VALUE);
        Gson gson = getGson();
        String json = gson == null ? gson.toJson(value) : GsonInstrumentation.toJson(gson, value);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    @NotNull
    public final List<OrderFee> toOrderFeeList(@Nullable String joinerOrderFeesString) {
        List<OrderFee> mutableList;
        if (joinerOrderFeesString == null || joinerOrderFeesString.length() == 0) {
            return new ArrayList();
        }
        try {
            Gson gson = getGson();
            OrderFee[] orderFeeArr = (OrderFee[]) (gson == null ? gson.fromJson(joinerOrderFeesString, OrderFee[].class) : GsonInstrumentation.fromJson(gson, joinerOrderFeesString, OrderFee[].class));
            if (orderFeeArr != null && (mutableList = ArraysKt.toMutableList(orderFeeArr)) != null) {
                return mutableList;
            }
            return new ArrayList();
        } catch (Exception unused) {
            return new ArrayList();
        }
    }
}
