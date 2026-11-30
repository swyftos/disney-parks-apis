package com.disney.wdpro.ma.das.ui.booking.jam.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.ma.das.ui.booking.jam.analytics.maps.DasJamAnalyticsAcceptAndCloseContextMap;
import com.disney.wdpro.ma.das.ui.booking.jam.analytics.maps.DasJamAnalyticsContinueContextMap;
import com.disney.wdpro.ma.das.ui.booking.jam.analytics.maps.DasJamAnalyticsRemoveGuestContextMap;
import com.disney.wdpro.ma.das.ui.booking.jam.analytics.maps.DasJamAnalyticsScreenLoadContextMap;
import com.disney.wdpro.ma.das.ui.booking.jam.model.DasJamGuestModel;
import com.disney.wdpro.ma.das.ui.common.analytics.DasCommonAnalytics;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import java.util.List;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J+\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00022\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u000e\u0010\u000fJ+\u0010\u0011\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00022\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016JC\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00022\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/jam/analytics/DasJamAnalyticsHelper;", "Lcom/disney/wdpro/ma/das/ui/common/analytics/DasCommonAnalytics;", _UrlKt.FRAGMENT_ENCODE_SET, "callingClass", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/analytics/k;)V", "pageDetailName", "oneSourceId", _UrlKt.FRAGMENT_ENCODE_SET, "Lcom/disney/wdpro/ma/das/ui/booking/jam/model/DasJamGuestModel;", "guests", _UrlKt.FRAGMENT_ENCODE_SET, "trackStateJAMScreenLoad", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", _UrlKt.FRAGMENT_ENCODE_SET, "trackActionContinue", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;)V", "Lcom/disney/wdpro/ma/das/ui/booking/jam/analytics/DasJamAcceptAndCloseAnalyticsData;", "acceptAndCloseAnalyticsData", "trackActionAcceptAndClose", "(Lcom/disney/wdpro/ma/das/ui/booking/jam/analytics/DasJamAcceptAndCloseAnalyticsData;)V", "alertTitle", "alertMessage", "conflictMessage", "trackActionRemoveSection", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "Ljava/lang/String;", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DasJamAnalyticsHelper extends DasCommonAnalytics {
    public static final int $stable = 8;

    @NotNull
    private final String callingClass;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public DasJamAnalyticsHelper(@MACallingClass @NotNull String str, @NotNull k kVar) {
        super(kVar);
        Intrinsics.checkNotNullParameter(str, "callingClass");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        this.callingClass = str;
    }

    public final void trackActionAcceptAndClose(@NotNull DasJamAcceptAndCloseAnalyticsData acceptAndCloseAnalyticsData) {
        Intrinsics.checkNotNullParameter(acceptAndCloseAnalyticsData, "acceptAndCloseAnalyticsData");
        trackAction(DasJamAnalyticsConstants.ACTION_JAM_ACCEPT_AND_CLOSE, new DasJamAnalyticsAcceptAndCloseContextMap(acceptAndCloseAnalyticsData).build());
    }

    public final void trackActionContinue(@NotNull String pageDetailName, @NotNull String oneSourceId, @NotNull Set<DasJamGuestModel> guests) {
        Intrinsics.checkNotNullParameter(pageDetailName, "pageDetailName");
        Intrinsics.checkNotNullParameter(oneSourceId, "oneSourceId");
        Intrinsics.checkNotNullParameter(guests, "guests");
        trackAction(DasJamAnalyticsConstants.ACTION_JAM_CONTINUE, new DasJamAnalyticsContinueContextMap(String.valueOf(guests.size()), pageDetailName, oneSourceId, guests).build());
    }

    public final void trackActionRemoveSection(@NotNull String alertTitle, @NotNull String alertMessage, @NotNull String conflictMessage, @NotNull String pageDetailName, @NotNull String oneSourceId, @NotNull List<DasJamGuestModel> guests) {
        Intrinsics.checkNotNullParameter(alertTitle, "alertTitle");
        Intrinsics.checkNotNullParameter(alertMessage, "alertMessage");
        Intrinsics.checkNotNullParameter(conflictMessage, "conflictMessage");
        Intrinsics.checkNotNullParameter(pageDetailName, "pageDetailName");
        Intrinsics.checkNotNullParameter(oneSourceId, "oneSourceId");
        Intrinsics.checkNotNullParameter(guests, "guests");
        trackAction(DasJamAnalyticsConstants.ACTION_JAM_REMOVE_GUEST, new DasJamAnalyticsRemoveGuestContextMap(alertTitle, alertMessage, pageDetailName, conflictMessage, oneSourceId, guests).build());
    }

    public final void trackStateJAMScreenLoad(@NotNull String pageDetailName, @NotNull String oneSourceId, @NotNull List<DasJamGuestModel> guests) {
        Intrinsics.checkNotNullParameter(pageDetailName, "pageDetailName");
        Intrinsics.checkNotNullParameter(oneSourceId, "oneSourceId");
        Intrinsics.checkNotNullParameter(guests, "guests");
        getAnalyticsHelper().d(DasJamAnalyticsConstants.VALUE_PAGE_NAME, this.callingClass, new DasJamAnalyticsScreenLoadContextMap(guests, pageDetailName, oneSourceId).build());
    }
}
