package com.disney.wdpro.ma.orion.ui.experiences.helper.vq;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.cms.dynamicdata.tipboard.OrionTipBoardScreenContent;
import com.disney.wdpro.ma.orion.compose.ui.tipboard.OrionActionItemConfigurationModel;
import com.disney.wdpro.ma.orion.compose.ui.tipboard.OrionActionItemIconConfiguration;
import com.disney.wdpro.ma.orion.compose.ui.tipboard.OrionTipBoardActionItemComposableDefaults;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionVQUnavailableReason;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionVirtualQueue;
import com.disney.wdpro.ma.orion.ui.experiences.OrionActionItemAccessibilityHelper;
import com.disney.wdpro.ma.orion.ui.experiences.OrionTipBoardCardColorsHelper;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.OrionExperienceAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.OrionExperienceProductStringHelper;
import com.disney.wdpro.ma.orion.ui.experiences.helper.CustomAssetColorHelper;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import j3.e;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u0001B9\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJA\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0000¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010 R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010!R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\"R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010#R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010$¨\u0006%"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/helper/vq/OrionVQUnavailableViewHelper;", "", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/OrionExperienceAnalyticsHelper;", "analyticsHelper", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionTipBoardCardColorsHelper;", "colorsHelper", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionActionItemAccessibilityHelper;", "actionItemAccessibilityHelper", "Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/OrionExperienceProductStringHelper;", "productStringHelper", "Lcom/disney/wdpro/ma/orion/ui/experiences/helper/CustomAssetColorHelper;", "customProductIconHelper", "<init>", "(Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/OrionExperienceAnalyticsHelper;Lcom/disney/wdpro/ma/orion/ui/experiences/OrionTipBoardCardColorsHelper;Lcom/disney/wdpro/ma/orion/ui/experiences/OrionActionItemAccessibilityHelper;Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/OrionExperienceProductStringHelper;Lcom/disney/wdpro/ma/orion/ui/experiences/helper/CustomAssetColorHelper;)V", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionVirtualQueue;", "vq", "", "totalItemsCount", "accessibilityCurrentItemIndex", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionVirtualQueueOfferContent;", "virtualWaitContent", "", "title", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "productIcon", "Lcom/disney/wdpro/ma/orion/compose/ui/tipboard/OrionActionItemConfigurationModel;", "getConfig$orion_ui_release", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionVirtualQueue;IILcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionVirtualQueueOfferContent;Ljava/lang/String;Lcom/disney/wdpro/ma/support/assets/MAAssetType;)Lcom/disney/wdpro/ma/orion/compose/ui/tipboard/OrionActionItemConfigurationModel;", "getConfig", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/OrionExperienceAnalyticsHelper;", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionTipBoardCardColorsHelper;", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionActionItemAccessibilityHelper;", "Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/OrionExperienceProductStringHelper;", "Lcom/disney/wdpro/ma/orion/ui/experiences/helper/CustomAssetColorHelper;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionVQUnavailableViewHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionVQUnavailableViewHelper.kt\ncom/disney/wdpro/ma/orion/ui/experiences/helper/vq/OrionVQUnavailableViewHelper\n+ 2 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedStringKt\n*L\n1#1,94:1\n1574#2:95\n1394#2,6:96\n*S KotlinDebug\n*F\n+ 1 OrionVQUnavailableViewHelper.kt\ncom/disney/wdpro/ma/orion/ui/experiences/helper/vq/OrionVQUnavailableViewHelper\n*L\n72#1:95\n73#1:96,6\n*E\n"})
public final class OrionVQUnavailableViewHelper {
    public static final int $stable = 8;

    @NotNull
    private final OrionActionItemAccessibilityHelper actionItemAccessibilityHelper;

    @NotNull
    private final OrionExperienceAnalyticsHelper analyticsHelper;

    @NotNull
    private final OrionTipBoardCardColorsHelper colorsHelper;

    @NotNull
    private final CustomAssetColorHelper customProductIconHelper;

    @NotNull
    private final OrionExperienceProductStringHelper productStringHelper;

    @NotNull
    private final x time;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OrionVQUnavailableReason.values().length];
            try {
                iArr[OrionVQUnavailableReason.DISTRIBUTION_ENDED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public OrionVQUnavailableViewHelper(@NotNull x xVar, @NotNull OrionExperienceAnalyticsHelper orionExperienceAnalyticsHelper, @NotNull OrionTipBoardCardColorsHelper orionTipBoardCardColorsHelper, @NotNull OrionActionItemAccessibilityHelper orionActionItemAccessibilityHelper, @NotNull OrionExperienceProductStringHelper orionExperienceProductStringHelper, @NotNull CustomAssetColorHelper customAssetColorHelper) {
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(orionExperienceAnalyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(orionTipBoardCardColorsHelper, "colorsHelper");
        Intrinsics.checkNotNullParameter(orionActionItemAccessibilityHelper, "actionItemAccessibilityHelper");
        Intrinsics.checkNotNullParameter(orionExperienceProductStringHelper, "productStringHelper");
        Intrinsics.checkNotNullParameter(customAssetColorHelper, "customProductIconHelper");
        this.time = xVar;
        this.analyticsHelper = orionExperienceAnalyticsHelper;
        this.colorsHelper = orionTipBoardCardColorsHelper;
        this.actionItemAccessibilityHelper = orionActionItemAccessibilityHelper;
        this.productStringHelper = orionExperienceProductStringHelper;
        this.customProductIconHelper = customAssetColorHelper;
    }

    @NotNull
    public final OrionActionItemConfigurationModel getConfig$orion_ui_release(@NotNull OrionVirtualQueue vq, int totalItemsCount, int accessibilityCurrentItemIndex, @NotNull OrionTipBoardScreenContent.OrionVirtualQueueOfferContent virtualWaitContent, @NotNull String title, @Nullable MAAssetType productIcon) {
        String str;
        String virtualQueueOfferUnvailableAccessibilityText;
        String stateText;
        String stateText2;
        Intrinsics.checkNotNullParameter(vq, "vq");
        Intrinsics.checkNotNullParameter(virtualWaitContent, "virtualWaitContent");
        Intrinsics.checkNotNullParameter(title, "title");
        OrionVQUnavailableReason unavailableReason = vq.getUnavailableReason();
        if ((unavailableReason == null ? -1 : WhenMappings.$EnumSwitchMapping$0[unavailableReason.ordinal()]) == 1) {
            OrionTipBoardScreenContent.OfferButtonStateContent offerButtonStateContent = (OrionTipBoardScreenContent.OfferButtonStateContent) virtualWaitContent.getStates().get("AT_CAPACITY");
            str = (offerButtonStateContent == null || (stateText2 = offerButtonStateContent.getStateText()) == null) ? "" : stateText2;
            virtualQueueOfferUnvailableAccessibilityText = this.actionItemAccessibilityHelper.getVirtualQueueOfferUnvailableAccessibilityText(offerButtonStateContent != null ? offerButtonStateContent.getAccessibility() : null, accessibilityCurrentItemIndex, totalItemsCount, title, str);
        } else {
            OrionTipBoardScreenContent.OfferButtonStateContent offerButtonStateContent2 = (OrionTipBoardScreenContent.OfferButtonStateContent) virtualWaitContent.getStates().get("UNAVAILABLE");
            str = (offerButtonStateContent2 == null || (stateText = offerButtonStateContent2.getStateText()) == null) ? "" : stateText;
            virtualQueueOfferUnvailableAccessibilityText = this.actionItemAccessibilityHelper.getVirtualQueueOfferUnvailableAccessibilityText(offerButtonStateContent2 != null ? offerButtonStateContent2.getAccessibility() : null, accessibilityCurrentItemIndex, totalItemsCount, title, str);
        }
        String str2 = virtualQueueOfferUnvailableAccessibilityText;
        e.b bVar = new e.b(0, 1, (DefaultConstructorMarker) null);
        OrionTipBoardActionItemComposableDefaults orionTipBoardActionItemComposableDefaults = OrionTipBoardActionItemComposableDefaults.INSTANCE;
        int iW = bVar.w(orionTipBoardActionItemComposableDefaults.getHeavyFont14SpanStyle());
        try {
            bVar.n(str);
            Unit unit = Unit.INSTANCE;
            bVar.s(iW);
            return new OrionActionItemConfigurationModel(productIcon != null ? new OrionActionItemIconConfiguration(productIcon, productIcon) : null, title, (String) null, false, false, bVar.x(), orionTipBoardActionItemComposableDefaults.getNonBookedStateActionItemColorInformation(), false, (Boolean) null, str2, (String) null, (Function0) null, 3348, (DefaultConstructorMarker) null);
        } catch (Throwable th) {
            bVar.s(iW);
            throw th;
        }
    }
}
