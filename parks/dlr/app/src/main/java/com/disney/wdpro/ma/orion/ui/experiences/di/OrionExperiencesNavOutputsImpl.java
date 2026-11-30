package com.disney.wdpro.ma.orion.ui.experiences.di;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.aligator.d;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.domain.repositories.planning.flowtype.PamFlowTypeRepository;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.DomainLightningLaneBundleDisplay;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionExpeditedAccess;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionExperiencesKt;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionFlex;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionParkUiModel;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionStandbyWait;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionVirtualQueue;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionVirtualQueueGroupingIdentifierType;
import com.disney.wdpro.ma.orion.hub.OrionHubTabType;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.FlexBookingCTAData;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.FlexBookingDetailCTAData;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.FlexCancelCTAData;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.FlexModifyPlanCTAData;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.IndividualLightningLaneDetailCTAData;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.IndividualLightningLanePurchaseCTAData;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.VirtualQueueDetailCTAData;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.VirtualQueueJoinAnotherCTAData;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.VirtualQueueLeaveQueueCTAData;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.VirtualQueueRedeemCTAData;
import com.disney.wdpro.ma.orion.ui.booking.flex.OrionFlexBookingFlowActivity;
import com.disney.wdpro.ma.orion.ui.booking.flex.OrionFlexBookingFlowConfig;
import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionExternalDeepLinkFactory;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionInternalDeepLinks;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionPamDeepLinkFactory;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionVQDeepLinkConfig;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionVQDeepLinkFactory;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.experiences.OrionStandbyTypeResolver;
import com.disney.wdpro.ma.orion.ui.experiences.OrionTipBoardRefreshValidator;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.OrionExperienceAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.OrionExperienceProductStringHelper;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.OrionFlexModsFlowActivity;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.OrionFlexModsFlowConfig;
import com.disney.wdpro.ma.orion.ui.experiences.navigation.NavigateToExperienceDetailsData;
import com.disney.wdpro.ma.orion.ui.experiences.navigation.NavigateToGeniePurchaseData;
import com.disney.wdpro.ma.orion.ui.experiences.navigation.NavigateToStandByDetailsData;
import com.disney.wdpro.ma.orion.ui.experiences.navigation.OrionExperiencesNavOutputs;
import com.disney.wdpro.ma.orion.ui.pam.OrionFlutterActivityConfig;
import com.disney.wdpro.ma.orion.ui.pam.activities.OrionFlutterPamExperiencesSelectionActivity;
import com.disney.wdpro.ma.orion.ui.pam.activities.OrionFlutterPamModifyBundleExperienceActivity;
import com.disney.wdpro.ma.orion.ui.pam.activities.OrionFlutterPamModifySinglePassActivity;
import com.disney.wdpro.ma.orion.ui.pam.activities.OrionFlutterPamPurchaseAllActivity;
import com.disney.wdpro.ma.orion.ui.pam.half_stack.config.PamHalfStackData;
import com.disney.wdpro.ma.orion.ui.pam.jam.OrionPamJamPurchaseActivity;
import com.disney.wdpro.ma.orion.ui.pam.jam.config.OrionPamJamPurchaseNavData;
import com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.OrionGeniePlusV2PurchaseFlowActivity;
import com.disney.wdpro.ma.orion.ui.purchase.individual.OrionIndividualPurchaseFlowActivity;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.PamPurchasedEntitlementModalActivity;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.LightningLaneBundleData;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.LightningLaneBundleDisplay;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.ModifyState;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.OrderDetails;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.PamPurchasedEntitlementBookingGroupDomain;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.PamPurchasedEntitlementModalNavData;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.PamPurchasedEntitlementType;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.PurchasedBundleBannerData;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0086\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0001\u0018\u00002\u00020\u0001Bi\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0014\u001a\u00020\u0012\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ=\u0010&\u001a\u00020\u001d2\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 2\b\u0010#\u001a\u0004\u0018\u00010!2\b\u0010$\u001a\u0004\u0018\u00010!2\b\u0010%\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020(H\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020+H\u0016¢\u0006\u0004\b,\u0010-J\u0017\u0010/\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020.H\u0016¢\u0006\u0004\b/\u00100J\u0017\u00103\u001a\u00020\u001d2\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\b3\u00104J\u0017\u00106\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u000205H\u0016¢\u0006\u0004\b6\u00107J\u0017\u00109\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u000208H\u0016¢\u0006\u0004\b9\u0010:J\u0017\u0010<\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020;H\u0016¢\u0006\u0004\b<\u0010=J\u0017\u0010?\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020>H\u0016¢\u0006\u0004\b?\u0010@J\u0017\u0010B\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020AH\u0016¢\u0006\u0004\bB\u0010CJ\u0017\u0010E\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020DH\u0016¢\u0006\u0004\bE\u0010FJ\u0017\u0010H\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020GH\u0016¢\u0006\u0004\bH\u0010IJ\u0017\u0010K\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020JH\u0016¢\u0006\u0004\bK\u0010LJ\u0017\u0010M\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020+H\u0016¢\u0006\u0004\bM\u0010-J\u0017\u0010N\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020.H\u0016¢\u0006\u0004\bN\u00100J\u0017\u0010P\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020OH\u0016¢\u0006\u0004\bP\u0010QJ\u0017\u0010S\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020RH\u0016¢\u0006\u0004\bS\u0010TJ\u001f\u0010W\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020U2\u0006\u0010V\u001a\u000208H\u0016¢\u0006\u0004\bW\u0010XJ\u0017\u0010Z\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020YH\u0016¢\u0006\u0004\bZ\u0010[J\u0017\u0010]\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\\H\u0016¢\u0006\u0004\b]\u0010^J\u0017\u0010`\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020_H\u0016¢\u0006\u0004\b`\u0010aJ\u0017\u0010b\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\\H\u0016¢\u0006\u0004\bb\u0010^J%\u0010g\u001a\u00020\u001d2\f\u0010d\u001a\b\u0012\u0004\u0012\u00020c0 2\u0006\u0010f\u001a\u00020eH\u0016¢\u0006\u0004\bg\u0010hJ\u000f\u0010i\u001a\u00020\u001dH\u0016¢\u0006\u0004\bi\u0010jJ\u000f\u0010k\u001a\u00020\u001dH\u0016¢\u0006\u0004\bk\u0010jJ\u000f\u0010l\u001a\u00020\u001dH\u0016¢\u0006\u0004\bl\u0010jR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010mR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010nR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010oR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010pR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010qR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010sR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010tR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010uR\u0014\u0010\u0014\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010uR\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010vR\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010w¨\u0006x"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/di/OrionExperiencesNavOutputsImpl;", "Lcom/disney/wdpro/ma/orion/ui/experiences/navigation/OrionExperiencesNavOutputs;", "Lcom/disney/wdpro/commons/x;", "time", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "screenNavigationHelper", "Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/OrionExperienceAnalyticsHelper;", "analyticsHelper", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory;", "deepLinkFactory", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionPamDeepLinkFactory;", "pamDeepLinkFactory", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionVQDeepLinkFactory;", "vqDeepLinkFactory", "Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/OrionExperienceProductStringHelper;", "productStringHelper", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks;", "internalDeepLinks", "orionInternalDeepLinks", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/flowtype/PamFlowTypeRepository;", "pamFlowTypeRepository", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionTipBoardRefreshValidator;", "refreshValidator", "<init>", "(Lcom/disney/wdpro/commons/x;Landroid/content/Context;Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/OrionExperienceAnalyticsHelper;Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory;Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionPamDeepLinkFactory;Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionVQDeepLinkFactory;Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/OrionExperienceProductStringHelper;Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks;Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks;Lcom/disney/wdpro/ma/orion/domain/repositories/planning/flowtype/PamFlowTypeRepository;Lcom/disney/wdpro/ma/orion/ui/experiences/OrionTipBoardRefreshValidator;)V", "Lcom/disney/wdpro/ma/orion/ui/experiences/navigation/NavigateToGeniePurchaseData;", "data", "", "navigateToGeniePurchase", "(Lcom/disney/wdpro/ma/orion/ui/experiences/navigation/NavigateToGeniePurchaseData;)V", "", "", OrionDeepLinkConstants.ONBOARDED_GUEST_ID_KEY, OrionDeepLinkConstants.DATE_TO_SELECT_KEY, "parkId", OrionDeepLinkConstants.EXPERIENCE_ID_KEY, "navigateToPamPurchaseAll", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/disney/wdpro/ma/orion/ui/experiences/navigation/NavigateToExperienceDetailsData;", "navigateToExperienceDetails", "(Lcom/disney/wdpro/ma/orion/ui/experiences/navigation/NavigateToExperienceDetailsData;)V", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/FlexBookingDetailCTAData;", "navigateToFlexExperienceDetails", "(Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/FlexBookingDetailCTAData;)V", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/IndividualLightningLaneDetailCTAData;", "navigateToILLExperienceDetails", "(Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/IndividualLightningLaneDetailCTAData;)V", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionVirtualQueue;", "vq", "navigateToVirtualQueue", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionVirtualQueue;)V", "Lcom/disney/wdpro/ma/orion/ui/experiences/navigation/NavigateToStandByDetailsData;", "navigateToStandByDetails", "(Lcom/disney/wdpro/ma/orion/ui/experiences/navigation/NavigateToStandByDetailsData;)V", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/IndividualLightningLanePurchaseCTAData;", "navigateToILLPurchaseFlow", "(Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/IndividualLightningLanePurchaseCTAData;)V", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/FlexBookingCTAData;", "navigateToFlexBookingFlow", "(Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/FlexBookingCTAData;)V", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/FlexModifyPlanCTAData;", "navigateToFlexModFlow", "(Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/FlexModifyPlanCTAData;)V", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/FlexCancelCTAData;", "navigateToFlexCancelFlow", "(Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/FlexCancelCTAData;)V", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/VirtualQueueDetailCTAData;", "navigateToVQDetailFlow", "(Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/VirtualQueueDetailCTAData;)V", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/VirtualQueueLeaveQueueCTAData;", "navigateToVQLeaveFlow", "(Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/VirtualQueueLeaveQueueCTAData;)V", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/VirtualQueueRedeemCTAData;", "navigateToVQRedeemFlow", "(Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/VirtualQueueRedeemCTAData;)V", "navigateToFlexRedeemFlow", "navigateToIllRedeemFlow", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/VirtualQueueJoinAnotherCTAData;", "navigateToVQJoinAnotherFlow", "(Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/VirtualQueueJoinAnotherCTAData;)V", "Lcom/disney/wdpro/ma/orion/ui/pam/half_stack/config/PamHalfStackData;", "showHalfStackPam", "(Lcom/disney/wdpro/ma/orion/ui/pam/half_stack/config/PamHalfStackData;)V", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam$PurchasePass;", "analyticsData", "navigateToPamPurchaseSinglePassFlow", "(Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam$PurchasePass;Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/IndividualLightningLanePurchaseCTAData;)V", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam$RollingExperienceSelection;", "navigateToPamExperiencesSelection", "(Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam$RollingExperienceSelection;)V", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam$ModifySinglePass;", "navigateToPamModifyPassFlow", "(Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam$ModifySinglePass;)V", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam$ModifyBundleExperience;", "navigateToModifyBundleExperience", "(Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam$ModifyBundleExperience;)V", "navigateToModifySinglePass", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/OrderDetails;", "modifiableOrders", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/ModifyState;", "modifyState", "navigateToJamPurchase", "(Ljava/util/List;Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/ModifyState;)V", "navigateToHub", "()V", "navigateToPamPurchasePricing", "navigateToMyPlans", "Lcom/disney/wdpro/commons/x;", "Landroid/content/Context;", "Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/OrionExperienceAnalyticsHelper;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionPamDeepLinkFactory;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionVQDeepLinkFactory;", "Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/OrionExperienceProductStringHelper;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks;", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/flowtype/PamFlowTypeRepository;", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionTipBoardRefreshValidator;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionExperiencesNavOutputsImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionExperiencesNavOutputsImpl.kt\ncom/disney/wdpro/ma/orion/ui/experiences/di/OrionExperiencesNavOutputsImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,705:1\n1#2:706\n1563#3:707\n1634#3,3:708\n*S KotlinDebug\n*F\n+ 1 OrionExperiencesNavOutputsImpl.kt\ncom/disney/wdpro/ma/orion/ui/experiences/di/OrionExperiencesNavOutputsImpl\n*L\n506#1:707\n506#1:708,3\n*E\n"})
public final class OrionExperiencesNavOutputsImpl implements OrionExperiencesNavOutputs {
    public static final int $stable = 8;

    @NotNull
    private final OrionExperienceAnalyticsHelper analyticsHelper;

    @NotNull
    private final Context context;

    @NotNull
    private final OrionExternalDeepLinkFactory deepLinkFactory;

    @NotNull
    private final OrionInternalDeepLinks internalDeepLinks;

    @NotNull
    private final OrionInternalDeepLinks orionInternalDeepLinks;

    @NotNull
    private final OrionPamDeepLinkFactory pamDeepLinkFactory;

    @NotNull
    private final PamFlowTypeRepository pamFlowTypeRepository;

    @NotNull
    private final OrionExperienceProductStringHelper productStringHelper;

    @NotNull
    private final OrionTipBoardRefreshValidator refreshValidator;

    @NotNull
    private final ScreenNavigationHelper screenNavigationHelper;

    @NotNull
    private final x time;

    @NotNull
    private final OrionVQDeepLinkFactory vqDeepLinkFactory;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OrionVirtualQueueGroupingIdentifierType.values().length];
            try {
                iArr[OrionVirtualQueueGroupingIdentifierType.SINGLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OrionVirtualQueueGroupingIdentifierType.OTHER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OrionVirtualQueueGroupingIdentifierType.MULTIPLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[OrionVirtualQueueGroupingIdentifierType.HUB.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public OrionExperiencesNavOutputsImpl(@NotNull x xVar, @NotNull Context context, @NotNull ScreenNavigationHelper screenNavigationHelper, @NotNull OrionExperienceAnalyticsHelper orionExperienceAnalyticsHelper, @NotNull OrionExternalDeepLinkFactory orionExternalDeepLinkFactory, @NotNull OrionPamDeepLinkFactory orionPamDeepLinkFactory, @NotNull OrionVQDeepLinkFactory orionVQDeepLinkFactory, @NotNull OrionExperienceProductStringHelper orionExperienceProductStringHelper, @NotNull OrionInternalDeepLinks orionInternalDeepLinks, @NotNull OrionInternalDeepLinks orionInternalDeepLinks2, @NotNull PamFlowTypeRepository pamFlowTypeRepository, @NotNull OrionTipBoardRefreshValidator orionTipBoardRefreshValidator) {
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(screenNavigationHelper, "screenNavigationHelper");
        Intrinsics.checkNotNullParameter(orionExperienceAnalyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(orionExternalDeepLinkFactory, "deepLinkFactory");
        Intrinsics.checkNotNullParameter(orionPamDeepLinkFactory, "pamDeepLinkFactory");
        Intrinsics.checkNotNullParameter(orionVQDeepLinkFactory, "vqDeepLinkFactory");
        Intrinsics.checkNotNullParameter(orionExperienceProductStringHelper, "productStringHelper");
        Intrinsics.checkNotNullParameter(orionInternalDeepLinks, "internalDeepLinks");
        Intrinsics.checkNotNullParameter(orionInternalDeepLinks2, "orionInternalDeepLinks");
        Intrinsics.checkNotNullParameter(pamFlowTypeRepository, "pamFlowTypeRepository");
        Intrinsics.checkNotNullParameter(orionTipBoardRefreshValidator, "refreshValidator");
        this.time = xVar;
        this.context = context;
        this.screenNavigationHelper = screenNavigationHelper;
        this.analyticsHelper = orionExperienceAnalyticsHelper;
        this.deepLinkFactory = orionExternalDeepLinkFactory;
        this.pamDeepLinkFactory = orionPamDeepLinkFactory;
        this.vqDeepLinkFactory = orionVQDeepLinkFactory;
        this.productStringHelper = orionExperienceProductStringHelper;
        this.internalDeepLinks = orionInternalDeepLinks;
        this.orionInternalDeepLinks = orionInternalDeepLinks2;
        this.pamFlowTypeRepository = pamFlowTypeRepository;
        this.refreshValidator = orionTipBoardRefreshValidator;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.ma.orion.ui.experiences.navigation.OrionExperiencesNavOutputs
    public void navigateToExperienceDetails(@NotNull NavigateToExperienceDetailsData data) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(data, "data");
        this.analyticsHelper.trackActionExperienceClicked(data.getExperience(), true, OrionExperiencesKt.isBooked(data.getExperience()), data.getCurrentExperienceIndex(), data.getSection(), data.getPark().getOnboardedGuests().size(), data.getFacilityInfo(), data.getModuleTitle());
        this.refreshValidator.prepareForceRefresh();
        c navigator = this.screenNavigationHelper.getNavigator();
        if (navigator != null) {
            navigator.o(this.deepLinkFactory.getNavigationEntry(new OrionExternalDeepLinkFactory.OrionDeepLinkConfig.FinderDetails(data.getFacilityInfo())));
        }
    }

    @Override // com.disney.wdpro.ma.orion.ui.experiences.navigation.OrionExperiencesNavOutputs
    public void navigateToFlexBookingFlow(@NotNull FlexBookingCTAData data) {
        Activity activityH;
        IntentNavigationEntry.b bVarW;
        IntentNavigationEntry.b bVarW2;
        IntentNavigationEntry.b bVarWithAnimations;
        IntentNavigationEntry.b bVarV;
        Intrinsics.checkNotNullParameter(data, "data");
        if (Intrinsics.areEqual(data.getFlex().getAvailable(), Boolean.TRUE)) {
            LocalTime nextAvailableTime = data.getFlex().getNextAvailableTime();
            if (nextAvailableTime != null) {
                OrionExperienceAnalyticsHelper orionExperienceAnalyticsHelper = this.analyticsHelper;
                String experienceName = data.getExperienceName();
                String parkName = data.getPark().getParkName();
                LocalDate localDate = TimeExtensionsKt.toLocalDate(this.time);
                LocalDateTime localDateTimeOf = LocalDateTime.of(TimeExtensionsKt.toLocalDate(this.time), nextAvailableTime);
                Boolean preexistingPlan = data.getFlex().getPreexistingPlan();
                boolean zBooleanValue = preexistingPlan != null ? preexistingPlan.booleanValue() : false;
                OrionFlex flex = data.getFlex();
                int size = data.getPark().getOnboardedGuests().size();
                int currentItemIndex = data.getCurrentItemIndex();
                int currentExperienceIndex = data.getCurrentExperienceIndex();
                String section = data.getSection();
                OrionFacilityInfo facilityInfo = data.getFacilityInfo();
                String flexProductString$default = OrionExperienceProductStringHelper.getFlexProductString$default(this.productStringHelper, data.getFlex(), data.getFacilityInfo(), Integer.valueOf(data.getPark().getOnboardedGuests().size()), null, 8, null);
                if (flexProductString$default == null) {
                    flexProductString$default = "";
                }
                String str = flexProductString$default;
                String strValueOf = String.valueOf(this.productStringHelper.getFlexEvents(data.getFlex()));
                String displayNextAvailableTime = data.getFlex().getDisplayNextAvailableTime();
                orionExperienceAnalyticsHelper.trackActionGenieTileCtaClicked(facilityInfo, experienceName, parkName, localDate, localDateTimeOf, zBooleanValue, flex, size, currentExperienceIndex, currentItemIndex, section, str, strValueOf, !(displayNextAvailableTime == null || displayNextAvailableTime.length() == 0), data.getModuleTitle());
            }
            String string = this.internalDeepLinks.getString(new OrionInternalDeepLinks.Links.MyGenieDay(OrionInternalDeepLinks.Links.MyGenieDay.TAB_DAY, false, 2, null));
            String string2 = this.internalDeepLinks.getString(new OrionInternalDeepLinks.Links.MyGenieDay(OrionInternalDeepLinks.Links.MyGenieDay.TAB_TIP, false, 2, null));
            c navigator = this.screenNavigationHelper.getNavigator();
            if (navigator == null || (activityH = navigator.h()) == null) {
                return;
            }
            Intent intentCreateIntent = OrionFlexBookingFlowActivity.INSTANCE.createIntent(activityH, new OrionFlexBookingFlowConfig(data.getFacilityInfo(), data.getAvailableTime(), false, data.getPark().getOnboardedGuests(), string, true, string2));
            this.refreshValidator.prepareForceRefresh();
            c navigator2 = this.screenNavigationHelper.getNavigator();
            if (navigator2 == null || (bVarW = navigator2.w(intentCreateIntent)) == null || (bVarW2 = bVarW.w(d.STACK)) == null || (bVarWithAnimations = bVarW2.withAnimations(new com.disney.wdpro.support.anim.d())) == null || (bVarV = bVarWithAnimations.v(10001)) == null) {
                return;
            }
            bVarV.navigate();
        }
    }

    @Override // com.disney.wdpro.ma.orion.ui.experiences.navigation.OrionExperiencesNavOutputs
    public void navigateToFlexCancelFlow(@NotNull FlexCancelCTAData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        String string = this.internalDeepLinks.getString(new OrionInternalDeepLinks.Links.Cancel(data.getEntitlementId()));
        this.refreshValidator.prepareForceRefresh();
        c navigator = this.screenNavigationHelper.getNavigator();
        if (navigator != null) {
            navigator.o(new DeepLinkNavigationEntry.b(string).k());
        }
    }

    @Override // com.disney.wdpro.ma.orion.ui.experiences.navigation.OrionExperiencesNavOutputs
    public void navigateToFlexExperienceDetails(@NotNull FlexBookingDetailCTAData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.refreshValidator.prepareForceRefresh();
        c navigator = this.screenNavigationHelper.getNavigator();
        if (navigator != null) {
            navigator.o(this.deepLinkFactory.getNavigationEntry(new OrionExternalDeepLinkFactory.OrionDeepLinkConfig.FinderDetailsWithEntitlement(data.getFacilityInfo(), data.getContext(), data.getEntitlementId())));
        }
    }

    @Override // com.disney.wdpro.ma.orion.ui.experiences.navigation.OrionExperiencesNavOutputs
    public void navigateToFlexModFlow(@NotNull FlexModifyPlanCTAData data) {
        IntentNavigationEntry.b bVarW;
        IntentNavigationEntry.b bVarW2;
        IntentNavigationEntry.b bVarWithAnimations;
        IntentNavigationEntry.b bVarV;
        Intrinsics.checkNotNullParameter(data, "data");
        Intent intentCreateIntent = OrionFlexModsFlowActivity.INSTANCE.createIntent(this.context, new OrionFlexModsFlowConfig(data.getOriginalPlanId(), CollectionsKt.emptyList(), data.getFacilityInfo(), data.getPark().getOnboardedGuests(), this.internalDeepLinks.getString(new OrionInternalDeepLinks.Links.MyGenieDay(OrionInternalDeepLinks.Links.MyGenieDay.TAB_TIP, false, 2, null)), data.getShowCloseIcon(), null, data.getFlex(), 64, null));
        this.refreshValidator.prepareForceRefresh();
        c navigator = this.screenNavigationHelper.getNavigator();
        if (navigator == null || (bVarW = navigator.w(intentCreateIntent)) == null || (bVarW2 = bVarW.w(d.STACK)) == null || (bVarWithAnimations = bVarW2.withAnimations(new com.disney.wdpro.support.anim.d())) == null || (bVarV = bVarWithAnimations.v(20001)) == null) {
            return;
        }
        bVarV.navigate();
    }

    @Override // com.disney.wdpro.ma.orion.ui.experiences.navigation.OrionExperiencesNavOutputs
    public void navigateToFlexRedeemFlow(@NotNull FlexBookingDetailCTAData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        String string = this.internalDeepLinks.getString(new OrionInternalDeepLinks.Links.ModRedeem(data.getEntitlementId()));
        this.refreshValidator.prepareForceRefresh();
        c navigator = this.screenNavigationHelper.getNavigator();
        if (navigator != null) {
            navigator.o(new DeepLinkNavigationEntry.b(string).k());
        }
    }

    @Override // com.disney.wdpro.ma.orion.ui.experiences.navigation.OrionExperiencesNavOutputs
    public void navigateToGeniePurchase(@NotNull NavigateToGeniePurchaseData data) {
        IntentNavigationEntry.b bVarW;
        IntentNavigationEntry.b bVarW2;
        IntentNavigationEntry.b bVarWithAnimations;
        Intrinsics.checkNotNullParameter(data, "data");
        Intent intentCreateIntent = OrionGeniePlusV2PurchaseFlowActivity.INSTANCE.createIntent(this.context, new OrionGeniePlusV2PurchaseFlowActivity.OrionGeniePlusV2PurchaseFlowConfig(data.getOnboardedIds(), data.getHasSeenIntro(), data.getShowCloseIcon(), null, data.getCompletionDeepLink(), false, data.getFlexFlowConfig(), false, 168, null));
        this.refreshValidator.prepareForceRefresh();
        c navigator = this.screenNavigationHelper.getNavigator();
        if (navigator == null || (bVarW = navigator.w(intentCreateIntent)) == null || (bVarW2 = bVarW.w(d.STACK)) == null || (bVarWithAnimations = bVarW2.withAnimations(new com.disney.wdpro.support.anim.d())) == null) {
            return;
        }
        bVarWithAnimations.navigate();
    }

    @Override // com.disney.wdpro.ma.orion.ui.experiences.navigation.OrionExperiencesNavOutputs
    public void navigateToHub() {
        this.refreshValidator.prepareForceRefresh();
        c navigator = this.screenNavigationHelper.getNavigator();
        if (navigator != null) {
            navigator.o(this.pamDeepLinkFactory.getNavigationEntry(OrionInternalDeepLinks.Links.Pam.Hub.INSTANCE));
        }
    }

    @Override // com.disney.wdpro.ma.orion.ui.experiences.navigation.OrionExperiencesNavOutputs
    public void navigateToILLExperienceDetails(@NotNull IndividualLightningLaneDetailCTAData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.refreshValidator.prepareForceRefresh();
        c navigator = this.screenNavigationHelper.getNavigator();
        if (navigator != null) {
            navigator.o(this.deepLinkFactory.getNavigationEntry(new OrionExternalDeepLinkFactory.OrionDeepLinkConfig.FinderDetailsWithEntitlement(data.getFacilityInfo(), data.getContext(), data.getEntitlementId())));
        }
    }

    @Override // com.disney.wdpro.ma.orion.ui.experiences.navigation.OrionExperiencesNavOutputs
    public void navigateToILLPurchaseFlow(@NotNull IndividualLightningLanePurchaseCTAData data) {
        Activity activityH;
        IntentNavigationEntry.b bVarW;
        IntentNavigationEntry.b bVarW2;
        IntentNavigationEntry.b bVarWithAnimations;
        Intrinsics.checkNotNullParameter(data, "data");
        OrionExperienceAnalyticsHelper orionExperienceAnalyticsHelper = this.analyticsHelper;
        String productId = data.getEa().getProductId();
        String str = productId == null ? "" : productId;
        String name = data.getExperience().getName();
        String parkName = data.getPark().getParkName();
        LocalTime availableTime = data.getAvailableTime();
        OrionExpeditedAccess ea = data.getEa();
        int size = data.getPark().getOnboardedGuests().size();
        String price = data.getEa().getPrice();
        if (price == null) {
            price = "0";
        }
        String str2 = price;
        int currentExperienceIndex = data.getCurrentExperienceIndex();
        int currentItemIndex = data.getCurrentItemIndex();
        String section = data.getSection();
        String expeditedAccessProductString = this.productStringHelper.getExpeditedAccessProductString(data.getEa(), data.getFacilityInfo(), data.getPark().getOnboardedGuests().size());
        orionExperienceAnalyticsHelper.trackActionEAPurchasePressed(data.getFacilityInfo(), str, name, parkName, availableTime, ea, size, str2, currentExperienceIndex, currentItemIndex, section, expeditedAccessProductString == null ? "" : expeditedAccessProductString, String.valueOf(this.productStringHelper.getExpeditedAccessEvents(data.getEa())), data.getModuleTitle());
        String string = this.internalDeepLinks.getString(new OrionInternalDeepLinks.Links.MyGenieDay(OrionInternalDeepLinks.Links.MyGenieDay.TAB_DAY, false, 2, null));
        c navigator = this.screenNavigationHelper.getNavigator();
        if (navigator == null || (activityH = navigator.h()) == null) {
            return;
        }
        Intent intentCreateIntent = OrionIndividualPurchaseFlowActivity.INSTANCE.createIntent(activityH, new OrionIndividualPurchaseFlowActivity.OrionSelectionConfig(data.getFacilityInfo(), data.getProductId(), data.getAvailableTime(), data.getPark().getOnboardedGuests(), string, true, false));
        this.refreshValidator.prepareForceRefresh();
        c navigator2 = this.screenNavigationHelper.getNavigator();
        if (navigator2 == null || (bVarW = navigator2.w(intentCreateIntent)) == null || (bVarW2 = bVarW.w(d.STACK)) == null || (bVarWithAnimations = bVarW2.withAnimations(new com.disney.wdpro.support.anim.d())) == null) {
            return;
        }
        bVarWithAnimations.navigate();
    }

    @Override // com.disney.wdpro.ma.orion.ui.experiences.navigation.OrionExperiencesNavOutputs
    public void navigateToIllRedeemFlow(@NotNull IndividualLightningLaneDetailCTAData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        String string = this.internalDeepLinks.getString(new OrionInternalDeepLinks.Links.ModRedeem(data.getEntitlementId()));
        this.refreshValidator.prepareForceRefresh();
        c navigator = this.screenNavigationHelper.getNavigator();
        if (navigator != null) {
            navigator.o(new DeepLinkNavigationEntry.b(string).k());
        }
    }

    @Override // com.disney.wdpro.ma.orion.ui.experiences.navigation.OrionExperiencesNavOutputs
    public void navigateToJamPurchase(@NotNull List<OrderDetails> modifiableOrders, @NotNull ModifyState modifyState) {
        Intrinsics.checkNotNullParameter(modifiableOrders, "modifiableOrders");
        Intrinsics.checkNotNullParameter(modifyState, "modifyState");
        IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(OrionPamJamPurchaseActivity.INSTANCE.createNavigationEntry(this.context, new OrionPamJamPurchaseNavData(modifyState, modifiableOrders))).w(d.STACK).withAnimations(new com.disney.wdpro.support.anim.c()).m();
        this.refreshValidator.prepareForceRefresh();
        c navigator = this.screenNavigationHelper.getNavigator();
        if (navigator != null) {
            navigator.o(intentNavigationEntryM);
        }
    }

    @Override // com.disney.wdpro.ma.orion.ui.experiences.navigation.OrionExperiencesNavOutputs
    public void navigateToModifyBundleExperience(@NotNull OrionInternalDeepLinks.Links.Pam.ModifyBundleExperience data) {
        IntentNavigationEntry.b bVarW;
        IntentNavigationEntry.b bVarW2;
        IntentNavigationEntry.b bVarWithAnimations;
        Intrinsics.checkNotNullParameter(data, "data");
        String string = this.orionInternalDeepLinks.getString(data);
        this.pamFlowTypeRepository.setInitialRoute(string);
        Intent intentNewIntent = OrionFlutterPamModifyBundleExperienceActivity.INSTANCE.newIntent(this.context, new OrionFlutterActivityConfig(string, null, null, 6, null));
        this.refreshValidator.prepareForceRefresh();
        c navigator = this.screenNavigationHelper.getNavigator();
        if (navigator == null || (bVarW = navigator.w(intentNewIntent)) == null || (bVarW2 = bVarW.w(d.STACK)) == null || (bVarWithAnimations = bVarW2.withAnimations(new com.disney.wdpro.support.anim.d())) == null) {
            return;
        }
        bVarWithAnimations.navigate();
    }

    @Override // com.disney.wdpro.ma.orion.ui.experiences.navigation.OrionExperiencesNavOutputs
    public void navigateToModifySinglePass(@NotNull OrionInternalDeepLinks.Links.Pam.ModifySinglePass data) {
        IntentNavigationEntry.b bVarW;
        IntentNavigationEntry.b bVarW2;
        IntentNavigationEntry.b bVarWithAnimations;
        Intrinsics.checkNotNullParameter(data, "data");
        String string = this.orionInternalDeepLinks.getString(data);
        this.pamFlowTypeRepository.setInitialRoute(string);
        Intent intentNewIntent = OrionFlutterPamModifySinglePassActivity.INSTANCE.newIntent(this.context, new OrionFlutterActivityConfig(string, null, null, 6, null));
        this.refreshValidator.prepareForceRefresh();
        c navigator = this.screenNavigationHelper.getNavigator();
        if (navigator == null || (bVarW = navigator.w(intentNewIntent)) == null || (bVarW2 = bVarW.w(d.STACK)) == null || (bVarWithAnimations = bVarW2.withAnimations(new com.disney.wdpro.support.anim.d())) == null) {
            return;
        }
        bVarWithAnimations.navigate();
    }

    @Override // com.disney.wdpro.ma.orion.ui.experiences.navigation.OrionExperiencesNavOutputs
    public void navigateToMyPlans() {
        this.refreshValidator.prepareForceRefresh();
        c navigator = this.screenNavigationHelper.getNavigator();
        if (navigator != null) {
            navigator.o(new DeepLinkNavigationEntry.b(this.internalDeepLinks.getString(new OrionInternalDeepLinks.Links.MyGenieDay(OrionHubTabType.DAY_VIEW.getKey(), false, 2, null))).i(OrionDeepLinkConstants.DISPLAY_DATE_KEY, LocalDate.now().toString()).k());
        }
    }

    @Override // com.disney.wdpro.ma.orion.ui.experiences.navigation.OrionExperiencesNavOutputs
    public void navigateToPamExperiencesSelection(@NotNull OrionInternalDeepLinks.Links.Pam.RollingExperienceSelection data) {
        IntentNavigationEntry.b bVarW;
        IntentNavigationEntry.b bVarW2;
        IntentNavigationEntry.b bVarWithAnimations;
        Intrinsics.checkNotNullParameter(data, "data");
        String string = this.orionInternalDeepLinks.getString(data);
        this.pamFlowTypeRepository.setInitialRoute(string);
        Intent intentNewIntent = OrionFlutterPamExperiencesSelectionActivity.INSTANCE.newIntent(this.context, new OrionFlutterActivityConfig(string, null, null, 6, null));
        this.refreshValidator.prepareForceRefresh();
        c navigator = this.screenNavigationHelper.getNavigator();
        if (navigator == null || (bVarW = navigator.w(intentNewIntent)) == null || (bVarW2 = bVarW.w(d.STACK)) == null || (bVarWithAnimations = bVarW2.withAnimations(new com.disney.wdpro.support.anim.d())) == null) {
            return;
        }
        bVarWithAnimations.navigate();
    }

    @Override // com.disney.wdpro.ma.orion.ui.experiences.navigation.OrionExperiencesNavOutputs
    public void navigateToPamModifyPassFlow(@NotNull OrionInternalDeepLinks.Links.Pam.ModifySinglePass data) {
        IntentNavigationEntry.b bVarW;
        IntentNavigationEntry.b bVarW2;
        IntentNavigationEntry.b bVarWithAnimations;
        Intrinsics.checkNotNullParameter(data, "data");
        String string = this.orionInternalDeepLinks.getString(data);
        this.pamFlowTypeRepository.setInitialRoute(string);
        Intent intentNewIntent = OrionFlutterPamModifySinglePassActivity.INSTANCE.newIntent(this.context, new OrionFlutterActivityConfig(string, null, null, 6, null));
        this.refreshValidator.prepareForceRefresh();
        c navigator = this.screenNavigationHelper.getNavigator();
        if (navigator == null || (bVarW = navigator.w(intentNewIntent)) == null || (bVarW2 = bVarW.w(d.STACK)) == null || (bVarWithAnimations = bVarW2.withAnimations(new com.disney.wdpro.support.anim.d())) == null) {
            return;
        }
        bVarWithAnimations.navigate();
    }

    @Override // com.disney.wdpro.ma.orion.ui.experiences.navigation.OrionExperiencesNavOutputs
    public void navigateToPamPurchaseAll(@Nullable List<String> onboardedGuestIds, @Nullable String dateToSelect, @Nullable String parkId, @Nullable String experienceId) {
        this.refreshValidator.prepareForceRefresh();
        c navigator = this.screenNavigationHelper.getNavigator();
        if (navigator != null) {
            navigator.o(this.pamDeepLinkFactory.getNavigationEntry(new OrionInternalDeepLinks.Links.Pam.PurchaseAll(onboardedGuestIds, dateToSelect, parkId, experienceId)));
        }
    }

    @Override // com.disney.wdpro.ma.orion.ui.experiences.navigation.OrionExperiencesNavOutputs
    public void navigateToPamPurchasePricing() {
        this.refreshValidator.prepareForceRefresh();
        c navigator = this.screenNavigationHelper.getNavigator();
        if (navigator != null) {
            navigator.o(this.pamDeepLinkFactory.getNavigationEntry(OrionInternalDeepLinks.Links.Pam.PurchasePricing.INSTANCE));
        }
    }

    @Override // com.disney.wdpro.ma.orion.ui.experiences.navigation.OrionExperiencesNavOutputs
    public void navigateToPamPurchaseSinglePassFlow(@NotNull OrionInternalDeepLinks.Links.Pam.PurchasePass data, @NotNull IndividualLightningLanePurchaseCTAData analyticsData) {
        IntentNavigationEntry.b bVarW;
        IntentNavigationEntry.b bVarW2;
        IntentNavigationEntry.b bVarWithAnimations;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(analyticsData, "analyticsData");
        OrionExperienceAnalyticsHelper orionExperienceAnalyticsHelper = this.analyticsHelper;
        String productId = analyticsData.getEa().getProductId();
        String str = productId == null ? "" : productId;
        String name = analyticsData.getExperience().getName();
        String parkName = analyticsData.getPark().getParkName();
        LocalTime availableTime = analyticsData.getAvailableTime();
        OrionExpeditedAccess ea = analyticsData.getEa();
        int size = analyticsData.getPark().getOnboardedGuests().size();
        String price = analyticsData.getEa().getPrice();
        if (price == null) {
            price = "0";
        }
        String str2 = price;
        int currentExperienceIndex = analyticsData.getCurrentExperienceIndex();
        int currentItemIndex = analyticsData.getCurrentItemIndex();
        String section = analyticsData.getSection();
        String expeditedAccessProductString = this.productStringHelper.getExpeditedAccessProductString(analyticsData.getEa(), analyticsData.getFacilityInfo(), analyticsData.getPark().getOnboardedGuests().size());
        orionExperienceAnalyticsHelper.trackActionEAPurchasePressed(analyticsData.getFacilityInfo(), str, name, parkName, availableTime, ea, size, str2, currentExperienceIndex, currentItemIndex, section, expeditedAccessProductString == null ? "" : expeditedAccessProductString, String.valueOf(this.productStringHelper.getExpeditedAccessEvents(analyticsData.getEa())), analyticsData.getModuleTitle());
        String string = this.orionInternalDeepLinks.getString(data);
        this.pamFlowTypeRepository.setInitialRoute(string);
        Intent intentNewIntent = OrionFlutterPamPurchaseAllActivity.INSTANCE.newIntent(this.context, new OrionFlutterActivityConfig(string, null, null, 6, null));
        this.refreshValidator.prepareForceRefresh();
        c navigator = this.screenNavigationHelper.getNavigator();
        if (navigator == null || (bVarW = navigator.w(intentNewIntent)) == null || (bVarW2 = bVarW.w(d.STACK)) == null || (bVarWithAnimations = bVarW2.withAnimations(new com.disney.wdpro.support.anim.d())) == null) {
            return;
        }
        bVarWithAnimations.navigate();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.ma.orion.ui.experiences.navigation.OrionExperiencesNavOutputs
    public void navigateToStandByDetails(@NotNull NavigateToStandByDetailsData data) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(data, "data");
        OrionExperienceAnalyticsHelper orionExperienceAnalyticsHelper = this.analyticsHelper;
        OrionStandbyWait standByWait = data.getStandByWait();
        OrionFacilityInfo facilityInfo = data.getFacilityInfo();
        String experienceName = data.getExperienceName();
        String parkName = data.getParkName();
        LocalDate localDate = TimeExtensionsKt.toLocalDate(this.time);
        LocalTime nextShowTime = data.getStandByWait().getNextShowTime();
        String waitTime = data.getStandByWait().getWaitTime();
        if (waitTime == null) {
            waitTime = "";
        }
        boolean z = data.getStandByState() instanceof OrionStandbyTypeResolver.OrionStandbyType.NextShow;
        int partySize = data.getPartySize();
        int currentExperienceIndex = data.getCurrentExperienceIndex();
        int currentItemIndex = data.getCurrentItemIndex();
        String section = data.getSection();
        String standByProductString$default = OrionExperienceProductStringHelper.getStandByProductString$default(this.productStringHelper, data.getStandByWait(), data.getFacilityInfo(), data.getPartySize(), null, 8, null);
        orionExperienceAnalyticsHelper.trackStateStandByViewDetailsPressed(standByWait, facilityInfo, experienceName, parkName, localDate, waitTime, nextShowTime, "TipBoard", partySize, z, currentExperienceIndex, currentItemIndex, section, standByProductString$default == null ? "" : standByProductString$default, String.valueOf(this.productStringHelper.getStandByEvents(data.getStandByWait())), data.getModuleTitle());
        this.refreshValidator.prepareForceRefresh();
        c navigator = this.screenNavigationHelper.getNavigator();
        if (navigator != null) {
            navigator.o(this.deepLinkFactory.getNavigationEntry(new OrionExternalDeepLinkFactory.OrionDeepLinkConfig.FinderDetails(data.getFacilityInfo())));
        }
    }

    @Override // com.disney.wdpro.ma.orion.ui.experiences.navigation.OrionExperiencesNavOutputs
    public void navigateToVQDetailFlow(@NotNull VirtualQueueDetailCTAData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        String positionIdHash = data.getPositionIdHash();
        if (positionIdHash != null) {
            this.refreshValidator.prepareForceRefresh();
            c navigator = this.screenNavigationHelper.getNavigator();
            if (navigator != null) {
                navigator.o(this.deepLinkFactory.getNavigationEntry(new OrionExternalDeepLinkFactory.OrionDeepLinkConfig.DetailsVQ(positionIdHash)));
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.ma.orion.ui.experiences.navigation.OrionExperiencesNavOutputs
    public void navigateToVQJoinAnotherFlow(@NotNull VirtualQueueJoinAnotherCTAData data) throws NoWhenBranchMatchedException {
        OrionVQDeepLinkConfig joinSingleVQ;
        Intrinsics.checkNotNullParameter(data, "data");
        String string = this.internalDeepLinks.getString(new OrionInternalDeepLinks.Links.MyGenieDay(OrionInternalDeepLinks.Links.MyGenieDay.TAB_DAY, false, 2, null));
        this.refreshValidator.prepareForceRefresh();
        c navigator = this.screenNavigationHelper.getNavigator();
        if (navigator != null) {
            OrionVQDeepLinkFactory orionVQDeepLinkFactory = this.vqDeepLinkFactory;
            int i = WhenMappings.$EnumSwitchMapping$0[data.getGroupingId().getType().ordinal()];
            if (i == 1 || i == 2) {
                joinSingleVQ = new OrionVQDeepLinkConfig.JoinSingleVQ(data.getGroupingId().getValue(), data.getDeepLink(), string, data.getPlanningPartyPreselection());
            } else if (i == 3) {
                joinSingleVQ = new OrionVQDeepLinkConfig.JoinMultipleVQ(data.getGroupingId().getValue(), data.getDeepLink(), string);
            } else {
                if (i != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                joinSingleVQ = new OrionVQDeepLinkConfig.JoinHubVQ(data.getGroupingId().getValue(), data.getDeepLink(), string);
            }
            navigator.o(orionVQDeepLinkFactory.createNavigationEntry(joinSingleVQ));
        }
    }

    @Override // com.disney.wdpro.ma.orion.ui.experiences.navigation.OrionExperiencesNavOutputs
    public void navigateToVQLeaveFlow(@NotNull VirtualQueueLeaveQueueCTAData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        String positionIdHash = data.getPositionIdHash();
        if (positionIdHash != null) {
            String string = this.internalDeepLinks.getString(new OrionInternalDeepLinks.Links.MyGenieDay(OrionInternalDeepLinks.Links.MyGenieDay.TAB_DAY, false, 2, null));
            this.refreshValidator.prepareForceRefresh();
            c navigator = this.screenNavigationHelper.getNavigator();
            if (navigator != null) {
                navigator.o(this.deepLinkFactory.getNavigationEntry(new OrionExternalDeepLinkFactory.OrionDeepLinkConfig.LeaveVQ(positionIdHash, string)));
            }
        }
    }

    @Override // com.disney.wdpro.ma.orion.ui.experiences.navigation.OrionExperiencesNavOutputs
    public void navigateToVQRedeemFlow(@NotNull VirtualQueueRedeemCTAData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        String positionIdHash = data.getPositionIdHash();
        if (positionIdHash != null) {
            this.refreshValidator.prepareForceRefresh();
            c navigator = this.screenNavigationHelper.getNavigator();
            if (navigator != null) {
                navigator.o(this.deepLinkFactory.getNavigationEntry(new OrionExternalDeepLinkFactory.OrionDeepLinkConfig.RedeemVQ(positionIdHash)));
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.ma.orion.ui.experiences.navigation.OrionExperiencesNavOutputs
    public void navigateToVirtualQueue(@NotNull OrionVirtualQueue vq) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(vq, "vq");
        String string = this.internalDeepLinks.getString(new OrionInternalDeepLinks.Links.MyGenieDay(OrionInternalDeepLinks.Links.MyGenieDay.TAB_DAY, false, 2, null));
        this.refreshValidator.prepareForceRefresh();
        int i = WhenMappings.$EnumSwitchMapping$0[vq.getGroupingId().getType().ordinal()];
        if (i == 1 || i == 2) {
            c navigator = this.screenNavigationHelper.getNavigator();
            if (navigator != null) {
                OrionVQDeepLinkFactory orionVQDeepLinkFactory = this.vqDeepLinkFactory;
                String value = vq.getGroupingId().getValue();
                if (value.length() == 0) {
                    value = vq.getQueueId();
                }
                if (value == null) {
                    value = "";
                }
                navigator.o(orionVQDeepLinkFactory.createNavigationEntry(new OrionVQDeepLinkConfig.JoinSingleVQ(value, vq.getVqDeeplink(), string, String.valueOf(vq.getPlanningPartyPreselection()))));
                return;
            }
            return;
        }
        if (i == 3) {
            c navigator2 = this.screenNavigationHelper.getNavigator();
            if (navigator2 != null) {
                navigator2.o(this.vqDeepLinkFactory.createNavigationEntry(new OrionVQDeepLinkConfig.JoinMultipleVQ(vq.getGroupingId().getValue(), vq.getVqDeeplink(), string)));
                return;
            }
            return;
        }
        if (i != 4) {
            throw new NoWhenBranchMatchedException();
        }
        c navigator3 = this.screenNavigationHelper.getNavigator();
        if (navigator3 != null) {
            navigator3.o(this.vqDeepLinkFactory.createNavigationEntry(new OrionVQDeepLinkConfig.JoinHubVQ(vq.getGroupingId().getValue(), vq.getVqDeeplink(), string)));
        }
    }

    @Override // com.disney.wdpro.ma.orion.ui.experiences.navigation.OrionExperiencesNavOutputs
    public void showHalfStackPam(@NotNull PamHalfStackData data) {
        String str;
        List listEmptyList;
        IntentNavigationEntry.b bVarW;
        IntentNavigationEntry.b bVarW2;
        IntentNavigationEntry.b bVarWithAnimations;
        List<LightningLaneBundleDisplay> redemptionInfos;
        String titleAccessibility;
        String title;
        String accessibilityText;
        String text;
        Intrinsics.checkNotNullParameter(data, "data");
        PamPurchasedEntitlementModalActivity.Companion companion = PamPurchasedEntitlementModalActivity.INSTANCE;
        Context context = this.context;
        TextWithAccessibility halfStackHeading = data.getHalfStackHeading();
        String str2 = "";
        String str3 = (halfStackHeading == null || (text = halfStackHeading.getText()) == null) ? "" : text;
        TextWithAccessibility halfStackHeading2 = data.getHalfStackHeading();
        String str4 = (halfStackHeading2 == null || (accessibilityText = halfStackHeading2.getAccessibilityText()) == null) ? "" : accessibilityText;
        LocalDate localDate = TimeExtensionsKt.toLocalDate(this.time);
        LightningLaneBundleData halfStackBundleData = data.getHalfStackBundleData();
        OrionParkUiModel currentPark = data.getCurrentPark();
        LightningLaneBundleData halfStackBundleData2 = data.getHalfStackBundleData();
        if (halfStackBundleData2 == null || (redemptionInfos = halfStackBundleData2.getRedemptionInfos()) == null) {
            str = str3;
            listEmptyList = CollectionsKt.emptyList();
        } else {
            List<LightningLaneBundleDisplay> list = redemptionInfos;
            listEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                LightningLaneBundleDisplay lightningLaneBundleDisplay = (LightningLaneBundleDisplay) it.next();
                DomainLightningLaneBundleDisplay.DomainBundleStackDisplayState bundleStackDisplayState = lightningLaneBundleDisplay.getBundleStackDisplayState();
                List<MAAssetType> guestAvatars = lightningLaneBundleDisplay.getGuestAvatars();
                String facilityName = lightningLaneBundleDisplay.getFacilityName();
                String parkName = lightningLaneBundleDisplay.getParkName();
                Iterator it2 = it;
                PurchasedBundleBannerData bundleStackDisplayData = lightningLaneBundleDisplay.getBundleStackDisplayData();
                if (bundleStackDisplayData != null && (title = bundleStackDisplayData.getTitle()) != null) {
                    str2 = title;
                }
                PurchasedBundleBannerData bundleStackDisplayData2 = lightningLaneBundleDisplay.getBundleStackDisplayData();
                String str5 = str3;
                listEmptyList.add(new PamPurchasedEntitlementBookingGroupDomain(bundleStackDisplayState, guestAvatars, facilityName, parkName, new PurchasedBundleBannerData(str2, (bundleStackDisplayData2 == null || (titleAccessibility = bundleStackDisplayData2.getTitleAccessibility()) == null) ? str2 : titleAccessibility, lightningLaneBundleDisplay.getFacilityName())));
                it = it2;
                str2 = str2;
                str3 = str5;
            }
            str = str3;
        }
        Intent intentCreateIntent = companion.createIntent(context, new PamPurchasedEntitlementModalNavData(new PamPurchasedEntitlementType.Bundle(str, str4, halfStackBundleData, currentPark, localDate, listEmptyList)));
        c navigator = this.screenNavigationHelper.getNavigator();
        if (navigator == null || (bVarW = navigator.w(intentCreateIntent)) == null || (bVarW2 = bVarW.w(d.STACK)) == null || (bVarWithAnimations = bVarW2.withAnimations(new com.disney.wdpro.support.anim.d())) == null) {
            return;
        }
        bVarWithAnimations.navigate();
    }
}
