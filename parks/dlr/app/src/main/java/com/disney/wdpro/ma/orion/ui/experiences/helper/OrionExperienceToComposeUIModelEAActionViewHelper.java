package com.disney.wdpro.ma.orion.ui.experiences.helper;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionDefaultPeptasiaAssetTypes;
import com.disney.wdpro.ma.orion.cms.dynamicdata.tipboard.OrionTipBoardScreenContent;
import com.disney.wdpro.ma.orion.compose.ui.tipboard.OrionActionItemConfigurationModel;
import com.disney.wdpro.ma.orion.compose.ui.tipboard.OrionActionItemIconConfiguration;
import com.disney.wdpro.ma.orion.compose.ui.tipboard.OrionExperienceActionItemColorInformation;
import com.disney.wdpro.ma.orion.compose.ui.tipboard.OrionTipBoardActionItemComposableDefaults;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.DomainOrder;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.JamModifiableGuests;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionExpeditedAccess;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionExperience;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionExperiences;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionFlex;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionParkUiModel;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionStandbyWait;
import com.disney.wdpro.ma.orion.ui.booked_experiences.analytics.OrionBookedExperienceAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.HalfStackCTARowData;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.IndividualLightningLaneDetailCTAData;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.IndividualLightningLaneModifyPlanCTAData;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.IndividualLightningLanePurchaseCTAData;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.OrionBookedExperienceModalNavData;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.OrionBookedExperienceType;
import com.disney.wdpro.ma.orion.ui.common.OrionFacilityConsumableDataSource;
import com.disney.wdpro.ma.orion.ui.common.analytics.helpers.OrionGlobalCtaAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionInternalDeepLinks;
import com.disney.wdpro.ma.orion.ui.common.extensions.OrionStringExtensionsKt;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.experiences.OrionActionItemAccessibilityHelper;
import com.disney.wdpro.ma.orion.ui.experiences.OrionFlexExperienceToBrcTitleMapper;
import com.disney.wdpro.ma.orion.ui.experiences.OrionTipBoardCardColorState;
import com.disney.wdpro.ma.orion.ui.experiences.OrionTipBoardCardColorsHelper;
import com.disney.wdpro.ma.orion.ui.experiences.OrionTipBoardCardColorsHelperKt;
import com.disney.wdpro.ma.orion.ui.experiences.navigation.OrionExperiencesNavOutputs;
import com.disney.wdpro.ma.orion.ui.hub.OrionHubExperienceModalNavigationHelper;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.ModifyState;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.OrderDetails;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import j3.e;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000¼\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0001\u0018\u0000 M2\u00020\u0001:\u0001MBY\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J©\u0001\u0010:\u001a\u0002092\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020 2\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020 2\b\u00101\u001a\u0004\u0018\u0001002\u0006\u00103\u001a\u0002022\u0006\u00105\u001a\u0002042\u0006\u00107\u001a\u0002062\u0006\u00108\u001a\u00020 H\u0002¢\u0006\u0004\b:\u0010;Jg\u0010A\u001a\u00020@2\u0006\u0010,\u001a\u00020+2\u0006\u0010&\u001a\u00020%2\u0006\u0010=\u001a\u00020<2\u0006\u0010$\u001a\u00020#2\u0006\u0010\u001f\u001a\u00020\u001d2\u0006\u0010>\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020 2\u0006\u0010?\u001a\u00020\u001d2\u0006\u0010(\u001a\u00020'2\b\u00101\u001a\u0004\u0018\u000100¢\u0006\u0004\bA\u0010BR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010CR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010DR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010ER\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010FR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010GR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010HR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010IR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010JR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010KR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010L¨\u0006N"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/helper/OrionExperienceToComposeUIModelEAActionViewHelper;", "", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionTipBoardCardColorsHelper;", "colorsHelper", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionActionItemAccessibilityHelper;", "actionItemAccessibilityHelper", "Lcom/disney/wdpro/ma/orion/ui/experiences/navigation/OrionExperiencesNavOutputs;", "orionExperiencesNavOutputs", "Lcom/disney/wdpro/ma/orion/ui/hub/OrionHubExperienceModalNavigationHelper;", "hubNavigationHelper", "Lcom/disney/wdpro/ma/orion/ui/experiences/helper/CustomAssetColorHelper;", "customProductIconHelper", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/analytics/OrionBookedExperienceAnalyticsHelper;", "orionBookedExperienceAnalyticsHelper", "Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;", "maParkAppConfiguration", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionFlexExperienceToBrcTitleMapper;", "brcTitleMapper", "Lcom/disney/wdpro/ma/orion/ui/common/OrionFacilityConsumableDataSource;", "facilityConsumableDataSource", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/experiences/OrionTipBoardCardColorsHelper;Lcom/disney/wdpro/ma/orion/ui/experiences/OrionActionItemAccessibilityHelper;Lcom/disney/wdpro/ma/orion/ui/experiences/navigation/OrionExperiencesNavOutputs;Lcom/disney/wdpro/ma/orion/ui/hub/OrionHubExperienceModalNavigationHelper;Lcom/disney/wdpro/ma/orion/ui/experiences/helper/CustomAssetColorHelper;Lcom/disney/wdpro/ma/orion/ui/booked_experiences/analytics/OrionBookedExperienceAnalyticsHelper;Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/ma/orion/ui/experiences/OrionFlexExperienceToBrcTitleMapper;Lcom/disney/wdpro/ma/orion/ui/common/OrionFacilityConsumableDataSource;)V", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "title", "subtitle", "", "isAvailable", "", "currentExperienceIndex", "currentItemIndex", "", "section", "productId", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkUiModel;", "park", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "facilityInfo", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExperience;", "experience", "Ljava/time/LocalTime;", "availableTime", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExpeditedAccess;", "ea", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$TipBoardHalfStackProductContent;", "content", "btnText", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExperiences$FlexSelectionNavigationState;", "flexSelectionNavigation", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam$PurchasePass;", "pamLLData", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam$RollingExperienceSelection;", "pamRollingData", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam$ModifySinglePass;", "pamModifyPassData", "moduleTitle", "", "openHalfStack", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;ZIILjava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkUiModel;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExperience;Ljava/time/LocalTime;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExpeditedAccess;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$TipBoardHalfStackProductContent;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExperiences$FlexSelectionNavigationState;Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam$PurchasePass;Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam$RollingExperienceSelection;Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam$ModifySinglePass;Ljava/lang/String;)V", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent;", "screenContent", "actionItemsCount", "accessibilityCurrentItemIndex", "Lcom/disney/wdpro/ma/orion/compose/ui/tipboard/OrionActionItemConfigurationModel;", "configureEAActionView", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExpeditedAccess;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkUiModel;IIILjava/lang/String;ILcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExperience;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExperiences$FlexSelectionNavigationState;)Lcom/disney/wdpro/ma/orion/compose/ui/tipboard/OrionActionItemConfigurationModel;", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionTipBoardCardColorsHelper;", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionActionItemAccessibilityHelper;", "Lcom/disney/wdpro/ma/orion/ui/experiences/navigation/OrionExperiencesNavOutputs;", "Lcom/disney/wdpro/ma/orion/ui/hub/OrionHubExperienceModalNavigationHelper;", "Lcom/disney/wdpro/ma/orion/ui/experiences/helper/CustomAssetColorHelper;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/analytics/OrionBookedExperienceAnalyticsHelper;", "Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionFlexExperienceToBrcTitleMapper;", "Lcom/disney/wdpro/ma/orion/ui/common/OrionFacilityConsumableDataSource;", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionExperienceToComposeUIModelEAActionViewHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionExperienceToComposeUIModelEAActionViewHelper.kt\ncom/disney/wdpro/ma/orion/ui/experiences/helper/OrionExperienceToComposeUIModelEAActionViewHelper\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedStringKt\n*L\n1#1,505:1\n463#2:506\n413#2:507\n1252#3,4:508\n1563#3:581\n1634#3,2:582\n1563#3:584\n1634#3,3:585\n1636#3:588\n1574#4:512\n1394#4,6:513\n1394#4,6:519\n1394#4,6:525\n1394#4,6:531\n1394#4,6:537\n1394#4,6:543\n1394#4,6:549\n1394#4,6:555\n1574#4:561\n1394#4,6:562\n1394#4,6:568\n1574#4:574\n1394#4,6:575\n*S KotlinDebug\n*F\n+ 1 OrionExperienceToComposeUIModelEAActionViewHelper.kt\ncom/disney/wdpro/ma/orion/ui/experiences/helper/OrionExperienceToComposeUIModelEAActionViewHelper\n*L\n87#1:506\n87#1:507\n87#1:508,4\n460#1:581\n460#1:582,2\n466#1:584\n466#1:585,3\n460#1:588\n139#1:512\n144#1:513,6\n148#1:519,6\n155#1:525,6\n162#1:531,6\n172#1:537,6\n176#1:543,6\n184#1:549,6\n188#1:555,6\n309#1:561\n311#1:562,6\n316#1:568,6\n349#1:574\n350#1:575,6\n*E\n"})
public final class OrionExperienceToComposeUIModelEAActionViewHelper {

    @NotNull
    private static final String CONTEXT = "expeditedAccess";

    @NotNull
    private final OrionActionItemAccessibilityHelper actionItemAccessibilityHelper;

    @NotNull
    private final OrionFlexExperienceToBrcTitleMapper brcTitleMapper;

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
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public OrionExperienceToComposeUIModelEAActionViewHelper(@NotNull OrionTipBoardCardColorsHelper orionTipBoardCardColorsHelper, @NotNull OrionActionItemAccessibilityHelper orionActionItemAccessibilityHelper, @NotNull OrionExperiencesNavOutputs orionExperiencesNavOutputs, @NotNull OrionHubExperienceModalNavigationHelper orionHubExperienceModalNavigationHelper, @NotNull CustomAssetColorHelper customAssetColorHelper, @NotNull OrionBookedExperienceAnalyticsHelper orionBookedExperienceAnalyticsHelper, @NotNull MAParkAppConfiguration mAParkAppConfiguration, @NotNull x xVar, @NotNull OrionFlexExperienceToBrcTitleMapper orionFlexExperienceToBrcTitleMapper, @NotNull OrionFacilityConsumableDataSource orionFacilityConsumableDataSource) {
        Intrinsics.checkNotNullParameter(orionTipBoardCardColorsHelper, "colorsHelper");
        Intrinsics.checkNotNullParameter(orionActionItemAccessibilityHelper, "actionItemAccessibilityHelper");
        Intrinsics.checkNotNullParameter(orionExperiencesNavOutputs, "orionExperiencesNavOutputs");
        Intrinsics.checkNotNullParameter(orionHubExperienceModalNavigationHelper, "hubNavigationHelper");
        Intrinsics.checkNotNullParameter(customAssetColorHelper, "customProductIconHelper");
        Intrinsics.checkNotNullParameter(orionBookedExperienceAnalyticsHelper, "orionBookedExperienceAnalyticsHelper");
        Intrinsics.checkNotNullParameter(mAParkAppConfiguration, "maParkAppConfiguration");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(orionFlexExperienceToBrcTitleMapper, "brcTitleMapper");
        Intrinsics.checkNotNullParameter(orionFacilityConsumableDataSource, "facilityConsumableDataSource");
        this.colorsHelper = orionTipBoardCardColorsHelper;
        this.actionItemAccessibilityHelper = orionActionItemAccessibilityHelper;
        this.orionExperiencesNavOutputs = orionExperiencesNavOutputs;
        this.hubNavigationHelper = orionHubExperienceModalNavigationHelper;
        this.customProductIconHelper = customAssetColorHelper;
        this.orionBookedExperienceAnalyticsHelper = orionBookedExperienceAnalyticsHelper;
        this.maParkAppConfiguration = mAParkAppConfiguration;
        this.time = xVar;
        this.brcTitleMapper = orionFlexExperienceToBrcTitleMapper;
        this.facilityConsumableDataSource = orionFacilityConsumableDataSource;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureEAActionView$lambda$3(OrionExperienceToComposeUIModelEAActionViewHelper orionExperienceToComposeUIModelEAActionViewHelper, OrionFacilityInfo orionFacilityInfo, String str, OrionParkUiModel orionParkUiModel, OrionExpeditedAccess orionExpeditedAccess, OrionExperience orionExperience, String str2, LocalTime localTime, OrionTipBoardScreenContent orionTipBoardScreenContent, int i, int i2, String str3, String str4, OrionExperiences.FlexSelectionNavigationState flexSelectionNavigationState, String str5) {
        String orderItemId;
        DomainOrder domainOrder;
        DomainOrder domainOrder2;
        String orderId;
        orionExperienceToComposeUIModelEAActionViewHelper.facilityConsumableDataSource.put(orionFacilityInfo);
        String id = orionFacilityInfo.getId();
        String string = TimeExtensionsKt.toLocalDate(orionExperienceToComposeUIModelEAActionViewHelper.time).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        OrionInternalDeepLinks.Links.Pam.PurchasePass purchasePass = new OrionInternalDeepLinks.Links.Pam.PurchasePass(id, string, str == null ? "" : str, orionParkUiModel.getOnboardedGuests());
        String parkId = orionParkUiModel.getParkId();
        String id2 = orionFacilityInfo.getId();
        String string2 = TimeExtensionsKt.toLocalDate(orionExperienceToComposeUIModelEAActionViewHelper.time).toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        OrionInternalDeepLinks.Links.Pam.RollingExperienceSelection rollingExperienceSelection = new OrionInternalDeepLinks.Links.Pam.RollingExperienceSelection(parkId, id2, string2, orionParkUiModel.getOnboardedGuests());
        List modifiableOrders = orionExpeditedAccess.getModifiableOrders();
        String str6 = (modifiableOrders == null || (domainOrder2 = (DomainOrder) CollectionsKt.firstOrNull(modifiableOrders)) == null || (orderId = domainOrder2.getOrderId()) == null) ? "" : orderId;
        List modifiableOrders2 = orionExpeditedAccess.getModifiableOrders();
        if (modifiableOrders2 == null || (domainOrder = (DomainOrder) CollectionsKt.firstOrNull(modifiableOrders2)) == null || (orderItemId = domainOrder.getOrderItemId()) == null) {
            orderItemId = "";
        }
        String id3 = orionFacilityInfo.getId();
        String string3 = TimeExtensionsKt.toLocalDate(orionExperienceToComposeUIModelEAActionViewHelper.time).toString();
        Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
        OrionInternalDeepLinks.Links.Pam.ModifySinglePass modifySinglePass = new OrionInternalDeepLinks.Links.Pam.ModifySinglePass(str6, orderItemId, id3, string3, orionParkUiModel.getOnboardedGuests());
        if (orionExpeditedAccess.getPreExistingPlan()) {
            TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
            TextWithAccessibility accessibilityText = companion.toAccessibilityText(orionExperience.getName(), orionExperience.getName());
            TextWithAccessibility accessibilityText2 = companion.toAccessibilityText(str2, str2);
            boolean zIsAvailable = orionExpeditedAccess.isAvailable();
            LocalTime localTimeNow = localTime == null ? LocalTime.now() : localTime;
            Intrinsics.checkNotNull(localTimeNow);
            orionExperienceToComposeUIModelEAActionViewHelper.openHalfStack(accessibilityText, accessibilityText2, zIsAvailable, i, i2, str3, str == null ? "" : str, orionParkUiModel, orionFacilityInfo, orionExperience, localTimeNow, orionExpeditedAccess, orionTipBoardScreenContent.getTipBoardHalfStackContent().getIndividual(), str4, flexSelectionNavigationState, purchasePass, rollingExperienceSelection, modifySinglePass, str5);
        } else if (orionExpeditedAccess.isAvailable() && localTime != null && str != null) {
            IndividualLightningLanePurchaseCTAData individualLightningLanePurchaseCTAData = new IndividualLightningLanePurchaseCTAData(orionExperience, i, i2, orionExpeditedAccess, str3, str, orionParkUiModel, orionFacilityInfo, localTime, null, orionExperienceToComposeUIModelEAActionViewHelper.maParkAppConfiguration.isWDW(), flexSelectionNavigationState, purchasePass, str5);
            if (!orionExperienceToComposeUIModelEAActionViewHelper.maParkAppConfiguration.isWDW() || flexSelectionNavigationState == null) {
                orionExperienceToComposeUIModelEAActionViewHelper.orionExperiencesNavOutputs.navigateToILLPurchaseFlow(individualLightningLanePurchaseCTAData);
            } else if (WhenMappings.$EnumSwitchMapping$0[flexSelectionNavigationState.ordinal()] == 1) {
                individualLightningLanePurchaseCTAData.toString();
                orionExperienceToComposeUIModelEAActionViewHelper.orionExperiencesNavOutputs.navigateToILLPurchaseFlow(individualLightningLanePurchaseCTAData);
            } else {
                purchasePass.toString();
                orionExperienceToComposeUIModelEAActionViewHelper.orionExperiencesNavOutputs.navigateToPamPurchaseSinglePassFlow(purchasePass, individualLightningLanePurchaseCTAData);
            }
        }
        return Unit.INSTANCE;
    }

    private final void openHalfStack(TextWithAccessibility title, TextWithAccessibility subtitle, boolean isAvailable, int currentExperienceIndex, int currentItemIndex, String section, String productId, OrionParkUiModel park, OrionFacilityInfo facilityInfo, OrionExperience experience, LocalTime availableTime, OrionExpeditedAccess ea, OrionTipBoardScreenContent.TipBoardHalfStackProductContent content, String btnText, OrionExperiences.FlexSelectionNavigationState flexSelectionNavigation, OrionInternalDeepLinks.Links.Pam.PurchasePass pamLLData, OrionInternalDeepLinks.Links.Pam.RollingExperienceSelection pamRollingData, OrionInternalDeepLinks.Links.Pam.ModifySinglePass pamModifyPassData, String moduleTitle) {
        String entitlementId;
        MAAssetType halfStackDetails;
        String text;
        String textAccessibility;
        MAAssetType halfStackILLPurchaseAnother;
        String text2;
        String textAccessibility2;
        MAAssetType halfStackILLPurchaseAnother2;
        String text3;
        String textAccessibility3;
        IndividualLightningLanePurchaseCTAData individualLightningLanePurchaseCTAData;
        String str;
        String str2;
        List listEmptyList;
        String waitTime;
        String str3;
        String str4;
        ArrayList arrayList;
        OrionHubExperienceModalNavigationHelper orionHubExperienceModalNavigationHelper = this.hubNavigationHelper;
        String text4 = title.getText();
        String text5 = subtitle.getText();
        OrionExpeditedAccess.EAPreexistingPlanData preexistingPlanData = ea.getPreexistingPlanData();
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
        IndividualLightningLaneDetailCTAData individualLightningLaneDetailCTAData = new IndividualLightningLaneDetailCTAData(facilityInfo, CONTEXT, entitlementId, new HalfStackCTARowData(halfStackDetails, text, textAccessibility));
        Boolean canModify = ea.getCanModify();
        boolean zBooleanValue = canModify != null ? canModify.booleanValue() : false;
        Boolean canRedeem = ea.getCanRedeem();
        boolean zBooleanValue2 = canRedeem != null ? canRedeem.booleanValue() : false;
        OrionTipBoardScreenContent.TipBoardHalfStackProductCTA tipBoardHalfStackProductCTA4 = (OrionTipBoardScreenContent.TipBoardHalfStackProductCTA) content.getStates().get("BOOK_ANOTHER_AVAILABLE");
        if (tipBoardHalfStackProductCTA4 == null || (halfStackILLPurchaseAnother = tipBoardHalfStackProductCTA4.getAssetId()) == null) {
            halfStackILLPurchaseAnother = OrionDefaultPeptasiaAssetTypes.INSTANCE.getHalfStackILLPurchaseAnother();
        }
        OrionTipBoardScreenContent.TipBoardHalfStackProductCTA tipBoardHalfStackProductCTA5 = (OrionTipBoardScreenContent.TipBoardHalfStackProductCTA) content.getStates().get("BOOK_ANOTHER_AVAILABLE");
        if (tipBoardHalfStackProductCTA5 == null || (text2 = tipBoardHalfStackProductCTA5.getText()) == null) {
            text2 = "";
        }
        OrionTipBoardScreenContent.TipBoardHalfStackProductCTA tipBoardHalfStackProductCTA6 = (OrionTipBoardScreenContent.TipBoardHalfStackProductCTA) content.getStates().get("BOOK_ANOTHER_AVAILABLE");
        if (tipBoardHalfStackProductCTA6 == null || (textAccessibility2 = tipBoardHalfStackProductCTA6.getTextAccessibility()) == null) {
            textAccessibility2 = "";
        }
        IndividualLightningLanePurchaseCTAData individualLightningLanePurchaseCTAData2 = new IndividualLightningLanePurchaseCTAData(experience, currentExperienceIndex, currentItemIndex, ea, section, productId, park, facilityInfo, availableTime, new HalfStackCTARowData(halfStackILLPurchaseAnother, text2, textAccessibility2), this.maParkAppConfiguration.isWDW(), flexSelectionNavigation, pamLLData, moduleTitle);
        OrionTipBoardScreenContent.TipBoardHalfStackProductCTA tipBoardHalfStackProductCTA7 = (OrionTipBoardScreenContent.TipBoardHalfStackProductCTA) content.getStates().get("BOOK_ANOTHER_AVAILABLE");
        if (tipBoardHalfStackProductCTA7 == null || (halfStackILLPurchaseAnother2 = tipBoardHalfStackProductCTA7.getAssetId()) == null) {
            halfStackILLPurchaseAnother2 = OrionDefaultPeptasiaAssetTypes.INSTANCE.getHalfStackILLPurchaseAnother();
        }
        OrionTipBoardScreenContent.TipBoardHalfStackProductCTA tipBoardHalfStackProductCTA8 = (OrionTipBoardScreenContent.TipBoardHalfStackProductCTA) content.getStates().get("BOOK_ANOTHER_AVAILABLE");
        if (tipBoardHalfStackProductCTA8 == null || (text3 = tipBoardHalfStackProductCTA8.getText()) == null) {
            text3 = "";
        }
        OrionTipBoardScreenContent.TipBoardHalfStackProductCTA tipBoardHalfStackProductCTA9 = (OrionTipBoardScreenContent.TipBoardHalfStackProductCTA) content.getStates().get("BOOK_ANOTHER_AVAILABLE");
        if (tipBoardHalfStackProductCTA9 == null || (textAccessibility3 = tipBoardHalfStackProductCTA9.getTextAccessibility()) == null) {
            textAccessibility3 = "";
        }
        HalfStackCTARowData halfStackCTARowData = new HalfStackCTARowData(halfStackILLPurchaseAnother2, text3, textAccessibility3);
        boolean zIsWDW = this.maParkAppConfiguration.isWDW();
        List modifiableOrders = ea.getModifiableOrders();
        if (modifiableOrders != null) {
            List<DomainOrder> list = modifiableOrders;
            int i = 10;
            listEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (DomainOrder domainOrder : list) {
                String orderId = domainOrder.getOrderId();
                String orderItemId = domainOrder.getOrderItemId();
                List modifiableGuestIds = domainOrder.getModifiableGuestIds();
                ModifyState modifyState = ModifyState.SINGLE_PASS;
                List jamModifiableGuests = domainOrder.getJamModifiableGuests();
                if (jamModifiableGuests != null) {
                    List list2 = jamModifiableGuests;
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, i));
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        JamModifiableGuests jamModifiableGuests2 = (JamModifiableGuests) it.next();
                        arrayList.add(new com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.JamModifiableGuests(jamModifiableGuests2.getFirstName(), jamModifiableGuests2.getLastName(), jamModifiableGuests2.getDisplayName(), jamModifiableGuests2.getGuestAvatars()));
                        it = it;
                        text4 = text4;
                        text5 = text5;
                    }
                    str3 = text4;
                    str4 = text5;
                } else {
                    str3 = text4;
                    str4 = text5;
                    arrayList = null;
                }
                listEmptyList.add(new OrderDetails(orderId, orderItemId, modifiableGuestIds, modifyState, arrayList, facilityInfo.getId()));
                individualLightningLanePurchaseCTAData2 = individualLightningLanePurchaseCTAData2;
                text4 = str3;
                text5 = str4;
                i = 10;
            }
            individualLightningLanePurchaseCTAData = individualLightningLanePurchaseCTAData2;
            str = text4;
            str2 = text5;
        } else {
            individualLightningLanePurchaseCTAData = individualLightningLanePurchaseCTAData2;
            str = text4;
            str2 = text5;
            listEmptyList = CollectionsKt.emptyList();
        }
        List list3 = listEmptyList;
        String string = TimeExtensionsKt.toLocalDate(this.time).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        orionHubExperienceModalNavigationHelper.openHalfStack(new OrionBookedExperienceModalNavData(new OrionBookedExperienceType.IndividualLightningLane(str, str2, isAvailable, zBooleanValue, zBooleanValue2, new IndividualLightningLaneModifyPlanCTAData(experience, currentExperienceIndex, currentItemIndex, ea, section, productId, park, facilityInfo, availableTime, halfStackCTARowData, zIsWDW, flexSelectionNavigation, list3, pamModifyPassData, string), individualLightningLaneDetailCTAData, individualLightningLanePurchaseCTAData)));
        OrionBookedExperienceAnalyticsHelper orionBookedExperienceAnalyticsHelper = this.orionBookedExperienceAnalyticsHelper;
        String name = experience.getName();
        String parkName = park.getParkName();
        LocalTime nextAvailableTime = ea.getNextAvailableTime();
        LocalTime localTime = nextAvailableTime == null ? availableTime : nextAvailableTime;
        OrionStandbyWait standbyWait = experience.getStandbyWait();
        orionBookedExperienceAnalyticsHelper.trackActionBookedEAExperienceCardClick(name, parkName, localTime, (standbyWait == null || (waitTime = standbyWait.getWaitTime()) == null) ? "" : waitTime, btnText, facilityInfo.getId(), isAvailable, ea, facilityInfo, park.getOnboardedGuests().size(), currentExperienceIndex, currentItemIndex, section);
    }

    /* JADX WARN: Code duplicated, block: B:55:0x0198  */
    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final OrionActionItemConfigurationModel configureEAActionView(@NotNull final OrionExpeditedAccess ea, @NotNull final OrionFacilityInfo facilityInfo, @NotNull final OrionTipBoardScreenContent screenContent, @NotNull final OrionParkUiModel park, final int currentItemIndex, int actionItemsCount, final int currentExperienceIndex, @NotNull final String section, int accessibilityCurrentItemIndex, @NotNull final OrionExperience experience, @Nullable final OrionExperiences.FlexSelectionNavigationState flexSelectionNavigation) {
        String map;
        String stateText;
        String stateText2;
        String stateText3;
        String nbspString;
        String str;
        String expeditedAccessAvailableAccessibilityText;
        String str2;
        final String str3;
        Object obj;
        String str4;
        String linkText;
        String stateText4;
        String stateText5;
        String stateText6;
        String stateText7;
        OrionTipBoardScreenContent.OfferButtonStateContent offerButtonStateContent;
        Intrinsics.checkNotNullParameter(ea, "ea");
        Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
        Intrinsics.checkNotNullParameter(screenContent, "screenContent");
        Intrinsics.checkNotNullParameter(park, "park");
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(experience, "experience");
        OrionTipBoardScreenContent.OrionEaOfferContent eaOffer = screenContent.getEaOffer();
        MAAssetType productIcon = eaOffer.getProductIcon();
        String productId = ea.getProductId();
        final LocalTime availableTime = ea.getAvailableTime();
        Object obj2 = (OrionTipBoardScreenContent.OfferButtonStateContent) eaOffer.getStates().get("AVAILABLE");
        OrionTipBoardScreenContent.OfferButtonStateContent offerButtonStateContent2 = (OrionTipBoardScreenContent.OfferButtonStateContent) eaOffer.getStates().get("UNAVAILABLE");
        final String title = eaOffer.getTitle();
        boolean preExistingPlan = ea.getPreExistingPlan();
        String str5 = "";
        if (screenContent.isBRCBrandingDisplayed()) {
            OrionFlexExperienceToBrcTitleMapper orionFlexExperienceToBrcTitleMapper = this.brcTitleMapper;
            OrionFlex flexProduct = experience.getFlexProduct();
            Map tipBoardBrcContent = screenContent.getTipBoardBrcContent();
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(tipBoardBrcContent.size()));
            for (Iterator it = tipBoardBrcContent.entrySet().iterator(); it.hasNext(); it = it) {
                Map.Entry entry = (Map.Entry) it.next();
                linkedHashMap.put(entry.getKey(), ((OrionTipBoardScreenContent.TipBoardBrcCommonContent) entry.getValue()).getTitle().getText());
            }
            map = orionFlexExperienceToBrcTitleMapper.map(flexProduct, linkedHashMap);
        } else {
            map = "";
        }
        if ((!ea.isAvailable() || productId == null || availableTime == null) && (ea.isAvailable() || !ea.getPreExistingPlan())) {
            if (ea.getDisplayEnrollmentStartTime() == null) {
                if (offerButtonStateContent2 != null && (stateText = offerButtonStateContent2.getStateText()) != null) {
                    str5 = stateText;
                }
                OrionTipBoardCardColorState orionTipBoardCardColorStateDetermineCardColorState = this.colorsHelper.determineCardColorState(false, ea.getPreExistingPlan());
                e.b bVar = new e.b(0, 1, (DefaultConstructorMarker) null);
                OrionTipBoardActionItemComposableDefaults orionTipBoardActionItemComposableDefaults = OrionTipBoardActionItemComposableDefaults.INSTANCE;
                int iW = bVar.w(orionTipBoardActionItemComposableDefaults.getHeavyFont14SpanStyle());
                try {
                    bVar.n(str5);
                    Unit unit = Unit.INSTANCE;
                    bVar.s(iW);
                    e eVarX = bVar.x();
                    String expeditedAccessUnavailableAccessibilityText = this.actionItemAccessibilityHelper.getExpeditedAccessUnavailableAccessibilityText(offerButtonStateContent2 != null ? offerButtonStateContent2.getAccessibility() : null, accessibilityCurrentItemIndex, actionItemsCount, title, str5);
                    MAAssetType.MAImageAsset peptasiaIconWithColor = this.customProductIconHelper.getPeptasiaIconWithColor(productIcon, orionTipBoardCardColorStateDetermineCardColorState.getProductIconColor());
                    return new OrionActionItemConfigurationModel(productIcon != null ? new OrionActionItemIconConfiguration(peptasiaIconWithColor, peptasiaIconWithColor) : null, title, (String) null, false, false, eVarX, orionTipBoardActionItemComposableDefaults.getNonBookedStateActionItemColorInformation(), false, (Boolean) null, expeditedAccessUnavailableAccessibilityText, (String) null, (Function0) null, 3356, (DefaultConstructorMarker) null);
                } catch (Throwable th) {
                    bVar.s(iW);
                    throw th;
                }
            }
            OrionTipBoardScreenContent.OfferButtonStateContent offerButtonStateContent3 = (OrionTipBoardScreenContent.OfferButtonStateContent) eaOffer.getStates().get("UNAVAILABLE_RESORT_GUEST");
            if (offerButtonStateContent3 != null && (stateText3 = offerButtonStateContent3.getStateText()) != null) {
                str5 = stateText3;
            }
            OrionTipBoardCardColorState orionTipBoardCardColorStateDetermineCardColorState2 = this.colorsHelper.determineCardColorState(false, ea.getPreExistingPlan());
            e.b bVar2 = new e.b(0, 1, (DefaultConstructorMarker) null);
            if (offerButtonStateContent3 != null && (stateText2 = offerButtonStateContent3.getStateText()) != null) {
                int iW2 = bVar2.w(OrionTipBoardActionItemComposableDefaults.INSTANCE.getRomanFont14SpanStyle());
                try {
                    bVar2.n(stateText2);
                    Unit unit2 = Unit.INSTANCE;
                    bVar2.s(iW2);
                } catch (Throwable th2) {
                    bVar2.s(iW2);
                    throw th2;
                }
            }
            String displayEnrollmentStartTime = ea.getDisplayEnrollmentStartTime();
            if (displayEnrollmentStartTime != null) {
                int iW3 = bVar2.w(OrionTipBoardActionItemComposableDefaults.INSTANCE.getBlackFont18SpanGrayColorStyle());
                try {
                    bVar2.n(OrionGlobalCtaAnalyticsHelper.EMPTY_SPACE);
                    bVar2.n(OrionStringExtensionsKt.toNbspString(displayEnrollmentStartTime));
                    Unit unit3 = Unit.INSTANCE;
                    bVar2.s(iW3);
                } catch (Throwable th3) {
                    bVar2.s(iW3);
                    throw th3;
                }
            }
            e eVarX2 = bVar2.x();
            OrionActionItemAccessibilityHelper orionActionItemAccessibilityHelper = this.actionItemAccessibilityHelper;
            String accessibility = offerButtonStateContent3 != null ? offerButtonStateContent3.getAccessibility() : null;
            String expeditedAccessUnavailableAccessibilityText2 = orionActionItemAccessibilityHelper.getExpeditedAccessUnavailableAccessibilityText(accessibility, accessibilityCurrentItemIndex, actionItemsCount, title, str5 + OrionGlobalCtaAnalyticsHelper.EMPTY_SPACE + ea.getDisplayEnrollmentStartTime());
            MAAssetType.MAImageAsset peptasiaIconWithColor2 = this.customProductIconHelper.getPeptasiaIconWithColor(productIcon, orionTipBoardCardColorStateDetermineCardColorState2.getProductIconColor());
            return new OrionActionItemConfigurationModel(productIcon != null ? new OrionActionItemIconConfiguration(peptasiaIconWithColor2, peptasiaIconWithColor2) : null, title, (String) null, false, false, eVarX2, OrionTipBoardActionItemComposableDefaults.INSTANCE.getNonBookedStateActionItemColorInformation(), false, (Boolean) null, expeditedAccessUnavailableAccessibilityText2, (String) null, (Function0) null, 3356, (DefaultConstructorMarker) null);
        }
        String displayNextAvailableTime = ea.getDisplayNextAvailableTime();
        if (displayNextAvailableTime == null || (nbspString = OrionStringExtensionsKt.toNbspString(displayNextAvailableTime)) == null) {
            nbspString = "";
        }
        String enhancedStateText = (!ea.getPreExistingPlan() || (offerButtonStateContent = (OrionTipBoardScreenContent.OfferButtonStateContent) screenContent.getEaOffer().getStates().get("BOOKED")) == null) ? null : offerButtonStateContent.getEnhancedStateText();
        OrionTipBoardScreenContent.OfferButtonStateContent offerButtonStateContent4 = ea.isAvailable() ? obj2 : (OrionTipBoardScreenContent.OfferButtonStateContent) eaOffer.getStates().get("UNAVAILABLE");
        if (ea.getPreExistingPlan()) {
            obj = eaOffer.getStates().get("BOOKED");
            expeditedAccessAvailableAccessibilityText = this.actionItemAccessibilityHelper.getExpeditedAccessBookedAccessibilityText(offerButtonStateContent4 != 0 ? offerButtonStateContent4.getAccessibility() : null, accessibilityCurrentItemIndex, actionItemsCount, title, enhancedStateText + OrionGlobalCtaAnalyticsHelper.EMPTY_SPACE + nbspString, null);
            str3 = nbspString;
            str2 = productId;
            str4 = null;
        } else {
            if (eaOffer.getStates().containsKey(ea.getStatusInfo().getStatus())) {
                obj2 = eaOffer.getStates().get(ea.getStatusInfo().getStatus());
            }
            OrionTipBoardScreenContent.OfferButtonStateContent offerButtonStateContent5 = (OrionTipBoardScreenContent.OfferButtonStateContent) obj2;
            if (offerButtonStateContent5 == null || (linkText = offerButtonStateContent5.getLinkText()) == null) {
                str = "";
            } else {
                String price = ea.getPrice();
                String strReplace$default = StringsKt.replace$default(linkText, "{copy}", price == null ? "" : price, false, 4, (Object) null);
                if (strReplace$default != null) {
                    str = strReplace$default;
                } else {
                    str = "";
                }
            }
            String str6 = nbspString;
            expeditedAccessAvailableAccessibilityText = this.actionItemAccessibilityHelper.getExpeditedAccessAvailableAccessibilityText(offerButtonStateContent4 != 0 ? offerButtonStateContent4.getAccessibility() : null, accessibilityCurrentItemIndex, actionItemsCount, title, str6, str);
            str2 = productId;
            str3 = str6;
            obj = obj2;
            str4 = str;
        }
        String str7 = expeditedAccessAvailableAccessibilityText;
        e.b bVar3 = new e.b(0, 1, (DefaultConstructorMarker) null);
        if (eaOffer.getStates().containsKey(ea.getStatusInfo().getStatus())) {
            if (ea.getStatusInfo().getAppendNextAvailableTime()) {
                OrionTipBoardScreenContent.OfferButtonStateContent offerButtonStateContent6 = (OrionTipBoardScreenContent.OfferButtonStateContent) obj;
                if (offerButtonStateContent6 != null && (stateText7 = offerButtonStateContent6.getStateText()) != null) {
                    int iW4 = bVar3.w(OrionTipBoardActionItemComposableDefaults.INSTANCE.getRomanFont14SpanStyle());
                    try {
                        bVar3.n(stateText7);
                        Unit unit4 = Unit.INSTANCE;
                        bVar3.s(iW4);
                    } catch (Throwable th4) {
                        bVar3.s(iW4);
                        throw th4;
                    }
                }
                int iW5 = bVar3.w(OrionTipBoardActionItemComposableDefaults.INSTANCE.getBlackFont18SpanStyle());
                try {
                    bVar3.n(OrionGlobalCtaAnalyticsHelper.EMPTY_SPACE);
                    bVar3.n(str3);
                    Unit unit5 = Unit.INSTANCE;
                    bVar3.s(iW5);
                } catch (Throwable th5) {
                    bVar3.s(iW5);
                    throw th5;
                }
            } else {
                OrionTipBoardScreenContent.OfferButtonStateContent offerButtonStateContent7 = (OrionTipBoardScreenContent.OfferButtonStateContent) obj;
                if (offerButtonStateContent7 != null && (stateText6 = offerButtonStateContent7.getStateText()) != null && stateText6.length() == 0) {
                    int iW6 = bVar3.w(OrionTipBoardActionItemComposableDefaults.INSTANCE.getBlackFont18SpanStyle());
                    try {
                        bVar3.n(str3);
                        Unit unit6 = Unit.INSTANCE;
                        bVar3.s(iW6);
                    } catch (Throwable th6) {
                        bVar3.s(iW6);
                        throw th6;
                    }
                } else if (offerButtonStateContent7 != null && (stateText5 = offerButtonStateContent7.getStateText()) != null) {
                    int iW7 = bVar3.w(OrionTipBoardActionItemComposableDefaults.INSTANCE.getRomanFont14SpanStyle());
                    try {
                        bVar3.n(stateText5);
                        Unit unit7 = Unit.INSTANCE;
                        bVar3.s(iW7);
                    } catch (Throwable th7) {
                        bVar3.s(iW7);
                        throw th7;
                    }
                }
            }
        } else if (ea.getPreExistingPlan()) {
            if (enhancedStateText != null) {
                int iW8 = bVar3.w(OrionTipBoardActionItemComposableDefaults.INSTANCE.getRomanFont14SpanStyle());
                try {
                    bVar3.n(enhancedStateText);
                    Unit unit8 = Unit.INSTANCE;
                    bVar3.s(iW8);
                } catch (Throwable th8) {
                    bVar3.s(iW8);
                    throw th8;
                }
            }
            int iW9 = bVar3.w(OrionTipBoardActionItemComposableDefaults.INSTANCE.getBlackFont18SpanStyle());
            try {
                bVar3.n((String) r14);
                bVar3.n(str3);
                Unit unit9 = Unit.INSTANCE;
                bVar3.s(iW9);
            } catch (Throwable th9) {
                bVar3.s(iW9);
                throw th9;
            }
        } else {
            OrionTipBoardScreenContent.OfferButtonStateContent offerButtonStateContent8 = (OrionTipBoardScreenContent.OfferButtonStateContent) obj;
            if (offerButtonStateContent8 != null && (stateText4 = offerButtonStateContent8.getStateText()) != null) {
                int iW10 = bVar3.w(OrionTipBoardActionItemComposableDefaults.INSTANCE.getRomanFont14SpanStyle());
                try {
                    bVar3.n(stateText4);
                    Unit unit10 = Unit.INSTANCE;
                    bVar3.s(iW10);
                } catch (Throwable th10) {
                    bVar3.s(iW10);
                    throw th10;
                }
            }
            int iW11 = bVar3.w(OrionTipBoardActionItemComposableDefaults.INSTANCE.getBlackFont18SpanStyle());
            try {
                bVar3.n((String) r14);
                bVar3.n(str3);
                Unit unit11 = Unit.INSTANCE;
                bVar3.s(iW11);
            } catch (Throwable th11) {
                bVar3.s(iW11);
                throw th11;
            }
        }
        e eVarX3 = bVar3.x();
        OrionTipBoardCardColorState orionTipBoardCardColorStateDetermineCardColorState3 = this.colorsHelper.determineCardColorState(true, ea.getPreExistingPlan());
        OrionExperienceActionItemColorInformation bookedStateActionItemColorInformation = ea.getPreExistingPlan() ? OrionTipBoardActionItemComposableDefaults.INSTANCE.getBookedStateActionItemColorInformation() : OrionTipBoardActionItemComposableDefaults.INSTANCE.getNonBookedStateActionItemColorInformation();
        OrionActionItemIconConfiguration orionActionItemIconConfiguration = productIcon != null ? new OrionActionItemIconConfiguration(productIcon, this.customProductIconHelper.getPeptasiaIconWithColor(productIcon, OrionTipBoardCardColorsHelperKt.getProductIconTappedColor(orionTipBoardCardColorStateDetermineCardColorState3))) : null;
        final String str8 = map;
        final String str9 = str2;
        return new OrionActionItemConfigurationModel(orionActionItemIconConfiguration, title, str4, preExistingPlan, !(enhancedStateText == null || enhancedStateText.length() == 0), eVarX3, bookedStateActionItemColorInformation, true, (Boolean) null, str7, (String) null, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.experiences.helper.a
            public final Object invoke() {
                return OrionExperienceToComposeUIModelEAActionViewHelper.configureEAActionView$lambda$3(this.a, facilityInfo, str9, park, ea, experience, str3, availableTime, screenContent, currentExperienceIndex, currentItemIndex, section, title, flexSelectionNavigation, str8);
            }
        }, 1280, (DefaultConstructorMarker) null);
    }
}
