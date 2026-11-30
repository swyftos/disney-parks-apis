package com.disney.wdpro.ma.orion.ui.experiences.helper.vq;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.cms.dynamicdata.tipboard.OrionTipBoardScreenContent;
import com.disney.wdpro.ma.orion.compose.ui.tipboard.OrionActionItemConfigurationModel;
import com.disney.wdpro.ma.orion.compose.ui.tipboard.OrionActionItemIconConfiguration;
import com.disney.wdpro.ma.orion.compose.ui.tipboard.OrionExperienceActionItemColorInformation;
import com.disney.wdpro.ma.orion.compose.ui.tipboard.OrionTipBoardActionItemComposableDefaults;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionExperience;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionParkUiModel;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionVirtualQueue;
import com.disney.wdpro.ma.orion.ui.common.analytics.helpers.OrionGlobalCtaAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.common.extensions.OrionStringExtensionsKt;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.experiences.OrionActionItemAccessibilityHelper;
import com.disney.wdpro.ma.orion.ui.experiences.OrionTipBoardCardColorState;
import com.disney.wdpro.ma.orion.ui.experiences.OrionTipBoardCardColorsHelper;
import com.disney.wdpro.ma.orion.ui.experiences.OrionTipBoardCardColorsHelperKt;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.OrionExperienceAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.OrionExperienceProductStringHelper;
import com.disney.wdpro.ma.orion.ui.experiences.helper.CustomAssetColorHelper;
import com.disney.wdpro.ma.orion.ui.experiences.helper.vq.OrionVQNotPreExistingAvailableViewHelper;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import com.disney.wdpro.ma.support.time.DateTimeFormatterPatterns;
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
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0001\u0018\u00002\u00020\u0001B9\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJO\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJW\u0010!\u001a\u00020\u001c2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u0012H\u0002¢\u0006\u0004\b!\u0010\"J©\u0001\u00106\u001a\u0002032\u0006\u0010$\u001a\u00020#2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010&\u001a\u00020%2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u00152\u0006\u0010'\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u00122\u0006\u0010(\u001a\u00020\u00152\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u001c0)2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010,\u001a\u00020+2\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020\u00122\b\u00100\u001a\u0004\u0018\u00010\u00122\b\u00102\u001a\u0004\u0018\u000101H\u0000¢\u0006\u0004\b4\u00105J}\u00109\u001a\u0002032\u0006\u0010$\u001a\u00020#2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010&\u001a\u00020%2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u00122\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u001c0)2\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020\u00122\b\u00102\u001a\u0004\u0018\u000101H\u0000¢\u0006\u0004\b7\u00108R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010:R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010;R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010<R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010=R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010>R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010?¨\u0006@"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/helper/vq/OrionVQNotPreExistingAvailableViewHelper;", "", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/OrionExperienceAnalyticsHelper;", "analyticsHelper", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionTipBoardCardColorsHelper;", "colorsHelper", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionActionItemAccessibilityHelper;", "actionItemAccessibilityHelper", "Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/OrionExperienceProductStringHelper;", "productStringHelper", "Lcom/disney/wdpro/ma/orion/ui/experiences/helper/CustomAssetColorHelper;", "customProductIconHelper", "<init>", "(Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/OrionExperienceAnalyticsHelper;Lcom/disney/wdpro/ma/orion/ui/experiences/OrionTipBoardCardColorsHelper;Lcom/disney/wdpro/ma/orion/ui/experiences/OrionActionItemAccessibilityHelper;Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/OrionExperienceProductStringHelper;Lcom/disney/wdpro/ma/orion/ui/experiences/helper/CustomAssetColorHelper;)V", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "facilityInfo", "", "experienceName", "parkName", "", "onBoardedGuestsSize", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionVirtualQueue;", "vq", "currentExperienceIndex", "currentItemIndex", "section", "", "recordNavigateToVQFlowAvailableForAnalytics", "(Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/lang/String;Ljava/lang/String;ILcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionVirtualQueue;IILjava/lang/String;)V", "Ljava/time/LocalTime;", "availableTime", "recordNavigateToVQFlowAcceptingPartyCreationForAnalytics", "(Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/lang/String;Ljava/lang/String;ILjava/time/LocalTime;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionVirtualQueue;IILjava/lang/String;)V", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExperience;", "experience", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkUiModel;", "park", "totalItemsCount", "accessibilityCurrentItemIndex", "Lkotlin/Function1;", "navigateToVQ", "", "hasWaitTime", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionVirtualQueueOfferContent;", "virtualWaitContent", "title", "waitTime", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "productIcon", "Lcom/disney/wdpro/ma/orion/compose/ui/tipboard/OrionActionItemConfigurationModel;", "getSingleConfig$orion_ui_release", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExperience;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionVirtualQueue;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkUiModel;IIIILjava/lang/String;ILkotlin/jvm/functions/Function1;Ljava/time/LocalTime;ZLcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionVirtualQueueOfferContent;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/support/assets/MAAssetType;)Lcom/disney/wdpro/ma/orion/compose/ui/tipboard/OrionActionItemConfigurationModel;", "getSingleConfig", "getMultipleConfig$orion_ui_release", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExperience;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionVirtualQueue;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkUiModel;IIILjava/lang/String;Lkotlin/jvm/functions/Function1;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionVirtualQueueOfferContent;Ljava/lang/String;Lcom/disney/wdpro/ma/support/assets/MAAssetType;)Lcom/disney/wdpro/ma/orion/compose/ui/tipboard/OrionActionItemConfigurationModel;", "getMultipleConfig", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/OrionExperienceAnalyticsHelper;", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionTipBoardCardColorsHelper;", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionActionItemAccessibilityHelper;", "Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/OrionExperienceProductStringHelper;", "Lcom/disney/wdpro/ma/orion/ui/experiences/helper/CustomAssetColorHelper;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionVQNotPreExistingAvailableViewHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionVQNotPreExistingAvailableViewHelper.kt\ncom/disney/wdpro/ma/orion/ui/experiences/helper/vq/OrionVQNotPreExistingAvailableViewHelper\n+ 2 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedStringKt\n*L\n1#1,381:1\n1574#2:382\n1394#2,6:383\n1394#2,6:389\n1574#2:395\n1394#2,6:396\n1394#2,6:402\n1574#2:408\n1394#2,6:409\n1394#2,6:415\n1574#2:421\n1394#2,6:422\n*S KotlinDebug\n*F\n+ 1 OrionVQNotPreExistingAvailableViewHelper.kt\ncom/disney/wdpro/ma/orion/ui/experiences/helper/vq/OrionVQNotPreExistingAvailableViewHelper\n*L\n96#1:382\n114#1:383,6\n123#1:389,6\n168#1:395\n170#1:396,6\n178#1:402,6\n225#1:408\n227#1:409,6\n235#1:415,6\n277#1:421\n279#1:422,6\n*E\n"})
public final class OrionVQNotPreExistingAvailableViewHelper {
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

    @Inject
    public OrionVQNotPreExistingAvailableViewHelper(@NotNull x xVar, @NotNull OrionExperienceAnalyticsHelper orionExperienceAnalyticsHelper, @NotNull OrionTipBoardCardColorsHelper orionTipBoardCardColorsHelper, @NotNull OrionActionItemAccessibilityHelper orionActionItemAccessibilityHelper, @NotNull OrionExperienceProductStringHelper orionExperienceProductStringHelper, @NotNull CustomAssetColorHelper customAssetColorHelper) {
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

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit getMultipleConfig$lambda$2(OrionVQNotPreExistingAvailableViewHelper orionVQNotPreExistingAvailableViewHelper, OrionFacilityInfo orionFacilityInfo, OrionExperience orionExperience, OrionParkUiModel orionParkUiModel, int i, OrionVirtualQueue orionVirtualQueue, int i2, int i3, String str, Function1 function1) throws NoWhenBranchMatchedException {
        orionVQNotPreExistingAvailableViewHelper.recordNavigateToVQFlowAvailableForAnalytics(orionFacilityInfo, orionExperience.getName(), orionParkUiModel.getParkName(), i, orionVirtualQueue, i2, i3, str);
        function1.invoke(orionVirtualQueue);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit getSingleConfig$lambda$2(OrionVQNotPreExistingAvailableViewHelper orionVQNotPreExistingAvailableViewHelper, OrionFacilityInfo orionFacilityInfo, OrionExperience orionExperience, OrionParkUiModel orionParkUiModel, int i, OrionVirtualQueue orionVirtualQueue, int i2, int i3, String str, Function1 function1) throws NoWhenBranchMatchedException {
        orionVQNotPreExistingAvailableViewHelper.recordNavigateToVQFlowAvailableForAnalytics(orionFacilityInfo, orionExperience.getName(), orionParkUiModel.getParkName(), i, orionVirtualQueue, i2, i3, str);
        function1.invoke(orionVirtualQueue);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit getSingleConfig$lambda$5(OrionVQNotPreExistingAvailableViewHelper orionVQNotPreExistingAvailableViewHelper, OrionFacilityInfo orionFacilityInfo, OrionExperience orionExperience, OrionParkUiModel orionParkUiModel, int i, LocalTime localTime, OrionVirtualQueue orionVirtualQueue, int i2, int i3, String str, Function1 function1) throws NoWhenBranchMatchedException {
        orionVQNotPreExistingAvailableViewHelper.recordNavigateToVQFlowAcceptingPartyCreationForAnalytics(orionFacilityInfo, orionExperience.getName(), orionParkUiModel.getParkName(), i, localTime, orionVirtualQueue, i2, i3, str);
        function1.invoke(orionVirtualQueue);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void recordNavigateToVQFlowAcceptingPartyCreationForAnalytics(OrionFacilityInfo facilityInfo, String experienceName, String parkName, int onBoardedGuestsSize, LocalTime availableTime, OrionVirtualQueue vq, int currentExperienceIndex, int currentItemIndex, String section) throws NoWhenBranchMatchedException {
        OrionExperienceAnalyticsHelper orionExperienceAnalyticsHelper = this.analyticsHelper;
        LocalDate localDate = TimeExtensionsKt.toLocalDate(this.time);
        String virtualQueueProductString = this.productStringHelper.getVirtualQueueProductString(vq, facilityInfo, onBoardedGuestsSize);
        if (virtualQueueProductString == null) {
            virtualQueueProductString = "";
        }
        orionExperienceAnalyticsHelper.trackActionVQJoinPressed(facilityInfo, experienceName, parkName, onBoardedGuestsSize, true, true, localDate, availableTime, null, "TipBoard", vq, currentExperienceIndex, currentItemIndex, section, virtualQueueProductString, String.valueOf(this.productStringHelper.getVirtualQueueEvents(vq)));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void recordNavigateToVQFlowAvailableForAnalytics(OrionFacilityInfo facilityInfo, String experienceName, String parkName, int onBoardedGuestsSize, OrionVirtualQueue vq, int currentExperienceIndex, int currentItemIndex, String section) throws NoWhenBranchMatchedException {
        OrionExperienceAnalyticsHelper orionExperienceAnalyticsHelper = this.analyticsHelper;
        LocalDate localDate = TimeExtensionsKt.toLocalDate(this.time);
        String virtualQueueProductString = this.productStringHelper.getVirtualQueueProductString(vq, facilityInfo, onBoardedGuestsSize);
        if (virtualQueueProductString == null) {
            virtualQueueProductString = "";
        }
        orionExperienceAnalyticsHelper.trackActionVQJoinPressed(facilityInfo, experienceName, parkName, onBoardedGuestsSize, true, false, localDate, null, null, "TipBoard", vq, currentExperienceIndex, currentItemIndex, section, virtualQueueProductString, String.valueOf(this.productStringHelper.getVirtualQueueEvents(vq)));
    }

    @NotNull
    public final OrionActionItemConfigurationModel getMultipleConfig$orion_ui_release(@NotNull final OrionExperience experience, @NotNull final OrionVirtualQueue vq, @NotNull final OrionFacilityInfo facilityInfo, @NotNull final OrionParkUiModel park, final int onBoardedGuestsSize, final int currentExperienceIndex, final int currentItemIndex, @NotNull final String section, @NotNull final Function1<? super OrionVirtualQueue, Unit> navigateToVQ, @NotNull OrionTipBoardScreenContent.OrionVirtualQueueOfferContent virtualWaitContent, @NotNull String title, @Nullable MAAssetType productIcon) {
        String stateText;
        String stateText2;
        Intrinsics.checkNotNullParameter(experience, "experience");
        Intrinsics.checkNotNullParameter(vq, "vq");
        Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
        Intrinsics.checkNotNullParameter(park, "park");
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(navigateToVQ, "navigateToVQ");
        Intrinsics.checkNotNullParameter(virtualWaitContent, "virtualWaitContent");
        Intrinsics.checkNotNullParameter(title, "title");
        OrionTipBoardScreenContent.OfferButtonStateContent offerButtonStateContent = (OrionTipBoardScreenContent.OfferButtonStateContent) virtualWaitContent.getStates().get("AVAILABLE_MULTIPLE");
        e.b bVar = new e.b(0, 1, (DefaultConstructorMarker) null);
        if (offerButtonStateContent != null && (stateText2 = offerButtonStateContent.getStateText()) != null) {
            int iW = bVar.w(OrionTipBoardActionItemComposableDefaults.INSTANCE.getRomanFont14SpanStyle());
            try {
                bVar.n(stateText2);
                bVar.n(OrionGlobalCtaAnalyticsHelper.EMPTY_SPACE);
                Unit unit = Unit.INSTANCE;
                bVar.s(iW);
            } catch (Throwable th) {
                bVar.s(iW);
                throw th;
            }
        }
        e eVarX = bVar.x();
        OrionActionItemIconConfiguration orionActionItemIconConfiguration = productIcon != null ? new OrionActionItemIconConfiguration(productIcon, productIcon) : null;
        OrionExperienceActionItemColorInformation nonBookedStateActionItemColorInformation = OrionTipBoardActionItemComposableDefaults.INSTANCE.getNonBookedStateActionItemColorInformation();
        OrionTipBoardScreenContent.OfferButtonStateContent offerButtonStateContent2 = (OrionTipBoardScreenContent.OfferButtonStateContent) virtualWaitContent.getStates().get("AVAILABLE_MULTIPLE");
        if (offerButtonStateContent2 == null || (stateText = offerButtonStateContent2.getStateText()) == null) {
            stateText = "";
        }
        return new OrionActionItemConfigurationModel(orionActionItemIconConfiguration, title, offerButtonStateContent != null ? offerButtonStateContent.getLinkText() : null, false, false, eVarX, nonBookedStateActionItemColorInformation, true, (Boolean) null, stateText, (String) null, new Function0() { // from class: j10.a
            public final Object invoke() {
                return OrionVQNotPreExistingAvailableViewHelper.getMultipleConfig$lambda$2(this.a, facilityInfo, experience, park, onBoardedGuestsSize, vq, currentExperienceIndex, currentItemIndex, section, navigateToVQ);
            }
        }, 1296, (DefaultConstructorMarker) null);
    }

    /* JADX WARN: Failed to calculate best type for var: r13v7 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v7 ??, new type: com.disney.wdpro.ma.orion.ui.experiences.OrionTipBoardCardColorsHelper
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r13v7 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v7 ??, new type: com.disney.wdpro.ma.orion.ui.experiences.OrionTipBoardCardColorsHelper
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Multi-variable type inference failed. Error: jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v7 com.disney.wdpro.ma.orion.ui.experiences.OrionTipBoardCardColorsHelper, new type: com.disney.wdpro.ma.orion.ui.experiences.OrionTipBoardCardColorsHelper
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.applyResolvedVars(TypeSearch.java:100)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.run(TypeSearch.java:76)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.runMultiVariableSearch(FixTypesVisitor.java:119)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 5 more
     */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @NotNull
    public final OrionActionItemConfigurationModel getSingleConfig$orion_ui_release(@NotNull final OrionExperience experience, @NotNull final OrionVirtualQueue vq, @NotNull final OrionFacilityInfo facilityInfo, @NotNull final OrionParkUiModel park, final int onBoardedGuestsSize, final int currentExperienceIndex, final int currentItemIndex, int totalItemsCount, @NotNull final String section, int accessibilityCurrentItemIndex, @NotNull final Function1<? super OrionVirtualQueue, Unit> navigateToVQ, @Nullable final LocalTime availableTime, boolean hasWaitTime, @NotNull OrionTipBoardScreenContent.OrionVirtualQueueOfferContent virtualWaitContent, @NotNull String title, @Nullable String waitTime, @Nullable MAAssetType productIcon) {
        String stateText;
        OrionActionItemConfigurationModel orionActionItemConfigurationModel;
        String stateText2;
        String str;
        String stateText3;
        String stateText4;
        OrionTipBoardScreenContent.OfferButtonStateContent offerButtonStateContent;
        DefaultConstructorMarker defaultConstructorMarker;
        String linkText;
        DefaultConstructorMarker romanFont14SpanStyle;
        DefaultConstructorMarker stateText5;
        String stateText6;
        Intrinsics.checkNotNullParameter(experience, "experience");
        Intrinsics.checkNotNullParameter(vq, "vq");
        Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
        Intrinsics.checkNotNullParameter(park, "park");
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(navigateToVQ, "navigateToVQ");
        Intrinsics.checkNotNullParameter(virtualWaitContent, "virtualWaitContent");
        Intrinsics.checkNotNullParameter(title, "title");
        String str2 = "";
        if (availableTime == null) {
            if (vq.getAcceptingPartyCreation()) {
                offerButtonStateContent = (OrionTipBoardScreenContent.OfferButtonStateContent) virtualWaitContent.getStates().get("ENROLLMENT_BEGINS_SOON");
            } else {
                offerButtonStateContent = hasWaitTime ? (OrionTipBoardScreenContent.OfferButtonStateContent) virtualWaitContent.getStates().get("AVAILABLE") : (OrionTipBoardScreenContent.OfferButtonStateContent) virtualWaitContent.getStates().get("AVAILABLE_WAIT_TIME_SUPPRESSED");
            }
            String stateText7 = offerButtonStateContent != null ? offerButtonStateContent.getStateText() : null;
            OrionActionItemAccessibilityHelper orionActionItemAccessibilityHelper = this.actionItemAccessibilityHelper;
            String accessibility = offerButtonStateContent != null ? offerButtonStateContent.getAccessibility() : null;
            if (offerButtonStateContent != null) {
                linkText = offerButtonStateContent.getLinkText();
                defaultConstructorMarker = null;
            } else {
                defaultConstructorMarker = null;
                linkText = null;
            }
            String virtualQueueOfferAvailableAccessibilityText = orionActionItemAccessibilityHelper.getVirtualQueueOfferAvailableAccessibilityText(accessibility, accessibilityCurrentItemIndex, totalItemsCount, title, stateText7, linkText);
            if (waitTime != null && waitTime.length() != 0) {
                str2 = waitTime;
            }
            e.b bVar = new e.b(0, 1, defaultConstructorMarker);
            if (hasWaitTime) {
                stateText5 = OrionStringExtensionsKt.toNbspString(str2);
                romanFont14SpanStyle = OrionTipBoardActionItemComposableDefaults.INSTANCE.getBlackFont18SpanStyle();
            } else if (offerButtonStateContent == null || (stateText5 = offerButtonStateContent.getStateText()) == null) {
                romanFont14SpanStyle = defaultConstructorMarker;
                stateText5 = romanFont14SpanStyle;
            } else {
                romanFont14SpanStyle = OrionTipBoardActionItemComposableDefaults.INSTANCE.getRomanFont14SpanStyle();
            }
            if (stateText5 != null && romanFont14SpanStyle != null) {
                int iW = bVar.w(romanFont14SpanStyle);
                try {
                    bVar.n(stateText5);
                    bVar.n(OrionGlobalCtaAnalyticsHelper.EMPTY_SPACE);
                    Unit unit = Unit.INSTANCE;
                    bVar.s(iW);
                } catch (Throwable th) {
                    bVar.s(iW);
                    throw th;
                }
            }
            if (hasWaitTime && offerButtonStateContent != null && (stateText6 = offerButtonStateContent.getStateText()) != null) {
                int iW2 = bVar.w(OrionTipBoardActionItemComposableDefaults.INSTANCE.getRomanFont14SpanStyle());
                try {
                    bVar.n(stateText6);
                    Unit unit2 = Unit.INSTANCE;
                    bVar.s(iW2);
                } catch (Throwable th2) {
                    bVar.s(iW2);
                    throw th2;
                }
            }
            orionActionItemConfigurationModel = new OrionActionItemConfigurationModel(productIcon != null ? new OrionActionItemIconConfiguration(productIcon, this.customProductIconHelper.getPeptasiaIconWithColor(productIcon, OrionTipBoardCardColorsHelperKt.getProductIconTappedColor(this.colorsHelper.determineCardColorState(r12, false)))) : defaultConstructorMarker, title, offerButtonStateContent != null ? offerButtonStateContent.getLinkText() : defaultConstructorMarker, false, false, bVar.x(), OrionTipBoardActionItemComposableDefaults.INSTANCE.getNonBookedStateActionItemColorInformation(), true, (Boolean) null, virtualQueueOfferAvailableAccessibilityText, (String) null, new Function0() { // from class: j10.b
                public final Object invoke() {
                    return OrionVQNotPreExistingAvailableViewHelper.getSingleConfig$lambda$2(this.a, facilityInfo, experience, park, onBoardedGuestsSize, vq, currentExperienceIndex, currentItemIndex, section, navigateToVQ);
                }
            }, 1296, (DefaultConstructorMarker) null);
        } else {
            boolean acceptingPartyCreation = vq.getAcceptingPartyCreation();
            String str3 = availableTime.format(DateTimeFormatterPatterns.INSTANCE.getHourMinsAMPMPattern());
            if (acceptingPartyCreation) {
                OrionTipBoardScreenContent.OfferButtonStateContent offerButtonStateContent2 = (OrionTipBoardScreenContent.OfferButtonStateContent) virtualWaitContent.getStates().get("NEXT_WINDOW_PRESELECTION");
                OrionTipBoardCardColorState orionTipBoardCardColorStateDetermineCardColorState = this.colorsHelper.determineCardColorState(true, false);
                e.b bVar2 = new e.b(0, 1, (DefaultConstructorMarker) null);
                if (offerButtonStateContent2 != null && (stateText4 = offerButtonStateContent2.getStateText()) != null) {
                    int iW3 = bVar2.w(OrionTipBoardActionItemComposableDefaults.INSTANCE.getRomanFont14SpanStyle());
                    try {
                        bVar2.n(stateText4);
                        bVar2.n(OrionGlobalCtaAnalyticsHelper.EMPTY_SPACE);
                        Unit unit3 = Unit.INSTANCE;
                        bVar2.s(iW3);
                    } catch (Throwable th3) {
                        bVar2.s(iW3);
                        throw th3;
                    }
                }
                if (str3 != null) {
                    int iW4 = bVar2.w(OrionTipBoardActionItemComposableDefaults.INSTANCE.getBlackFont18SpanGrayColorStyle());
                    try {
                        bVar2.n(OrionStringExtensionsKt.toNbspString(str3));
                        Unit unit4 = Unit.INSTANCE;
                        bVar2.s(iW4);
                    } catch (Throwable th4) {
                        bVar2.s(iW4);
                        throw th4;
                    }
                }
                e eVarX = bVar2.x();
                OrionActionItemIconConfiguration orionActionItemIconConfiguration = productIcon != null ? new OrionActionItemIconConfiguration(productIcon, this.customProductIconHelper.getPeptasiaIconWithColor(productIcon, OrionTipBoardCardColorsHelperKt.getProductIconTappedColor(orionTipBoardCardColorStateDetermineCardColorState))) : null;
                String linkText2 = offerButtonStateContent2 != null ? offerButtonStateContent2.getLinkText() : null;
                OrionExperienceActionItemColorInformation nonBookedStateActionItemColorInformation = OrionTipBoardActionItemComposableDefaults.INSTANCE.getNonBookedStateActionItemColorInformation();
                OrionActionItemAccessibilityHelper orionActionItemAccessibilityHelper2 = this.actionItemAccessibilityHelper;
                String accessibility2 = offerButtonStateContent2 != null ? offerButtonStateContent2.getAccessibility() : null;
                if (offerButtonStateContent2 == null || (stateText3 = offerButtonStateContent2.getStateText()) == null) {
                    str = null;
                } else {
                    str = stateText3 + str3;
                }
                orionActionItemConfigurationModel = new OrionActionItemConfigurationModel(orionActionItemIconConfiguration, title, linkText2, false, false, eVarX, nonBookedStateActionItemColorInformation, true, (Boolean) null, orionActionItemAccessibilityHelper2.getVirtualQueueNextWindowAccessibilityText(accessibility2, accessibilityCurrentItemIndex, totalItemsCount, title, str), (String) null, new Function0() { // from class: j10.c
                    public final Object invoke() {
                        return OrionVQNotPreExistingAvailableViewHelper.getSingleConfig$lambda$5(this.a, facilityInfo, experience, park, onBoardedGuestsSize, availableTime, vq, currentExperienceIndex, currentItemIndex, section, navigateToVQ);
                    }
                }, 1296, (DefaultConstructorMarker) null);
            } else {
                OrionTipBoardScreenContent.OfferButtonStateContent offerButtonStateContent3 = (OrionTipBoardScreenContent.OfferButtonStateContent) virtualWaitContent.getStates().get("NEXT_WINDOW");
                e.b bVar3 = new e.b(0, 1, (DefaultConstructorMarker) null);
                if (offerButtonStateContent3 != null && (stateText2 = offerButtonStateContent3.getStateText()) != null) {
                    int iW5 = bVar3.w(OrionTipBoardActionItemComposableDefaults.INSTANCE.getRomanFont14SpanStyle());
                    try {
                        bVar3.n(stateText2);
                        bVar3.n(OrionGlobalCtaAnalyticsHelper.EMPTY_SPACE);
                        Unit unit5 = Unit.INSTANCE;
                        bVar3.s(iW5);
                    } catch (Throwable th5) {
                        bVar3.s(iW5);
                        throw th5;
                    }
                }
                if (str3 != null) {
                    int iW6 = bVar3.w(OrionTipBoardActionItemComposableDefaults.INSTANCE.getBlackFont18SpanStyle());
                    try {
                        bVar3.n(OrionStringExtensionsKt.toNbspString(str3));
                        Unit unit6 = Unit.INSTANCE;
                        bVar3.s(iW6);
                    } catch (Throwable th6) {
                        bVar3.s(iW6);
                        throw th6;
                    }
                }
                e eVarX2 = bVar3.x();
                OrionActionItemIconConfiguration orionActionItemIconConfiguration2 = productIcon != null ? new OrionActionItemIconConfiguration(productIcon, productIcon) : null;
                OrionExperienceActionItemColorInformation nonBookedStateActionItemColorInformation2 = OrionTipBoardActionItemComposableDefaults.INSTANCE.getNonBookedStateActionItemColorInformation();
                if (offerButtonStateContent3 == null || (stateText = offerButtonStateContent3.getStateText()) == null) {
                    stateText = "";
                }
                orionActionItemConfigurationModel = new OrionActionItemConfigurationModel(orionActionItemIconConfiguration2, title, (String) null, false, false, eVarX2, nonBookedStateActionItemColorInformation2, false, Boolean.TRUE, stateText, (String) null, (Function0) null, 3092, (DefaultConstructorMarker) null);
            }
        }
        return orionActionItemConfigurationModel;
    }
}
