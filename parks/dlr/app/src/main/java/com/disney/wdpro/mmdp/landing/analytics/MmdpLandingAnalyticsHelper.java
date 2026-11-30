package com.disney.wdpro.mmdp.landing.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.mmdp.common.analytics.MmdpBaseAnalytics;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.landing.di.MmdpLandingFragmentModule;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\n\b\u0000\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u001b\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\rJ\r\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\rJ\r\u0010\u0010\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/mmdp/landing/analytics/MmdpLandingAnalyticsHelper;", "Lcom/disney/wdpro/mmdp/common/analytics/MmdpBaseAnalytics;", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "", "callingClass", "<init>", "(Lcom/disney/wdpro/analytics/k;Ljava/lang/String;)V", "action", "", "trackAction", "(Ljava/lang/String;)V", "trackStateLandingScreenLoad", "()V", "trackNoNfcDialogState", "trackActionContinueSetUpDigitalPass", "trackDismissNoNfcDialog", "Ljava/lang/String;", "Companion", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class MmdpLandingAnalyticsHelper extends MmdpBaseAnalytics {

    @NotNull
    private static final String ACTION_DISMISS_NO_NFC = "NFCNotSuported_Continue";

    @NotNull
    private static final String ACTION_LANDING_SETUP_DIGITAL_PASS = "Landing_SetUpDigitalPass";

    @NotNull
    private static final String NO_NFC_PAGE_NAME = "tools/digitalpass/landing/nfcnotsupported";

    @NotNull
    private static final String PAGE_NAME = "tools/digitalpass/landing";

    @NotNull
    private final String callingClass;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public MmdpLandingAnalyticsHelper(@NotNull k kVar, @Named(MmdpLandingFragmentModule.CALLING_CLASS) @NotNull String str) {
        super(kVar);
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(str, "callingClass");
        this.callingClass = str;
    }

    private final void trackAction(String action) {
        getAnalyticsHelper().b(action, MmdpBaseAnalytics.getDefaultAnalyticsMap$default(this, null, 1, null));
    }

    public final void trackActionContinueSetUpDigitalPass() {
        trackAction(ACTION_LANDING_SETUP_DIGITAL_PASS);
    }

    public final void trackDismissNoNfcDialog() {
        trackAction(ACTION_DISMISS_NO_NFC);
    }

    public final void trackNoNfcDialogState() {
        getAnalyticsHelper().d(NO_NFC_PAGE_NAME, this.callingClass, MmdpBaseAnalytics.getDefaultAnalyticsMap$default(this, null, 1, null));
    }

    public final void trackStateLandingScreenLoad() {
        getAnalyticsHelper().d(PAGE_NAME, this.callingClass, MmdpBaseAnalytics.getDefaultAnalyticsMap$default(this, null, 1, null));
    }
}
