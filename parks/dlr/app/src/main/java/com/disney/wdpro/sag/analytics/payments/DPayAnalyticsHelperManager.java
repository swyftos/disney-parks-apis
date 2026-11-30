package com.disney.wdpro.sag.analytics.payments;

import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEvent;
import com.disney.wdpro.sag.ScanAndGoSession;
import com.disney.wdpro.sag.analytics.ScanAndGoAnalyticsHelper;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Singleton
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\"\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\rJ\u000e\u0010\u000f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/sag/analytics/payments/DPayAnalyticsHelperManager;", "", "scanAndGoAnalyticsHelper", "Lcom/disney/wdpro/sag/analytics/ScanAndGoAnalyticsHelper;", "scanAndGoSession", "Lcom/disney/wdpro/sag/ScanAndGoSession;", "<init>", "(Lcom/disney/wdpro/sag/analytics/ScanAndGoAnalyticsHelper;Lcom/disney/wdpro/sag/ScanAndGoSession;)V", "trackAction", "", "eventName", "Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;", "contextMap", "", "", "trackState", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class DPayAnalyticsHelperManager {
    public static final int $stable = 8;

    @NotNull
    private final ScanAndGoAnalyticsHelper scanAndGoAnalyticsHelper;

    @NotNull
    private final ScanAndGoSession scanAndGoSession;

    @Inject
    public DPayAnalyticsHelperManager(@NotNull ScanAndGoAnalyticsHelper scanAndGoAnalyticsHelper, @NotNull ScanAndGoSession scanAndGoSession) {
        Intrinsics.checkNotNullParameter(scanAndGoAnalyticsHelper, "scanAndGoAnalyticsHelper");
        Intrinsics.checkNotNullParameter(scanAndGoSession, "scanAndGoSession");
        this.scanAndGoAnalyticsHelper = scanAndGoAnalyticsHelper;
        this.scanAndGoSession = scanAndGoSession;
    }

    public final void trackAction(@NotNull PaymentsAnalyticsEvent eventName, @NotNull Map<String, String> contextMap) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(contextMap, "contextMap");
        Facility facility = this.scanAndGoSession.getFacility();
        if (facility != null) {
            ScanAndGoAnalyticsHelper.trackPaymentsEvent$default(this.scanAndGoAnalyticsHelper, eventName, contextMap, facility, this.scanAndGoSession.getShoppingBag().getBagItems(), null, 16, null);
        }
    }

    public final void trackState(@NotNull PaymentsAnalyticsEvent eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Facility facility = this.scanAndGoSession.getFacility();
        if (facility != null) {
            ScanAndGoAnalyticsHelper.trackPaymentsEvent$default(this.scanAndGoAnalyticsHelper, eventName, MapsKt.emptyMap(), facility, this.scanAndGoSession.getShoppingBag().getBagItems(), null, 16, null);
        }
    }
}
