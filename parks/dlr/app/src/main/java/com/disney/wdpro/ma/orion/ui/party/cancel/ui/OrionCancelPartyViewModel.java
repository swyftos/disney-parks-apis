package com.disney.wdpro.ma.orion.ui.party.cancel.ui;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.ma.orion.cms.dynamicdata.party.OrionPartyAccessibilityScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.party.cancel.OrionCancelPartyScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.party.cancel.OrionCancelPartyScreenContentRepository;
import com.disney.wdpro.ma.orion.domain.repositories.cancel.CancelPlansRepository;
import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionProductType;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.common.enums.OrionAdmissionType;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFullScreenLoaderConfig;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrors;
import com.disney.wdpro.ma.orion.ui.genie.OrionGenieOnboarding;
import com.disney.wdpro.ma.orion.ui.party.cancel.analytics.OrionCancelPartyAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.party.cancel.manager.OrionCancelPartyManager;
import com.disney.wdpro.ma.orion.ui.party.cancel.model.OrionCancelPartyUIModel;
import com.disney.wdpro.ma.orion.ui.party.cancel.navigation.OrionCancelPartyNavData;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyGuestListProvider;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyGuestNameFormatter;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyScreenConfig;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyViewTypeFactory;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyViewTypeFactoryProvider;
import com.disney.wdpro.ma.orion.ui.party.common.accessibility.OrionPartyAccessibilityEligibleGuestHelper;
import com.disney.wdpro.ma.orion.ui.party.common.analytics.OrionPartyEVarBuilder;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.common.OrionPartyProductFlowFactory;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.MAStackTraceAtCurrentLocation;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.facility.MAFacilityRepository;
import com.disney.wdpro.ma.support.facility.model.MAFacility;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.support.itinerary.cache.MADetailsEntitlementRepository;
import com.disney.wdpro.ma.support.itinerary.cache.MAEntitlementDetails;
import com.disney.wdpro.ma.support.itinerary.cache.MAEntitlementGuestDetails;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.opp.dine.data.services.order.OppErrorCodes;
import com.disney.wdpro.opp.dine.data.services.util.MooPath;
import com.disney.wdpro.opp.dine.data.services.util.OppServicesCrashHelper;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000ú\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0002yzBy\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ2\u0010'\u001a\u00020%2!\u0010&\u001a\u001d\u0012\u0013\u0012\u00110!¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b($\u0012\u0004\u0012\u00020%0 H\u0002¢\u0006\u0004\b'\u0010(J\u001f\u0010.\u001a\u00020-2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b.\u0010/J \u00102\u001a\u00020%2\u0006\u00101\u001a\u0002002\u0006\u0010,\u001a\u00020+H\u0082@¢\u0006\u0004\b2\u00103J#\u00107\u001a\b\u0012\u0004\u0012\u000205042\f\u00106\u001a\b\u0012\u0004\u0012\u00020504H\u0002¢\u0006\u0004\b7\u00108J\u001a\u0010<\u001a\u0004\u0018\u00010;2\u0006\u0010:\u001a\u000209H\u0082@¢\u0006\u0004\b<\u0010=J\u001d\u0010>\u001a\u00020%2\f\u00106\u001a\b\u0012\u0004\u0012\u00020504H\u0002¢\u0006\u0004\b>\u0010?J\u0015\u0010A\u001a\b\u0012\u0004\u0012\u00020@04H\u0002¢\u0006\u0004\bA\u0010BJ/\u0010D\u001a\u00020%2\f\u00106\u001a\b\u0012\u0004\u0012\u000205042\b\u0010C\u001a\u0004\u0018\u00010)2\u0006\u0010:\u001a\u000209H\u0002¢\u0006\u0004\bD\u0010EJ'\u0010I\u001a\b\u0012\u0004\u0012\u00020H04*\b\u0012\u0004\u0012\u000205042\u0006\u0010G\u001a\u00020FH\u0002¢\u0006\u0004\bI\u0010JJ\u0015\u0010M\u001a\u0004\u0018\u00010L*\u00020KH\u0002¢\u0006\u0004\bM\u0010NJ\u0013\u0010Q\u001a\b\u0012\u0004\u0012\u00020P0O¢\u0006\u0004\bQ\u0010RJ\u0015\u0010U\u001a\u00020%2\u0006\u0010T\u001a\u00020S¢\u0006\u0004\bU\u0010VJ\r\u0010W\u001a\u00020%¢\u0006\u0004\bW\u0010XJ\u0015\u0010Z\u001a\u00020%2\u0006\u0010Y\u001a\u00020F¢\u0006\u0004\bZ\u0010[J\u001d\u0010]\u001a\u00020%2\u0006\u0010\\\u001a\u00020)2\u0006\u0010Y\u001a\u00020F¢\u0006\u0004\b]\u0010^J\r\u0010_\u001a\u00020-¢\u0006\u0004\b_\u0010`R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010bR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010cR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010dR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010eR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010fR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010gR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010hR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010iR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010jR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010kR\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010lR\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010mR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010nR\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010oR\u0016\u0010q\u001a\u00020p8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bq\u0010rR\u0016\u0010t\u001a\u00020s8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bt\u0010uR\u001a\u0010w\u001a\b\u0012\u0004\u0012\u00020P0v8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bw\u0010x¨\u0006{"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/cancel/ui/OrionCancelPartyViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/cancel/OrionCancelPartyScreenContentRepository;", "screenContentRepository", "Lcom/disney/wdpro/ma/support/facility/MAFacilityRepository;", "facilityRepository", "Lcom/disney/wdpro/ma/support/itinerary/cache/MADetailsEntitlementRepository;", "entitlementRepository", "Lcom/disney/wdpro/ma/orion/domain/repositories/cancel/CancelPlansRepository;", "cancelPlansRepository", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/orion/ui/party/cancel/analytics/OrionCancelPartyAnalyticsHelper;", "analyticsHelper", "Lcom/disney/wdpro/ma/orion/ui/party/cancel/manager/OrionCancelPartyManager;", "partyManager", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyViewTypeFactoryProvider;", "viewTypeFactoryProvider", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/common/OrionPartyProductFlowFactory;", "productFlowFactory", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyGuestNameFormatter;", "nameFormatter", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyScreenConfig;", "screenConfig", "Lcom/disney/wdpro/ma/orion/ui/party/common/accessibility/OrionPartyAccessibilityEligibleGuestHelper;", "accessibilityEligibleGuestHelper", "Lcom/disney/wdpro/ma/orion/ui/genie/OrionGenieOnboarding;", "orionGenieOnboarding", "<init>", "(Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/cancel/OrionCancelPartyScreenContentRepository;Lcom/disney/wdpro/ma/support/facility/MAFacilityRepository;Lcom/disney/wdpro/ma/support/itinerary/cache/MADetailsEntitlementRepository;Lcom/disney/wdpro/ma/orion/domain/repositories/cancel/CancelPlansRepository;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/orion/ui/party/cancel/analytics/OrionCancelPartyAnalyticsHelper;Lcom/disney/wdpro/ma/orion/ui/party/cancel/manager/OrionCancelPartyManager;Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyViewTypeFactoryProvider;Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/common/OrionPartyProductFlowFactory;Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyGuestNameFormatter;Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyScreenConfig;Lcom/disney/wdpro/ma/orion/ui/party/common/accessibility/OrionPartyAccessibilityEligibleGuestHelper;Lcom/disney/wdpro/ma/orion/ui/genie/OrionGenieOnboarding;)V", "Lkotlin/Function1;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/cancel/OrionCancelPartyScreenContent;", "Lkotlin/ParameterName;", "name", "screenContent", "", "onSuccessTask", "retrieveScreenContent", "(Lkotlin/jvm/functions/Function1;)V", "", OrionDeepLinkConstants.PLAN_ID_KEY, "Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", ServicesConstants.PRODUCT_TYPE, "Lkotlinx/coroutines/f2;", "retrieveEntitlementDetails", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;)Lkotlinx/coroutines/f2;", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementDetails;", "entitlementDetails", "onEntitlementDetailsReceived", "(Lcom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementDetails;Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementGuestDetails;", MooPath.PATH_GUESTS, "sortGuestsIfNecessary", "(Ljava/util/List;)Ljava/util/List;", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/party/cancel/ui/OrionCancelPartyViewModel$FacilityData;", "retrieveFacilityData", "(Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onAllGuestDetailsReceived", "(Ljava/util/List;)V", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "getViewTypes", "()Ljava/util/List;", "parkId", "trackScreenLoadAnalytics", "(Ljava/util/List;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;)V", "", "usesAdmissionTypeIcons", "Lcom/disney/wdpro/ma/orion/ui/party/cancel/model/OrionCancelPartyUIModel;", "mapToUiModel", "(Ljava/util/List;Z)Ljava/util/List;", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementGuestDetails$MAEntitlementGuestTicketType;", "Lcom/disney/wdpro/ma/orion/ui/common/enums/OrionAdmissionType;", "toOrionAdmissionType", "(Lcom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementGuestDetails$MAEntitlementGuestTicketType;)Lcom/disney/wdpro/ma/orion/ui/common/enums/OrionAdmissionType;", "Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/ma/orion/ui/party/cancel/ui/OrionCancelPartyViewModel$UIState;", "getStateChanges", "()Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/ma/orion/ui/party/cancel/navigation/OrionCancelPartyNavData;", "navData", "initFlow", "(Lcom/disney/wdpro/ma/orion/ui/party/cancel/navigation/OrionCancelPartyNavData;)V", "onResumeFlow", "()V", "isSelected", "selectAll", "(Z)V", "guestId", "selectGuest", "(Ljava/lang/String;Z)V", "cancelPlan", "()Lkotlinx/coroutines/f2;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/cancel/OrionCancelPartyScreenContentRepository;", "Lcom/disney/wdpro/ma/support/facility/MAFacilityRepository;", "Lcom/disney/wdpro/ma/support/itinerary/cache/MADetailsEntitlementRepository;", "Lcom/disney/wdpro/ma/orion/domain/repositories/cancel/CancelPlansRepository;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/ma/orion/ui/party/cancel/analytics/OrionCancelPartyAnalyticsHelper;", "Lcom/disney/wdpro/ma/orion/ui/party/cancel/manager/OrionCancelPartyManager;", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyViewTypeFactoryProvider;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/common/OrionPartyProductFlowFactory;", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyGuestNameFormatter;", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyScreenConfig;", "Lcom/disney/wdpro/ma/orion/ui/party/common/accessibility/OrionPartyAccessibilityEligibleGuestHelper;", "Lcom/disney/wdpro/ma/orion/ui/genie/OrionGenieOnboarding;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/cancel/OrionCancelPartyScreenContent;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/common/OrionPartyProductFlowFactory$OrionPartyProductFlow;", "productFlow", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/common/OrionPartyProductFlowFactory$OrionPartyProductFlow;", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyViewTypeFactory;", "viewTypeFactory", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyViewTypeFactory;", "Landroidx/lifecycle/r0;", "stateLiveData", "Landroidx/lifecycle/r0;", "UIState", "FacilityData", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionCancelPartyViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionCancelPartyViewModel.kt\ncom/disney/wdpro/ma/orion/ui/party/cancel/ui/OrionCancelPartyViewModel\n+ 2 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,403:1\n62#2,2:404\n71#2,2:406\n1056#3:408\n1788#3,4:409\n1788#3,4:413\n1761#3,3:417\n1563#3:420\n1634#3,3:421\n*S KotlinDebug\n*F\n+ 1 OrionCancelPartyViewModel.kt\ncom/disney/wdpro/ma/orion/ui/party/cancel/ui/OrionCancelPartyViewModel\n*L\n232#1:404,2\n234#1:406,2\n287#1:408\n353#1:409,4\n354#1:413,4\n357#1:417,3\n371#1:420\n371#1:421,3\n*E\n"})
public final class OrionCancelPartyViewModel extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final OrionPartyAccessibilityEligibleGuestHelper accessibilityEligibleGuestHelper;

    @NotNull
    private final OrionCancelPartyAnalyticsHelper analyticsHelper;

    @NotNull
    private final CancelPlansRepository cancelPlansRepository;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final MADetailsEntitlementRepository entitlementRepository;

    @NotNull
    private final MAFacilityRepository facilityRepository;

    @NotNull
    private final OrionPartyGuestNameFormatter nameFormatter;

    @NotNull
    private final OrionGenieOnboarding orionGenieOnboarding;

    @NotNull
    private final OrionCancelPartyManager partyManager;
    private OrionPartyProductFlowFactory.OrionPartyProductFlow productFlow;

    @NotNull
    private final OrionPartyProductFlowFactory productFlowFactory;

    @NotNull
    private final OrionPartyScreenConfig screenConfig;
    private OrionCancelPartyScreenContent screenContent;

    @NotNull
    private final OrionCancelPartyScreenContentRepository screenContentRepository;

    @NotNull
    private final r0<UIState> stateLiveData;

    @NotNull
    private final x time;
    private OrionPartyViewTypeFactory viewTypeFactory;

    @NotNull
    private final OrionPartyViewTypeFactoryProvider viewTypeFactoryProvider;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/cancel/ui/OrionCancelPartyViewModel$FacilityData;", "", OppServicesCrashHelper.OPP_SERVICES_ERROR_PRODUCT_NAME, "", "parkName", "parkId", "oneSourceId", "productId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getProductName", "()Ljava/lang/String;", "getParkName", "getParkId", "getOneSourceId", "getProductId", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class FacilityData {

        @NotNull
        private final String oneSourceId;

        @NotNull
        private final String parkId;

        @NotNull
        private final String parkName;

        @NotNull
        private final String productId;

        @NotNull
        private final String productName;

        public FacilityData(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5) {
            Intrinsics.checkNotNullParameter(str, OppServicesCrashHelper.OPP_SERVICES_ERROR_PRODUCT_NAME);
            Intrinsics.checkNotNullParameter(str2, "parkName");
            Intrinsics.checkNotNullParameter(str3, "parkId");
            Intrinsics.checkNotNullParameter(str4, "oneSourceId");
            Intrinsics.checkNotNullParameter(str5, "productId");
            this.productName = str;
            this.parkName = str2;
            this.parkId = str3;
            this.oneSourceId = str4;
            this.productId = str5;
        }

        public static /* synthetic */ FacilityData copy$default(FacilityData facilityData, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
            if ((i & 1) != 0) {
                str = facilityData.productName;
            }
            if ((i & 2) != 0) {
                str2 = facilityData.parkName;
            }
            if ((i & 4) != 0) {
                str3 = facilityData.parkId;
            }
            if ((i & 8) != 0) {
                str4 = facilityData.oneSourceId;
            }
            if ((i & 16) != 0) {
                str5 = facilityData.productId;
            }
            String str6 = str5;
            String str7 = str3;
            return facilityData.copy(str, str2, str7, str4, str6);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getProductName() {
            return this.productName;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getParkName() {
            return this.parkName;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getParkId() {
            return this.parkId;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getOneSourceId() {
            return this.oneSourceId;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getProductId() {
            return this.productId;
        }

        @NotNull
        public final FacilityData copy(@NotNull String productName, @NotNull String parkName, @NotNull String parkId, @NotNull String oneSourceId, @NotNull String productId) {
            Intrinsics.checkNotNullParameter(productName, OppServicesCrashHelper.OPP_SERVICES_ERROR_PRODUCT_NAME);
            Intrinsics.checkNotNullParameter(parkName, "parkName");
            Intrinsics.checkNotNullParameter(parkId, "parkId");
            Intrinsics.checkNotNullParameter(oneSourceId, "oneSourceId");
            Intrinsics.checkNotNullParameter(productId, "productId");
            return new FacilityData(productName, parkName, parkId, oneSourceId, productId);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FacilityData)) {
                return false;
            }
            FacilityData facilityData = (FacilityData) other;
            return Intrinsics.areEqual(this.productName, facilityData.productName) && Intrinsics.areEqual(this.parkName, facilityData.parkName) && Intrinsics.areEqual(this.parkId, facilityData.parkId) && Intrinsics.areEqual(this.oneSourceId, facilityData.oneSourceId) && Intrinsics.areEqual(this.productId, facilityData.productId);
        }

        @NotNull
        public final String getOneSourceId() {
            return this.oneSourceId;
        }

        @NotNull
        public final String getParkId() {
            return this.parkId;
        }

        @NotNull
        public final String getParkName() {
            return this.parkName;
        }

        @NotNull
        public final String getProductId() {
            return this.productId;
        }

        @NotNull
        public final String getProductName() {
            return this.productName;
        }

        public int hashCode() {
            return (((((((this.productName.hashCode() * 31) + this.parkName.hashCode()) * 31) + this.parkId.hashCode()) * 31) + this.oneSourceId.hashCode()) * 31) + this.productId.hashCode();
        }

        @NotNull
        public String toString() {
            return "FacilityData(productName=" + this.productName + ", parkName=" + this.parkName + ", parkId=" + this.parkId + ", oneSourceId=" + this.oneSourceId + ", productId=" + this.productId + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0007\u0004\u0005\u0006\u0007\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0007\u000b\f\r\u000e\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/cancel/ui/OrionCancelPartyViewModel$UIState;", "", "<init>", "()V", "ScreenContentObtained", "AllGuestRetrieved", "GuestSelected", "SelectAllSelected", "ResumeScreenState", "CancelPlansResult", "Error", "Lcom/disney/wdpro/ma/orion/ui/party/cancel/ui/OrionCancelPartyViewModel$UIState$AllGuestRetrieved;", "Lcom/disney/wdpro/ma/orion/ui/party/cancel/ui/OrionCancelPartyViewModel$UIState$CancelPlansResult;", "Lcom/disney/wdpro/ma/orion/ui/party/cancel/ui/OrionCancelPartyViewModel$UIState$Error;", "Lcom/disney/wdpro/ma/orion/ui/party/cancel/ui/OrionCancelPartyViewModel$UIState$GuestSelected;", "Lcom/disney/wdpro/ma/orion/ui/party/cancel/ui/OrionCancelPartyViewModel$UIState$ResumeScreenState;", "Lcom/disney/wdpro/ma/orion/ui/party/cancel/ui/OrionCancelPartyViewModel$UIState$ScreenContentObtained;", "Lcom/disney/wdpro/ma/orion/ui/party/cancel/ui/OrionCancelPartyViewModel$UIState$SelectAllSelected;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class UIState {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/cancel/ui/OrionCancelPartyViewModel$UIState$AllGuestRetrieved;", "Lcom/disney/wdpro/ma/orion/ui/party/cancel/ui/OrionCancelPartyViewModel$UIState;", "viewTypes", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "<init>", "(Ljava/util/List;)V", "getViewTypes", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class AllGuestRetrieved extends UIState {
            public static final int $stable = 8;

            @NotNull
            private final List<MADiffUtilAdapterItem> viewTypes;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AllGuestRetrieved(@NotNull List<? extends MADiffUtilAdapterItem> list) {
                super(null);
                Intrinsics.checkNotNullParameter(list, "viewTypes");
                this.viewTypes = list;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ AllGuestRetrieved copy$default(AllGuestRetrieved allGuestRetrieved, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = allGuestRetrieved.viewTypes;
                }
                return allGuestRetrieved.copy(list);
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> component1() {
                return this.viewTypes;
            }

            @NotNull
            public final AllGuestRetrieved copy(@NotNull List<? extends MADiffUtilAdapterItem> viewTypes) {
                Intrinsics.checkNotNullParameter(viewTypes, "viewTypes");
                return new AllGuestRetrieved(viewTypes);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof AllGuestRetrieved) && Intrinsics.areEqual(this.viewTypes, ((AllGuestRetrieved) other).viewTypes);
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> getViewTypes() {
                return this.viewTypes;
            }

            public int hashCode() {
                return this.viewTypes.hashCode();
            }

            @NotNull
            public String toString() {
                return "AllGuestRetrieved(viewTypes=" + this.viewTypes + ")";
            }
        }

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003J\t\u0010\u0017\u001a\u00020\nHÆ\u0003J7\u0010\u0018\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u00062\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\bHÖ\u0001J\t\u0010\u001d\u001a\u00020\nHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/cancel/ui/OrionCancelPartyViewModel$UIState$GuestSelected;", "Lcom/disney/wdpro/ma/orion/ui/party/cancel/ui/OrionCancelPartyViewModel$UIState;", "viewTypes", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "isCancelButtonEnabled", "", "accessibilityFocusId", "", "accessibilityMessage", "", "<init>", "(Ljava/util/List;ZILjava/lang/String;)V", "getViewTypes", "()Ljava/util/List;", "()Z", "getAccessibilityFocusId", "()I", "getAccessibilityMessage", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class GuestSelected extends UIState {
            public static final int $stable = 8;
            private final int accessibilityFocusId;

            @NotNull
            private final String accessibilityMessage;
            private final boolean isCancelButtonEnabled;

            @NotNull
            private final List<MADiffUtilAdapterItem> viewTypes;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public GuestSelected(@NotNull List<? extends MADiffUtilAdapterItem> list, boolean z, int i, @NotNull String str) {
                super(null);
                Intrinsics.checkNotNullParameter(list, "viewTypes");
                Intrinsics.checkNotNullParameter(str, "accessibilityMessage");
                this.viewTypes = list;
                this.isCancelButtonEnabled = z;
                this.accessibilityFocusId = i;
                this.accessibilityMessage = str;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ GuestSelected copy$default(GuestSelected guestSelected, List list, boolean z, int i, String str, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    list = guestSelected.viewTypes;
                }
                if ((i2 & 2) != 0) {
                    z = guestSelected.isCancelButtonEnabled;
                }
                if ((i2 & 4) != 0) {
                    i = guestSelected.accessibilityFocusId;
                }
                if ((i2 & 8) != 0) {
                    str = guestSelected.accessibilityMessage;
                }
                return guestSelected.copy(list, z, i, str);
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> component1() {
                return this.viewTypes;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final boolean getIsCancelButtonEnabled() {
                return this.isCancelButtonEnabled;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final int getAccessibilityFocusId() {
                return this.accessibilityFocusId;
            }

            @NotNull
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getAccessibilityMessage() {
                return this.accessibilityMessage;
            }

            @NotNull
            public final GuestSelected copy(@NotNull List<? extends MADiffUtilAdapterItem> viewTypes, boolean isCancelButtonEnabled, int accessibilityFocusId, @NotNull String accessibilityMessage) {
                Intrinsics.checkNotNullParameter(viewTypes, "viewTypes");
                Intrinsics.checkNotNullParameter(accessibilityMessage, "accessibilityMessage");
                return new GuestSelected(viewTypes, isCancelButtonEnabled, accessibilityFocusId, accessibilityMessage);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof GuestSelected)) {
                    return false;
                }
                GuestSelected guestSelected = (GuestSelected) other;
                return Intrinsics.areEqual(this.viewTypes, guestSelected.viewTypes) && this.isCancelButtonEnabled == guestSelected.isCancelButtonEnabled && this.accessibilityFocusId == guestSelected.accessibilityFocusId && Intrinsics.areEqual(this.accessibilityMessage, guestSelected.accessibilityMessage);
            }

            public final int getAccessibilityFocusId() {
                return this.accessibilityFocusId;
            }

            @NotNull
            public final String getAccessibilityMessage() {
                return this.accessibilityMessage;
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> getViewTypes() {
                return this.viewTypes;
            }

            public int hashCode() {
                return (((((this.viewTypes.hashCode() * 31) + Boolean.hashCode(this.isCancelButtonEnabled)) * 31) + Integer.hashCode(this.accessibilityFocusId)) * 31) + this.accessibilityMessage.hashCode();
            }

            public final boolean isCancelButtonEnabled() {
                return this.isCancelButtonEnabled;
            }

            @NotNull
            public String toString() {
                return "GuestSelected(viewTypes=" + this.viewTypes + ", isCancelButtonEnabled=" + this.isCancelButtonEnabled + ", accessibilityFocusId=" + this.accessibilityFocusId + ", accessibilityMessage=" + this.accessibilityMessage + ")";
            }
        }

        @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\tHÆ\u0003J7\u0010\u0016\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\t2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/cancel/ui/OrionCancelPartyViewModel$UIState$ResumeScreenState;", "Lcom/disney/wdpro/ma/orion/ui/party/cancel/ui/OrionCancelPartyViewModel$UIState;", "viewTypes", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "screenTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "continueButtonText", "isCancelButtonEnabled", "", "<init>", "(Ljava/util/List;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Z)V", "getViewTypes", "()Ljava/util/List;", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getContinueButtonText", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ResumeScreenState extends UIState {
            public static final int $stable = 8;

            @NotNull
            private final TextWithAccessibility continueButtonText;
            private final boolean isCancelButtonEnabled;

            @NotNull
            private final TextWithAccessibility screenTitle;

            @NotNull
            private final List<MADiffUtilAdapterItem> viewTypes;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ResumeScreenState(@NotNull List<? extends MADiffUtilAdapterItem> list, @NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, boolean z) {
                super(null);
                Intrinsics.checkNotNullParameter(list, "viewTypes");
                Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
                Intrinsics.checkNotNullParameter(textWithAccessibility2, "continueButtonText");
                this.viewTypes = list;
                this.screenTitle = textWithAccessibility;
                this.continueButtonText = textWithAccessibility2;
                this.isCancelButtonEnabled = z;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ ResumeScreenState copy$default(ResumeScreenState resumeScreenState, List list, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = resumeScreenState.viewTypes;
                }
                if ((i & 2) != 0) {
                    textWithAccessibility = resumeScreenState.screenTitle;
                }
                if ((i & 4) != 0) {
                    textWithAccessibility2 = resumeScreenState.continueButtonText;
                }
                if ((i & 8) != 0) {
                    z = resumeScreenState.isCancelButtonEnabled;
                }
                return resumeScreenState.copy(list, textWithAccessibility, textWithAccessibility2, z);
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> component1() {
                return this.viewTypes;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final TextWithAccessibility getScreenTitle() {
                return this.screenTitle;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final TextWithAccessibility getContinueButtonText() {
                return this.continueButtonText;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final boolean getIsCancelButtonEnabled() {
                return this.isCancelButtonEnabled;
            }

            @NotNull
            public final ResumeScreenState copy(@NotNull List<? extends MADiffUtilAdapterItem> viewTypes, @NotNull TextWithAccessibility screenTitle, @NotNull TextWithAccessibility continueButtonText, boolean isCancelButtonEnabled) {
                Intrinsics.checkNotNullParameter(viewTypes, "viewTypes");
                Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
                Intrinsics.checkNotNullParameter(continueButtonText, "continueButtonText");
                return new ResumeScreenState(viewTypes, screenTitle, continueButtonText, isCancelButtonEnabled);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ResumeScreenState)) {
                    return false;
                }
                ResumeScreenState resumeScreenState = (ResumeScreenState) other;
                return Intrinsics.areEqual(this.viewTypes, resumeScreenState.viewTypes) && Intrinsics.areEqual(this.screenTitle, resumeScreenState.screenTitle) && Intrinsics.areEqual(this.continueButtonText, resumeScreenState.continueButtonText) && this.isCancelButtonEnabled == resumeScreenState.isCancelButtonEnabled;
            }

            @NotNull
            public final TextWithAccessibility getContinueButtonText() {
                return this.continueButtonText;
            }

            @NotNull
            public final TextWithAccessibility getScreenTitle() {
                return this.screenTitle;
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> getViewTypes() {
                return this.viewTypes;
            }

            public int hashCode() {
                return (((((this.viewTypes.hashCode() * 31) + this.screenTitle.hashCode()) * 31) + this.continueButtonText.hashCode()) * 31) + Boolean.hashCode(this.isCancelButtonEnabled);
            }

            public final boolean isCancelButtonEnabled() {
                return this.isCancelButtonEnabled;
            }

            @NotNull
            public String toString() {
                return "ResumeScreenState(viewTypes=" + this.viewTypes + ", screenTitle=" + this.screenTitle + ", continueButtonText=" + this.continueButtonText + ", isCancelButtonEnabled=" + this.isCancelButtonEnabled + ")";
            }
        }

        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/cancel/ui/OrionCancelPartyViewModel$UIState$ScreenContentObtained;", "Lcom/disney/wdpro/ma/orion/ui/party/cancel/ui/OrionCancelPartyViewModel$UIState;", "screenTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "continueButtonText", "loaderConfig", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;)V", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getContinueButtonText", "getLoaderConfig", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ScreenContentObtained extends UIState {
            public static final int $stable = 8;

            @NotNull
            private final TextWithAccessibility continueButtonText;

            @NotNull
            private final OrionFullScreenLoaderConfig loaderConfig;

            @NotNull
            private final TextWithAccessibility screenTitle;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ScreenContentObtained(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull OrionFullScreenLoaderConfig orionFullScreenLoaderConfig) {
                super(null);
                Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
                Intrinsics.checkNotNullParameter(textWithAccessibility2, "continueButtonText");
                Intrinsics.checkNotNullParameter(orionFullScreenLoaderConfig, "loaderConfig");
                this.screenTitle = textWithAccessibility;
                this.continueButtonText = textWithAccessibility2;
                this.loaderConfig = orionFullScreenLoaderConfig;
            }

            public static /* synthetic */ ScreenContentObtained copy$default(ScreenContentObtained screenContentObtained, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, OrionFullScreenLoaderConfig orionFullScreenLoaderConfig, int i, Object obj) {
                if ((i & 1) != 0) {
                    textWithAccessibility = screenContentObtained.screenTitle;
                }
                if ((i & 2) != 0) {
                    textWithAccessibility2 = screenContentObtained.continueButtonText;
                }
                if ((i & 4) != 0) {
                    orionFullScreenLoaderConfig = screenContentObtained.loaderConfig;
                }
                return screenContentObtained.copy(textWithAccessibility, textWithAccessibility2, orionFullScreenLoaderConfig);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final TextWithAccessibility getScreenTitle() {
                return this.screenTitle;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final TextWithAccessibility getContinueButtonText() {
                return this.continueButtonText;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final OrionFullScreenLoaderConfig getLoaderConfig() {
                return this.loaderConfig;
            }

            @NotNull
            public final ScreenContentObtained copy(@NotNull TextWithAccessibility screenTitle, @NotNull TextWithAccessibility continueButtonText, @NotNull OrionFullScreenLoaderConfig loaderConfig) {
                Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
                Intrinsics.checkNotNullParameter(continueButtonText, "continueButtonText");
                Intrinsics.checkNotNullParameter(loaderConfig, "loaderConfig");
                return new ScreenContentObtained(screenTitle, continueButtonText, loaderConfig);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ScreenContentObtained)) {
                    return false;
                }
                ScreenContentObtained screenContentObtained = (ScreenContentObtained) other;
                return Intrinsics.areEqual(this.screenTitle, screenContentObtained.screenTitle) && Intrinsics.areEqual(this.continueButtonText, screenContentObtained.continueButtonText) && Intrinsics.areEqual(this.loaderConfig, screenContentObtained.loaderConfig);
            }

            @NotNull
            public final TextWithAccessibility getContinueButtonText() {
                return this.continueButtonText;
            }

            @NotNull
            public final OrionFullScreenLoaderConfig getLoaderConfig() {
                return this.loaderConfig;
            }

            @NotNull
            public final TextWithAccessibility getScreenTitle() {
                return this.screenTitle;
            }

            public int hashCode() {
                return (((this.screenTitle.hashCode() * 31) + this.continueButtonText.hashCode()) * 31) + this.loaderConfig.hashCode();
            }

            @NotNull
            public String toString() {
                return "ScreenContentObtained(screenTitle=" + this.screenTitle + ", continueButtonText=" + this.continueButtonText + ", loaderConfig=" + this.loaderConfig + ")";
            }
        }

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0012\u001a\u00020\bHÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\bHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\rR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/cancel/ui/OrionCancelPartyViewModel$UIState$SelectAllSelected;", "Lcom/disney/wdpro/ma/orion/ui/party/cancel/ui/OrionCancelPartyViewModel$UIState;", "viewTypes", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "isCancelButtonEnabled", "", "accessibilityText", "", "<init>", "(Ljava/util/List;ZLjava/lang/String;)V", "getViewTypes", "()Ljava/util/List;", "()Z", "getAccessibilityText", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class SelectAllSelected extends UIState {
            public static final int $stable = 8;

            @NotNull
            private final String accessibilityText;
            private final boolean isCancelButtonEnabled;

            @NotNull
            private final List<MADiffUtilAdapterItem> viewTypes;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SelectAllSelected(@NotNull List<? extends MADiffUtilAdapterItem> list, boolean z, @NotNull String str) {
                super(null);
                Intrinsics.checkNotNullParameter(list, "viewTypes");
                Intrinsics.checkNotNullParameter(str, "accessibilityText");
                this.viewTypes = list;
                this.isCancelButtonEnabled = z;
                this.accessibilityText = str;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ SelectAllSelected copy$default(SelectAllSelected selectAllSelected, List list, boolean z, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = selectAllSelected.viewTypes;
                }
                if ((i & 2) != 0) {
                    z = selectAllSelected.isCancelButtonEnabled;
                }
                if ((i & 4) != 0) {
                    str = selectAllSelected.accessibilityText;
                }
                return selectAllSelected.copy(list, z, str);
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> component1() {
                return this.viewTypes;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final boolean getIsCancelButtonEnabled() {
                return this.isCancelButtonEnabled;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getAccessibilityText() {
                return this.accessibilityText;
            }

            @NotNull
            public final SelectAllSelected copy(@NotNull List<? extends MADiffUtilAdapterItem> viewTypes, boolean isCancelButtonEnabled, @NotNull String accessibilityText) {
                Intrinsics.checkNotNullParameter(viewTypes, "viewTypes");
                Intrinsics.checkNotNullParameter(accessibilityText, "accessibilityText");
                return new SelectAllSelected(viewTypes, isCancelButtonEnabled, accessibilityText);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof SelectAllSelected)) {
                    return false;
                }
                SelectAllSelected selectAllSelected = (SelectAllSelected) other;
                return Intrinsics.areEqual(this.viewTypes, selectAllSelected.viewTypes) && this.isCancelButtonEnabled == selectAllSelected.isCancelButtonEnabled && Intrinsics.areEqual(this.accessibilityText, selectAllSelected.accessibilityText);
            }

            @NotNull
            public final String getAccessibilityText() {
                return this.accessibilityText;
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> getViewTypes() {
                return this.viewTypes;
            }

            public int hashCode() {
                return (((this.viewTypes.hashCode() * 31) + Boolean.hashCode(this.isCancelButtonEnabled)) * 31) + this.accessibilityText.hashCode();
            }

            public final boolean isCancelButtonEnabled() {
                return this.isCancelButtonEnabled;
            }

            @NotNull
            public String toString() {
                return "SelectAllSelected(viewTypes=" + this.viewTypes + ", isCancelButtonEnabled=" + this.isCancelButtonEnabled + ", accessibilityText=" + this.accessibilityText + ")";
            }
        }

        public /* synthetic */ UIState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private UIState() {
        }

        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\tHÆ\u0003J9\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/cancel/ui/OrionCancelPartyViewModel$UIState$CancelPlansResult;", "Lcom/disney/wdpro/ma/orion/ui/party/cancel/ui/OrionCancelPartyViewModel$UIState;", "isSuccess", "", "planIds", "", "", "isAnyPartyMemberUnselected", "throwable", "", "<init>", "(ZLjava/util/List;ZLjava/lang/Throwable;)V", "()Z", "getPlanIds", "()Ljava/util/List;", "getThrowable", "()Ljava/lang/Throwable;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class CancelPlansResult extends UIState {
            public static final int $stable = 8;
            private final boolean isAnyPartyMemberUnselected;
            private final boolean isSuccess;

            @NotNull
            private final List<String> planIds;

            @Nullable
            private final Throwable throwable;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public CancelPlansResult(boolean z, @NotNull List<String> list, boolean z2, @Nullable Throwable th) {
                super(null);
                Intrinsics.checkNotNullParameter(list, "planIds");
                this.isSuccess = z;
                this.planIds = list;
                this.isAnyPartyMemberUnselected = z2;
                this.throwable = th;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ CancelPlansResult copy$default(CancelPlansResult cancelPlansResult, boolean z, List list, boolean z2, Throwable th, int i, Object obj) {
                if ((i & 1) != 0) {
                    z = cancelPlansResult.isSuccess;
                }
                if ((i & 2) != 0) {
                    list = cancelPlansResult.planIds;
                }
                if ((i & 4) != 0) {
                    z2 = cancelPlansResult.isAnyPartyMemberUnselected;
                }
                if ((i & 8) != 0) {
                    th = cancelPlansResult.throwable;
                }
                return cancelPlansResult.copy(z, list, z2, th);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final boolean getIsSuccess() {
                return this.isSuccess;
            }

            @NotNull
            public final List<String> component2() {
                return this.planIds;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final boolean getIsAnyPartyMemberUnselected() {
                return this.isAnyPartyMemberUnselected;
            }

            @Nullable
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final Throwable getThrowable() {
                return this.throwable;
            }

            @NotNull
            public final CancelPlansResult copy(boolean isSuccess, @NotNull List<String> planIds, boolean isAnyPartyMemberUnselected, @Nullable Throwable throwable) {
                Intrinsics.checkNotNullParameter(planIds, "planIds");
                return new CancelPlansResult(isSuccess, planIds, isAnyPartyMemberUnselected, throwable);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof CancelPlansResult)) {
                    return false;
                }
                CancelPlansResult cancelPlansResult = (CancelPlansResult) other;
                return this.isSuccess == cancelPlansResult.isSuccess && Intrinsics.areEqual(this.planIds, cancelPlansResult.planIds) && this.isAnyPartyMemberUnselected == cancelPlansResult.isAnyPartyMemberUnselected && Intrinsics.areEqual(this.throwable, cancelPlansResult.throwable);
            }

            @NotNull
            public final List<String> getPlanIds() {
                return this.planIds;
            }

            @Nullable
            public final Throwable getThrowable() {
                return this.throwable;
            }

            public int hashCode() {
                int iHashCode = ((((Boolean.hashCode(this.isSuccess) * 31) + this.planIds.hashCode()) * 31) + Boolean.hashCode(this.isAnyPartyMemberUnselected)) * 31;
                Throwable th = this.throwable;
                return iHashCode + (th == null ? 0 : th.hashCode());
            }

            public final boolean isAnyPartyMemberUnselected() {
                return this.isAnyPartyMemberUnselected;
            }

            public final boolean isSuccess() {
                return this.isSuccess;
            }

            @NotNull
            public String toString() {
                return "CancelPlansResult(isSuccess=" + this.isSuccess + ", planIds=" + this.planIds + ", isAnyPartyMemberUnselected=" + this.isAnyPartyMemberUnselected + ", throwable=" + this.throwable + ")";
            }

            public /* synthetic */ CancelPlansResult(boolean z, List list, boolean z2, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(z, (i & 2) != 0 ? CollectionsKt.emptyList() : list, (i & 4) != 0 ? false : z2, (i & 8) != 0 ? null : th);
            }
        }

        @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0015\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010\u001e\u001a\u00020\nHÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003JM\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0001J\u0013\u0010!\u001a\u00020\u00052\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020'HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006("}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/cancel/ui/OrionCancelPartyViewModel$UIState$Error;", "Lcom/disney/wdpro/ma/orion/ui/party/cancel/ui/OrionCancelPartyViewModel$UIState;", "error", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;", "isCancelButtonEnabled", "", "goBackOnDismiss", "loaderConfig", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;", "throwable", "", "retryTask", "Lkotlin/Function0;", "", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;ZZLcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;Ljava/lang/Throwable;Lkotlin/jvm/functions/Function0;)V", "getError", "()Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;", "()Z", "getGoBackOnDismiss", "getLoaderConfig", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;", "getThrowable", "()Ljava/lang/Throwable;", "getRetryTask", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Error extends UIState {
            public static final int $stable = 8;

            @NotNull
            private final OrionErrors error;
            private final boolean goBackOnDismiss;
            private final boolean isCancelButtonEnabled;

            @Nullable
            private final OrionFullScreenLoaderConfig loaderConfig;

            @NotNull
            private final Function0<Unit> retryTask;

            @NotNull
            private final Throwable throwable;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Error(@NotNull OrionErrors orionErrors, boolean z, boolean z2, @Nullable OrionFullScreenLoaderConfig orionFullScreenLoaderConfig, @NotNull Throwable th, @NotNull Function0<Unit> function0) {
                super(null);
                Intrinsics.checkNotNullParameter(orionErrors, "error");
                Intrinsics.checkNotNullParameter(th, "throwable");
                Intrinsics.checkNotNullParameter(function0, "retryTask");
                this.error = orionErrors;
                this.isCancelButtonEnabled = z;
                this.goBackOnDismiss = z2;
                this.loaderConfig = orionFullScreenLoaderConfig;
                this.throwable = th;
                this.retryTask = function0;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Error copy$default(Error error, OrionErrors orionErrors, boolean z, boolean z2, OrionFullScreenLoaderConfig orionFullScreenLoaderConfig, Throwable th, Function0 function0, int i, Object obj) {
                if ((i & 1) != 0) {
                    orionErrors = error.error;
                }
                if ((i & 2) != 0) {
                    z = error.isCancelButtonEnabled;
                }
                if ((i & 4) != 0) {
                    z2 = error.goBackOnDismiss;
                }
                if ((i & 8) != 0) {
                    orionFullScreenLoaderConfig = error.loaderConfig;
                }
                if ((i & 16) != 0) {
                    th = error.throwable;
                }
                if ((i & 32) != 0) {
                    function0 = error.retryTask;
                }
                Throwable th2 = th;
                Function0 function1 = function0;
                return error.copy(orionErrors, z, z2, orionFullScreenLoaderConfig, th2, function1);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionErrors getError() {
                return this.error;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final boolean getIsCancelButtonEnabled() {
                return this.isCancelButtonEnabled;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final boolean getGoBackOnDismiss() {
                return this.goBackOnDismiss;
            }

            @Nullable
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final OrionFullScreenLoaderConfig getLoaderConfig() {
                return this.loaderConfig;
            }

            @NotNull
            /* JADX INFO: renamed from: component5, reason: from getter */
            public final Throwable getThrowable() {
                return this.throwable;
            }

            @NotNull
            public final Function0<Unit> component6() {
                return this.retryTask;
            }

            @NotNull
            public final Error copy(@NotNull OrionErrors error, boolean isCancelButtonEnabled, boolean goBackOnDismiss, @Nullable OrionFullScreenLoaderConfig loaderConfig, @NotNull Throwable throwable, @NotNull Function0<Unit> retryTask) {
                Intrinsics.checkNotNullParameter(error, "error");
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                Intrinsics.checkNotNullParameter(retryTask, "retryTask");
                return new Error(error, isCancelButtonEnabled, goBackOnDismiss, loaderConfig, throwable, retryTask);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Error)) {
                    return false;
                }
                Error error = (Error) other;
                return Intrinsics.areEqual(this.error, error.error) && this.isCancelButtonEnabled == error.isCancelButtonEnabled && this.goBackOnDismiss == error.goBackOnDismiss && Intrinsics.areEqual(this.loaderConfig, error.loaderConfig) && Intrinsics.areEqual(this.throwable, error.throwable) && Intrinsics.areEqual(this.retryTask, error.retryTask);
            }

            @NotNull
            public final OrionErrors getError() {
                return this.error;
            }

            public final boolean getGoBackOnDismiss() {
                return this.goBackOnDismiss;
            }

            @Nullable
            public final OrionFullScreenLoaderConfig getLoaderConfig() {
                return this.loaderConfig;
            }

            @NotNull
            public final Function0<Unit> getRetryTask() {
                return this.retryTask;
            }

            @NotNull
            public final Throwable getThrowable() {
                return this.throwable;
            }

            public int hashCode() {
                int iHashCode = ((((this.error.hashCode() * 31) + Boolean.hashCode(this.isCancelButtonEnabled)) * 31) + Boolean.hashCode(this.goBackOnDismiss)) * 31;
                OrionFullScreenLoaderConfig orionFullScreenLoaderConfig = this.loaderConfig;
                return ((((iHashCode + (orionFullScreenLoaderConfig == null ? 0 : orionFullScreenLoaderConfig.hashCode())) * 31) + this.throwable.hashCode()) * 31) + this.retryTask.hashCode();
            }

            public final boolean isCancelButtonEnabled() {
                return this.isCancelButtonEnabled;
            }

            @NotNull
            public String toString() {
                return "Error(error=" + this.error + ", isCancelButtonEnabled=" + this.isCancelButtonEnabled + ", goBackOnDismiss=" + this.goBackOnDismiss + ", loaderConfig=" + this.loaderConfig + ", throwable=" + this.throwable + ", retryTask=" + this.retryTask + ")";
            }

            public /* synthetic */ Error(OrionErrors orionErrors, boolean z, boolean z2, OrionFullScreenLoaderConfig orionFullScreenLoaderConfig, Throwable th, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(orionErrors, z, (i & 4) != 0 ? true : z2, (i & 8) != 0 ? null : orionFullScreenLoaderConfig, th, (i & 32) != 0 ? new Function0() { // from class: com.disney.wdpro.ma.orion.ui.party.cancel.ui.g
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                } : function0);
            }
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.party.cancel.ui.OrionCancelPartyViewModel$cancelPlan$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.party.cancel.ui.OrionCancelPartyViewModel$cancelPlan$1", f = "OrionCancelPartyViewModel.kt", i = {0, 0, 0, 0}, l = {OppErrorCodes.DISNEY_ERR_CODE_INIT_FAILED}, m = "invokeSuspend", n = {"crashHelper$iv", "planIds", "$i$f$runCatchingWith", "$i$a$-runCatchingWith-OrionCancelPartyViewModel$cancelPlan$1$1"}, s = {"L$0", "L$2", "I$0", "I$1"}, v = 1)
    @SourceDebugExtension({"SMAP\nOrionCancelPartyViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionCancelPartyViewModel.kt\ncom/disney/wdpro/ma/orion/ui/party/cancel/ui/OrionCancelPartyViewModel$cancelPlan$1\n+ 2 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n+ 3 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n*L\n1#1,403:1\n27#2,2:404\n29#2,3:410\n62#3,2:406\n71#3,2:408\n*S KotlinDebug\n*F\n+ 1 OrionCancelPartyViewModel.kt\ncom/disney/wdpro/ma/orion/ui/party/cancel/ui/OrionCancelPartyViewModel$cancelPlan$1\n*L\n208#1:404,2\n208#1:410,3\n211#1:406,2\n218#1:408,2\n*E\n"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionCancelPartyViewModel.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Exception exc;
            o oVar;
            OrionCancelPartyViewModel orionCancelPartyViewModel;
            List<String> list;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    oVar = OrionCancelPartyViewModel.this.crashHelper;
                    orionCancelPartyViewModel = OrionCancelPartyViewModel.this;
                    List<String> selectedGuestsPlanIds = orionCancelPartyViewModel.partyManager.getSelectedGuestsPlanIds();
                    CancelPlansRepository cancelPlansRepository = orionCancelPartyViewModel.cancelPlansRepository;
                    this.L$0 = oVar;
                    this.L$1 = orionCancelPartyViewModel;
                    this.L$2 = selectedGuestsPlanIds;
                    this.I$0 = 0;
                    this.I$1 = 0;
                    this.label = 1;
                    Object objCancelPlans = cancelPlansRepository.cancelPlans(selectedGuestsPlanIds, this);
                    if (objCancelPlans == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    list = selectedGuestsPlanIds;
                    obj = objCancelPlans;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    List<String> list2 = (List) this.L$2;
                    orionCancelPartyViewModel = (OrionCancelPartyViewModel) this.L$1;
                    oVar = (o) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    list = list2;
                }
                o oVar2 = oVar;
                try {
                    Result.Success success = (Result) obj;
                    if (success instanceof Result.Success) {
                        orionCancelPartyViewModel.entitlementRepository.invalidateCache();
                        orionCancelPartyViewModel.stateLiveData.setValue(new UIState.CancelPlansResult(true, list, !orionCancelPartyViewModel.partyManager.getUnselectedParty().isEmpty(), null, 8, null));
                    }
                    if (success instanceof Result.Failure) {
                        ((Result.Failure) success).getException().printStackTrace();
                        orionCancelPartyViewModel.stateLiveData.setValue(new UIState.CancelPlansResult(false, null, false, null, 14, null));
                    }
                    new Result.Success(success);
                } catch (Exception e) {
                    exc = e;
                    oVar = oVar2;
                    oVar.recordHandledException(exc);
                    new Result.Failure(exc);
                }
            } catch (Exception e2) {
                exc = e2;
            }
            OrionCancelPartyViewModel.this.analyticsHelper.trackActionContinue(OrionCancelPartyViewModel.this.partyManager.getSelectedPartyCount(), OrionCancelPartyViewModel.this.partyManager.getUnselectedParty().size(), null);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.party.cancel.ui.OrionCancelPartyViewModel$onEntitlementDetailsReceived$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.party.cancel.ui.OrionCancelPartyViewModel", f = "OrionCancelPartyViewModel.kt", i = {0, 0, 0, 0, 0}, l = {270}, m = "onEntitlementDetailsReceived", n = {"entitlementDetails", ServicesConstants.PRODUCT_TYPE, "experienceFacility", OrionDeepLinkConstants.ID_KEY, "facilityInfo"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"}, v = 1)
    static final class C01341 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        C01341(Continuation<? super C01341> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OrionCancelPartyViewModel.this.onEntitlementDetailsReceived(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.party.cancel.ui.OrionCancelPartyViewModel$retrieveEntitlementDetails$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.party.cancel.ui.OrionCancelPartyViewModel$retrieveEntitlementDetails$1", f = "OrionCancelPartyViewModel.kt", i = {0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1}, l = {245, 247}, m = "invokeSuspend", n = {"crashHelper$iv", "$i$f$runCatchingWith", "$i$a$-runCatchingWith-OrionCancelPartyViewModel$retrieveEntitlementDetails$1$1", "crashHelper$iv", "result", "$this$onSuccess$iv", "it", "$i$f$runCatchingWith", "$i$a$-runCatchingWith-OrionCancelPartyViewModel$retrieveEntitlementDetails$1$1", "$i$f$onSuccess", "$i$a$-onSuccess-OrionCancelPartyViewModel$retrieveEntitlementDetails$1$1$1"}, s = {"L$0", "I$0", "I$1", "L$0", "L$2", "L$3", "L$4", "I$0", "I$1", "I$2", "I$3"}, v = 1)
    @SourceDebugExtension({"SMAP\nOrionCancelPartyViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionCancelPartyViewModel.kt\ncom/disney/wdpro/ma/orion/ui/party/cancel/ui/OrionCancelPartyViewModel$retrieveEntitlementDetails$1\n+ 2 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n+ 3 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n*L\n1#1,403:1\n27#2,2:404\n29#2,3:410\n62#3,2:406\n71#3,2:408\n*S KotlinDebug\n*F\n+ 1 OrionCancelPartyViewModel.kt\ncom/disney/wdpro/ma/orion/ui/party/cancel/ui/OrionCancelPartyViewModel$retrieveEntitlementDetails$1\n*L\n244#1:404,2\n244#1:410,3\n246#1:406,2\n248#1:408,2\n*E\n"})
    static final class C01351 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $planId;
        final /* synthetic */ OrionProductType $productType;
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01351(String str, OrionProductType orionProductType, Continuation<? super C01351> continuation) {
            super(2, continuation);
            this.$planId = str;
            this.$productType = orionProductType;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionCancelPartyViewModel.this.new C01351(this.$planId, this.$productType, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:35:0x00bb A[Catch: Exception -> 0x0028, TryCatch #1 {Exception -> 0x0028, blocks: (B:7:0x0023, B:33:0x00b7, B:35:0x00bb, B:36:0x00da), top: B:43:0x0023 }] */
        public final Object invokeSuspend(Object obj) {
            o oVar;
            OrionCancelPartyViewModel orionCancelPartyViewModel;
            Object entitlementDetails;
            int i;
            OrionProductType orionProductType;
            int i2;
            o oVar2;
            Result result;
            Result result2;
            OrionCancelPartyViewModel orionCancelPartyViewModel2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i3 = this.label;
            if (i3 == 0) {
                ResultKt.throwOnFailure(obj);
                oVar = OrionCancelPartyViewModel.this.crashHelper;
                orionCancelPartyViewModel = OrionCancelPartyViewModel.this;
                String str = this.$planId;
                OrionProductType orionProductType2 = this.$productType;
                try {
                    MADetailsEntitlementRepository mADetailsEntitlementRepository = orionCancelPartyViewModel.entitlementRepository;
                    this.L$0 = oVar;
                    this.L$1 = orionCancelPartyViewModel;
                    this.L$2 = orionProductType2;
                    this.I$0 = 0;
                    this.I$1 = 0;
                    this.label = 1;
                    entitlementDetails = mADetailsEntitlementRepository.getEntitlementDetails(str, this);
                    if (entitlementDetails != coroutine_suspended) {
                        i = 0;
                        orionProductType = orionProductType2;
                        i2 = 0;
                    }
                    return coroutine_suspended;
                } catch (Exception e) {
                    e = e;
                    oVar2 = oVar;
                    oVar2.recordHandledException(e);
                    new Result.Failure(e);
                }
            } else {
                if (i3 != 1) {
                    if (i3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    result2 = (Result) this.L$3;
                    orionCancelPartyViewModel2 = (OrionCancelPartyViewModel) this.L$1;
                    oVar2 = (o) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        result = result2;
                        orionCancelPartyViewModel = orionCancelPartyViewModel2;
                        if (result instanceof Result.Failure) {
                            orionCancelPartyViewModel.stateLiveData.setValue(new UIState.Error(new OrionErrors.General(false), false, false, null, ((Result.Failure) result).getException(), null, 44, null));
                        }
                        new Result.Success(result);
                    } catch (Exception e2) {
                        e = e2;
                        oVar2.recordHandledException(e);
                        new Result.Failure(e);
                    }
                    return Unit.INSTANCE;
                }
                int i4 = this.I$1;
                int i5 = this.I$0;
                OrionProductType orionProductType3 = (OrionProductType) this.L$2;
                OrionCancelPartyViewModel orionCancelPartyViewModel3 = (OrionCancelPartyViewModel) this.L$1;
                o oVar3 = (o) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    orionProductType = orionProductType3;
                    orionCancelPartyViewModel = orionCancelPartyViewModel3;
                    i = i4;
                    oVar = oVar3;
                    i2 = i5;
                    entitlementDetails = obj;
                } catch (Exception e3) {
                    e = e3;
                    oVar2 = oVar3;
                    oVar2.recordHandledException(e);
                    new Result.Failure(e);
                }
            }
            result = (Result) entitlementDetails;
            if (result instanceof Result.Success) {
                MAEntitlementDetails mAEntitlementDetails = (MAEntitlementDetails) ((Result.Success) result).getData();
                this.L$0 = oVar;
                this.L$1 = orionCancelPartyViewModel;
                this.L$2 = SpillingKt.nullOutSpilledVariable(result);
                this.L$3 = result;
                this.L$4 = SpillingKt.nullOutSpilledVariable(mAEntitlementDetails);
                this.I$0 = i2;
                this.I$1 = i;
                this.I$2 = 0;
                this.I$3 = 0;
                this.label = 2;
                if (orionCancelPartyViewModel.onEntitlementDetailsReceived(mAEntitlementDetails, orionProductType, this) != coroutine_suspended) {
                    oVar2 = oVar;
                    result2 = result;
                    orionCancelPartyViewModel2 = orionCancelPartyViewModel;
                    result = result2;
                    orionCancelPartyViewModel = orionCancelPartyViewModel2;
                }
                return coroutine_suspended;
            }
            oVar2 = oVar;
            if (result instanceof Result.Failure) {
                orionCancelPartyViewModel.stateLiveData.setValue(new UIState.Error(new OrionErrors.General(false), false, false, null, ((Result.Failure) result).getException(), null, 44, null));
            }
            new Result.Success(result);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.party.cancel.ui.OrionCancelPartyViewModel$retrieveFacilityData$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/orion/ui/party/cancel/ui/OrionCancelPartyViewModel$FacilityData;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/orion/ui/party/cancel/ui/OrionCancelPartyViewModel$FacilityData;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.party.cancel.ui.OrionCancelPartyViewModel$retrieveFacilityData$2", f = "OrionCancelPartyViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super FacilityData>, Object> {
        final /* synthetic */ OrionFacilityInfo $facilityInfo;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.party.cancel.ui.OrionCancelPartyViewModel$retrieveFacilityData$2$1, reason: invalid class name */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<String> {
            AnonymousClass1(Object obj) {
                super(0, obj, Class.class, "getTypeName", "getTypeName()Ljava/lang/String;", 0);
            }

            public final String invoke() {
                return ((Class) ((CallableReference) this).receiver).getTypeName();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(OrionFacilityInfo orionFacilityInfo, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$facilityInfo = orionFacilityInfo;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionCancelPartyViewModel.this.new AnonymousClass2(this.$facilityInfo, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Result.Success successFindWithId = OrionCancelPartyViewModel.this.facilityRepository.findWithId(this.$facilityInfo.getDbId());
            if (!(successFindWithId instanceof Result.Success)) {
                if (!(successFindWithId instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                OrionCancelPartyViewModel.this.crashHelper.recordHandledException(((Result.Failure) successFindWithId).getException());
                return null;
            }
            MAFacility.MAAttraction mAAttraction = (MAFacility) successFindWithId.getData();
            if (mAAttraction instanceof MAFacility.MAAttraction) {
                MAFacility.MAAttraction mAAttraction2 = mAAttraction;
                return new FacilityData(mAAttraction2.getName(), mAAttraction2.getParkName(), mAAttraction2.getParkId(), mAAttraction2.getOneSourceId(), mAAttraction2.getOneSourceId());
            }
            if (mAAttraction instanceof MAFacility.MAEntertainment) {
                MAFacility.MAEntertainment mAEntertainment = (MAFacility.MAEntertainment) mAAttraction;
                return new FacilityData(mAEntertainment.getName(), mAEntertainment.getParkName(), mAEntertainment.getParkId(), mAEntertainment.getOneSourceId(), mAEntertainment.getOneSourceId());
            }
            OrionCancelPartyViewModel.this.crashHelper.recordHandledException(new IllegalStateException("MAFacility type not supported" + new AnonymousClass1(mAAttraction.getClass())));
            return null;
        }

        public final Object invoke(p0 p0Var, Continuation<? super FacilityData> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public OrionCancelPartyViewModel(@NotNull x xVar, @NotNull OrionCancelPartyScreenContentRepository orionCancelPartyScreenContentRepository, @NotNull MAFacilityRepository mAFacilityRepository, @NotNull MADetailsEntitlementRepository mADetailsEntitlementRepository, @NotNull CancelPlansRepository cancelPlansRepository, @NotNull o oVar, @NotNull OrionCancelPartyAnalyticsHelper orionCancelPartyAnalyticsHelper, @NotNull OrionCancelPartyManager orionCancelPartyManager, @NotNull OrionPartyViewTypeFactoryProvider orionPartyViewTypeFactoryProvider, @NotNull OrionPartyProductFlowFactory orionPartyProductFlowFactory, @NotNull OrionPartyGuestNameFormatter orionPartyGuestNameFormatter, @NotNull OrionPartyScreenConfig orionPartyScreenConfig, @NotNull OrionPartyAccessibilityEligibleGuestHelper orionPartyAccessibilityEligibleGuestHelper, @NotNull OrionGenieOnboarding orionGenieOnboarding) {
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(orionCancelPartyScreenContentRepository, "screenContentRepository");
        Intrinsics.checkNotNullParameter(mAFacilityRepository, "facilityRepository");
        Intrinsics.checkNotNullParameter(mADetailsEntitlementRepository, "entitlementRepository");
        Intrinsics.checkNotNullParameter(cancelPlansRepository, "cancelPlansRepository");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(orionCancelPartyAnalyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(orionCancelPartyManager, "partyManager");
        Intrinsics.checkNotNullParameter(orionPartyViewTypeFactoryProvider, "viewTypeFactoryProvider");
        Intrinsics.checkNotNullParameter(orionPartyProductFlowFactory, "productFlowFactory");
        Intrinsics.checkNotNullParameter(orionPartyGuestNameFormatter, "nameFormatter");
        Intrinsics.checkNotNullParameter(orionPartyScreenConfig, "screenConfig");
        Intrinsics.checkNotNullParameter(orionPartyAccessibilityEligibleGuestHelper, "accessibilityEligibleGuestHelper");
        Intrinsics.checkNotNullParameter(orionGenieOnboarding, "orionGenieOnboarding");
        this.time = xVar;
        this.screenContentRepository = orionCancelPartyScreenContentRepository;
        this.facilityRepository = mAFacilityRepository;
        this.entitlementRepository = mADetailsEntitlementRepository;
        this.cancelPlansRepository = cancelPlansRepository;
        this.crashHelper = oVar;
        this.analyticsHelper = orionCancelPartyAnalyticsHelper;
        this.partyManager = orionCancelPartyManager;
        this.viewTypeFactoryProvider = orionPartyViewTypeFactoryProvider;
        this.productFlowFactory = orionPartyProductFlowFactory;
        this.nameFormatter = orionPartyGuestNameFormatter;
        this.screenConfig = orionPartyScreenConfig;
        this.accessibilityEligibleGuestHelper = orionPartyAccessibilityEligibleGuestHelper;
        this.orionGenieOnboarding = orionGenieOnboarding;
        this.stateLiveData = new r0<>();
    }

    private final List<MADiffUtilAdapterItem> getViewTypes() {
        OrionPartyViewTypeFactory orionPartyViewTypeFactory = this.viewTypeFactory;
        OrionPartyProductFlowFactory.OrionPartyProductFlow orionPartyProductFlow = null;
        if (orionPartyViewTypeFactory == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewTypeFactory");
            orionPartyViewTypeFactory = null;
        }
        OrionPartyProductFlowFactory.OrionPartyProductFlow orionPartyProductFlow2 = this.productFlow;
        if (orionPartyProductFlow2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("productFlow");
        } else {
            orionPartyProductFlow = orionPartyProductFlow2;
        }
        return orionPartyViewTypeFactory.create(orionPartyProductFlow, new OrionPartyGuestListProvider.CancelPartyGuestListProvider(this.partyManager.getSelectedParty(), this.partyManager.getUnselectedParty()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initFlow$lambda$0(OrionCancelPartyViewModel orionCancelPartyViewModel, OrionCancelPartyNavData orionCancelPartyNavData, OrionCancelPartyScreenContent orionCancelPartyScreenContent) {
        Intrinsics.checkNotNullParameter(orionCancelPartyScreenContent, "screenContent");
        orionCancelPartyViewModel.screenContent = orionCancelPartyScreenContent;
        orionCancelPartyViewModel.viewTypeFactory = orionCancelPartyViewModel.viewTypeFactoryProvider.getPartyScreenFactory(new OrionPartyViewTypeFactoryProvider.MAPartyScreenType.CancelParty(orionCancelPartyScreenContent));
        orionCancelPartyViewModel.stateLiveData.setValue(new UIState.ScreenContentObtained(orionCancelPartyScreenContent.getPageTitle(), orionCancelPartyScreenContent.getContinueCTA(), new OrionFullScreenLoaderConfig(false, orionCancelPartyScreenContent.getLoader().getText(), R.style.OrionOnlyFadeOutAnimation, null, null, null, 56, null)));
        orionCancelPartyViewModel.retrieveEntitlementDetails(orionCancelPartyNavData.getPlanId(), orionCancelPartyNavData.getProductType());
        return Unit.INSTANCE;
    }

    private final List<OrionCancelPartyUIModel> mapToUiModel(List<MAEntitlementGuestDetails> list, boolean z) {
        List<MAEntitlementGuestDetails> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (MAEntitlementGuestDetails mAEntitlementGuestDetails : list2) {
            MAImageCropStrategy mAImageCropStrategy = z ? MAImageCropStrategy.NONE : MAImageCropStrategy.CIRCULAR;
            String guestId = mAEntitlementGuestDetails.getGuestId();
            String planId = mAEntitlementGuestDetails.getPlanId();
            if (planId == null) {
                planId = "";
            }
            String str = planId;
            Boolean active = mAEntitlementGuestDetails.getActive();
            boolean zBooleanValue = active != null ? active.booleanValue() : false;
            MAAssetType.MAImageAsset mAImageAsset = new MAAssetType.MAImageAsset(mAEntitlementGuestDetails.getAvatarImage(), mAImageCropStrategy);
            boolean z2 = mAEntitlementGuestDetails.getMepSerialNumber() != null;
            MAEntitlementGuestDetails.MAEntitlementGuestTicketType guestTicketType = mAEntitlementGuestDetails.getGuestTicketType();
            arrayList.add(new OrionCancelPartyUIModel(str, guestId, false, zBooleanValue, mAImageAsset, this.nameFormatter.formatFullName(mAEntitlementGuestDetails.getFirstName(), mAEntitlementGuestDetails.getLastName(), mAEntitlementGuestDetails.getActive(), mAEntitlementGuestDetails.getMepSerialNumber(), mAEntitlementGuestDetails.getGuestId(), z, z), z2, guestTicketType != null ? toOrionAdmissionType(guestTicketType) : null, null, null, 768, null));
        }
        return arrayList;
    }

    private final void onAllGuestDetailsReceived(List<MAEntitlementGuestDetails> guests) {
        this.partyManager.initPartyManager(mapToUiModel(guests, this.screenConfig.getUsesAdmissionTypeIcons()));
        this.stateLiveData.setValue(new UIState.AllGuestRetrieved(getViewTypes()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object onEntitlementDetailsReceived(MAEntitlementDetails mAEntitlementDetails, OrionProductType orionProductType, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
        C01341 c01341;
        MAEntitlementDetails mAEntitlementDetails2;
        OrionFacilityInfo orionFacilityInfo;
        if (continuation instanceof C01341) {
            c01341 = (C01341) continuation;
            int i = c01341.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01341.label = i - Integer.MIN_VALUE;
            } else {
                c01341 = new C01341(continuation);
            }
        } else {
            c01341 = new C01341(continuation);
        }
        Object objRetrieveFacilityData = c01341.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01341.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objRetrieveFacilityData);
            Facility experienceFacility = mAEntitlementDetails.getExperienceFacility();
            if (experienceFacility != null) {
                String id = experienceFacility.getId();
                Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
                String strSubstringBefore$default = StringsKt.substringBefore$default(id, ";", (String) null, 2, (Object) null);
                String type = experienceFacility.getType().getType();
                Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                OrionFacilityInfo orionFacilityInfo2 = new OrionFacilityInfo(strSubstringBefore$default, type, null, 4, null);
                OrionPartyProductFlowFactory orionPartyProductFlowFactory = this.productFlowFactory;
                OrionCancelPartyScreenContent orionCancelPartyScreenContent = this.screenContent;
                if (orionCancelPartyScreenContent == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                    orionCancelPartyScreenContent = null;
                }
                TextWithAccessibility genieProductText = orionCancelPartyScreenContent.getGenieProductText();
                OrionCancelPartyScreenContent orionCancelPartyScreenContent2 = this.screenContent;
                if (orionCancelPartyScreenContent2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                    orionCancelPartyScreenContent2 = null;
                }
                this.productFlow = orionPartyProductFlowFactory.createProductFlow(orionProductType, orionFacilityInfo2, genieProductText, orionCancelPartyScreenContent2.getProductCancellationCallOut().getAccessibilityText());
                c01341.L$0 = mAEntitlementDetails;
                c01341.L$1 = SpillingKt.nullOutSpilledVariable(orionProductType);
                c01341.L$2 = SpillingKt.nullOutSpilledVariable(experienceFacility);
                c01341.L$3 = SpillingKt.nullOutSpilledVariable(strSubstringBefore$default);
                c01341.L$4 = orionFacilityInfo2;
                c01341.label = 1;
                objRetrieveFacilityData = retrieveFacilityData(orionFacilityInfo2, c01341);
                if (objRetrieveFacilityData == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mAEntitlementDetails2 = mAEntitlementDetails;
                orionFacilityInfo = orionFacilityInfo2;
            } else {
                this.stateLiveData.setValue(new UIState.Error(new OrionErrors.General(false), false, false, null, MAStackTraceAtCurrentLocation.Companion.getThrowable(), null, 44, null));
            }
            return Unit.INSTANCE;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        orionFacilityInfo = (OrionFacilityInfo) c01341.L$4;
        MAEntitlementDetails mAEntitlementDetails3 = (MAEntitlementDetails) c01341.L$0;
        ResultKt.throwOnFailure(objRetrieveFacilityData);
        mAEntitlementDetails2 = mAEntitlementDetails3;
        FacilityData facilityData = (FacilityData) objRetrieveFacilityData;
        if (facilityData != null) {
            this.analyticsHelper.init(facilityData.getProductName(), facilityData.getParkName(), facilityData.getProductId(), TimeExtensionsKt.toLocalDate(this.time), mAEntitlementDetails2);
        }
        onAllGuestDetailsReceived(sortGuestsIfNecessary(mAEntitlementDetails2.getGuests()));
        trackScreenLoadAnalytics(mAEntitlementDetails2.getGuests(), facilityData != null ? facilityData.getParkId() : null, orionFacilityInfo);
        return Unit.INSTANCE;
    }

    private final f2 retrieveEntitlementDetails(String planId, OrionProductType productType) {
        return i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C01351(planId, productType, null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object retrieveFacilityData(OrionFacilityInfo orionFacilityInfo, Continuation<? super FacilityData> continuation) {
        return i.g(g1.b(), new AnonymousClass2(orionFacilityInfo, null), continuation);
    }

    private final void retrieveScreenContent(Function1<? super OrionCancelPartyScreenContent, Unit> onSuccessTask) {
        Result.Success screenContent = this.screenContentRepository.getScreenContent();
        if (screenContent instanceof Result.Success) {
            onSuccessTask.invoke((OrionCancelPartyScreenContent) screenContent.getData());
        }
        if (screenContent instanceof Result.Failure) {
            boolean z = false;
            boolean z2 = false;
            OrionFullScreenLoaderConfig orionFullScreenLoaderConfig = null;
            this.stateLiveData.setValue(new UIState.Error(new OrionErrors.General(false), z, z2, orionFullScreenLoaderConfig, ((Result.Failure) screenContent).getException(), null, 44, null));
        }
    }

    private final List<MAEntitlementGuestDetails> sortGuestsIfNecessary(List<MAEntitlementGuestDetails> guests) {
        return this.screenConfig.getUsesAdmissionTypeIcons() ? CollectionsKt.sortedWith(guests, new Comparator() { // from class: com.disney.wdpro.ma.orion.ui.party.cancel.ui.OrionCancelPartyViewModel$sortGuestsIfNecessary$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((MAEntitlementGuestDetails) t).getFirstName(), ((MAEntitlementGuestDetails) t2).getFirstName());
            }
        }) : guests;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final OrionAdmissionType toOrionAdmissionType(MAEntitlementGuestDetails.MAEntitlementGuestTicketType mAEntitlementGuestTicketType) throws NoWhenBranchMatchedException {
        if (mAEntitlementGuestTicketType instanceof MAEntitlementGuestDetails.MAEntitlementGuestTicketType.Ticket) {
            return OrionAdmissionType.TICKET;
        }
        if (mAEntitlementGuestTicketType instanceof MAEntitlementGuestDetails.MAEntitlementGuestTicketType.Pass) {
            return OrionAdmissionType.PASS;
        }
        if (mAEntitlementGuestTicketType instanceof MAEntitlementGuestDetails.MAEntitlementGuestTicketType.Special) {
            return OrionAdmissionType.SPECIAL_EVENT;
        }
        if (!(mAEntitlementGuestTicketType instanceof MAEntitlementGuestDetails.MAEntitlementGuestTicketType.Unknown)) {
            throw new NoWhenBranchMatchedException();
        }
        this.crashHelper.recordHandledException(new IllegalStateException("Unknown Guest Ticket Type: " + mAEntitlementGuestTicketType.getId()));
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void trackScreenLoadAnalytics(List<MAEntitlementGuestDetails> guests, String parkId, OrionFacilityInfo facilityInfo) throws NoWhenBranchMatchedException {
        int i;
        int i2;
        OrionPartyEVarBuilder.OrionFlowEVar36Data individualEVar36Data;
        List<MAEntitlementGuestDetails> list = guests;
        boolean z = list instanceof Collection;
        boolean z2 = false;
        if (z && list.isEmpty()) {
            i = 0;
        } else {
            Iterator<T> it = list.iterator();
            int i3 = 0;
            while (it.hasNext()) {
                if (((MAEntitlementGuestDetails) it.next()).getCanCancel() && (i3 = i3 + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
            i = i3;
        }
        if (z && list.isEmpty()) {
            i2 = 0;
        } else {
            Iterator<T> it2 = list.iterator();
            int i4 = 0;
            while (it2.hasNext()) {
                if (!((MAEntitlementGuestDetails) it2.next()).getCanCancel() && (i4 = i4 + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
            i2 = i4;
        }
        OrionCancelPartyAnalyticsHelper orionCancelPartyAnalyticsHelper = this.analyticsHelper;
        boolean zIsParkOnboarded = this.orionGenieOnboarding.isParkOnboarded(parkId == null ? "" : parkId);
        if (!z || !list.isEmpty()) {
            Iterator<T> it3 = list.iterator();
            while (it3.hasNext()) {
                if (((MAEntitlementGuestDetails) it3.next()).isOwner()) {
                    z2 = true;
                    break;
                }
            }
        }
        boolean z3 = z2;
        int size = guests.size();
        String id = facilityInfo.getId();
        OrionPartyProductFlowFactory.OrionPartyProductFlow orionPartyProductFlow = this.productFlow;
        if (orionPartyProductFlow == null) {
            Intrinsics.throwUninitializedPropertyAccessException("productFlow");
            orionPartyProductFlow = null;
        }
        if (orionPartyProductFlow instanceof OrionPartyProductFlowFactory.OrionPartyProductFlow.OrionFlex) {
            individualEVar36Data = new OrionPartyEVarBuilder.OrionFlowEVar36Data.FlexEVar36Data(facilityInfo);
        } else if (orionPartyProductFlow instanceof OrionPartyProductFlowFactory.OrionPartyProductFlow.OrionGenie) {
            individualEVar36Data = OrionPartyEVarBuilder.OrionFlowEVar36Data.GeniePurchaseEVar36Data.INSTANCE;
        } else {
            if (!(orionPartyProductFlow instanceof OrionPartyProductFlowFactory.OrionPartyProductFlow.OrionIndividual)) {
                throw new NoWhenBranchMatchedException();
            }
            individualEVar36Data = new OrionPartyEVarBuilder.OrionFlowEVar36Data.IndividualEVar36Data(facilityInfo);
        }
        orionCancelPartyAnalyticsHelper.trackStateCancelSelectionScreenLoad(zIsParkOnboarded, z3, size, id, individualEVar36Data, i, i2);
    }

    @NotNull
    public final f2 cancelPlan() {
        return i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(null), 3, (Object) null);
    }

    @NotNull
    public final m0<UIState> getStateChanges() {
        return this.stateLiveData;
    }

    public final void initFlow(@NotNull final OrionCancelPartyNavData navData) {
        Intrinsics.checkNotNullParameter(navData, "navData");
        retrieveScreenContent(new Function1() { // from class: com.disney.wdpro.ma.orion.ui.party.cancel.ui.f
            public final Object invoke(Object obj) {
                return OrionCancelPartyViewModel.initFlow$lambda$0(this.a, navData, (OrionCancelPartyScreenContent) obj);
            }
        });
    }

    public final void onResumeFlow() {
        r0<UIState> r0Var = this.stateLiveData;
        List<MADiffUtilAdapterItem> viewTypes = getViewTypes();
        OrionCancelPartyScreenContent orionCancelPartyScreenContent = this.screenContent;
        OrionCancelPartyScreenContent orionCancelPartyScreenContent2 = null;
        if (orionCancelPartyScreenContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionCancelPartyScreenContent = null;
        }
        TextWithAccessibility pageTitle = orionCancelPartyScreenContent.getPageTitle();
        OrionCancelPartyScreenContent orionCancelPartyScreenContent3 = this.screenContent;
        if (orionCancelPartyScreenContent3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
        } else {
            orionCancelPartyScreenContent2 = orionCancelPartyScreenContent3;
        }
        r0Var.setValue(new UIState.ResumeScreenState(viewTypes, pageTitle, orionCancelPartyScreenContent2.getContinueCTA(), this.partyManager.hasSelectedGuests()));
    }

    public final void selectAll(boolean isSelected) {
        this.partyManager.setAllPartyMembers(isSelected);
        OrionPartyAccessibilityEligibleGuestHelper orionPartyAccessibilityEligibleGuestHelper = this.accessibilityEligibleGuestHelper;
        OrionCancelPartyScreenContent orionCancelPartyScreenContent = this.screenContent;
        if (orionCancelPartyScreenContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionCancelPartyScreenContent = null;
        }
        this.stateLiveData.setValue(new UIState.SelectAllSelected(getViewTypes(), this.partyManager.hasSelectedGuests(), orionPartyAccessibilityEligibleGuestHelper.getSelectAllMessage(orionCancelPartyScreenContent.getSelectAllCta(), isSelected)));
        this.analyticsHelper.trackActionSelectAllSelection(isSelected, this.partyManager.getTotalGuestCount(), this.partyManager.getSelectedPartyCount());
    }

    public final void selectGuest(@NotNull String guestId, boolean isSelected) {
        String displayedText;
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        this.partyManager.selectGuest(guestId, isSelected);
        int selectedPartyCount = this.partyManager.getSelectedPartyCount();
        OrionCancelPartyUIModel guest = this.partyManager.getGuest(guestId);
        if (guest == null || (displayedText = guest.getDisplayedText()) == null) {
            displayedText = "";
        }
        OrionPartyAccessibilityEligibleGuestHelper orionPartyAccessibilityEligibleGuestHelper = this.accessibilityEligibleGuestHelper;
        OrionPartyAccessibilityScreenContent orionPartyAccessibilityScreenContent = this.screenContent;
        if (orionPartyAccessibilityScreenContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionPartyAccessibilityScreenContent = null;
        }
        this.stateLiveData.setValue(new UIState.GuestSelected(getViewTypes(), this.partyManager.hasSelectedGuests(), this.accessibilityEligibleGuestHelper.getFocusId(isSelected, selectedPartyCount), orionPartyAccessibilityEligibleGuestHelper.getGuestOnClickMessage(isSelected, displayedText, selectedPartyCount, orionPartyAccessibilityScreenContent)));
        this.analyticsHelper.trackActionGuestSelection(isSelected);
    }
}
