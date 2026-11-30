package com.disney.wdpro.ma.das.ui.booking.primary_selection.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.ma.das.ui.booking.primary_selection.analytics.maps.DasPrimarySelectionContinueContextMap;
import com.disney.wdpro.ma.das.ui.booking.primary_selection.analytics.maps.DasPrimarySelectionScreenLoadContextMap;
import com.disney.wdpro.ma.das.ui.common.analytics.DasCommonAnalytics;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/primary_selection/analytics/DasPrimarySelectionAnalyticsHelper;", "Lcom/disney/wdpro/ma/das/ui/common/analytics/DasCommonAnalytics;", _UrlKt.FRAGMENT_ENCODE_SET, "callingClass", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/analytics/k;)V", _UrlKt.FRAGMENT_ENCODE_SET, "totalPartySize", _UrlKt.FRAGMENT_ENCODE_SET, "trackStatePrimarySelectionScreenLoad", "(I)V", "trackActionSelectPrimary", "()V", "partySize", "pageDetailName", "oneSourceId", "trackActionContinue", "(ILjava/lang/String;Ljava/lang/String;)V", "Ljava/lang/String;", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DasPrimarySelectionAnalyticsHelper extends DasCommonAnalytics {
    public static final int $stable = 8;

    @NotNull
    private final String callingClass;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public DasPrimarySelectionAnalyticsHelper(@MACallingClass @NotNull String str, @NotNull k kVar) {
        super(kVar);
        Intrinsics.checkNotNullParameter(str, "callingClass");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        this.callingClass = str;
    }

    public final void trackActionContinue(int partySize, @NotNull String pageDetailName, @NotNull String oneSourceId) {
        Intrinsics.checkNotNullParameter(pageDetailName, "pageDetailName");
        Intrinsics.checkNotNullParameter(oneSourceId, "oneSourceId");
        trackAction(DasPrimarySelectionAnalyticsConstants.ACTION_SELECT_PRIMARY_CONTINUE, new DasPrimarySelectionContinueContextMap(partySize, pageDetailName, oneSourceId).build());
    }

    public final void trackActionSelectPrimary() {
        trackActionWithDefaultMap(DasPrimarySelectionAnalyticsConstants.ACTION_SELECT_PRIMARY);
    }

    public final void trackStatePrimarySelectionScreenLoad(int totalPartySize) {
        getAnalyticsHelper().d(DasPrimarySelectionAnalyticsConstants.VALUE_PAGE_NAME, this.callingClass, new DasPrimarySelectionScreenLoadContextMap(totalPartySize).build());
    }
}
