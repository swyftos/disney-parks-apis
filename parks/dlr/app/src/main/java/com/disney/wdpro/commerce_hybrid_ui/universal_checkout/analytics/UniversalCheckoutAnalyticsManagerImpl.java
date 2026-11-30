package com.disney.wdpro.commerce_hybrid_ui.universal_checkout.analytics;

import com.disney.wdpro.profile_ui.utils.ResidencyVerificationStatus;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/analytics/UniversalCheckoutAnalyticsManagerImpl;", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/analytics/UniversalCheckoutAnalyticsManager;", "universalCheckoutAnalyticsHelper", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/analytics/UniversalCheckoutAnalyticsHelper;", "<init>", "(Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/analytics/UniversalCheckoutAnalyticsHelper;)V", "trackStartIdMeFlow", "", "trackIdMeFinishResult", "status", "Lcom/disney/wdpro/profile_ui/utils/ResidencyVerificationStatus;", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class UniversalCheckoutAnalyticsManagerImpl implements UniversalCheckoutAnalyticsManager {

    @NotNull
    private final UniversalCheckoutAnalyticsHelper universalCheckoutAnalyticsHelper;

    public UniversalCheckoutAnalyticsManagerImpl(@NotNull UniversalCheckoutAnalyticsHelper universalCheckoutAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(universalCheckoutAnalyticsHelper, "universalCheckoutAnalyticsHelper");
        this.universalCheckoutAnalyticsHelper = universalCheckoutAnalyticsHelper;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.commerce_hybrid_ui.universal_checkout.analytics.UniversalCheckoutAnalyticsManager
    public void trackIdMeFinishResult(@NotNull ResidencyVerificationStatus status) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(status, "status");
        this.universalCheckoutAnalyticsHelper.trackIdMeFinishResult(status);
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.universal_checkout.analytics.UniversalCheckoutAnalyticsManager
    public void trackStartIdMeFlow() {
        this.universalCheckoutAnalyticsHelper.trackStartIdMeFlow();
    }
}
