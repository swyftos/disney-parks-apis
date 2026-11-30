package com.disney.wdpro.ma.orion.payments.ui.one_click.analytics.maps;

import com.disney.wdpro.ma.orion.payments.ui.one_click.analytics.OrionPaymentAnalyticsConstants;
import com.disney.wdpro.ma.support.analytics.slist.MAAnalyticsSList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010$\n\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/one_click/analytics/maps/OrionOneClickBookingOrderFailureContextMap;", MAAnalyticsSList.EMPTY, "title", MAAnalyticsSList.EMPTY, "message", "linkCategory", "userAlert", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "build", MAAnalyticsSList.EMPTY, "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionOneClickBookingOrderFailureContextMap {

    @NotNull
    private final String linkCategory;

    @NotNull
    private final String message;

    @NotNull
    private final String title;

    @NotNull
    private final String userAlert;

    public OrionOneClickBookingOrderFailureContextMap(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, "message");
        Intrinsics.checkNotNullParameter(str3, "linkCategory");
        Intrinsics.checkNotNullParameter(str4, "userAlert");
        this.title = str;
        this.message = str2;
        this.linkCategory = str3;
        this.userAlert = str4;
    }

    @NotNull
    public final Map<String, String> build() {
        return MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(OrionPaymentAnalyticsConstants.ALERT_TITLE_KEY, this.title), TuplesKt.to(OrionPaymentAnalyticsConstants.ALERT_MESSAGE_KEY, this.message), TuplesKt.to(OrionPaymentAnalyticsConstants.LINK_CATEGORY_KEY, this.linkCategory), TuplesKt.to(OrionPaymentAnalyticsConstants.USER_ALERT_KEY, this.userAlert)});
    }
}
