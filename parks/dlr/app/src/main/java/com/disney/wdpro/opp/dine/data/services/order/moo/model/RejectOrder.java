package com.disney.wdpro.opp.dine.data.services.order.moo.model;

import com.disney.wdpro.opp.dine.data.services.util.OppSerializable;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/RejectOrder;", "Lcom/disney/wdpro/opp/dine/data/services/util/OppSerializable;", ServicesConstants.ORDER_ID, "", ServicesConstants.APP_SESSION_ID, ServicesConstants.APP_CLIENT_ID, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getOrderVNId", "()Ljava/lang/String;", "getAppSessionId", "getAppClientId", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RejectOrder implements OppSerializable {
    public static final int $stable = 0;

    @NotNull
    private final String appClientId;

    @NotNull
    private final String appSessionId;

    @NotNull
    private final String orderVNId;

    public RejectOrder(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str, ServicesConstants.ORDER_ID);
        Intrinsics.checkNotNullParameter(str2, ServicesConstants.APP_SESSION_ID);
        Intrinsics.checkNotNullParameter(str3, ServicesConstants.APP_CLIENT_ID);
        this.orderVNId = str;
        this.appSessionId = str2;
        this.appClientId = str3;
    }

    @NotNull
    public final String getAppClientId() {
        return this.appClientId;
    }

    @NotNull
    public final String getAppSessionId() {
        return this.appSessionId;
    }

    @NotNull
    public final String getOrderVNId() {
        return this.orderVNId;
    }
}
