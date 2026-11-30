package com.disney.wdpro.opp.dine.data.services.order.model;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000fB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/opp/dine/data/services/order/model/e;", "", "Lcom/disney/wdpro/opp/dine/data/services/order/model/d;", "guestInfo", "Lgy/a;", "fraudDescriptor", "<init>", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/d;Lgy/a;)V", "Lcom/disney/wdpro/opp/dine/data/services/order/model/d;", "getGuestInfo", "()Lcom/disney/wdpro/opp/dine/data/services/order/model/d;", "Lgy/a;", "getFraudDescriptor", "()Lgy/a;", "Companion", "a", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class e implements Serializable {
    private final gy.a fraudDescriptor;
    private final d guestInfo;
    public static final int $stable = 8;

    public e(d dVar, gy.a aVar) {
        Intrinsics.checkNotNullParameter(dVar, "guestInfo");
        Intrinsics.checkNotNullParameter(aVar, "fraudDescriptor");
        this.guestInfo = dVar;
        this.fraudDescriptor = aVar;
    }
}
