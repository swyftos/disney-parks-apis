package com.disney.wdpro.opp.dine.data.services.order.moo.model;

import com.disney.wdpro.opp.dine.data.services.util.OppSerializable;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/PlaceOrderRequestPaymentType;", "Lcom/disney/wdpro/opp/dine/data/services/util/OppSerializable;", ServicesConstants.TYPE, "", "<init>", "(Ljava/lang/String;)V", "getType", "()Ljava/lang/String;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PlaceOrderRequestPaymentType implements OppSerializable {
    public static final int $stable = 0;

    @NotNull
    private final String type;

    public PlaceOrderRequestPaymentType(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, ServicesConstants.TYPE);
        this.type = str;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }
}
