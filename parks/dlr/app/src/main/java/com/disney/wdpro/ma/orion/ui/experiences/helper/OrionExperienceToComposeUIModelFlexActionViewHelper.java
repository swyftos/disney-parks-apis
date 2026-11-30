package com.disney.wdpro.ma.orion.ui.experiences.helper;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionDefaultPeptasiaAssetTypes;
import com.disney.wdpro.ma.orion.cms.dynamicdata.tipboard.OrionTipBoardScreenContent;
import com.disney.wdpro.ma.orion.compose.ui.tipboard.OrionActionItemConfigurationModel;
import com.disney.wdpro.ma.orion.compose.ui.tipboard.OrionActionItemIconConfiguration;
import com.disney.wdpro.ma.orion.compose.ui.tipboard.OrionExperienceActionItemColorInformation;
import com.disney.wdpro.ma.orion.compose.ui.tipboard.OrionTipBoardActionItemComposableDefaults;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionExperience;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionExperiences;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionFlex;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionParkUiModel;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionStandbyWait;
import com.disney.wdpro.ma.orion.ui.booked_experiences.analytics.OrionBookedExperienceAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.FlexBookingCTAData;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.FlexBookingDetailCTAData;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.FlexCancelCTAData;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.FlexModifyPlanCTAData;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.HalfStackCTARowData;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.OrionBookedExperienceModalNavData;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.OrionBookedExperienceType;
import com.disney.wdpro.ma.orion.ui.common.OrionFacilityConsumableDataSource;
import com.disney.wdpro.ma.orion.ui.common.analytics.helpers.OrionGlobalCtaAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionInternalDeepLinks;
import com.disney.wdpro.ma.orion.ui.common.extensions.OrionStringExtensionsKt;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.experiences.OrionActionItemAccessibilityHelper;
import com.disney.wdpro.ma.orion.ui.experiences.OrionTipBoardCardColorState;
import com.disney.wdpro.ma.orion.ui.experiences.OrionTipBoardCardColorsHelper;
import com.disney.wdpro.ma.orion.ui.experiences.OrionTipBoardCardColorsHelperKt;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.OrionExperienceAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.OrionExperienceProductStringHelper;
import com.disney.wdpro.ma.orion.ui.experiences.navigation.OrionExperiencesNavOutputs;
import com.disney.wdpro.ma.orion.ui.hub.OrionHubExperienceModalNavigationHelper;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import j3.e;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000Î\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0001\u0018\u0000 U2\u00020\u0001:\u0001UBa\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J£\u0001\u0010;\u001a\u00020:2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$2\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,2\u0006\u0010/\u001a\u00020.2\u0006\u00100\u001a\u00020\"2\b\u00102\u001a\u0004\u0018\u0001012\b\u00104\u001a\u0004\u0018\u0001032\u0006\u00106\u001a\u0002052\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u00020\"H\u0002¢\u0006\u0004\b;\u0010<J\u0017\u0010?\u001a\u00020:2\u0006\u0010>\u001a\u00020=H\u0002¢\u0006\u0004\b?\u0010@Jq\u0010H\u001a\u00020G2\u0006\u0010)\u001a\u00020(2\u0006\u0010'\u001a\u00020&2\u0006\u0010+\u001a\u00020*2\u0006\u0010B\u001a\u00020A2\u0006\u0010%\u001a\u00020$2\u0006\u0010!\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010C\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\"2\u0006\u0010D\u001a\u00020\u001f2\b\u0010F\u001a\u0004\u0018\u00010E2\b\u00104\u001a\u0004\u0018\u000103¢\u0006\u0004\bH\u0010IR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010JR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010KR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010LR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010MR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010NR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010OR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010PR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010QR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010RR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010SR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010T¨\u0006V"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/helper/OrionExperienceToComposeUIModelFlexActionViewHelper;", "", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionTipBoardCardColorsHelper;", "colorsHelper", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionActionItemAccessibilityHelper;", "actionItemAccessibilityHelper", "Lcom/disney/wdpro/ma/orion/ui/experiences/navigation/OrionExperiencesNavOutputs;", "orionExperiencesNavOutputs", "Lcom/disney/wdpro/ma/orion/ui/hub/OrionHubExperienceModalNavigationHelper;", "hubNavigationHelper", "Lcom/disney/wdpro/ma/orion/ui/experiences/helper/CustomAssetColorHelper;", "customProductIconHelper", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/analytics/OrionBookedExperienceAnalyticsHelper;", "orionBookedExperienceAnalyticsHelper", "Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;", "maParkAppConfiguration", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/OrionExperienceProductStringHelper;", "productStringHelper", "Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/OrionExperienceAnalyticsHelper;", "analyticsHelper", "Lcom/disney/wdpro/ma/orion/ui/common/OrionFacilityConsumableDataSource;", "facilityConsumableDataSource", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/experiences/OrionTipBoardCardColorsHelper;Lcom/disney/wdpro/ma/orion/ui/experiences/OrionActionItemAccessibilityHelper;Lcom/disney/wdpro/ma/orion/ui/experiences/navigation/OrionExperiencesNavOutputs;Lcom/disney/wdpro/ma/orion/ui/hub/OrionHubExperienceModalNavigationHelper;Lcom/disney/wdpro/ma/orion/ui/experiences/helper/CustomAssetColorHelper;Lcom/disney/wdpro/ma/orion/ui/booked_experiences/analytics/OrionBookedExperienceAnalyticsHelper;Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/OrionExperienceProductStringHelper;Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/OrionExperienceAnalyticsHelper;Lcom/disney/wdpro/ma/orion/ui/common/OrionFacilityConsumableDataSource;)V", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "title", "subtitle", "", "isAvailable", "", "currentExperienceIndex", "currentItemIndex", "", "section", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkUiModel;", "park", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "facilityInfo", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionFlex;", "flex", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExperience;", "experience", "Ljava/time/LocalTime;", "availableTime", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$TipBoardHalfStackProductContent;", "content", "btnText", "Ljava/time/LocalDate;", "startDate", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExperiences$FlexSelectionNavigationState;", "flexSelectionNavigation", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam$RollingExperienceSelection;", "pamRollingData", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam$ModifyBundleExperience;", "pamModifyBundleExperience", "moduleTitle", "", "openHalfStack", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;ZIILjava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkUiModel;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionFlex;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExperience;Ljava/time/LocalTime;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$TipBoardHalfStackProductContent;Ljava/lang/String;Ljava/time/LocalDate;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExperiences$FlexSelectionNavigationState;Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam$RollingExperienceSelection;Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam$ModifyBundleExperience;Ljava/lang/String;)V", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/FlexBookingCTAData;", "flexBookingCTAData", "sendPamPurchaseAnalytics", "(Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/FlexBookingCTAData;)V", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent;", "screenContent", "actionItemsCount", "accessibilityCurrentItemIndex", "Ljava/time/LocalDateTime;", "startDateTime", "Lcom/disney/wdpro/ma/orion/compose/ui/tipboard/OrionActionItemConfigurationModel;", "configureFlexActionView", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionFlex;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExperience;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkUiModel;IIILjava/lang/String;ILjava/time/LocalDateTime;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExperiences$FlexSelectionNavigationState;)Lcom/disney/wdpro/ma/orion/compose/ui/tipboard/OrionActionItemConfigurationModel;", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionTipBoardCardColorsHelper;", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionActionItemAccessibilityHelper;", "Lcom/disney/wdpro/ma/orion/ui/experiences/navigation/OrionExperiencesNavOutputs;", "Lcom/disney/wdpro/ma/orion/ui/hub/OrionHubExperienceModalNavigationHelper;", "Lcom/disney/wdpro/ma/orion/ui/experiences/helper/CustomAssetColorHelper;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/analytics/OrionBookedExperienceAnalyticsHelper;", "Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/OrionExperienceProductStringHelper;", "Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/OrionExperienceAnalyticsHelper;", "Lcom/disney/wdpro/ma/orion/ui/common/OrionFacilityConsumableDataSource;", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionExperienceToComposeUIModelFlexActionViewHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionExperienceToComposeUIModelFlexActionViewHelper.kt\ncom/disney/wdpro/ma/orion/ui/experiences/helper/OrionExperienceToComposeUIModelFlexActionViewHelper\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedStringKt\n*L\n1#1,602:1\n11879#2,9:603\n13805#2:612\n13806#2:614\n11888#2:615\n1#3:613\n1#3:616\n1574#4:617\n1394#4,6:618\n1394#4,6:624\n1394#4,6:630\n1394#4,6:636\n1394#4,6:642\n1394#4,6:648\n1574#4:654\n1394#4,6:655\n1394#4,6:661\n1574#4:667\n1394#4,6:668\n1394#4,6:674\n1574#4:680\n1394#4,6:681\n*S KotlinDebug\n*F\n+ 1 OrionExperienceToComposeUIModelFlexActionViewHelper.kt\ncom/disney/wdpro/ma/orion/ui/experiences/helper/OrionExperienceToComposeUIModelFlexActionViewHelper\n*L\n90#1:603,9\n90#1:612\n90#1:614\n90#1:615\n90#1:613\n160#1:617\n162#1:618,6\n170#1:624,6\n174#1:630,6\n180#1:636,6\n187#1:642,6\n192#1:648,6\n330#1:654\n332#1:655,6\n337#1:661,6\n377#1:667\n379#1:668,6\n384#1:674,6\n414#1:680\n415#1:681,6\n*E\n"})
public final class OrionExperienceToComposeUIModelFlexActionViewHelper {

    @NotNull
    private static final String CONTEXT = "expeditedAccess";

    @NotNull
    private final OrionActionItemAccessibilityHelper actionItemAccessibilityHelper;

    @NotNull
    private final OrionExperienceAnalyticsHelper analyticsHelper;

    @NotNull
    private final OrionTipBoardCardColorsHelper colorsHelper;

    @NotNull
    private final CustomAssetColorHelper customProductIconHelper;

    @NotNull
    private final OrionFacilityConsumableDataSource facilityConsumableDataSource;

    @NotNull
    private final OrionHubExperienceModalNavigationHelper hubNavigationHelper;

    @NotNull
    private final MAParkAppConfiguration maParkAppConfiguration;

    @NotNull
    private final OrionBookedExperienceAnalyticsHelper orionBookedExperienceAnalyticsHelper;

    @NotNull
    private final OrionExperiencesNavOutputs orionExperiencesNavOutputs;

    @NotNull
    private final OrionExperienceProductStringHelper productStringHelper;

    @NotNull
    private final x time;
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OrionExperiences.FlexSelectionNavigationState.values().length];
            try {
                iArr[OrionExperiences.FlexSelectionNavigationState.LEGACY_FLEX.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OrionExperiences.FlexSelectionNavigationState.PAM_BOOKING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OrionExperiences.FlexSelectionNavigationState.PAM_PURCHASE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public OrionExperienceToComposeUIModelFlexActionViewHelper(@NotNull OrionTipBoardCardColorsHelper orionTipBoardCardColorsHelper, @NotNull OrionActionItemAccessibilityHelper orionActionItemAccessibilityHelper, @NotNull OrionExperiencesNavOutputs orionExperiencesNavOutputs, @NotNull OrionHubExperienceModalNavigationHelper orionHubExperienceModalNavigationHelper, @NotNull CustomAssetColorHelper customAssetColorHelper, @NotNull OrionBookedExperienceAnalyticsHelper orionBookedExperienceAnalyticsHelper, @NotNull MAParkAppConfiguration mAParkAppConfiguration, @NotNull x xVar, @NotNull OrionExperienceProductStringHelper orionExperienceProductStringHelper, @NotNull OrionExperienceAnalyticsHelper orionExperienceAnalyticsHelper, @NotNull OrionFacilityConsumableDataSource orionFacilityConsumableDataSource) {
        Intrinsics.checkNotNullParameter(orionTipBoardCardColorsHelper, "colorsHelper");
        Intrinsics.checkNotNullParameter(orionActionItemAccessibilityHelper, "actionItemAccessibilityHelper");
        Intrinsics.checkNotNullParameter(orionExperiencesNavOutputs, "orionExperiencesNavOutputs");
        Intrinsics.checkNotNullParameter(orionHubExperienceModalNavigationHelper, "hubNavigationHelper");
        Intrinsics.checkNotNullParameter(customAssetColorHelper, "customProductIconHelper");
        Intrinsics.checkNotNullParameter(orionBookedExperienceAnalyticsHelper, "orionBookedExperienceAnalyticsHelper");
        Intrinsics.checkNotNullParameter(mAParkAppConfiguration, "maParkAppConfiguration");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(orionExperienceProductStringHelper, "productStringHelper");
        Intrinsics.checkNotNullParameter(orionExperienceAnalyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(orionFacilityConsumableDataSource, "facilityConsumableDataSource");
        this.colorsHelper = orionTipBoardCardColorsHelper;
        this.actionItemAccessibilityHelper = orionActionItemAccessibilityHelper;
        this.orionExperiencesNavOutputs = orionExperiencesNavOutputs;
        this.hubNavigationHelper = orionHubExperienceModalNavigationHelper;
        this.customProductIconHelper = customAssetColorHelper;
        this.orionBookedExperienceAnalyticsHelper = orionBookedExperienceAnalyticsHelper;
        this.maParkAppConfiguration = mAParkAppConfiguration;
        this.time = xVar;
        this.productStringHelper = orionExperienceProductStringHelper;
        this.analyticsHelper = orionExperienceAnalyticsHelper;
        this.facilityConsumableDataSource = orionFacilityConsumableDataSource;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit configureFlexActionView$lambda$4(OrionExperienceToComposeUIModelFlexActionViewHelper orionExperienceToComposeUIModelFlexActionViewHelper, OrionFacilityInfo orionFacilityInfo, OrionParkUiModel orionParkUiModel, OrionFlex orionFlex, boolean z, OrionExperience orionExperience, String str, LocalTime localTime, OrionTipBoardScreenContent orionTipBoardScreenContent, LocalDateTime localDateTime, int i, int i2, String str2, String str3, OrionExperiences.FlexSelectionNavigationState flexSelectionNavigationState) throws NoWhenBranchMatchedException {
        String entitlementId;
        orionExperienceToComposeUIModelFlexActionViewHelper.facilityConsumableDataSource.put(orionFacilityInfo);
        String parkId = orionParkUiModel.getParkId();
        String id = orionFacilityInfo.getId();
        String string = TimeExtensionsKt.toLocalDate(orionExperienceToComposeUIModelFlexActionViewHelper.time).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        OrionInternalDeepLinks.Links.Pam.RollingExperienceSelection rollingExperienceSelection = new OrionInternalDeepLinks.Links.Pam.RollingExperienceSelection(parkId, id, string, orionParkUiModel.getOnboardedGuests());
        OrionFlex.OrionFlexPreexistingPlanData preexistingPlanData = orionFlex.getPreexistingPlanData();
        if (preexistingPlanData == null || (entitlementId = preexistingPlanData.getEntitlementId()) == null) {
            entitlementId = "";
        }
        OrionInternalDeepLinks.Links.Pam.ModifyBundleExperience modifyBundleExperience = new OrionInternalDeepLinks.Links.Pam.ModifyBundleExperience(entitlementId);
        if (z) {
            TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
            orionExperienceToComposeUIModelFlexActionViewHelper.openHalfStack(companion.toAccessibilityText(orionExperience.getName(), orionExperience.getName()), companion.toAccessibilityText(str, str), Intrinsics.areEqual(orionFlex.getAvailable(), Boolean.TRUE), i, i2, str2, orionParkUiModel, orionFacilityInfo, orionFlex, orionExperience, localTime, orionTipBoardScreenContent.getTipBoardHalfStackContent().getFlex(), str3, localDateTime != null ? localDateTime.toLocalDate() : null, flexSelectionNavigationState, rollingExperienceSelection, modifyBundleExperience, str3);
        } else {
            FlexBookingCTAData flexBookingCTAData = new FlexBookingCTAData(orionFlex, orionExperience.getName(), str2, orionParkUiModel, orionFacilityInfo, i2, i, localTime, null, orionExperienceToComposeUIModelFlexActionViewHelper.maParkAppConfiguration.isWDW(), flexSelectionNavigationState, rollingExperienceSelection, str3);
            if (!orionExperienceToComposeUIModelFlexActionViewHelper.maParkAppConfiguration.isWDW() || flexSelectionNavigationState == null) {
                orionExperienceToComposeUIModelFlexActionViewHelper.orionExperiencesNavOutputs.navigateToFlexBookingFlow(flexBookingCTAData);
            } else {
                int i3 = WhenMappings.$EnumSwitchMapping$0[flexSelectionNavigationState.ordinal()];
                if (i3 == 1) {
                    flexBookingCTAData.toString();
                    orionExperienceToComposeUIModelFlexActionViewHelper.orionExperiencesNavOutputs.navigateToFlexBookingFlow(flexBookingCTAData);
                } else if (i3 == 2) {
                    rollingExperienceSelection.toString();
                    orionExperienceToComposeUIModelFlexActionViewHelper.orionExperiencesNavOutputs.navigateToPamExperiencesSelection(rollingExperienceSelection);
                } else {
                    if (i3 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    List<String> onboardedGuests = orionParkUiModel.getOnboardedGuests();
                    String string2 = TimeExtensionsKt.toLocalDate(orionExperienceToComposeUIModelFlexActionViewHelper.time).toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                    String parkId2 = orionParkUiModel.getParkId();
                    String id2 = orionExperience.getId();
                    orionExperienceToComposeUIModelFlexActionViewHelper.sendPamPurchaseAnalytics(flexBookingCTAData);
                    orionExperienceToComposeUIModelFlexActionViewHelper.orionExperiencesNavOutputs.navigateToPamPurchaseAll(onboardedGuests, string2, parkId2, id2);
                }
            }
        }
        return Unit.INSTANCE;
    }

    private final void openHalfStack(TextWithAccessibility title, TextWithAccessibility subtitle, boolean isAvailable, int currentExperienceIndex, int currentItemIndex, String section, OrionParkUiModel park, OrionFacilityInfo facilityInfo, OrionFlex flex, OrionExperience experience, LocalTime availableTime, OrionTipBoardScreenContent.TipBoardHalfStackProductContent content, String btnText, LocalDate startDate, OrionExperiences.FlexSelectionNavigationState flexSelectionNavigation, OrionInternalDeepLinks.Links.Pam.RollingExperienceSelection pamRollingData, OrionInternalDeepLinks.Links.Pam.ModifyBundleExperience pamModifyBundleExperience, String moduleTitle) {
        String entitlementId;
        MAAssetType halfStackDetails;
        String text;
        String textAccessibility;
        MAAssetType halfStackFlexBookAnother;
        String text2;
        String textAccessibility2;
        String entitlementId2;
        MAAssetType halfStackFlexBookAnother2;
        String text3;
        String textAccessibility3;
        MAAssetType halfStackFlexMod;
        String text4;
        String textAccessibility4;
        String waitTime;
        String waitTime2;
        String entitlementId3;
        OrionHubExperienceModalNavigationHelper orionHubExperienceModalNavigationHelper = this.hubNavigationHelper;
        String text5 = title.getText();
        String text6 = subtitle.getText();
        OrionFlex.OrionFlexPreexistingPlanData preexistingPlanData = flex.getPreexistingPlanData();
        if (preexistingPlanData == null || (entitlementId = preexistingPlanData.getEntitlementId()) == null) {
            entitlementId = "";
        }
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
        FlexBookingDetailCTAData flexBookingDetailCTAData = new FlexBookingDetailCTAData(facilityInfo, CONTEXT, entitlementId, new HalfStackCTARowData(halfStackDetails, text, textAccessibility));
        String name = experience.getName();
        OrionTipBoardScreenContent.TipBoardHalfStackProductCTA tipBoardHalfStackProductCTA4 = (OrionTipBoardScreenContent.TipBoardHalfStackProductCTA) content.getStates().get("BOOK_ANOTHER_AVAILABLE");
        if (tipBoardHalfStackProductCTA4 == null || (halfStackFlexBookAnother = tipBoardHalfStackProductCTA4.getAssetId()) == null) {
            halfStackFlexBookAnother = OrionDefaultPeptasiaAssetTypes.INSTANCE.getHalfStackFlexBookAnother();
        }
        OrionTipBoardScreenContent.TipBoardHalfStackProductCTA tipBoardHalfStackProductCTA5 = (OrionTipBoardScreenContent.TipBoardHalfStackProductCTA) content.getStates().get("BOOK_ANOTHER_AVAILABLE");
        if (tipBoardHalfStackProductCTA5 == null || (text2 = tipBoardHalfStackProductCTA5.getText()) == null) {
            text2 = "";
        }
        OrionTipBoardScreenContent.TipBoardHalfStackProductCTA tipBoardHalfStackProductCTA6 = (OrionTipBoardScreenContent.TipBoardHalfStackProductCTA) content.getStates().get("BOOK_ANOTHER_AVAILABLE");
        if (tipBoardHalfStackProductCTA6 == null || (textAccessibility2 = tipBoardHalfStackProductCTA6.getTextAccessibility()) == null) {
            textAccessibility2 = "";
        }
        FlexBookingCTAData flexBookingCTAData = new FlexBookingCTAData(flex, name, section, park, facilityInfo, currentItemIndex, currentExperienceIndex, availableTime, new HalfStackCTARowData(halfStackFlexBookAnother, text2, textAccessibility2), this.maParkAppConfiguration.isWDW(), flexSelectionNavigation, pamRollingData, moduleTitle);
        OrionFlex.OrionFlexPreexistingPlanData preexistingPlanData2 = flex.getPreexistingPlanData();
        if (preexistingPlanData2 == null || (entitlementId2 = preexistingPlanData2.getEntitlementId()) == null) {
            entitlementId2 = "";
        }
        OrionTipBoardScreenContent.TipBoardHalfStackProductCTA tipBoardHalfStackProductCTA7 = (OrionTipBoardScreenContent.TipBoardHalfStackProductCTA) content.getStates().get("CANCEL");
        if (tipBoardHalfStackProductCTA7 == null || (halfStackFlexBookAnother2 = tipBoardHalfStackProductCTA7.getAssetId()) == null) {
            halfStackFlexBookAnother2 = OrionDefaultPeptasiaAssetTypes.INSTANCE.getHalfStackFlexBookAnother();
        }
        OrionTipBoardScreenContent.TipBoardHalfStackProductCTA tipBoardHalfStackProductCTA8 = (OrionTipBoardScreenContent.TipBoardHalfStackProductCTA) content.getStates().get("CANCEL");
        if (tipBoardHalfStackProductCTA8 == null || (text3 = tipBoardHalfStackProductCTA8.getText()) == null) {
            text3 = "";
        }
        OrionTipBoardScreenContent.TipBoardHalfStackProductCTA tipBoardHalfStackProductCTA9 = (OrionTipBoardScreenContent.TipBoardHalfStackProductCTA) content.getStates().get("CANCEL");
        if (tipBoardHalfStackProductCTA9 == null || (textAccessibility3 = tipBoardHalfStackProductCTA9.getTextAccessibility()) == null) {
            textAccessibility3 = "";
        }
        FlexCancelCTAData flexCancelCTAData = new FlexCancelCTAData(entitlementId2, new HalfStackCTARowData(halfStackFlexBookAnother2, text3, textAccessibility3));
        Boolean canModify = flex.getCanModify();
        boolean zBooleanValue = canModify != null ? canModify.booleanValue() : false;
        Boolean canRedeem = flex.getCanRedeem();
        boolean zBooleanValue2 = canRedeem != null ? canRedeem.booleanValue() : false;
        String name2 = experience.getName();
        String id = experience.getId();
        OrionTipBoardScreenContent.TipBoardHalfStackProductCTA tipBoardHalfStackProductCTA10 = (OrionTipBoardScreenContent.TipBoardHalfStackProductCTA) content.getStates().get("MODIFY");
        if (tipBoardHalfStackProductCTA10 == null || (halfStackFlexMod = tipBoardHalfStackProductCTA10.getAssetId()) == null) {
            halfStackFlexMod = OrionDefaultPeptasiaAssetTypes.INSTANCE.getHalfStackFlexMod();
        }
        OrionTipBoardScreenContent.TipBoardHalfStackProductCTA tipBoardHalfStackProductCTA11 = (OrionTipBoardScreenContent.TipBoardHalfStackProductCTA) content.getStates().get("MODIFY");
        if (tipBoardHalfStackProductCTA11 == null || (text4 = tipBoardHalfStackProductCTA11.getText()) == null) {
            text4 = "";
        }
        OrionTipBoardScreenContent.TipBoardHalfStackProductCTA tipBoardHalfStackProductCTA12 = (OrionTipBoardScreenContent.TipBoardHalfStackProductCTA) content.getStates().get("MODIFY");
        if (tipBoardHalfStackProductCTA12 == null || (textAccessibility4 = tipBoardHalfStackProductCTA12.getTextAccessibility()) == null) {
            textAccessibility4 = "";
        }
        HalfStackCTARowData halfStackCTARowData = new HalfStackCTARowData(halfStackFlexMod, text4, textAccessibility4);
        OrionFlex.OrionFlexPreexistingPlanData preexistingPlanData3 = flex.getPreexistingPlanData();
        String str = (preexistingPlanData3 == null || (entitlementId3 = preexistingPlanData3.getEntitlementId()) == null) ? "" : entitlementId3;
        OrionStandbyWait standbyWait = experience.getStandbyWait();
        orionHubExperienceModalNavigationHelper.openHalfStack(new OrionBookedExperienceModalNavData(new OrionBookedExperienceType.Flex(text5, text6, isAvailable, zBooleanValue, zBooleanValue2, startDate, flexBookingDetailCTAData, flexBookingCTAData, new FlexModifyPlanCTAData(flex, name2, id, section, park, facilityInfo, currentItemIndex, currentExperienceIndex, availableTime, halfStackCTARowData, true, str, (standbyWait == null || (waitTime2 = standbyWait.getWaitTime()) == null) ? "" : waitTime2, this.maParkAppConfiguration.isWDW(), flexSelectionNavigation, pamModifyBundleExperience, moduleTitle), flexCancelCTAData)));
        OrionBookedExperienceAnalyticsHelper orionBookedExperienceAnalyticsHelper = this.orionBookedExperienceAnalyticsHelper;
        String name3 = experience.getName();
        String parkName = park.getParkName();
        LocalTime nextAvailableTime = flex.getNextAvailableTime();
        LocalTime localTime = nextAvailableTime == null ? availableTime : nextAvailableTime;
        OrionStandbyWait standbyWait2 = experience.getStandbyWait();
        orionBookedExperienceAnalyticsHelper.trackActionBookedFlexExperienceCardClick(name3, parkName, localTime, (standbyWait2 == null || (waitTime = standbyWait2.getWaitTime()) == null) ? "" : waitTime, facilityInfo.getId(), isAvailable, flex, facilityInfo, park.getOnboardedGuests().size(), currentExperienceIndex, currentItemIndex, section, moduleTitle);
    }

    private final void sendPamPurchaseAnalytics(FlexBookingCTAData flexBookingCTAData) {
        LocalTime nextAvailableTime = flexBookingCTAData.getFlex().getNextAvailableTime();
        if (nextAvailableTime != null) {
            OrionExperienceAnalyticsHelper orionExperienceAnalyticsHelper = this.analyticsHelper;
            String experienceName = flexBookingCTAData.getExperienceName();
            String parkName = flexBookingCTAData.getPark().getParkName();
            LocalDate localDate = TimeExtensionsKt.toLocalDate(this.time);
            LocalDateTime localDateTimeOf = LocalDateTime.of(TimeExtensionsKt.toLocalDate(this.time), nextAvailableTime);
            Boolean preexistingPlan = flexBookingCTAData.getFlex().getPreexistingPlan();
            boolean zBooleanValue = preexistingPlan != null ? preexistingPlan.booleanValue() : false;
            OrionFlex flex = flexBookingCTAData.getFlex();
            int size = flexBookingCTAData.getPark().getOnboardedGuests().size();
            int currentItemIndex = flexBookingCTAData.getCurrentItemIndex();
            int currentExperienceIndex = flexBookingCTAData.getCurrentExperienceIndex();
            String section = flexBookingCTAData.getSection();
            boolean z = false;
            OrionFacilityInfo facilityInfo = flexBookingCTAData.getFacilityInfo();
            String flexProductString$default = OrionExperienceProductStringHelper.getFlexProductString$default(this.productStringHelper, flexBookingCTAData.getFlex(), flexBookingCTAData.getFacilityInfo(), Integer.valueOf(flexBookingCTAData.getPark().getOnboardedGuests().size()), null, 8, null);
            if (flexProductString$default == null) {
                flexProductString$default = "";
            }
            String strValueOf = String.valueOf(this.productStringHelper.getFlexEvents(flexBookingCTAData.getFlex()));
            String displayNextAvailableTime = flexBookingCTAData.getFlex().getDisplayNextAvailableTime();
            if (displayNextAvailableTime == null || displayNextAvailableTime.length() == 0) {
                z = true;
            }
            orionExperienceAnalyticsHelper.trackActionGenieTileCtaClicked(facilityInfo, experienceName, parkName, localDate, localDateTimeOf, zBooleanValue, flex, size, currentExperienceIndex, currentItemIndex, section, flexProductString$default, strValueOf, !z, flexBookingCTAData.getModuleTitle());
        }
    }

    /* JADX WARN: Code duplicated, block: B:52:0x012a  */
    @NotNull
    public final OrionActionItemConfigurationModel configureFlexActionView(@NotNull final OrionFlex flex, @NotNull final OrionFacilityInfo facilityInfo, @NotNull final OrionExperience experience, @NotNull final OrionTipBoardScreenContent screenContent, @NotNull final OrionParkUiModel park, final int currentItemIndex, final int currentExperienceIndex, int actionItemsCount, @NotNull final String section, int accessibilityCurrentItemIndex, @Nullable final LocalDateTime startDateTime, @Nullable final OrionExperiences.FlexSelectionNavigationState flexSelectionNavigation) {
        String title;
        String stateText;
        String strName;
        String stateText2;
        String strName2;
        String stateText3;
        String stateText4;
        String strName3;
        String stateText5;
        String nbspString;
        String linkText;
        String str;
        OrionTipBoardScreenContent.OfferButtonStateContent offerButtonStateContent;
        OrionTipBoardScreenContent.OfferButtonStateContent offerButtonStateContent2;
        Object obj;
        String str2;
        String expeditedAccessBookedAccessibilityText;
        Object obj2;
        String stateText6;
        String strName4;
        String stateText7;
        String stateText8;
        TextWithAccessibility title2;
        Intrinsics.checkNotNullParameter(flex, "flex");
        Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
        Intrinsics.checkNotNullParameter(experience, "experience");
        Intrinsics.checkNotNullParameter(screenContent, "screenContent");
        Intrinsics.checkNotNullParameter(park, "park");
        Intrinsics.checkNotNullParameter(section, "section");
        OrionTipBoardScreenContent.OrionFlexOfferContent flexOffer = screenContent.getFlexOffer();
        OrionTipBoardScreenContent.OfferButtonStateContent offerButtonStateContent3 = (OrionTipBoardScreenContent.OfferButtonStateContent) flexOffer.getStates().get("AVAILABLE");
        OrionTipBoardScreenContent.OfferButtonStateContent offerButtonStateContent4 = (OrionTipBoardScreenContent.OfferButtonStateContent) flexOffer.getStates().get("BOOKED");
        final LocalTime nextAvailableTime = flex.getNextAvailableTime();
        OrionTipBoardScreenContent.OfferButtonStateContent offerButtonStateContent5 = (OrionTipBoardScreenContent.OfferButtonStateContent) flexOffer.getStates().get("UNAVAILABLE");
        OrionTipBoardCardColorState orionTipBoardCardColorStateDetermineCardColorState = this.colorsHelper.determineCardColorState(false, Intrinsics.areEqual(flex.getPreexistingPlan(), Boolean.TRUE));
        String[] segments = flex.getSegments();
        ArrayList arrayList = new ArrayList();
        int length = segments.length;
        int i = 0;
        while (i < length) {
            int i2 = length;
            int i3 = i;
            OrionTipBoardScreenContent.TipBoardBrcCommonContent tipBoardBrcCommonContent = (OrionTipBoardScreenContent.TipBoardBrcCommonContent) screenContent.getTipBoardBrcContent().get(segments[i]);
            if (tipBoardBrcCommonContent != null) {
                arrayList.add(tipBoardBrcCommonContent);
            }
            i = i3 + 1;
            length = i2;
        }
        OrionTipBoardScreenContent.TipBoardBrcCommonContent tipBoardBrcCommonContent2 = (OrionTipBoardScreenContent.TipBoardBrcCommonContent) CollectionsKt.firstOrNull(arrayList);
        if (tipBoardBrcCommonContent2 == null || (title2 = tipBoardBrcCommonContent2.getTitle()) == null || (title = title2.getText()) == null) {
            title = "";
        }
        MAAssetType asset = tipBoardBrcCommonContent2 != null ? tipBoardBrcCommonContent2.getAsset() : null;
        if (!screenContent.isBRCBrandingDisplayed() || StringsKt.isBlank(title)) {
            title = flexOffer.getTitle();
        }
        String str3 = title;
        if (!screenContent.isBRCBrandingDisplayed() || asset == null) {
            asset = flexOffer.getProductIcon();
        }
        Boolean preexistingPlan = flex.getPreexistingPlan();
        Boolean bool = Boolean.TRUE;
        final boolean zAreEqual = Intrinsics.areEqual(preexistingPlan, bool);
        if (nextAvailableTime == null || (!Intrinsics.areEqual(flex.getAvailable(), bool) && (Intrinsics.areEqual(flex.getAvailable(), bool) || !zAreEqual))) {
            if (flex.getDisplayEnrollmentStartTime() != null) {
                OrionTipBoardScreenContent.OfferButtonStateContent offerButtonStateContent6 = (OrionTipBoardScreenContent.OfferButtonStateContent) flexOffer.getStates().get("UNAVAILABLE_RESORT_GUEST");
                if (offerButtonStateContent5 == null || (stateText4 = offerButtonStateContent5.getStateText()) == null) {
                    stateText4 = "";
                }
                String expeditedAccessUnavailableAccessibilityText = this.actionItemAccessibilityHelper.getExpeditedAccessUnavailableAccessibilityText(offerButtonStateContent6 != null ? offerButtonStateContent6.getAccessibility() : null, accessibilityCurrentItemIndex, actionItemsCount, str3, stateText4);
                e.b bVar = new e.b(0, 1, (DefaultConstructorMarker) null);
                if (offerButtonStateContent6 != null && (stateText5 = offerButtonStateContent6.getStateText()) != null) {
                    int iW = bVar.w(OrionTipBoardActionItemComposableDefaults.INSTANCE.getRomanFont14SpanStyle());
                    try {
                        bVar.n(stateText5);
                        Unit unit = Unit.INSTANCE;
                        bVar.s(iW);
                    } catch (Throwable th) {
                        bVar.s(iW);
                        throw th;
                    }
                }
                String displayEnrollmentStartTime = flex.getDisplayEnrollmentStartTime();
                if (displayEnrollmentStartTime != null) {
                    int iW2 = bVar.w(OrionTipBoardActionItemComposableDefaults.INSTANCE.getBlackFont18SpanGrayColorStyle());
                    try {
                        bVar.n(OrionGlobalCtaAnalyticsHelper.EMPTY_SPACE);
                        bVar.n(OrionStringExtensionsKt.toNbspString(displayEnrollmentStartTime));
                        Unit unit2 = Unit.INSTANCE;
                        bVar.s(iW2);
                    } catch (Throwable th2) {
                        bVar.s(iW2);
                        throw th2;
                    }
                }
                e eVarX = bVar.x();
                MAAssetType.MAImageAsset peptasiaIconWithColor = this.customProductIconHelper.getPeptasiaIconWithColor(asset, orionTipBoardCardColorStateDetermineCardColorState.getProductIconColor());
                return new OrionActionItemConfigurationModel(asset != null ? new OrionActionItemIconConfiguration(peptasiaIconWithColor, peptasiaIconWithColor) : null, str3, (String) null, false, false, eVarX, OrionTipBoardActionItemComposableDefaults.INSTANCE.getNonBookedStateActionItemColorInformation(), false, (Boolean) null, expeditedAccessUnavailableAccessibilityText, (flexSelectionNavigation == null || (strName3 = flexSelectionNavigation.name()) == null) ? "" : strName3, (Function0) null, 2332, (DefaultConstructorMarker) null);
            }
            if (flex.getDisplayNextAvailableTime() == null) {
                if (offerButtonStateContent5 == null || (stateText = offerButtonStateContent5.getStateText()) == null) {
                    stateText = "";
                }
                OrionTipBoardCardColorState orionTipBoardCardColorStateDetermineCardColorState2 = this.colorsHelper.determineCardColorState(false, zAreEqual);
                e.b bVar2 = new e.b(0, 1, (DefaultConstructorMarker) null);
                OrionTipBoardActionItemComposableDefaults orionTipBoardActionItemComposableDefaults = OrionTipBoardActionItemComposableDefaults.INSTANCE;
                int iW3 = bVar2.w(orionTipBoardActionItemComposableDefaults.getHeavyFont14SpanStyle());
                try {
                    bVar2.n(stateText);
                    Unit unit3 = Unit.INSTANCE;
                    bVar2.s(iW3);
                    e eVarX2 = bVar2.x();
                    String expeditedAccessUnavailableAccessibilityText2 = this.actionItemAccessibilityHelper.getExpeditedAccessUnavailableAccessibilityText(offerButtonStateContent5 != null ? offerButtonStateContent5.getAccessibility() : null, accessibilityCurrentItemIndex, actionItemsCount, str3, stateText);
                    MAAssetType.MAImageAsset peptasiaIconWithColor2 = this.customProductIconHelper.getPeptasiaIconWithColor(asset, orionTipBoardCardColorStateDetermineCardColorState2.getProductIconColor());
                    return new OrionActionItemConfigurationModel(asset != null ? new OrionActionItemIconConfiguration(peptasiaIconWithColor2, peptasiaIconWithColor2) : null, str3, (String) null, false, false, eVarX2, orionTipBoardActionItemComposableDefaults.getNonBookedStateActionItemColorInformation(), false, (Boolean) null, expeditedAccessUnavailableAccessibilityText2, (flexSelectionNavigation == null || (strName = flexSelectionNavigation.name()) == null) ? "" : strName, (Function0) null, 2332, (DefaultConstructorMarker) null);
                } catch (Throwable th3) {
                    bVar2.s(iW3);
                    throw th3;
                }
            }
            OrionTipBoardScreenContent.OfferButtonStateContent offerButtonStateContent7 = (OrionTipBoardScreenContent.OfferButtonStateContent) flexOffer.getStates().get("UNAVAILABLE_RESORT_GUEST");
            if (offerButtonStateContent5 == null || (stateText2 = offerButtonStateContent5.getStateText()) == null) {
                stateText2 = "";
            }
            String expeditedAccessUnavailableAccessibilityText3 = this.actionItemAccessibilityHelper.getExpeditedAccessUnavailableAccessibilityText(offerButtonStateContent7 != null ? offerButtonStateContent7.getAccessibility() : null, accessibilityCurrentItemIndex, actionItemsCount, str3, stateText2);
            e.b bVar3 = new e.b(0, 1, (DefaultConstructorMarker) null);
            if (offerButtonStateContent7 != null && (stateText3 = offerButtonStateContent7.getStateText()) != null) {
                int iW4 = bVar3.w(OrionTipBoardActionItemComposableDefaults.INSTANCE.getRomanFont14SpanStyle());
                try {
                    bVar3.n(stateText3);
                    Unit unit4 = Unit.INSTANCE;
                    bVar3.s(iW4);
                } catch (Throwable th4) {
                    bVar3.s(iW4);
                    throw th4;
                }
            }
            String displayNextAvailableTime = flex.getDisplayNextAvailableTime();
            if (displayNextAvailableTime != null) {
                int iW5 = bVar3.w(OrionTipBoardActionItemComposableDefaults.INSTANCE.getBlackFont18SpanGrayColorStyle());
                try {
                    bVar3.n(OrionGlobalCtaAnalyticsHelper.EMPTY_SPACE);
                    bVar3.n(OrionStringExtensionsKt.toNbspString(displayNextAvailableTime));
                    Unit unit5 = Unit.INSTANCE;
                    bVar3.s(iW5);
                } catch (Throwable th5) {
                    bVar3.s(iW5);
                    throw th5;
                }
            }
            e eVarX3 = bVar3.x();
            MAAssetType.MAImageAsset peptasiaIconWithColor3 = this.customProductIconHelper.getPeptasiaIconWithColor(asset, orionTipBoardCardColorStateDetermineCardColorState.getProductIconColor());
            return new OrionActionItemConfigurationModel(asset != null ? new OrionActionItemIconConfiguration(peptasiaIconWithColor3, peptasiaIconWithColor3) : null, str3, (String) null, false, false, eVarX3, OrionTipBoardActionItemComposableDefaults.INSTANCE.getNonBookedStateActionItemColorInformation(), false, (Boolean) null, expeditedAccessUnavailableAccessibilityText3, (flexSelectionNavigation == null || (strName2 = flexSelectionNavigation.name()) == null) ? "" : strName2, (Function0) null, 2332, (DefaultConstructorMarker) null);
        }
        String displayNextAvailableTime2 = flex.getDisplayNextAvailableTime();
        if (displayNextAvailableTime2 == null || (nbspString = OrionStringExtensionsKt.toNbspString(displayNextAvailableTime2)) == null) {
            nbspString = "";
        }
        if (zAreEqual) {
            offerButtonStateContent3 = offerButtonStateContent4;
        }
        if (zAreEqual && Intrinsics.areEqual(flex.getAvailable(), bool)) {
            if (offerButtonStateContent4 != null) {
                linkText = offerButtonStateContent4.getLinkText();
                str = linkText;
            } else {
                str = null;
            }
        } else if ((!zAreEqual || Intrinsics.areEqual(flex.getAvailable(), bool)) && offerButtonStateContent3 != null) {
            linkText = offerButtonStateContent3.getLinkText();
            str = linkText;
        } else {
            str = null;
        }
        String enhancedStateText = (!zAreEqual || offerButtonStateContent4 == null) ? null : offerButtonStateContent4.getEnhancedStateText();
        if (Intrinsics.areEqual(flex.getAvailable(), bool)) {
            offerButtonStateContent2 = offerButtonStateContent3;
        } else {
            offerButtonStateContent = (OrionTipBoardScreenContent.OfferButtonStateContent) flexOffer.getStates().get("UNAVAILABLE");
        }
        if (zAreEqual) {
            offerButtonStateContent2 = offerButtonStateContent;
            expeditedAccessBookedAccessibilityText = this.actionItemAccessibilityHelper.getExpeditedAccessBookedAccessibilityText(offerButtonStateContent2 != null ? offerButtonStateContent2.getAccessibility() : null, accessibilityCurrentItemIndex, actionItemsCount, str3, enhancedStateText + OrionGlobalCtaAnalyticsHelper.EMPTY_SPACE + nbspString, str);
            str2 = str3;
            obj2 = offerButtonStateContent3;
        } else {
            offerButtonStateContent2 = offerButtonStateContent;
            if (flexOffer.getStates().containsKey(flex.getStatusInfo().getStatus())) {
                obj = offerButtonStateContent3;
                obj = flexOffer.getStates().get(flex.getStatusInfo().getStatus());
            }
            obj = offerButtonStateContent3;
            String str4 = nbspString;
            String expeditedAccessAvailableAccessibilityText = this.actionItemAccessibilityHelper.getExpeditedAccessAvailableAccessibilityText(offerButtonStateContent2 != null ? offerButtonStateContent2.getAccessibility() : null, accessibilityCurrentItemIndex, actionItemsCount, str3, str4, str);
            nbspString = str4;
            str2 = str3;
            expeditedAccessBookedAccessibilityText = expeditedAccessAvailableAccessibilityText;
            obj2 = obj;
        }
        e.b bVar4 = new e.b(0, 1, (DefaultConstructorMarker) null);
        if (enhancedStateText != null) {
            int iW6 = bVar4.w(OrionTipBoardActionItemComposableDefaults.INSTANCE.getRomanFont14SpanStyle());
            try {
                bVar4.n(enhancedStateText);
                bVar4.n(OrionGlobalCtaAnalyticsHelper.EMPTY_SPACE);
                Unit unit6 = Unit.INSTANCE;
                bVar4.s(iW6);
            } catch (Throwable th6) {
                bVar4.s(iW6);
                throw th6;
            }
        }
        if (!flexOffer.getStates().containsKey(flex.getStatusInfo().getStatus())) {
            OrionTipBoardScreenContent.OfferButtonStateContent offerButtonStateContent8 = (OrionTipBoardScreenContent.OfferButtonStateContent) obj2;
            if (offerButtonStateContent8 != null && (stateText6 = offerButtonStateContent8.getStateText()) != null) {
                int iW7 = bVar4.w(OrionTipBoardActionItemComposableDefaults.INSTANCE.getRomanFont14SpanStyle());
                try {
                    bVar4.n(stateText6);
                    bVar4.n(OrionGlobalCtaAnalyticsHelper.EMPTY_SPACE);
                    Unit unit7 = Unit.INSTANCE;
                    bVar4.s(iW7);
                } catch (Throwable th7) {
                    bVar4.s(iW7);
                    throw th7;
                }
            }
            int iW8 = bVar4.w(OrionTipBoardActionItemComposableDefaults.INSTANCE.getBlackFont18SpanStyle());
            try {
                bVar4.n(nbspString);
                Unit unit8 = Unit.INSTANCE;
                bVar4.s(iW8);
            } catch (Throwable th8) {
                bVar4.s(iW8);
                throw th8;
            }
        } else if (flex.getStatusInfo().getAppendNextAvailableTime() || zAreEqual) {
            OrionTipBoardScreenContent.OfferButtonStateContent offerButtonStateContent9 = (OrionTipBoardScreenContent.OfferButtonStateContent) obj2;
            if (offerButtonStateContent9 != null && (stateText7 = offerButtonStateContent9.getStateText()) != null) {
                int iW9 = bVar4.w(OrionTipBoardActionItemComposableDefaults.INSTANCE.getRomanFont14SpanStyle());
                try {
                    bVar4.n(stateText7);
                    Unit unit9 = Unit.INSTANCE;
                    bVar4.s(iW9);
                } catch (Throwable th9) {
                    bVar4.s(iW9);
                    throw th9;
                }
            }
            int iW10 = bVar4.w(OrionTipBoardActionItemComposableDefaults.INSTANCE.getBlackFont18SpanStyle());
            try {
                bVar4.n(OrionGlobalCtaAnalyticsHelper.EMPTY_SPACE);
                bVar4.n(nbspString);
                Unit unit10 = Unit.INSTANCE;
                bVar4.s(iW10);
            } catch (Throwable th10) {
                bVar4.s(iW10);
                throw th10;
            }
        } else {
            OrionTipBoardScreenContent.OfferButtonStateContent offerButtonStateContent10 = (OrionTipBoardScreenContent.OfferButtonStateContent) obj2;
            if (offerButtonStateContent10 != null && (stateText8 = offerButtonStateContent10.getStateText()) != null) {
                int iW11 = bVar4.w(OrionTipBoardActionItemComposableDefaults.INSTANCE.getRomanFont14SpanStyle());
                try {
                    bVar4.n(stateText8);
                    Unit unit11 = Unit.INSTANCE;
                    bVar4.s(iW11);
                } catch (Throwable th11) {
                    bVar4.s(iW11);
                    throw th11;
                }
            }
        }
        String str5 = str;
        e eVarX4 = bVar4.x();
        OrionExperienceActionItemColorInformation bookedStateActionItemColorInformation = zAreEqual ? OrionTipBoardActionItemComposableDefaults.INSTANCE.getBookedStateActionItemColorInformation() : OrionTipBoardActionItemComposableDefaults.INSTANCE.getNonBookedStateActionItemColorInformation();
        OrionActionItemIconConfiguration orionActionItemIconConfiguration = asset != null ? new OrionActionItemIconConfiguration(asset, this.customProductIconHelper.getPeptasiaIconWithColor(asset, OrionTipBoardCardColorsHelperKt.getProductIconTappedColor(this.colorsHelper.determineCardColorState(true, zAreEqual)))) : null;
        boolean z = !(enhancedStateText == null || enhancedStateText.length() == 0);
        final String str6 = nbspString;
        final String str7 = str2;
        return new OrionActionItemConfigurationModel(orionActionItemIconConfiguration, str2, str5, zAreEqual, z, eVarX4, bookedStateActionItemColorInformation, true, (Boolean) null, expeditedAccessBookedAccessibilityText, (flexSelectionNavigation == null || (strName4 = flexSelectionNavigation.name()) == null) ? "" : strName4, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.experiences.helper.b
            public final Object invoke() {
                return OrionExperienceToComposeUIModelFlexActionViewHelper.configureFlexActionView$lambda$4(this.a, facilityInfo, park, flex, zAreEqual, experience, str6, nextAvailableTime, screenContent, startDateTime, currentExperienceIndex, currentItemIndex, section, str7, flexSelectionNavigation);
            }
        }, 256, (DefaultConstructorMarker) null);
    }
}
