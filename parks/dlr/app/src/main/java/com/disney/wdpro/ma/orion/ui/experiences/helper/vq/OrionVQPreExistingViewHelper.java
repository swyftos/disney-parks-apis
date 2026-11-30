package com.disney.wdpro.ma.orion.ui.experiences.helper.vq;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionDefaultPeptasiaAssetTypes;
import com.disney.wdpro.ma.orion.cms.dynamicdata.tipboard.OrionTipBoardScreenContent;
import com.disney.wdpro.ma.orion.compose.ui.tipboard.OrionActionItemConfigurationModel;
import com.disney.wdpro.ma.orion.compose.ui.tipboard.OrionActionItemIconConfiguration;
import com.disney.wdpro.ma.orion.compose.ui.tipboard.OrionTipBoardActionItemComposableDefaults;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionExperience;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionParkUiModel;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionVirtualQueue;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionVirtualQueueDisplayType;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionVirtualQueueGroupingIdentifier;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionVirtualQueueGroupingIdentifierType;
import com.disney.wdpro.ma.orion.domain.repositories.virtual_queue.OrionMultiVQDeepLinkExceptionHelper;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.booked_experiences.analytics.OrionBookedExperienceAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.HalfStackCTARowData;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.OrionBookedExperienceModalNavData;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.OrionBookedExperienceType;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.VirtualQueueDetailCTAData;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.VirtualQueueJoinAnotherCTAData;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.VirtualQueueLeaveQueueCTAData;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.VirtualQueueRedeemCTAData;
import com.disney.wdpro.ma.orion.ui.common.analytics.helpers.OrionGlobalCtaAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.experiences.OrionActionItemAccessibilityHelper;
import com.disney.wdpro.ma.orion.ui.experiences.OrionTipBoardCardColorState;
import com.disney.wdpro.ma.orion.ui.experiences.OrionTipBoardCardColorsHelper;
import com.disney.wdpro.ma.orion.ui.experiences.OrionTipBoardCardColorsHelperKt;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.OrionExperienceAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.OrionExperienceProductStringHelper;
import com.disney.wdpro.ma.orion.ui.experiences.helper.CustomAssetColorHelper;
import com.disney.wdpro.ma.orion.ui.experiences.helper.vq.OrionVQPreExistingViewHelper;
import com.disney.wdpro.ma.orion.ui.hub.OrionHubExperienceModalNavigationHelper;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import com.disney.wdpro.ma.view_commons.MATextStyleConfig;
import j3.e;
import java.time.LocalDate;
import java.time.LocalTime;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0001\u0018\u00002\u00020\u0001BQ\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015Jc\u0010%\u001a\u00020#2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\u00182\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020#0\"H\u0002¢\u0006\u0004\b%\u0010&Jk\u0010)\u001a\u00020#2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010(\u001a\u00020'2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\u00182\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020#0\"H\u0002¢\u0006\u0004\b)\u0010*J_\u00105\u001a\u00020#2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020+2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010/\u001a\u00020.2\u0006\u0010\u001f\u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u00101\u001a\u0002002\u0006\u00103\u001a\u0002022\u0006\u00104\u001a\u00020\u0018H\u0002¢\u0006\u0004\b5\u00106Jq\u0010B\u001a\u00020?2\u0006\u0010/\u001a\u00020.2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u00108\u001a\u0002072\u0006\u00101\u001a\u0002002\u0006\u0010\u001f\u001a\u00020\u001b2\u0006\u00109\u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\u00182\u0006\u0010:\u001a\u00020\u001b2\u0006\u0010<\u001a\u00020;2\u0006\u0010,\u001a\u00020\u00182\b\u0010>\u001a\u0004\u0018\u00010=H\u0000¢\u0006\u0004\b@\u0010AJ\u0017\u0010F\u001a\u00020C2\u0006\u0010\u001e\u001a\u00020\u001dH\u0000¢\u0006\u0004\bD\u0010ER\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010GR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010HR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010IR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010JR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010KR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010LR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010MR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010NR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010O¨\u0006P"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/helper/vq/OrionVQPreExistingViewHelper;", "", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/OrionExperienceAnalyticsHelper;", "analyticsHelper", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionTipBoardCardColorsHelper;", "colorsHelper", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionActionItemAccessibilityHelper;", "actionItemAccessibilityHelper", "Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/OrionExperienceProductStringHelper;", "productStringHelper", "Lcom/disney/wdpro/ma/orion/ui/experiences/helper/CustomAssetColorHelper;", "customProductIconHelper", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/analytics/OrionBookedExperienceAnalyticsHelper;", "orionBookedExperienceAnalyticsHelper", "Lcom/disney/wdpro/ma/orion/ui/hub/OrionHubExperienceModalNavigationHelper;", "hubNavigationHelper", "Lcom/disney/wdpro/ma/orion/domain/repositories/virtual_queue/OrionMultiVQDeepLinkExceptionHelper;", "multiVqExceptionHelper", "<init>", "(Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/OrionExperienceAnalyticsHelper;Lcom/disney/wdpro/ma/orion/ui/experiences/OrionTipBoardCardColorsHelper;Lcom/disney/wdpro/ma/orion/ui/experiences/OrionActionItemAccessibilityHelper;Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/OrionExperienceProductStringHelper;Lcom/disney/wdpro/ma/orion/ui/experiences/helper/CustomAssetColorHelper;Lcom/disney/wdpro/ma/orion/ui/booked_experiences/analytics/OrionBookedExperienceAnalyticsHelper;Lcom/disney/wdpro/ma/orion/ui/hub/OrionHubExperienceModalNavigationHelper;Lcom/disney/wdpro/ma/orion/domain/repositories/virtual_queue/OrionMultiVQDeepLinkExceptionHelper;)V", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "facilityInfo", "", "experienceName", "parkName", "", "onBoardedGuestsSize", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionVirtualQueue;", "vq", "currentExperienceIndex", "currentItemIndex", "section", "Lkotlin/Function1;", "", "navigateToVQ", "navigateToVQFlowAvailable", "(Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/lang/String;Ljava/lang/String;ILcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionVirtualQueue;IILjava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Ljava/time/LocalTime;", "availableTime", "navigateToVQFlowAcceptingPartyCreation", "(Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/lang/String;Ljava/lang/String;ILjava/time/LocalTime;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionVirtualQueue;IILjava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "title", "subtitle", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExperience;", "experience", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkUiModel;", "park", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$TipBoardHalfStackProductContent;", "content", "btnText", "openHalfStack", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionVirtualQueue;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExperience;ILjava/lang/String;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkUiModel;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$TipBoardHalfStackProductContent;Ljava/lang/String;)V", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent;", "screenContent", "totalItemsCount", "accessibilityCurrentItemIndex", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionVirtualQueueOfferContent;", "virtualWaitContent", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "productIcon", "Lcom/disney/wdpro/ma/orion/compose/ui/tipboard/OrionActionItemConfigurationModel;", "getConfig$orion_ui_release", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExperience;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionVirtualQueue;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkUiModel;IILjava/lang/String;ILcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionVirtualQueueOfferContent;Ljava/lang/String;Lcom/disney/wdpro/ma/support/assets/MAAssetType;)Lcom/disney/wdpro/ma/orion/compose/ui/tipboard/OrionActionItemConfigurationModel;", "getConfig", "", "isJoinAnother$orion_ui_release", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionVirtualQueue;)Z", "isJoinAnother", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/OrionExperienceAnalyticsHelper;", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionTipBoardCardColorsHelper;", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionActionItemAccessibilityHelper;", "Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/OrionExperienceProductStringHelper;", "Lcom/disney/wdpro/ma/orion/ui/experiences/helper/CustomAssetColorHelper;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/analytics/OrionBookedExperienceAnalyticsHelper;", "Lcom/disney/wdpro/ma/orion/ui/hub/OrionHubExperienceModalNavigationHelper;", "Lcom/disney/wdpro/ma/orion/domain/repositories/virtual_queue/OrionMultiVQDeepLinkExceptionHelper;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionVQPreExistingViewHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionVQPreExistingViewHelper.kt\ncom/disney/wdpro/ma/orion/ui/experiences/helper/vq/OrionVQPreExistingViewHelper\n+ 2 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedStringKt\n*L\n1#1,334:1\n1574#2:335\n1394#2,6:336\n1394#2,6:342\n*S KotlinDebug\n*F\n+ 1 OrionVQPreExistingViewHelper.kt\ncom/disney/wdpro/ma/orion/ui/experiences/helper/vq/OrionVQPreExistingViewHelper\n*L\n109#1:335\n110#1:336,6\n115#1:342,6\n*E\n"})
public final class OrionVQPreExistingViewHelper {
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
    private final OrionHubExperienceModalNavigationHelper hubNavigationHelper;

    @NotNull
    private final OrionMultiVQDeepLinkExceptionHelper multiVqExceptionHelper;

    @NotNull
    private final OrionBookedExperienceAnalyticsHelper orionBookedExperienceAnalyticsHelper;

    @NotNull
    private final OrionExperienceProductStringHelper productStringHelper;

    @NotNull
    private final x time;

    @Inject
    public OrionVQPreExistingViewHelper(@NotNull x xVar, @NotNull OrionExperienceAnalyticsHelper orionExperienceAnalyticsHelper, @NotNull OrionTipBoardCardColorsHelper orionTipBoardCardColorsHelper, @NotNull OrionActionItemAccessibilityHelper orionActionItemAccessibilityHelper, @NotNull OrionExperienceProductStringHelper orionExperienceProductStringHelper, @NotNull CustomAssetColorHelper customAssetColorHelper, @NotNull OrionBookedExperienceAnalyticsHelper orionBookedExperienceAnalyticsHelper, @NotNull OrionHubExperienceModalNavigationHelper orionHubExperienceModalNavigationHelper, @NotNull OrionMultiVQDeepLinkExceptionHelper orionMultiVQDeepLinkExceptionHelper) {
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(orionExperienceAnalyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(orionTipBoardCardColorsHelper, "colorsHelper");
        Intrinsics.checkNotNullParameter(orionActionItemAccessibilityHelper, "actionItemAccessibilityHelper");
        Intrinsics.checkNotNullParameter(orionExperienceProductStringHelper, "productStringHelper");
        Intrinsics.checkNotNullParameter(customAssetColorHelper, "customProductIconHelper");
        Intrinsics.checkNotNullParameter(orionBookedExperienceAnalyticsHelper, "orionBookedExperienceAnalyticsHelper");
        Intrinsics.checkNotNullParameter(orionHubExperienceModalNavigationHelper, "hubNavigationHelper");
        Intrinsics.checkNotNullParameter(orionMultiVQDeepLinkExceptionHelper, "multiVqExceptionHelper");
        this.time = xVar;
        this.analyticsHelper = orionExperienceAnalyticsHelper;
        this.colorsHelper = orionTipBoardCardColorsHelper;
        this.actionItemAccessibilityHelper = orionActionItemAccessibilityHelper;
        this.productStringHelper = orionExperienceProductStringHelper;
        this.customProductIconHelper = customAssetColorHelper;
        this.orionBookedExperienceAnalyticsHelper = orionBookedExperienceAnalyticsHelper;
        this.hubNavigationHelper = orionHubExperienceModalNavigationHelper;
        this.multiVqExceptionHelper = orionMultiVQDeepLinkExceptionHelper;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getConfig$lambda$2(OrionVQPreExistingViewHelper orionVQPreExistingViewHelper, OrionExperience orionExperience, MATextStyleConfig mATextStyleConfig, OrionVirtualQueue orionVirtualQueue, int i, String str, OrionFacilityInfo orionFacilityInfo, OrionParkUiModel orionParkUiModel, OrionTipBoardScreenContent orionTipBoardScreenContent, String str2) {
        orionVQPreExistingViewHelper.openHalfStack(TextWithAccessibility.Companion.toAccessibilityText(orionExperience.getName(), orionExperience.getName()), mATextStyleConfig.getTextWithAccessibility(), orionVirtualQueue, orionExperience, i, str, orionFacilityInfo, orionParkUiModel, orionTipBoardScreenContent.getTipBoardHalfStackContent().getVirtualQueue(), str2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void navigateToVQFlowAcceptingPartyCreation(OrionFacilityInfo facilityInfo, String experienceName, String parkName, int onBoardedGuestsSize, LocalTime availableTime, OrionVirtualQueue vq, int currentExperienceIndex, int currentItemIndex, String section, Function1<? super OrionVirtualQueue, Unit> navigateToVQ) throws NoWhenBranchMatchedException {
        OrionExperienceAnalyticsHelper orionExperienceAnalyticsHelper = this.analyticsHelper;
        LocalDate localDate = TimeExtensionsKt.toLocalDate(this.time);
        String virtualQueueProductString = this.productStringHelper.getVirtualQueueProductString(vq, facilityInfo, onBoardedGuestsSize);
        if (virtualQueueProductString == null) {
            virtualQueueProductString = "";
        }
        orionExperienceAnalyticsHelper.trackActionVQJoinPressed(facilityInfo, experienceName, parkName, onBoardedGuestsSize, true, true, localDate, availableTime, null, "TipBoard", vq, currentExperienceIndex, currentItemIndex, section, virtualQueueProductString, String.valueOf(this.productStringHelper.getVirtualQueueEvents(vq)));
        navigateToVQ.invoke(vq);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void navigateToVQFlowAvailable(OrionFacilityInfo facilityInfo, String experienceName, String parkName, int onBoardedGuestsSize, OrionVirtualQueue vq, int currentExperienceIndex, int currentItemIndex, String section, Function1<? super OrionVirtualQueue, Unit> navigateToVQ) throws NoWhenBranchMatchedException {
        OrionExperienceAnalyticsHelper orionExperienceAnalyticsHelper = this.analyticsHelper;
        LocalDate localDate = TimeExtensionsKt.toLocalDate(this.time);
        String virtualQueueProductString = this.productStringHelper.getVirtualQueueProductString(vq, facilityInfo, onBoardedGuestsSize);
        if (virtualQueueProductString == null) {
            virtualQueueProductString = "";
        }
        orionExperienceAnalyticsHelper.trackActionVQJoinPressed(facilityInfo, experienceName, parkName, onBoardedGuestsSize, true, false, localDate, null, null, "TipBoard", vq, currentExperienceIndex, currentItemIndex, section, virtualQueueProductString, String.valueOf(this.productStringHelper.getVirtualQueueEvents(vq)));
        navigateToVQ.invoke(vq);
    }

    private final void openHalfStack(TextWithAccessibility title, TextWithAccessibility subtitle, OrionVirtualQueue vq, OrionExperience experience, int currentExperienceIndex, String section, OrionFacilityInfo facilityInfo, OrionParkUiModel park, OrionTipBoardScreenContent.TipBoardHalfStackProductContent content, String btnText) {
        MAAssetType halfStackDetails;
        String text;
        String textAccessibility;
        MAAssetType halfStackFlexCancel;
        String text2;
        String textAccessibility2;
        String positionHash;
        MAAssetType halfStackVQJoin;
        String text3;
        String textAccessibility3;
        MAAssetType halfStackVQBarcode;
        String str;
        String text4;
        String textAccessibility4;
        String positionHash2;
        String positionHash3;
        boolean zIsJoinAnother$orion_ui_release = isJoinAnother$orion_ui_release(vq);
        OrionHubExperienceModalNavigationHelper orionHubExperienceModalNavigationHelper = this.hubNavigationHelper;
        String text5 = title.getText();
        String text6 = subtitle.getText();
        boolean acceptingPartyCreation = vq.getAcceptingPartyCreation();
        OrionTipBoardScreenContent.TipBoardHalfStackProductCTA tipBoardHalfStackProductCTA = (OrionTipBoardScreenContent.TipBoardHalfStackProductCTA) content.getStates().get("DETAILS");
        if (tipBoardHalfStackProductCTA == null || (halfStackDetails = tipBoardHalfStackProductCTA.getAssetId()) == null) {
            halfStackDetails = OrionDefaultPeptasiaAssetTypes.INSTANCE.getHalfStackDetails();
        }
        OrionTipBoardScreenContent.TipBoardHalfStackProductCTA tipBoardHalfStackProductCTA2 = (OrionTipBoardScreenContent.TipBoardHalfStackProductCTA) content.getStates().get("DETAILS");
        if (tipBoardHalfStackProductCTA2 == null || (text = tipBoardHalfStackProductCTA2.getText()) == null) {
            text = "";
        }
        OrionTipBoardScreenContent.TipBoardHalfStackProductCTA tipBoardHalfStackProductCTA3 = (OrionTipBoardScreenContent.TipBoardHalfStackProductCTA) content.getStates().get("DETAILS");
        if (tipBoardHalfStackProductCTA3 == null || (textAccessibility = tipBoardHalfStackProductCTA3.getTextAccessibility()) == null) {
            textAccessibility = "";
        }
        HalfStackCTARowData halfStackCTARowData = new HalfStackCTARowData(halfStackDetails, text, textAccessibility);
        String queueId = vq.getQueueId();
        OrionVirtualQueue.VQPreexistingPlanData preexistingPlanData = vq.getPreexistingPlanData();
        VirtualQueueDetailCTAData virtualQueueDetailCTAData = new VirtualQueueDetailCTAData(experience, currentExperienceIndex, section, park, facilityInfo, queueId, (preexistingPlanData == null || (positionHash3 = preexistingPlanData.getPositionHash()) == null) ? "" : positionHash3, halfStackCTARowData);
        String queueId2 = vq.getQueueId();
        OrionTipBoardScreenContent.TipBoardHalfStackProductCTA tipBoardHalfStackProductCTA4 = (OrionTipBoardScreenContent.TipBoardHalfStackProductCTA) content.getStates().get("LEAVE_QUEUE");
        if (tipBoardHalfStackProductCTA4 == null || (halfStackFlexCancel = tipBoardHalfStackProductCTA4.getAssetId()) == null) {
            halfStackFlexCancel = OrionDefaultPeptasiaAssetTypes.INSTANCE.getHalfStackFlexCancel();
        }
        OrionTipBoardScreenContent.TipBoardHalfStackProductCTA tipBoardHalfStackProductCTA5 = (OrionTipBoardScreenContent.TipBoardHalfStackProductCTA) content.getStates().get("LEAVE_QUEUE");
        if (tipBoardHalfStackProductCTA5 == null || (text2 = tipBoardHalfStackProductCTA5.getText()) == null) {
            text2 = "";
        }
        OrionTipBoardScreenContent.TipBoardHalfStackProductCTA tipBoardHalfStackProductCTA6 = (OrionTipBoardScreenContent.TipBoardHalfStackProductCTA) content.getStates().get("LEAVE_QUEUE");
        if (tipBoardHalfStackProductCTA6 == null || (textAccessibility2 = tipBoardHalfStackProductCTA6.getTextAccessibility()) == null) {
            textAccessibility2 = "";
        }
        HalfStackCTARowData halfStackCTARowData2 = new HalfStackCTARowData(halfStackFlexCancel, text2, textAccessibility2);
        OrionVirtualQueue.VQPreexistingPlanData preexistingPlanData2 = vq.getPreexistingPlanData();
        if (preexistingPlanData2 == null || (positionHash = preexistingPlanData2.getPositionHash()) == null) {
            positionHash = "";
        }
        VirtualQueueLeaveQueueCTAData virtualQueueLeaveQueueCTAData = new VirtualQueueLeaveQueueCTAData(queueId2, positionHash, halfStackCTARowData2);
        OrionVirtualQueueGroupingIdentifierType type = vq.getGroupingId().getType();
        String value = vq.getGroupingId().getValue();
        if (value.length() == 0) {
            if (vq.getGroupingId().getType() == OrionVirtualQueueGroupingIdentifierType.SINGLE) {
                value = vq.getQueueId();
            } else {
                this.multiVqExceptionHelper.reportException(vq);
                value = "";
            }
        }
        if (value == null) {
            this.multiVqExceptionHelper.reportException(vq);
            value = "";
        }
        OrionVirtualQueueGroupingIdentifier orionVirtualQueueGroupingIdentifier = new OrionVirtualQueueGroupingIdentifier(type, value);
        OrionTipBoardScreenContent.TipBoardHalfStackProductCTA tipBoardHalfStackProductCTA7 = (OrionTipBoardScreenContent.TipBoardHalfStackProductCTA) content.getStates().get("BOOK_ANOTHER_AVAILABLE");
        if (tipBoardHalfStackProductCTA7 == null || (halfStackVQJoin = tipBoardHalfStackProductCTA7.getAssetId()) == null) {
            halfStackVQJoin = OrionDefaultPeptasiaAssetTypes.INSTANCE.getHalfStackVQJoin();
        }
        OrionTipBoardScreenContent.TipBoardHalfStackProductCTA tipBoardHalfStackProductCTA8 = (OrionTipBoardScreenContent.TipBoardHalfStackProductCTA) content.getStates().get("BOOK_ANOTHER_AVAILABLE");
        if (tipBoardHalfStackProductCTA8 == null || (text3 = tipBoardHalfStackProductCTA8.getText()) == null) {
            text3 = "";
        }
        OrionTipBoardScreenContent.TipBoardHalfStackProductCTA tipBoardHalfStackProductCTA9 = (OrionTipBoardScreenContent.TipBoardHalfStackProductCTA) content.getStates().get("BOOK_ANOTHER_AVAILABLE");
        if (tipBoardHalfStackProductCTA9 == null || (textAccessibility3 = tipBoardHalfStackProductCTA9.getTextAccessibility()) == null) {
            textAccessibility3 = "";
        }
        VirtualQueueJoinAnotherCTAData virtualQueueJoinAnotherCTAData = new VirtualQueueJoinAnotherCTAData(orionVirtualQueueGroupingIdentifier, new HalfStackCTARowData(halfStackVQJoin, text3, textAccessibility3), vq.getVqDeeplink(), String.valueOf(vq.getPlanningPartyPreselection()));
        String queueId3 = vq.getQueueId();
        OrionTipBoardScreenContent.TipBoardHalfStackProductCTA tipBoardHalfStackProductCTA10 = (OrionTipBoardScreenContent.TipBoardHalfStackProductCTA) content.getStates().get("REDEEM");
        if (tipBoardHalfStackProductCTA10 == null || (halfStackVQBarcode = tipBoardHalfStackProductCTA10.getAssetId()) == null) {
            halfStackVQBarcode = OrionDefaultPeptasiaAssetTypes.INSTANCE.getHalfStackVQBarcode();
        }
        OrionTipBoardScreenContent.TipBoardHalfStackProductCTA tipBoardHalfStackProductCTA11 = (OrionTipBoardScreenContent.TipBoardHalfStackProductCTA) content.getStates().get("REDEEM");
        if (tipBoardHalfStackProductCTA11 == null || (text4 = tipBoardHalfStackProductCTA11.getText()) == null) {
            str = "";
            text4 = str;
        } else {
            str = "";
        }
        OrionTipBoardScreenContent.TipBoardHalfStackProductCTA tipBoardHalfStackProductCTA12 = (OrionTipBoardScreenContent.TipBoardHalfStackProductCTA) content.getStates().get("REDEEM");
        if (tipBoardHalfStackProductCTA12 == null || (textAccessibility4 = tipBoardHalfStackProductCTA12.getTextAccessibility()) == null) {
            textAccessibility4 = str;
        }
        HalfStackCTARowData halfStackCTARowData3 = new HalfStackCTARowData(halfStackVQBarcode, text4, textAccessibility4);
        OrionVirtualQueue.VQPreexistingPlanData preexistingPlanData3 = vq.getPreexistingPlanData();
        orionHubExperienceModalNavigationHelper.openHalfStack(new OrionBookedExperienceModalNavData(new OrionBookedExperienceType.VirtualQueue(text5, text6, zIsJoinAnother$orion_ui_release, acceptingPartyCreation, virtualQueueDetailCTAData, virtualQueueLeaveQueueCTAData, virtualQueueJoinAnotherCTAData, new VirtualQueueRedeemCTAData(queueId3, (preexistingPlanData3 == null || (positionHash2 = preexistingPlanData3.getPositionHash()) == null) ? str : positionHash2, halfStackCTARowData3))));
        OrionBookedExperienceAnalyticsHelper orionBookedExperienceAnalyticsHelper = this.orionBookedExperienceAnalyticsHelper;
        String name = experience.getName();
        String parkName = park.getParkName();
        LocalTime availableTime = vq.getAvailableTime();
        if (availableTime == null) {
            availableTime = TimeExtensionsKt.toLocalDateTime(this.time).toLocalTime();
        }
        Intrinsics.checkNotNull(availableTime);
        orionBookedExperienceAnalyticsHelper.trackActionBookedVQExperienceCardClick(facilityInfo, parkName, name, availableTime, btnText, facilityInfo.getId(), vq, park.getOnboardedGuests().size(), currentExperienceIndex, section);
    }

    @NotNull
    public final OrionActionItemConfigurationModel getConfig$orion_ui_release(@NotNull final OrionExperience experience, @NotNull final OrionVirtualQueue vq, @NotNull final OrionFacilityInfo facilityInfo, @NotNull final OrionTipBoardScreenContent screenContent, @NotNull final OrionParkUiModel park, final int currentExperienceIndex, int totalItemsCount, @NotNull final String section, int accessibilityCurrentItemIndex, @NotNull OrionTipBoardScreenContent.OrionVirtualQueueOfferContent virtualWaitContent, @NotNull final String title, @Nullable MAAssetType productIcon) {
        String str;
        String str2;
        String customName;
        String strValueOf;
        Intrinsics.checkNotNullParameter(experience, "experience");
        Intrinsics.checkNotNullParameter(vq, "vq");
        Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
        Intrinsics.checkNotNullParameter(screenContent, "screenContent");
        Intrinsics.checkNotNullParameter(park, "park");
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(virtualWaitContent, "virtualWaitContent");
        Intrinsics.checkNotNullParameter(title, "title");
        OrionTipBoardScreenContent.OfferButtonStateContent offerButtonStateContent = (OrionTipBoardScreenContent.OfferButtonStateContent) virtualWaitContent.getStates().get("BOOKED");
        String enhancedStateText = offerButtonStateContent != null ? offerButtonStateContent.getEnhancedStateText() : null;
        OrionActionItemAccessibilityHelper orionActionItemAccessibilityHelper = this.actionItemAccessibilityHelper;
        String accessibility = offerButtonStateContent != null ? offerButtonStateContent.getAccessibility() : null;
        if (offerButtonStateContent != null) {
            String linkText = offerButtonStateContent.getLinkText();
            str = null;
            str2 = linkText;
        } else {
            str = null;
            str2 = null;
        }
        String virtualQueueOfferBookedAccessibilityText = orionActionItemAccessibilityHelper.getVirtualQueueOfferBookedAccessibilityText(accessibility, accessibilityCurrentItemIndex, totalItemsCount, title, enhancedStateText, str2);
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        OrionTipBoardScreenContent.OfferButtonStateContent offerButtonStateContent2 = (OrionTipBoardScreenContent.OfferButtonStateContent) screenContent.getVirtualQueueOffer().getStates().get("BOOKED");
        TextWithAccessibility accessibilityText = companion.toAccessibilityText(offerButtonStateContent2 != null ? offerButtonStateContent2.getEnhancedStateText() : str, "");
        OrionVirtualQueue.VQPreexistingPlanData preexistingPlanData = vq.getPreexistingPlanData();
        if (preexistingPlanData == null || (customName = preexistingPlanData.getCustomName()) == null) {
            customName = "Group";
        }
        OrionVirtualQueue.VQPreexistingPlanData preexistingPlanData2 = vq.getPreexistingPlanData();
        if (preexistingPlanData2 == null || (strValueOf = preexistingPlanData2.getName()) == null) {
            OrionVirtualQueue.VQPreexistingPlanData preexistingPlanData3 = vq.getPreexistingPlanData();
            strValueOf = String.valueOf(preexistingPlanData3 != null ? Integer.valueOf(preexistingPlanData3.getId()) : str);
        }
        String str3 = Intrinsics.areEqual(strValueOf, "0") ? "" : customName;
        final MATextStyleConfig mATextStyleConfig = new MATextStyleConfig(new TextWithAccessibility(str3, str, 2, str), Integer.valueOf(R.style.TWDCFont_Light_B3), (MATextStyleConfig.PaddingConfig) null, 4, (DefaultConstructorMarker) null);
        OrionTipBoardCardColorState orionTipBoardCardColorStateDetermineCardColorState = this.colorsHelper.determineCardColorState(true, true);
        e.b bVar = new e.b(0, 1, str);
        OrionTipBoardActionItemComposableDefaults orionTipBoardActionItemComposableDefaults = OrionTipBoardActionItemComposableDefaults.INSTANCE;
        int iW = bVar.w(orionTipBoardActionItemComposableDefaults.getRomanFont16SpanStyle());
        try {
            bVar.n(accessibilityText.getText());
            bVar.n(OrionGlobalCtaAnalyticsHelper.EMPTY_SPACE);
            Unit unit = Unit.INSTANCE;
            bVar.s(iW);
            int iW2 = bVar.w(orionTipBoardActionItemComposableDefaults.getBlackFont16SpanStyle());
            try {
                bVar.n(str3);
                bVar.s(iW2);
                return new OrionActionItemConfigurationModel(productIcon != null ? new OrionActionItemIconConfiguration(productIcon, this.customProductIconHelper.getPeptasiaIconWithColor(productIcon, OrionTipBoardCardColorsHelperKt.getProductIconTappedColor(orionTipBoardCardColorStateDetermineCardColorState))) : null, title, offerButtonStateContent != 0 ? offerButtonStateContent.getLinkText() : null, true, accessibilityText.getText().length() > 0, bVar.x(), orionTipBoardActionItemComposableDefaults.getBookedStateActionItemColorInformation(), true, (Boolean) null, virtualQueueOfferBookedAccessibilityText, (String) null, new Function0() { // from class: j10.d
                    public final Object invoke() {
                        return OrionVQPreExistingViewHelper.getConfig$lambda$2(this.a, experience, mATextStyleConfig, vq, currentExperienceIndex, section, facilityInfo, park, screenContent, title);
                    }
                }, 1280, (DefaultConstructorMarker) null);
            } catch (Throwable th) {
                bVar.s(iW2);
                throw th;
            }
        } catch (Throwable th2) {
            bVar.s(iW);
            throw th2;
        }
    }

    public final boolean isJoinAnother$orion_ui_release(@NotNull OrionVirtualQueue vq) {
        Intrinsics.checkNotNullParameter(vq, "vq");
        if (vq.getDisplayType() == OrionVirtualQueueDisplayType.MULTIPLE_QUEUES) {
            return true;
        }
        if (!vq.isAvailable()) {
            return false;
        }
        if (vq.getAvailableTime() == null) {
            return true;
        }
        return vq.getAcceptingPartyCreation();
    }
}
