package com.disney.wdpro.ma.das.ui.cancel.party_cancel.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.ma.das.ui.cancel.party_cancel.analytics.maps.DasPartyCancelContinueContextMap;
import com.disney.wdpro.ma.das.ui.cancel.party_cancel.analytics.maps.DasPartyCancelDefaultContextMap;
import com.disney.wdpro.ma.das.ui.cancel.party_cancel.analytics.maps.DasPartyCancelScreenLoadContextMap;
import com.disney.wdpro.ma.das.ui.common.analytics.DasCommonAnalytics;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\b¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/analytics/DasPartyCancelAnalyticsHelper;", "Lcom/disney/wdpro/ma/das/ui/common/analytics/DasCommonAnalytics;", _UrlKt.FRAGMENT_ENCODE_SET, "callingClass", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/analytics/k;)V", _UrlKt.FRAGMENT_ENCODE_SET, "totalPartySize", "detailName", "oneSourceId", _UrlKt.FRAGMENT_ENCODE_SET, "trackStateCancelSelectionScreenLoad", "(ILjava/lang/String;Ljava/lang/String;)V", _UrlKt.FRAGMENT_ENCODE_SET, "isSelected", "trackActionSelectAllSelection", "(Z)V", "trackActionGuestSelection", "remainingUsersInPartySize", "trackActionContinue", "(I)V", "Ljava/lang/String;", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DasPartyCancelAnalyticsHelper extends DasCommonAnalytics {
    public static final int $stable = 8;

    @NotNull
    private final String callingClass;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public DasPartyCancelAnalyticsHelper(@MACallingClass @NotNull String str, @NotNull k kVar) {
        super(kVar);
        Intrinsics.checkNotNullParameter(str, "callingClass");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        this.callingClass = str;
    }

    public final void trackActionContinue(int remainingUsersInPartySize) {
        getAnalyticsHelper().b(DasPartyCancelAnalyticsConstants.ACTION_CONTINUE, new DasPartyCancelContinueContextMap(remainingUsersInPartySize).build());
    }

    public final void trackActionGuestSelection(boolean isSelected) {
        getAnalyticsHelper().b(isSelected ? "Select_Guest" : "DeSelect_Guest", new DasPartyCancelDefaultContextMap().build());
    }

    public final void trackActionSelectAllSelection(boolean isSelected) {
        getAnalyticsHelper().b(isSelected ? DasPartyCancelAnalyticsConstants.ACTION_CANCEL_SELECT_ALL : DasPartyCancelAnalyticsConstants.ACTION_CANCEL_DESELECT_ALL, new DasPartyCancelDefaultContextMap().build());
    }

    public final void trackStateCancelSelectionScreenLoad(int totalPartySize, @NotNull String detailName, @NotNull String oneSourceId) {
        Intrinsics.checkNotNullParameter(detailName, "detailName");
        Intrinsics.checkNotNullParameter(oneSourceId, "oneSourceId");
        getAnalyticsHelper().d(DasPartyCancelAnalyticsConstants.VALUE_PAGE_NAME, this.callingClass, new DasPartyCancelScreenLoadContextMap(totalPartySize, detailName, oneSourceId).build());
    }
}
