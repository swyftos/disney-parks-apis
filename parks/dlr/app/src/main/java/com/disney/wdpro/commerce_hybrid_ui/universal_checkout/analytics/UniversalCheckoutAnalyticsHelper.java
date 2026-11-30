package com.disney.wdpro.commerce_hybrid_ui.universal_checkout.analytics;

import com.disney.wdpro.analytics.i;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.profile_ui.utils.ResidencyVerificationStatus;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/analytics/UniversalCheckoutAnalyticsHelper;", "", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/analytics/UniversalCheckoutAnalyticsConfiguration;", "analyticsConfiguration", "<init>", "(Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/analytics/UniversalCheckoutAnalyticsConfiguration;)V", "", "trackStartIdMeFlow", "()V", "Lcom/disney/wdpro/profile_ui/utils/ResidencyVerificationStatus;", "status", "trackIdMeFinishResult", "(Lcom/disney/wdpro/profile_ui/utils/ResidencyVerificationStatus;)V", "Lcom/disney/wdpro/analytics/k;", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/analytics/UniversalCheckoutAnalyticsConfiguration;", "Lcom/disney/wdpro/analytics/i;", "getAnalyticsContextDataBuilderWithLinkCategory", "()Lcom/disney/wdpro/analytics/i;", "analyticsContextDataBuilderWithLinkCategory", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class UniversalCheckoutAnalyticsHelper {

    @NotNull
    private final UniversalCheckoutAnalyticsConfiguration analyticsConfiguration;

    @NotNull
    private final k analyticsHelper;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ResidencyVerificationStatus.values().length];
            try {
                iArr[ResidencyVerificationStatus.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ResidencyVerificationStatus.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ResidencyVerificationStatus.CANCEL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public UniversalCheckoutAnalyticsHelper(@NotNull k kVar, @NotNull UniversalCheckoutAnalyticsConfiguration universalCheckoutAnalyticsConfiguration) {
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(universalCheckoutAnalyticsConfiguration, "analyticsConfiguration");
        this.analyticsHelper = kVar;
        this.analyticsConfiguration = universalCheckoutAnalyticsConfiguration;
    }

    private final i getAnalyticsContextDataBuilderWithLinkCategory() {
        i iVar = new i(false);
        iVar.c(UniversalCheckoutAnalyticsContextData.LINK_CATEGORY, this.analyticsConfiguration.linkCategory);
        return iVar;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void trackIdMeFinishResult(@NotNull ResidencyVerificationStatus status) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(status, "status");
        i analyticsContextDataBuilderWithLinkCategory = getAnalyticsContextDataBuilderWithLinkCategory();
        int i = WhenMappings.$EnumSwitchMapping$0[status.ordinal()];
        if (i == 1) {
            analyticsContextDataBuilderWithLinkCategory.c(UniversalCheckoutAnalyticsContextData.RESIDENT_VALIDATION, UniversalCheckoutTrackActions.SUCCESS);
        } else if (i == 2) {
            analyticsContextDataBuilderWithLinkCategory.c(UniversalCheckoutAnalyticsContextData.RESIDENT_VALIDATION, UniversalCheckoutTrackActions.FAIL);
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            analyticsContextDataBuilderWithLinkCategory.c(UniversalCheckoutAnalyticsContextData.RESIDENT_VALIDATION, UniversalCheckoutTrackActions.CANCEL);
        }
        this.analyticsHelper.b(UniversalCheckoutTrackActions.FL_RESIDENT_VERIFICATION_FINISH, analyticsContextDataBuilderWithLinkCategory.f());
    }

    public final void trackStartIdMeFlow() {
        this.analyticsHelper.b(UniversalCheckoutTrackActions.FL_RESIDENT_VERIFICATION_START, getAnalyticsContextDataBuilderWithLinkCategory().f());
    }
}
