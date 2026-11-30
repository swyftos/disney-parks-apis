package com.disney.wdpro.opp.dine.common;

import com.disney.wdpro.opp.dine.data.services.order.moo.model.OrderTotal;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0004"}, d2 = {"getNonNullAppClientId", OppStringUtils.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/OrderTotal;", "getNonNullAppHash", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class OrderTotalExtKt {
    @NotNull
    public static final String getNonNullAppClientId(@NotNull OrderTotal orderTotal) {
        Intrinsics.checkNotNullParameter(orderTotal, "<this>");
        String appClientId = orderTotal.getAppClientId();
        return appClientId == null ? OppStringUtils.EMPTY_STRING : appClientId;
    }

    @NotNull
    public static final String getNonNullAppHash(@NotNull OrderTotal orderTotal) {
        Intrinsics.checkNotNullParameter(orderTotal, "<this>");
        String appHash = orderTotal.getAppHash();
        return appHash == null ? OppStringUtils.EMPTY_STRING : appHash;
    }
}
