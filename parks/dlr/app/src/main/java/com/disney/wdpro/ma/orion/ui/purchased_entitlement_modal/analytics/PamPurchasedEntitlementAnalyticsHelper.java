package com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.ui.booked_experiences.analytics.maps.OrionBookedExperienceHalfStackDismissedContextMap;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalytics;
import com.disney.wdpro.ma.orion.ui.common.analytics.helpers.OrionGlobalCtaAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.OrionExperienceAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.analytics.maps.PamPurchasedEntitlementHalfStackItemPressedContextMap;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.ModifyState;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.PamAudioTalesData;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.PamModifyCTAData;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.PamPhotoPassLensesData;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.PamPhotoPassPhotosData;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.PamPurchaseAnotherCTAData;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.PamRedeemData;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.PamShowExperience;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.PamShowPartyCTAData;
import com.disney.wdpro.ma.support.analytics.extensions.MAAnalyticsDurationExtensions;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import com.disney.wdpro.ma.support.core.data.MAParkAppDestination;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import java.time.LocalDateTime;
import java.util.Locale;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B)\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J)\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018J1\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00192\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u001c\u0010\u001dJ)\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u001e2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010\"\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020!2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\"\u0010#J\u001f\u0010%\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020$2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b%\u0010&J)\u0010(\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020'2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b(\u0010)J\u001f\u0010+\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020*2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b+\u0010,J\u001f\u0010.\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020-2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b.\u0010/J\u0015\u00100\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b0\u00101J\r\u00102\u001a\u00020\u000e¢\u0006\u0004\b2\u00103R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u00104R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u00105R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u00106R\u0016\u00107\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108¨\u00069"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/analytics/PamPurchasedEntitlementAnalyticsHelper;", "Lcom/disney/wdpro/ma/orion/ui/common/analytics/OrionCommonAnalytics;", "Lcom/disney/wdpro/ma/support/analytics/extensions/MAAnalyticsDurationExtensions;", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/ma/orion/ui/common/analytics/helpers/OrionGlobalCtaAnalyticsHelper;", "globalCtaAnalyticsHelper", "Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;", "maParkAppConfiguration", "<init>", "(Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/ma/orion/ui/common/analytics/helpers/OrionGlobalCtaAnalyticsHelper;Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;)V", "Ljava/time/LocalDateTime;", "", "setPageLoadTime", "(Ljava/time/LocalDateTime;)V", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/PamPurchaseAnotherCTAData;", "ctaData", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/ModifyState;", "modifyState", "Lcom/disney/wdpro/ma/support/core/data/MAParkAppDestination;", ServicesConstants.URL_PARAM_DESTINATION, "trackActionPurchaseAnotherCTA", "(Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/PamPurchaseAnotherCTAData;Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/ModifyState;Lcom/disney/wdpro/ma/support/core/data/MAParkAppDestination;)V", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/PamModifyCTAData;", "", "parkName", "trackActionModifyCTA", "(Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/PamModifyCTAData;Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/ModifyState;Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/data/MAParkAppDestination;)V", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/PamPhotoPassLensesData;", "trackActionPhotoPassLensesCTA", "(Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/PamPhotoPassLensesData;Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/ModifyState;Lcom/disney/wdpro/ma/support/core/data/MAParkAppDestination;)V", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/PamPhotoPassPhotosData;", "trackActionPhotoPassPhotosCTA", "(Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/PamPhotoPassPhotosData;Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/ModifyState;)V", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/PamRedeemData;", "trackActionRedeemHandlerCTA", "(Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/PamRedeemData;Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/ModifyState;)V", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/PamAudioTalesData;", "trackActionAudioTalesCTA", "(Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/PamAudioTalesData;Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/ModifyState;Lcom/disney/wdpro/ma/support/core/data/MAParkAppDestination;)V", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/PamShowExperience;", "trackActionExperienceTalesCTA", "(Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/PamShowExperience;Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/ModifyState;)V", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/PamShowPartyCTAData;", "trackActionPartyTalesCTA", "(Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/PamShowPartyCTAData;Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/ModifyState;)V", "trackActionChangeDateParkTalesCTA", "(Ljava/lang/String;)V", "trackHalfStackDismissAction", "()V", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/ma/orion/ui/common/analytics/helpers/OrionGlobalCtaAnalyticsHelper;", "Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;", "pageLoadTime", "Ljava/time/LocalDateTime;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PamPurchasedEntitlementAnalyticsHelper extends OrionCommonAnalytics implements MAAnalyticsDurationExtensions {
    public static final int $stable = 8;

    @NotNull
    private final OrionGlobalCtaAnalyticsHelper globalCtaAnalyticsHelper;

    @NotNull
    private final MAParkAppConfiguration maParkAppConfiguration;

    @NotNull
    private LocalDateTime pageLoadTime;

    @NotNull
    private final x time;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public PamPurchasedEntitlementAnalyticsHelper(@NotNull k kVar, @NotNull x xVar, @NotNull OrionGlobalCtaAnalyticsHelper orionGlobalCtaAnalyticsHelper, @NotNull MAParkAppConfiguration mAParkAppConfiguration) {
        super(kVar);
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(orionGlobalCtaAnalyticsHelper, "globalCtaAnalyticsHelper");
        Intrinsics.checkNotNullParameter(mAParkAppConfiguration, "maParkAppConfiguration");
        this.time = xVar;
        this.globalCtaAnalyticsHelper = orionGlobalCtaAnalyticsHelper;
        this.maParkAppConfiguration = mAParkAppConfiguration;
        this.pageLoadTime = TimeExtensionsKt.toLocalDateTime(xVar);
    }

    public final void setPageLoadTime(@NotNull LocalDateTime time) {
        Intrinsics.checkNotNullParameter(time, "time");
        this.pageLoadTime = time;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    public final void trackActionAudioTalesCTA(@NotNull PamAudioTalesData ctaData, @Nullable ModifyState modifyState, @Nullable MAParkAppDestination destination) {
        String lowerCase;
        String strName;
        Intrinsics.checkNotNullParameter(ctaData, "ctaData");
        k analyticsHelper = getAnalyticsHelper();
        OrionExperienceAnalyticsConstants orionExperienceAnalyticsConstants = OrionExperienceAnalyticsConstants.INSTANCE;
        if (destination == null || (strName = destination.name()) == null) {
            lowerCase = "";
        } else {
            lowerCase = strName.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (lowerCase == null) {
                lowerCase = "";
            }
        }
        analyticsHelper.b(orionExperienceAnalyticsConstants.actionMultiPassAudiotalesCardClick(lowerCase), new PamPurchasedEntitlementHalfStackItemPressedContextMap(null, 1, null).build());
    }

    public final void trackActionChangeDateParkTalesCTA(@NotNull String parkName) {
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        getAnalyticsHelper().b(this.maParkAppConfiguration.isWDW() ? OrionExperienceAnalyticsConstants.ACTION_WDW_PREMIER_PASS_CHANGE_DATE : OrionExperienceAnalyticsConstants.ACTION_DLR_PREMIER_PASS_CHANGE_DATE, new PamPurchasedEntitlementHalfStackItemPressedContextMap(parkName).build());
    }

    public final void trackActionExperienceTalesCTA(@NotNull PamShowExperience ctaData, @Nullable ModifyState modifyState) {
        Intrinsics.checkNotNullParameter(ctaData, "ctaData");
        String str = this.maParkAppConfiguration.isWDW() ? OrionExperienceAnalyticsConstants.ACTION_WDW_PREMIER_EXPERIENCE_CARD_CLICK : OrionExperienceAnalyticsConstants.ACTION_DLR_PREMIER_EXPERIENCE_CARD_CLICK;
        if (modifyState != ModifyState.PREMIER) {
            str = "";
        }
        getAnalyticsHelper().b(str, new PamPurchasedEntitlementHalfStackItemPressedContextMap(null, 1, null).build());
    }

    /* JADX WARN: Code duplicated, block: B:8:0x002e  */
    public final void trackActionModifyCTA(@NotNull PamModifyCTAData ctaData, @Nullable ModifyState modifyState, @NotNull String parkName, @Nullable MAParkAppDestination destination) {
        String lowerCase;
        String strName;
        Intrinsics.checkNotNullParameter(ctaData, "ctaData");
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Map<String, String> mapBuild = new PamPurchasedEntitlementHalfStackItemPressedContextMap(parkName).build();
        k analyticsHelper = getAnalyticsHelper();
        OrionExperienceAnalyticsConstants orionExperienceAnalyticsConstants = OrionExperienceAnalyticsConstants.INSTANCE;
        if (destination == null || (strName = destination.name()) == null) {
            lowerCase = "";
        } else {
            lowerCase = strName.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (lowerCase == null) {
                lowerCase = "";
            }
        }
        analyticsHelper.b(orionExperienceAnalyticsConstants.actionMultiPassModifyCardClick(lowerCase), mapBuild);
    }

    public final void trackActionPartyTalesCTA(@NotNull PamShowPartyCTAData ctaData, @Nullable ModifyState modifyState) {
        Intrinsics.checkNotNullParameter(ctaData, "ctaData");
        String str = this.maParkAppConfiguration.isWDW() ? OrionExperienceAnalyticsConstants.ACTION_WDW_PREMIER_SHOW_PARTY_CLICK : OrionExperienceAnalyticsConstants.ACTION_DLR_PREMIER_SHOW_PARTY_CLICK;
        if (modifyState != ModifyState.PREMIER) {
            str = "";
        }
        getAnalyticsHelper().b(str, new PamPurchasedEntitlementHalfStackItemPressedContextMap("").build());
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002e  */
    public final void trackActionPhotoPassLensesCTA(@NotNull PamPhotoPassLensesData ctaData, @Nullable ModifyState modifyState, @Nullable MAParkAppDestination destination) {
        String lowerCase;
        String strName;
        Intrinsics.checkNotNullParameter(ctaData, "ctaData");
        String strActionMultiPassPhotoPassLensesCardClick = this.maParkAppConfiguration.isWDW() ? OrionExperienceAnalyticsConstants.ACTION_WDW_PREMIER_PHOTO_PASS_LENSES_CLICK : OrionExperienceAnalyticsConstants.ACTION_DLR_PREMIER_PHOTO_PASS_LENSES_CLICK;
        if (modifyState != ModifyState.PREMIER) {
            OrionExperienceAnalyticsConstants orionExperienceAnalyticsConstants = OrionExperienceAnalyticsConstants.INSTANCE;
            if (destination == null || (strName = destination.name()) == null) {
                lowerCase = "";
            } else {
                lowerCase = strName.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (lowerCase == null) {
                    lowerCase = "";
                }
            }
            strActionMultiPassPhotoPassLensesCardClick = orionExperienceAnalyticsConstants.actionMultiPassPhotoPassLensesCardClick(lowerCase);
        }
        getAnalyticsHelper().b(strActionMultiPassPhotoPassLensesCardClick, new PamPurchasedEntitlementHalfStackItemPressedContextMap(null, 1, null).build());
    }

    public final void trackActionPhotoPassPhotosCTA(@NotNull PamPhotoPassPhotosData ctaData, @Nullable ModifyState modifyState) {
        Intrinsics.checkNotNullParameter(ctaData, "ctaData");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    public final void trackActionPurchaseAnotherCTA(@NotNull PamPurchaseAnotherCTAData ctaData, @Nullable ModifyState modifyState, @Nullable MAParkAppDestination destination) {
        String lowerCase;
        String strName;
        Intrinsics.checkNotNullParameter(ctaData, "ctaData");
        k analyticsHelper = getAnalyticsHelper();
        OrionExperienceAnalyticsConstants orionExperienceAnalyticsConstants = OrionExperienceAnalyticsConstants.INSTANCE;
        if (destination == null || (strName = destination.name()) == null) {
            lowerCase = "";
        } else {
            lowerCase = strName.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (lowerCase == null) {
                lowerCase = "";
            }
        }
        analyticsHelper.b(orionExperienceAnalyticsConstants.actionMultiPassPurchaseAnotherCardClick(lowerCase), new PamPurchasedEntitlementHalfStackItemPressedContextMap(null, 1, null).build());
    }

    public final void trackActionRedeemHandlerCTA(@NotNull PamRedeemData ctaData, @Nullable ModifyState modifyState) {
        Intrinsics.checkNotNullParameter(ctaData, "ctaData");
    }

    public final void trackHalfStackDismissAction() {
        getAnalyticsHelper().b(OrionExperienceAnalyticsConstants.VALUE_HALF_STACK_DISMISS, new OrionBookedExperienceHalfStackDismissedContextMap().build());
    }
}
