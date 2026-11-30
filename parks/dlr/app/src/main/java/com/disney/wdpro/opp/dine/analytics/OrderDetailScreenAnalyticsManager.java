package com.disney.wdpro.opp.dine.analytics;

import com.disney.wdpro.fnb.commons.util.y;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import mp.t;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/opp/dine/analytics/OrderDetailScreenAnalyticsManager;", "", "Lmp/t;", "orderDetailScreenAnalytics", "<init>", "(Lmp/t;)V", "", "facilityId", "pageDetailName", "", "trackActionEnableNotifications", "(Ljava/lang/String;Ljava/lang/String;)V", "promoUuid", "trackActionViewOfferDetails", "(Ljava/lang/String;)V", "trackActionOrderPullToRefresh", "()V", "trackActionPrepareMyOrder", "Lmp/t;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrderDetailScreenAnalyticsManager {
    public static final int $stable = t.$stable;

    @NotNull
    private final t orderDetailScreenAnalytics;

    @Inject
    public OrderDetailScreenAnalyticsManager(@NotNull t tVar) {
        Intrinsics.checkNotNullParameter(tVar, "orderDetailScreenAnalytics");
        this.orderDetailScreenAnalytics = tVar;
    }

    public final void trackActionEnableNotifications(@NotNull String facilityId, @NotNull String pageDetailName) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(pageDetailName, "pageDetailName");
        this.orderDetailScreenAnalytics.f(new t.b(y.e(facilityId), pageDetailName));
    }

    public final void trackActionOrderPullToRefresh() {
        this.orderDetailScreenAnalytics.h();
    }

    public final void trackActionPrepareMyOrder(@NotNull String pageDetailName) {
        Intrinsics.checkNotNullParameter(pageDetailName, "pageDetailName");
        this.orderDetailScreenAnalytics.g(new t.c(pageDetailName));
    }

    public final void trackActionViewOfferDetails(@NotNull String promoUuid) {
        Intrinsics.checkNotNullParameter(promoUuid, "promoUuid");
        this.orderDetailScreenAnalytics.i(new t.d(promoUuid));
    }
}
