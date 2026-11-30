package com.disney.wdpro.ma.das.ui.booking.party_selection.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.ma.das.ui.booking.party_selection.analytics.maps.DasPartySelectionContinueContextMap;
import com.disney.wdpro.ma.das.ui.booking.party_selection.analytics.maps.DasPartySelectionScreenLoadContextMap;
import com.disney.wdpro.ma.das.ui.common.analytics.DasCommonAnalytics;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0012J-\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/party_selection/analytics/DasPartySelectionAnalyticsHelper;", "Lcom/disney/wdpro/ma/das/ui/common/analytics/DasCommonAnalytics;", _UrlKt.FRAGMENT_ENCODE_SET, "callingClass", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/analytics/k;)V", _UrlKt.FRAGMENT_ENCODE_SET, "totalPartySize", _UrlKt.FRAGMENT_ENCODE_SET, "trackStatePartySelectionScreenLoad", "(I)V", "trackActionPrimaryChange", "()V", _UrlKt.FRAGMENT_ENCODE_SET, "isSelected", "trackActionSelectAllSelection", "(Z)V", "trackActionGuestSelection", "partySize", "totalNumGuestsShown", "pageDetailName", "oneSourceId", "trackActionContinue", "(IILjava/lang/String;Ljava/lang/String;)V", "Ljava/lang/String;", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DasPartySelectionAnalyticsHelper extends DasCommonAnalytics {
    public static final int $stable = 8;

    @NotNull
    private final String callingClass;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public DasPartySelectionAnalyticsHelper(@MACallingClass @NotNull String str, @NotNull k kVar) {
        super(kVar);
        Intrinsics.checkNotNullParameter(str, "callingClass");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        this.callingClass = str;
    }

    public final void trackActionContinue(int partySize, int totalNumGuestsShown, @NotNull String pageDetailName, @NotNull String oneSourceId) {
        Intrinsics.checkNotNullParameter(pageDetailName, "pageDetailName");
        Intrinsics.checkNotNullParameter(oneSourceId, "oneSourceId");
        trackAction(DasPartySelectionAnalyticsConstants.ACTION_PARTY_CONFIRM, new DasPartySelectionContinueContextMap(partySize, totalNumGuestsShown, pageDetailName, oneSourceId).build());
    }

    public final void trackActionGuestSelection(boolean isSelected) {
        trackActionWithDefaultMap(isSelected ? "Select_Guest" : "DeSelect_Guest");
    }

    public final void trackActionPrimaryChange() {
        trackActionWithDefaultMap(DasPartySelectionAnalyticsConstants.ACTION_PRIMARY_CHANGE);
    }

    public final void trackActionSelectAllSelection(boolean isSelected) {
        trackActionWithDefaultMap(isSelected ? DasPartySelectionAnalyticsConstants.ACTION_SELECT_ALL : DasPartySelectionAnalyticsConstants.ACTION_DESELECT_ALL);
    }

    public final void trackStatePartySelectionScreenLoad(int totalPartySize) {
        getAnalyticsHelper().d(DasPartySelectionAnalyticsConstants.VALUE_PAGE_NAME, this.callingClass, new DasPartySelectionScreenLoadContextMap(totalPartySize).build());
    }
}
