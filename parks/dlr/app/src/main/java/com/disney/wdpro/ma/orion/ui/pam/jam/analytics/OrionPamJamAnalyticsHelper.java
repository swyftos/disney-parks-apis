package com.disney.wdpro.ma.orion.ui.pam.jam.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalytics;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.ModifyState;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import com.disney.wdpro.ma.support.analytics.extensions.MAAnalyticsDurationExtensions;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import com.disney.wdpro.ma.support.core.data.MAParkAppDestination;
import java.util.Locale;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B#\b\u0007\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0011R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/jam/analytics/OrionPamJamAnalyticsHelper;", "Lcom/disney/wdpro/ma/orion/ui/common/analytics/OrionCommonAnalytics;", "Lcom/disney/wdpro/ma/support/analytics/extensions/MAAnalyticsDurationExtensions;", "", "callingClass", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;", "parkAppConfiguration", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;)V", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/ModifyState;", "modifyState", "", "trackStateJamScreenLoad", "(Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/ModifyState;)V", "trackStateJamModifyGuestClicked", "Ljava/lang/String;", "Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionPamJamAnalyticsHelper extends OrionCommonAnalytics implements MAAnalyticsDurationExtensions {
    public static final int $stable = 8;

    @NotNull
    private final String callingClass;

    @NotNull
    private final MAParkAppConfiguration parkAppConfiguration;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ModifyState.values().length];
            try {
                iArr[ModifyState.PREMIER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ModifyState.MULTI_PASS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ModifyState.SINGLE_PASS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public OrionPamJamAnalyticsHelper(@MACallingClass @NotNull String str, @NotNull k kVar, @NotNull MAParkAppConfiguration mAParkAppConfiguration) {
        super(kVar);
        Intrinsics.checkNotNullParameter(str, "callingClass");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(mAParkAppConfiguration, "parkAppConfiguration");
        this.callingClass = str;
        this.parkAppConfiguration = mAParkAppConfiguration;
    }

    public final void trackStateJamModifyGuestClicked(@NotNull ModifyState modifyState) {
        Intrinsics.checkNotNullParameter(modifyState, "modifyState");
        Map mapMapOf = MapsKt.mapOf(TuplesKt.to("link.category", WhenMappings.$EnumSwitchMapping$0[modifyState.ordinal()] == 1 ? "LLPremierModification" : "LightningLaneModification"));
        MAParkAppDestination destinationCode = this.parkAppConfiguration.getDestinationCode();
        String lowerCase = String.valueOf(destinationCode != null ? destinationCode.name() : null).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        getAnalyticsHelper().b(OrionPamJamAnalyticsConstants.INSTANCE.getAction(lowerCase, modifyState), mapMapOf);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void trackStateJamScreenLoad(@NotNull ModifyState modifyState) throws NoWhenBranchMatchedException {
        String str;
        Intrinsics.checkNotNullParameter(modifyState, "modifyState");
        Map mapMapOf = MapsKt.mapOf(TuplesKt.to("store", "Experience"));
        int i = WhenMappings.$EnumSwitchMapping$0[modifyState.ordinal()];
        if (i == 1) {
            str = OrionPamJamAnalyticsConstants.BWGS_PREMIER_PASS_LOAD_STATE;
        } else if (i == 2) {
            str = OrionPamJamAnalyticsConstants.BWGS_MULTI_PASS_LOAD_STATE;
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            str = OrionPamJamAnalyticsConstants.BWGS_SINGLE_PASS_LOAD_STATE;
        }
        getAnalyticsHelper().d(str, this.callingClass, mapMapOf);
    }
}
