package com.disney.wdpro.ma.orion.ui.party.change.ui;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.ma.orion.cms.dynamicdata.party.OrionPartyAccessibilityScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.party.OrionPartySelectionScreenContent;
import com.disney.wdpro.ma.orion.domain.repositories.guest.OrionGuestsRepository;
import com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionDiffPricingSegmentExtensions;
import com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuestModel;
import com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuests;
import com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionSegment;
import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionProductType;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionExternalDeepLinkFactory;
import com.disney.wdpro.ma.orion.ui.common.enums.OrionAdmissionType;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFullScreenLoaderConfig;
import com.disney.wdpro.ma.orion.ui.common.transformers.OrionSegmentToMAPricingSegmentsSectionDataMapper;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrors;
import com.disney.wdpro.ma.orion.ui.party.change.analytics.OrionChangePartyAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.party.change.navigation.OrionChangePartyActivityResult;
import com.disney.wdpro.ma.orion.ui.party.change.navigation.OrionChangePartyNavData;
import com.disney.wdpro.ma.orion.ui.party.change.navigation.OrionFinishChangePartyActivityHelper;
import com.disney.wdpro.ma.orion.ui.party.common.MaxPartyState;
import com.disney.wdpro.ma.orion.ui.party.common.OrionMaxPartyLimiter;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyGuestListProvider;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyManager;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyUIModel;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyViewTypeFactory;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyViewTypeFactoryProvider;
import com.disney.wdpro.ma.orion.ui.party.common.accessibility.OrionPartyAccessibilityEligibleGuestHelper;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.common.OrionPartyProductFlowFactory;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.factories.screen.OrionUnableToDisplayScreenFactory;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.guest.OrionPartySelectUIModel;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.mappers.OrionGuestToOrionPartySelectUIMapper;
import com.disney.wdpro.ma.orion.ui.pricing_segments.adapter.delegates.models.MAPricingSegmentsSectionData;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.MAStackTraceAtCurrentLocation;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MAScreenContentRepository;
import com.disney.wdpro.ma.support.facility.FacilityExtensionsKt;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yn.l;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u008c\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u0089\u0001B\u0097\u0001\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010#\u001a\u00020\"\u0012\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'J'\u0010.\u001a\u00020-*\b\u0012\u0004\u0012\u00020)0(2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020+0*H\u0002¢\u0006\u0004\b.\u0010/J\u0013\u00101\u001a\u00020)*\u000200H\u0002¢\u0006\u0004\b1\u00102J\u001d\u00106\u001a\u0002042\f\u00105\u001a\b\u0012\u0004\u0012\u00020403H\u0002¢\u0006\u0004\b6\u00107J\u0019\u00109\u001a\u0002042\b\b\u0002\u00108\u001a\u00020-H\u0002¢\u0006\u0004\b9\u0010:J\u000f\u0010<\u001a\u00020;H\u0002¢\u0006\u0004\b<\u0010=JI\u0010B\u001a\u0002042\f\u0010?\u001a\b\u0012\u0004\u0012\u00020>0*2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020>0*2\f\u0010A\u001a\b\u0012\u0004\u0012\u00020>0*2\u000e\u0010,\u001a\n\u0012\u0004\u0012\u00020+\u0018\u00010*H\u0002¢\u0006\u0004\bB\u0010CJ=\u0010M\u001a\u0002042\u0006\u0010E\u001a\u00020D2\u0006\u0010G\u001a\u00020F2\u0006\u0010I\u001a\u00020H2\u0006\u0010K\u001a\u00020J2\f\u0010L\u001a\b\u0012\u0004\u0012\u00020403H\u0002¢\u0006\u0004\bM\u0010NJ\u000f\u0010O\u001a\u000204H\u0002¢\u0006\u0004\bO\u0010PJ\u0013\u0010S\u001a\b\u0012\u0004\u0012\u00020R0Q¢\u0006\u0004\bS\u0010TJ\u0015\u0010W\u001a\u0002042\u0006\u0010V\u001a\u00020U¢\u0006\u0004\bW\u0010XJ\r\u0010Y\u001a\u000204¢\u0006\u0004\bY\u0010PJ\u001d\u0010]\u001a\u0002042\u0006\u0010[\u001a\u00020Z2\u0006\u0010\\\u001a\u00020-¢\u0006\u0004\b]\u0010^J\u0015\u0010_\u001a\u0002042\u0006\u0010\\\u001a\u00020-¢\u0006\u0004\b_\u0010:J\r\u0010`\u001a\u000204¢\u0006\u0004\b`\u0010PJ\u0015\u0010b\u001a\u0002042\u0006\u0010a\u001a\u00020-¢\u0006\u0004\bb\u0010:R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010cR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010dR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010eR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010fR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010gR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010hR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010iR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010jR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010kR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010lR\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010mR\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010nR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010oR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010pR\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010qR\u0014\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010rR\u0014\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010sR\u0016\u0010u\u001a\u00020t8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bu\u0010vR\u0016\u0010w\u001a\u00020\n8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bw\u0010xR\u0016\u0010V\u001a\u00020U8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bV\u0010yR\u0016\u0010{\u001a\u00020z8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b{\u0010|R\u0018\u0010}\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010~R\u0018\u0010\u007f\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u007f\u0010~R\u001c\u0010\u0081\u0001\u001a\u0005\u0018\u00010\u0080\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0019\u0010\u0083\u0001\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001R\u001d\u0010,\u001a\b\u0012\u0004\u0012\u00020+0*8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b,\u0010\u0085\u0001R\u001e\u0010\u0087\u0001\u001a\t\u0012\u0004\u0012\u00020R0\u0086\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001¨\u0006\u008a\u0001"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/change/ui/OrionChangePartyViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionDiffPricingSegmentExtensions;", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyManager;", "partyManager", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionMaxPartyLimiter;", "maxPartyLimiter", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MAScreenContentRepository;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/OrionPartySelectionScreenContent;", "contentRepository", "Lyn/l;", "facilityRepository", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/OrionGuestsRepository;", "orionGuestsRepository", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyViewTypeFactoryProvider;", "viewTypeFactoryProvider", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/common/OrionPartyProductFlowFactory;", "productFlowFactory", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/factories/screen/OrionUnableToDisplayScreenFactory;", "unableToDisplayScreenFactory", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/orion/ui/party/change/analytics/OrionChangePartyAnalyticsHelper;", "analyticsHelper", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/mappers/OrionGuestToOrionPartySelectUIMapper;", "mapper", "Lcom/disney/wdpro/ma/orion/ui/party/common/accessibility/OrionPartyAccessibilityEligibleGuestHelper;", "accessibilityEligibleGuestHelper", "Lcom/disney/wdpro/ma/orion/ui/party/change/navigation/OrionFinishChangePartyActivityHelper;", "finishChangePartyActivityHelper", "Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "screenNavigationHelper", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory;", "deepLinkFactory", "Lcom/disney/wdpro/ma/orion/ui/common/transformers/OrionSegmentToMAPricingSegmentsSectionDataMapper;", "orionSegmentsMapper", "<init>", "(Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyManager;Lcom/disney/wdpro/ma/orion/ui/party/common/OrionMaxPartyLimiter;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MAScreenContentRepository;Lyn/l;Lcom/disney/wdpro/ma/orion/domain/repositories/guest/OrionGuestsRepository;Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyViewTypeFactoryProvider;Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/common/OrionPartyProductFlowFactory;Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/factories/screen/OrionUnableToDisplayScreenFactory;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/orion/ui/party/change/analytics/OrionChangePartyAnalyticsHelper;Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/mappers/OrionGuestToOrionPartySelectUIMapper;Lcom/disney/wdpro/ma/orion/ui/party/common/accessibility/OrionPartyAccessibilityEligibleGuestHelper;Lcom/disney/wdpro/ma/orion/ui/party/change/navigation/OrionFinishChangePartyActivityHelper;Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory;Lcom/disney/wdpro/ma/orion/ui/common/transformers/OrionSegmentToMAPricingSegmentsSectionDataMapper;)V", "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionSegment;", "segments", "", "hasMultiplePricingSegments", "(Ljava/util/Set;Ljava/util/List;)Z", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyUIModel;", "toOrionGuestModel", "(Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyUIModel;)Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "Lkotlin/Function0;", "", "task", "onUnderMaxPartySizeVerified", "(Lkotlin/jvm/functions/Function0;)V", "forceCacheUpdate", "retrieveAllGuests", "(Z)V", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyGuestListProvider$DefaultPartyGuestListProvider;", "getDefaultPartyGuestListProvider", "()Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyGuestListProvider$DefaultPartyGuestListProvider;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/guest/OrionPartySelectUIModel;", "eligibleGuests", "needsGenieGuests", "ineligibleGuests", "onAllGuestsReceived", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/OrionPartySelectionScreenContent$PartySelectionGate;", "content", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;", "error", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;", "loaderConfig", "", "throwable", "retryTask", "onUnableToRetrieveGuests", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/OrionPartySelectionScreenContent$PartySelectionGate;Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;Ljava/lang/Throwable;Lkotlin/jvm/functions/Function0;)V", "onAddAGuestClicked", "()V", "Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/ma/orion/ui/party/change/ui/OrionChangePartyViewModel$UIState;", "getStateChanges", "()Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/ma/orion/ui/party/change/navigation/OrionChangePartyNavData;", "navData", "initFlow", "(Lcom/disney/wdpro/ma/orion/ui/party/change/navigation/OrionChangePartyNavData;)V", "resumeFlow", "", "guestId", "isSelected", "selectGuest", "(Ljava/lang/String;Z)V", "selectAll", "onContinuePressed", "isLinkingSuccess", "onLinkAGuestResult", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyManager;", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionMaxPartyLimiter;", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MAScreenContentRepository;", "Lyn/l;", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/OrionGuestsRepository;", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyViewTypeFactoryProvider;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/common/OrionPartyProductFlowFactory;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/factories/screen/OrionUnableToDisplayScreenFactory;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/ma/orion/ui/party/change/analytics/OrionChangePartyAnalyticsHelper;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/mappers/OrionGuestToOrionPartySelectUIMapper;", "Lcom/disney/wdpro/ma/orion/ui/party/common/accessibility/OrionPartyAccessibilityEligibleGuestHelper;", "Lcom/disney/wdpro/ma/orion/ui/party/change/navigation/OrionFinishChangePartyActivityHelper;", "Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory;", "Lcom/disney/wdpro/ma/orion/ui/common/transformers/OrionSegmentToMAPricingSegmentsSectionDataMapper;", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyViewTypeFactory;", "viewTypeFactory", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyViewTypeFactory;", "screenContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/OrionPartySelectionScreenContent;", "Lcom/disney/wdpro/ma/orion/ui/party/change/navigation/OrionChangePartyNavData;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/common/OrionPartyProductFlowFactory$OrionPartyProductFlow;", "productFlow", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/common/OrionPartyProductFlowFactory$OrionPartyProductFlow;", "parkName", "Ljava/lang/String;", "parkId", "Lcom/disney/wdpro/facility/model/Facility;", "facility", "Lcom/disney/wdpro/facility/model/Facility;", "isInitialized", "Z", "Ljava/util/List;", "Landroidx/lifecycle/r0;", "stateLiveData", "Landroidx/lifecycle/r0;", "UIState", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionChangePartyViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionChangePartyViewModel.kt\ncom/disney/wdpro/ma/orion/ui/party/change/ui/OrionChangePartyViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,517:1\n1761#2,3:518\n1617#2,9:521\n1869#2:530\n295#2:531\n1761#2,3:532\n296#2:535\n1870#2:537\n1626#2:538\n1563#2:539\n1634#2,3:540\n1#3:536\n*S KotlinDebug\n*F\n+ 1 OrionChangePartyViewModel.kt\ncom/disney/wdpro/ma/orion/ui/party/change/ui/OrionChangePartyViewModel\n*L\n292#1:518,3\n333#1:521,9\n333#1:530\n334#1:531\n335#1:532,3\n334#1:535\n333#1:537\n333#1:538\n302#1:539\n302#1:540,3\n333#1:536\n*E\n"})
public final class OrionChangePartyViewModel extends r1 implements OrionDiffPricingSegmentExtensions {
    public static final int $stable = 8;

    @NotNull
    private final OrionPartyAccessibilityEligibleGuestHelper accessibilityEligibleGuestHelper;

    @NotNull
    private final OrionChangePartyAnalyticsHelper analyticsHelper;

    @NotNull
    private final MAScreenContentRepository<OrionPartySelectionScreenContent> contentRepository;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final OrionExternalDeepLinkFactory deepLinkFactory;

    @Nullable
    private Facility facility;

    @NotNull
    private final l facilityRepository;

    @NotNull
    private final OrionFinishChangePartyActivityHelper finishChangePartyActivityHelper;
    private boolean isInitialized;

    @NotNull
    private final OrionGuestToOrionPartySelectUIMapper mapper;

    @NotNull
    private final OrionMaxPartyLimiter maxPartyLimiter;
    private OrionChangePartyNavData navData;

    @NotNull
    private final OrionGuestsRepository orionGuestsRepository;

    @NotNull
    private final OrionSegmentToMAPricingSegmentsSectionDataMapper orionSegmentsMapper;

    @Nullable
    private String parkId;

    @Nullable
    private String parkName;

    @NotNull
    private final OrionPartyManager partyManager;
    private OrionPartyProductFlowFactory.OrionPartyProductFlow productFlow;

    @NotNull
    private final OrionPartyProductFlowFactory productFlowFactory;
    private OrionPartySelectionScreenContent screenContent;

    @NotNull
    private final ScreenNavigationHelper screenNavigationHelper;

    @NotNull
    private List<OrionSegment> segments;

    @NotNull
    private final r0<UIState> stateLiveData;

    @NotNull
    private final x time;

    @NotNull
    private final OrionUnableToDisplayScreenFactory unableToDisplayScreenFactory;
    private OrionPartyViewTypeFactory viewTypeFactory;

    @NotNull
    private final OrionPartyViewTypeFactoryProvider viewTypeFactoryProvider;

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\n\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010B\u0013\b\u0004\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006\u0082\u0001\n\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/change/ui/OrionChangePartyViewModel$UIState;", "", "isContinueEnabled", "", "<init>", "(Z)V", "()Z", "Loading", "ScreenContentObtained", "AllGuestsRetrieved", "GuestSelected", "SelectAllSelected", "AddAGuestResult", "ResumeScreenState", "ChangedPartyIncludesMultiplePricingSegments", "GuestRetrievalError", "Error", "Lcom/disney/wdpro/ma/orion/ui/party/change/ui/OrionChangePartyViewModel$UIState$AddAGuestResult;", "Lcom/disney/wdpro/ma/orion/ui/party/change/ui/OrionChangePartyViewModel$UIState$AllGuestsRetrieved;", "Lcom/disney/wdpro/ma/orion/ui/party/change/ui/OrionChangePartyViewModel$UIState$ChangedPartyIncludesMultiplePricingSegments;", "Lcom/disney/wdpro/ma/orion/ui/party/change/ui/OrionChangePartyViewModel$UIState$Error;", "Lcom/disney/wdpro/ma/orion/ui/party/change/ui/OrionChangePartyViewModel$UIState$GuestRetrievalError;", "Lcom/disney/wdpro/ma/orion/ui/party/change/ui/OrionChangePartyViewModel$UIState$GuestSelected;", "Lcom/disney/wdpro/ma/orion/ui/party/change/ui/OrionChangePartyViewModel$UIState$Loading;", "Lcom/disney/wdpro/ma/orion/ui/party/change/ui/OrionChangePartyViewModel$UIState$ResumeScreenState;", "Lcom/disney/wdpro/ma/orion/ui/party/change/ui/OrionChangePartyViewModel$UIState$ScreenContentObtained;", "Lcom/disney/wdpro/ma/orion/ui/party/change/ui/OrionChangePartyViewModel$UIState$SelectAllSelected;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class UIState {
        public static final int $stable = 0;
        private final boolean isContinueEnabled;

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/change/ui/OrionChangePartyViewModel$UIState$AddAGuestResult;", "Lcom/disney/wdpro/ma/orion/ui/party/change/ui/OrionChangePartyViewModel$UIState;", "screenTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "loaderConfig", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;)V", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getLoaderConfig", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class AddAGuestResult extends UIState {
            public static final int $stable = 8;

            @NotNull
            private final OrionFullScreenLoaderConfig loaderConfig;

            @NotNull
            private final TextWithAccessibility screenTitle;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AddAGuestResult(@NotNull TextWithAccessibility textWithAccessibility, @NotNull OrionFullScreenLoaderConfig orionFullScreenLoaderConfig) {
                super(false, 1, null);
                Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
                Intrinsics.checkNotNullParameter(orionFullScreenLoaderConfig, "loaderConfig");
                this.screenTitle = textWithAccessibility;
                this.loaderConfig = orionFullScreenLoaderConfig;
            }

            public static /* synthetic */ AddAGuestResult copy$default(AddAGuestResult addAGuestResult, TextWithAccessibility textWithAccessibility, OrionFullScreenLoaderConfig orionFullScreenLoaderConfig, int i, Object obj) {
                if ((i & 1) != 0) {
                    textWithAccessibility = addAGuestResult.screenTitle;
                }
                if ((i & 2) != 0) {
                    orionFullScreenLoaderConfig = addAGuestResult.loaderConfig;
                }
                return addAGuestResult.copy(textWithAccessibility, orionFullScreenLoaderConfig);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final TextWithAccessibility getScreenTitle() {
                return this.screenTitle;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final OrionFullScreenLoaderConfig getLoaderConfig() {
                return this.loaderConfig;
            }

            @NotNull
            public final AddAGuestResult copy(@NotNull TextWithAccessibility screenTitle, @NotNull OrionFullScreenLoaderConfig loaderConfig) {
                Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
                Intrinsics.checkNotNullParameter(loaderConfig, "loaderConfig");
                return new AddAGuestResult(screenTitle, loaderConfig);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof AddAGuestResult)) {
                    return false;
                }
                AddAGuestResult addAGuestResult = (AddAGuestResult) other;
                return Intrinsics.areEqual(this.screenTitle, addAGuestResult.screenTitle) && Intrinsics.areEqual(this.loaderConfig, addAGuestResult.loaderConfig);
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
                return (this.screenTitle.hashCode() * 31) + this.loaderConfig.hashCode();
            }

            @NotNull
            public String toString() {
                return "AddAGuestResult(screenTitle=" + this.screenTitle + ", loaderConfig=" + this.loaderConfig + ")";
            }
        }

        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J-\u0010\u0010\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\fR\u0014\u0010\u0007\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/change/ui/OrionChangePartyViewModel$UIState$AllGuestsRetrieved;", "Lcom/disney/wdpro/ma/orion/ui/party/change/ui/OrionChangePartyViewModel$UIState;", "viewTypes", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "isAllGuestsSelected", "", "isContinueEnabled", "<init>", "(Ljava/util/List;ZZ)V", "getViewTypes", "()Ljava/util/List;", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class AllGuestsRetrieved extends UIState {
            public static final int $stable = 8;
            private final boolean isAllGuestsSelected;
            private final boolean isContinueEnabled;

            @NotNull
            private final List<MADiffUtilAdapterItem> viewTypes;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AllGuestsRetrieved(@NotNull List<? extends MADiffUtilAdapterItem> list, boolean z, boolean z2) {
                super(false, 1, null);
                Intrinsics.checkNotNullParameter(list, "viewTypes");
                this.viewTypes = list;
                this.isAllGuestsSelected = z;
                this.isContinueEnabled = z2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ AllGuestsRetrieved copy$default(AllGuestsRetrieved allGuestsRetrieved, List list, boolean z, boolean z2, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = allGuestsRetrieved.viewTypes;
                }
                if ((i & 2) != 0) {
                    z = allGuestsRetrieved.isAllGuestsSelected;
                }
                if ((i & 4) != 0) {
                    z2 = allGuestsRetrieved.isContinueEnabled;
                }
                return allGuestsRetrieved.copy(list, z, z2);
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> component1() {
                return this.viewTypes;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final boolean getIsAllGuestsSelected() {
                return this.isAllGuestsSelected;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final boolean getIsContinueEnabled() {
                return this.isContinueEnabled;
            }

            @NotNull
            public final AllGuestsRetrieved copy(@NotNull List<? extends MADiffUtilAdapterItem> viewTypes, boolean isAllGuestsSelected, boolean isContinueEnabled) {
                Intrinsics.checkNotNullParameter(viewTypes, "viewTypes");
                return new AllGuestsRetrieved(viewTypes, isAllGuestsSelected, isContinueEnabled);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof AllGuestsRetrieved)) {
                    return false;
                }
                AllGuestsRetrieved allGuestsRetrieved = (AllGuestsRetrieved) other;
                return Intrinsics.areEqual(this.viewTypes, allGuestsRetrieved.viewTypes) && this.isAllGuestsSelected == allGuestsRetrieved.isAllGuestsSelected && this.isContinueEnabled == allGuestsRetrieved.isContinueEnabled;
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> getViewTypes() {
                return this.viewTypes;
            }

            public int hashCode() {
                return (((this.viewTypes.hashCode() * 31) + Boolean.hashCode(this.isAllGuestsSelected)) * 31) + Boolean.hashCode(this.isContinueEnabled);
            }

            public final boolean isAllGuestsSelected() {
                return this.isAllGuestsSelected;
            }

            @Override // com.disney.wdpro.ma.orion.ui.party.change.ui.OrionChangePartyViewModel.UIState
            /* JADX INFO: renamed from: isContinueEnabled */
            public boolean getIsContinueEnabled() {
                return this.isContinueEnabled;
            }

            @NotNull
            public String toString() {
                return "AllGuestsRetrieved(viewTypes=" + this.viewTypes + ", isAllGuestsSelected=" + this.isAllGuestsSelected + ", isContinueEnabled=" + this.isContinueEnabled + ")";
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/change/ui/OrionChangePartyViewModel$UIState$ChangedPartyIncludesMultiplePricingSegments;", "Lcom/disney/wdpro/ma/orion/ui/party/change/ui/OrionChangePartyViewModel$UIState;", "segment", "Lcom/disney/wdpro/ma/orion/ui/pricing_segments/adapter/delegates/models/MAPricingSegmentsSectionData;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/pricing_segments/adapter/delegates/models/MAPricingSegmentsSectionData;)V", "getSegment", "()Lcom/disney/wdpro/ma/orion/ui/pricing_segments/adapter/delegates/models/MAPricingSegmentsSectionData;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ChangedPartyIncludesMultiplePricingSegments extends UIState {
            public static final int $stable = 8;

            @NotNull
            private final MAPricingSegmentsSectionData segment;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ChangedPartyIncludesMultiplePricingSegments(@NotNull MAPricingSegmentsSectionData mAPricingSegmentsSectionData) {
                super(false, 1, null);
                Intrinsics.checkNotNullParameter(mAPricingSegmentsSectionData, "segment");
                this.segment = mAPricingSegmentsSectionData;
            }

            public static /* synthetic */ ChangedPartyIncludesMultiplePricingSegments copy$default(ChangedPartyIncludesMultiplePricingSegments changedPartyIncludesMultiplePricingSegments, MAPricingSegmentsSectionData mAPricingSegmentsSectionData, int i, Object obj) {
                if ((i & 1) != 0) {
                    mAPricingSegmentsSectionData = changedPartyIncludesMultiplePricingSegments.segment;
                }
                return changedPartyIncludesMultiplePricingSegments.copy(mAPricingSegmentsSectionData);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final MAPricingSegmentsSectionData getSegment() {
                return this.segment;
            }

            @NotNull
            public final ChangedPartyIncludesMultiplePricingSegments copy(@NotNull MAPricingSegmentsSectionData segment) {
                Intrinsics.checkNotNullParameter(segment, "segment");
                return new ChangedPartyIncludesMultiplePricingSegments(segment);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ChangedPartyIncludesMultiplePricingSegments) && Intrinsics.areEqual(this.segment, ((ChangedPartyIncludesMultiplePricingSegments) other).segment);
            }

            @NotNull
            public final MAPricingSegmentsSectionData getSegment() {
                return this.segment;
            }

            public int hashCode() {
                return this.segment.hashCode();
            }

            @NotNull
            public String toString() {
                return "ChangedPartyIncludesMultiplePricingSegments(segment=" + this.segment + ")";
            }
        }

        @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u001a\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010$\u001a\u00020\bHÆ\u0003J\t\u0010%\u001a\u00020\nHÆ\u0003J\t\u0010&\u001a\u00020\fHÆ\u0003J\t\u0010'\u001a\u00020\u000eHÆ\u0003J\u000f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010HÆ\u0003J[\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010HÆ\u0001J\u0013\u0010*\u001a\u00020\f2\b\u0010+\u001a\u0004\u0018\u00010,HÖ\u0003J\t\u0010-\u001a\u00020.HÖ\u0001J\t\u0010/\u001a\u000200HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u00061"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/change/ui/OrionChangePartyViewModel$UIState$GuestRetrievalError;", "Lcom/disney/wdpro/ma/orion/ui/party/change/ui/OrionChangePartyViewModel$UIState;", "snowballHeaderText", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "viewTypes", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "error", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;", "loaderConfig", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;", "goBackOnDismiss", "", "throwable", "", "retryTask", "Lkotlin/Function0;", "", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/List;Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;ZLjava/lang/Throwable;Lkotlin/jvm/functions/Function0;)V", "getSnowballHeaderText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getViewTypes", "()Ljava/util/List;", "getError", "()Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;", "getLoaderConfig", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;", "getGoBackOnDismiss", "()Z", "getThrowable", "()Ljava/lang/Throwable;", "getRetryTask", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class GuestRetrievalError extends UIState {
            public static final int $stable = 8;

            @NotNull
            private final OrionErrors error;
            private final boolean goBackOnDismiss;

            @NotNull
            private final OrionFullScreenLoaderConfig loaderConfig;

            @NotNull
            private final Function0<Unit> retryTask;

            @NotNull
            private final TextWithAccessibility snowballHeaderText;

            @NotNull
            private final Throwable throwable;

            @NotNull
            private final List<MADiffUtilAdapterItem> viewTypes;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public GuestRetrievalError(@NotNull TextWithAccessibility textWithAccessibility, @NotNull List<? extends MADiffUtilAdapterItem> list, @NotNull OrionErrors orionErrors, @NotNull OrionFullScreenLoaderConfig orionFullScreenLoaderConfig, boolean z, @NotNull Throwable th, @NotNull Function0<Unit> function0) {
                super(false, 1, null);
                Intrinsics.checkNotNullParameter(textWithAccessibility, "snowballHeaderText");
                Intrinsics.checkNotNullParameter(list, "viewTypes");
                Intrinsics.checkNotNullParameter(orionErrors, "error");
                Intrinsics.checkNotNullParameter(orionFullScreenLoaderConfig, "loaderConfig");
                Intrinsics.checkNotNullParameter(th, "throwable");
                Intrinsics.checkNotNullParameter(function0, "retryTask");
                this.snowballHeaderText = textWithAccessibility;
                this.viewTypes = list;
                this.error = orionErrors;
                this.loaderConfig = orionFullScreenLoaderConfig;
                this.goBackOnDismiss = z;
                this.throwable = th;
                this.retryTask = function0;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ GuestRetrievalError copy$default(GuestRetrievalError guestRetrievalError, TextWithAccessibility textWithAccessibility, List list, OrionErrors orionErrors, OrionFullScreenLoaderConfig orionFullScreenLoaderConfig, boolean z, Throwable th, Function0 function0, int i, Object obj) {
                if ((i & 1) != 0) {
                    textWithAccessibility = guestRetrievalError.snowballHeaderText;
                }
                if ((i & 2) != 0) {
                    list = guestRetrievalError.viewTypes;
                }
                if ((i & 4) != 0) {
                    orionErrors = guestRetrievalError.error;
                }
                if ((i & 8) != 0) {
                    orionFullScreenLoaderConfig = guestRetrievalError.loaderConfig;
                }
                if ((i & 16) != 0) {
                    z = guestRetrievalError.goBackOnDismiss;
                }
                if ((i & 32) != 0) {
                    th = guestRetrievalError.throwable;
                }
                if ((i & 64) != 0) {
                    function0 = guestRetrievalError.retryTask;
                }
                Throwable th2 = th;
                Function0 function1 = function0;
                boolean z2 = z;
                OrionErrors orionErrors2 = orionErrors;
                return guestRetrievalError.copy(textWithAccessibility, list, orionErrors2, orionFullScreenLoaderConfig, z2, th2, function1);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final TextWithAccessibility getSnowballHeaderText() {
                return this.snowballHeaderText;
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> component2() {
                return this.viewTypes;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final OrionErrors getError() {
                return this.error;
            }

            @NotNull
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final OrionFullScreenLoaderConfig getLoaderConfig() {
                return this.loaderConfig;
            }

            /* JADX INFO: renamed from: component5, reason: from getter */
            public final boolean getGoBackOnDismiss() {
                return this.goBackOnDismiss;
            }

            @NotNull
            /* JADX INFO: renamed from: component6, reason: from getter */
            public final Throwable getThrowable() {
                return this.throwable;
            }

            @NotNull
            public final Function0<Unit> component7() {
                return this.retryTask;
            }

            @NotNull
            public final GuestRetrievalError copy(@NotNull TextWithAccessibility snowballHeaderText, @NotNull List<? extends MADiffUtilAdapterItem> viewTypes, @NotNull OrionErrors error, @NotNull OrionFullScreenLoaderConfig loaderConfig, boolean goBackOnDismiss, @NotNull Throwable throwable, @NotNull Function0<Unit> retryTask) {
                Intrinsics.checkNotNullParameter(snowballHeaderText, "snowballHeaderText");
                Intrinsics.checkNotNullParameter(viewTypes, "viewTypes");
                Intrinsics.checkNotNullParameter(error, "error");
                Intrinsics.checkNotNullParameter(loaderConfig, "loaderConfig");
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                Intrinsics.checkNotNullParameter(retryTask, "retryTask");
                return new GuestRetrievalError(snowballHeaderText, viewTypes, error, loaderConfig, goBackOnDismiss, throwable, retryTask);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof GuestRetrievalError)) {
                    return false;
                }
                GuestRetrievalError guestRetrievalError = (GuestRetrievalError) other;
                return Intrinsics.areEqual(this.snowballHeaderText, guestRetrievalError.snowballHeaderText) && Intrinsics.areEqual(this.viewTypes, guestRetrievalError.viewTypes) && Intrinsics.areEqual(this.error, guestRetrievalError.error) && Intrinsics.areEqual(this.loaderConfig, guestRetrievalError.loaderConfig) && this.goBackOnDismiss == guestRetrievalError.goBackOnDismiss && Intrinsics.areEqual(this.throwable, guestRetrievalError.throwable) && Intrinsics.areEqual(this.retryTask, guestRetrievalError.retryTask);
            }

            @NotNull
            public final OrionErrors getError() {
                return this.error;
            }

            public final boolean getGoBackOnDismiss() {
                return this.goBackOnDismiss;
            }

            @NotNull
            public final OrionFullScreenLoaderConfig getLoaderConfig() {
                return this.loaderConfig;
            }

            @NotNull
            public final Function0<Unit> getRetryTask() {
                return this.retryTask;
            }

            @NotNull
            public final TextWithAccessibility getSnowballHeaderText() {
                return this.snowballHeaderText;
            }

            @NotNull
            public final Throwable getThrowable() {
                return this.throwable;
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> getViewTypes() {
                return this.viewTypes;
            }

            public int hashCode() {
                return (((((((((((this.snowballHeaderText.hashCode() * 31) + this.viewTypes.hashCode()) * 31) + this.error.hashCode()) * 31) + this.loaderConfig.hashCode()) * 31) + Boolean.hashCode(this.goBackOnDismiss)) * 31) + this.throwable.hashCode()) * 31) + this.retryTask.hashCode();
            }

            @NotNull
            public String toString() {
                return "GuestRetrievalError(snowballHeaderText=" + this.snowballHeaderText + ", viewTypes=" + this.viewTypes + ", error=" + this.error + ", loaderConfig=" + this.loaderConfig + ", goBackOnDismiss=" + this.goBackOnDismiss + ", throwable=" + this.throwable + ", retryTask=" + this.retryTask + ")";
            }
        }

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J\t\u0010\u0018\u001a\u00020\nHÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003JA\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u00032\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\bHÖ\u0001J\t\u0010\u001f\u001a\u00020\nHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u000eR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u000b\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u000e¨\u0006 "}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/change/ui/OrionChangePartyViewModel$UIState$GuestSelected;", "Lcom/disney/wdpro/ma/orion/ui/party/change/ui/OrionChangePartyViewModel$UIState;", "isUnderMaxPartySize", "", "viewTypes", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "accessibilityFocusId", "", "accessibilityMessage", "", "isContinueEnabled", "<init>", "(ZLjava/util/List;ILjava/lang/String;Z)V", "()Z", "getViewTypes", "()Ljava/util/List;", "getAccessibilityFocusId", "()I", "getAccessibilityMessage", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "", "hashCode", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class GuestSelected extends UIState {
            public static final int $stable = 8;
            private final int accessibilityFocusId;

            @NotNull
            private final String accessibilityMessage;
            private final boolean isContinueEnabled;
            private final boolean isUnderMaxPartySize;

            @NotNull
            private final List<MADiffUtilAdapterItem> viewTypes;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public GuestSelected(boolean z, @NotNull List<? extends MADiffUtilAdapterItem> list, int i, @NotNull String str, boolean z2) {
                super(false, 1, null);
                Intrinsics.checkNotNullParameter(list, "viewTypes");
                Intrinsics.checkNotNullParameter(str, "accessibilityMessage");
                this.isUnderMaxPartySize = z;
                this.viewTypes = list;
                this.accessibilityFocusId = i;
                this.accessibilityMessage = str;
                this.isContinueEnabled = z2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ GuestSelected copy$default(GuestSelected guestSelected, boolean z, List list, int i, String str, boolean z2, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    z = guestSelected.isUnderMaxPartySize;
                }
                if ((i2 & 2) != 0) {
                    list = guestSelected.viewTypes;
                }
                if ((i2 & 4) != 0) {
                    i = guestSelected.accessibilityFocusId;
                }
                if ((i2 & 8) != 0) {
                    str = guestSelected.accessibilityMessage;
                }
                if ((i2 & 16) != 0) {
                    z2 = guestSelected.isContinueEnabled;
                }
                boolean z3 = z2;
                int i3 = i;
                return guestSelected.copy(z, list, i3, str, z3);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final boolean getIsUnderMaxPartySize() {
                return this.isUnderMaxPartySize;
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> component2() {
                return this.viewTypes;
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

            /* JADX INFO: renamed from: component5, reason: from getter */
            public final boolean getIsContinueEnabled() {
                return this.isContinueEnabled;
            }

            @NotNull
            public final GuestSelected copy(boolean isUnderMaxPartySize, @NotNull List<? extends MADiffUtilAdapterItem> viewTypes, int accessibilityFocusId, @NotNull String accessibilityMessage, boolean isContinueEnabled) {
                Intrinsics.checkNotNullParameter(viewTypes, "viewTypes");
                Intrinsics.checkNotNullParameter(accessibilityMessage, "accessibilityMessage");
                return new GuestSelected(isUnderMaxPartySize, viewTypes, accessibilityFocusId, accessibilityMessage, isContinueEnabled);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof GuestSelected)) {
                    return false;
                }
                GuestSelected guestSelected = (GuestSelected) other;
                return this.isUnderMaxPartySize == guestSelected.isUnderMaxPartySize && Intrinsics.areEqual(this.viewTypes, guestSelected.viewTypes) && this.accessibilityFocusId == guestSelected.accessibilityFocusId && Intrinsics.areEqual(this.accessibilityMessage, guestSelected.accessibilityMessage) && this.isContinueEnabled == guestSelected.isContinueEnabled;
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
                return (((((((Boolean.hashCode(this.isUnderMaxPartySize) * 31) + this.viewTypes.hashCode()) * 31) + Integer.hashCode(this.accessibilityFocusId)) * 31) + this.accessibilityMessage.hashCode()) * 31) + Boolean.hashCode(this.isContinueEnabled);
            }

            @Override // com.disney.wdpro.ma.orion.ui.party.change.ui.OrionChangePartyViewModel.UIState
            /* JADX INFO: renamed from: isContinueEnabled */
            public boolean getIsContinueEnabled() {
                return this.isContinueEnabled;
            }

            public final boolean isUnderMaxPartySize() {
                return this.isUnderMaxPartySize;
            }

            @NotNull
            public String toString() {
                return "GuestSelected(isUnderMaxPartySize=" + this.isUnderMaxPartySize + ", viewTypes=" + this.viewTypes + ", accessibilityFocusId=" + this.accessibilityFocusId + ", accessibilityMessage=" + this.accessibilityMessage + ", isContinueEnabled=" + this.isContinueEnabled + ")";
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/change/ui/OrionChangePartyViewModel$UIState$Loading;", "Lcom/disney/wdpro/ma/orion/ui/party/change/ui/OrionChangePartyViewModel$UIState;", "loaderConfig", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;)V", "getLoaderConfig", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Loading extends UIState {
            public static final int $stable = 8;

            @NotNull
            private final OrionFullScreenLoaderConfig loaderConfig;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Loading(@NotNull OrionFullScreenLoaderConfig orionFullScreenLoaderConfig) {
                super(false, 1, null);
                Intrinsics.checkNotNullParameter(orionFullScreenLoaderConfig, "loaderConfig");
                this.loaderConfig = orionFullScreenLoaderConfig;
            }

            public static /* synthetic */ Loading copy$default(Loading loading, OrionFullScreenLoaderConfig orionFullScreenLoaderConfig, int i, Object obj) {
                if ((i & 1) != 0) {
                    orionFullScreenLoaderConfig = loading.loaderConfig;
                }
                return loading.copy(orionFullScreenLoaderConfig);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionFullScreenLoaderConfig getLoaderConfig() {
                return this.loaderConfig;
            }

            @NotNull
            public final Loading copy(@NotNull OrionFullScreenLoaderConfig loaderConfig) {
                Intrinsics.checkNotNullParameter(loaderConfig, "loaderConfig");
                return new Loading(loaderConfig);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Loading) && Intrinsics.areEqual(this.loaderConfig, ((Loading) other).loaderConfig);
            }

            @NotNull
            public final OrionFullScreenLoaderConfig getLoaderConfig() {
                return this.loaderConfig;
            }

            public int hashCode() {
                return this.loaderConfig.hashCode();
            }

            @NotNull
            public String toString() {
                return "Loading(loaderConfig=" + this.loaderConfig + ")";
            }
        }

        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0012\u001a\u00020\bHÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\rR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/change/ui/OrionChangePartyViewModel$UIState$ResumeScreenState;", "Lcom/disney/wdpro/ma/orion/ui/party/change/ui/OrionChangePartyViewModel$UIState;", "viewTypes", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "isContinueEnabled", "", "screenTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "<init>", "(Ljava/util/List;ZLcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getViewTypes", "()Ljava/util/List;", "()Z", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ResumeScreenState extends UIState {
            public static final int $stable = 8;
            private final boolean isContinueEnabled;

            @NotNull
            private final TextWithAccessibility screenTitle;

            @NotNull
            private final List<MADiffUtilAdapterItem> viewTypes;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ResumeScreenState(@NotNull List<? extends MADiffUtilAdapterItem> list, boolean z, @NotNull TextWithAccessibility textWithAccessibility) {
                super(false, 1, null);
                Intrinsics.checkNotNullParameter(list, "viewTypes");
                Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
                this.viewTypes = list;
                this.isContinueEnabled = z;
                this.screenTitle = textWithAccessibility;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ ResumeScreenState copy$default(ResumeScreenState resumeScreenState, List list, boolean z, TextWithAccessibility textWithAccessibility, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = resumeScreenState.viewTypes;
                }
                if ((i & 2) != 0) {
                    z = resumeScreenState.isContinueEnabled;
                }
                if ((i & 4) != 0) {
                    textWithAccessibility = resumeScreenState.screenTitle;
                }
                return resumeScreenState.copy(list, z, textWithAccessibility);
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> component1() {
                return this.viewTypes;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final boolean getIsContinueEnabled() {
                return this.isContinueEnabled;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final TextWithAccessibility getScreenTitle() {
                return this.screenTitle;
            }

            @NotNull
            public final ResumeScreenState copy(@NotNull List<? extends MADiffUtilAdapterItem> viewTypes, boolean isContinueEnabled, @NotNull TextWithAccessibility screenTitle) {
                Intrinsics.checkNotNullParameter(viewTypes, "viewTypes");
                Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
                return new ResumeScreenState(viewTypes, isContinueEnabled, screenTitle);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ResumeScreenState)) {
                    return false;
                }
                ResumeScreenState resumeScreenState = (ResumeScreenState) other;
                return Intrinsics.areEqual(this.viewTypes, resumeScreenState.viewTypes) && this.isContinueEnabled == resumeScreenState.isContinueEnabled && Intrinsics.areEqual(this.screenTitle, resumeScreenState.screenTitle);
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
                return (((this.viewTypes.hashCode() * 31) + Boolean.hashCode(this.isContinueEnabled)) * 31) + this.screenTitle.hashCode();
            }

            @Override // com.disney.wdpro.ma.orion.ui.party.change.ui.OrionChangePartyViewModel.UIState
            /* JADX INFO: renamed from: isContinueEnabled */
            public boolean getIsContinueEnabled() {
                return this.isContinueEnabled;
            }

            @NotNull
            public String toString() {
                return "ResumeScreenState(viewTypes=" + this.viewTypes + ", isContinueEnabled=" + this.isContinueEnabled + ", screenTitle=" + this.screenTitle + ")";
            }
        }

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/change/ui/OrionChangePartyViewModel$UIState$ScreenContentObtained;", "Lcom/disney/wdpro/ma/orion/ui/party/change/ui/OrionChangePartyViewModel$UIState;", "screenTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "loaderConfig", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;)V", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getLoaderConfig", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ScreenContentObtained extends UIState {
            public static final int $stable = 8;

            @NotNull
            private final OrionFullScreenLoaderConfig loaderConfig;

            @NotNull
            private final TextWithAccessibility screenTitle;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ScreenContentObtained(@NotNull TextWithAccessibility textWithAccessibility, @NotNull OrionFullScreenLoaderConfig orionFullScreenLoaderConfig) {
                super(false, 1, null);
                Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
                Intrinsics.checkNotNullParameter(orionFullScreenLoaderConfig, "loaderConfig");
                this.screenTitle = textWithAccessibility;
                this.loaderConfig = orionFullScreenLoaderConfig;
            }

            public static /* synthetic */ ScreenContentObtained copy$default(ScreenContentObtained screenContentObtained, TextWithAccessibility textWithAccessibility, OrionFullScreenLoaderConfig orionFullScreenLoaderConfig, int i, Object obj) {
                if ((i & 1) != 0) {
                    textWithAccessibility = screenContentObtained.screenTitle;
                }
                if ((i & 2) != 0) {
                    orionFullScreenLoaderConfig = screenContentObtained.loaderConfig;
                }
                return screenContentObtained.copy(textWithAccessibility, orionFullScreenLoaderConfig);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final TextWithAccessibility getScreenTitle() {
                return this.screenTitle;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final OrionFullScreenLoaderConfig getLoaderConfig() {
                return this.loaderConfig;
            }

            @NotNull
            public final ScreenContentObtained copy(@NotNull TextWithAccessibility screenTitle, @NotNull OrionFullScreenLoaderConfig loaderConfig) {
                Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
                Intrinsics.checkNotNullParameter(loaderConfig, "loaderConfig");
                return new ScreenContentObtained(screenTitle, loaderConfig);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ScreenContentObtained)) {
                    return false;
                }
                ScreenContentObtained screenContentObtained = (ScreenContentObtained) other;
                return Intrinsics.areEqual(this.screenTitle, screenContentObtained.screenTitle) && Intrinsics.areEqual(this.loaderConfig, screenContentObtained.loaderConfig);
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
                return (this.screenTitle.hashCode() * 31) + this.loaderConfig.hashCode();
            }

            @NotNull
            public String toString() {
                return "ScreenContentObtained(screenTitle=" + this.screenTitle + ", loaderConfig=" + this.loaderConfig + ")";
            }
        }

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\bHÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J7\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\t\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\f¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/change/ui/OrionChangePartyViewModel$UIState$SelectAllSelected;", "Lcom/disney/wdpro/ma/orion/ui/party/change/ui/OrionChangePartyViewModel$UIState;", "isAllSelected", "", "viewTypes", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "accessibilityText", "", "isContinueEnabled", "<init>", "(ZLjava/util/List;Ljava/lang/String;Z)V", "()Z", "getViewTypes", "()Ljava/util/List;", "getAccessibilityText", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class SelectAllSelected extends UIState {
            public static final int $stable = 8;

            @NotNull
            private final String accessibilityText;
            private final boolean isAllSelected;
            private final boolean isContinueEnabled;

            @NotNull
            private final List<MADiffUtilAdapterItem> viewTypes;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SelectAllSelected(boolean z, @NotNull List<? extends MADiffUtilAdapterItem> list, @NotNull String str, boolean z2) {
                super(false, 1, null);
                Intrinsics.checkNotNullParameter(list, "viewTypes");
                Intrinsics.checkNotNullParameter(str, "accessibilityText");
                this.isAllSelected = z;
                this.viewTypes = list;
                this.accessibilityText = str;
                this.isContinueEnabled = z2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ SelectAllSelected copy$default(SelectAllSelected selectAllSelected, boolean z, List list, String str, boolean z2, int i, Object obj) {
                if ((i & 1) != 0) {
                    z = selectAllSelected.isAllSelected;
                }
                if ((i & 2) != 0) {
                    list = selectAllSelected.viewTypes;
                }
                if ((i & 4) != 0) {
                    str = selectAllSelected.accessibilityText;
                }
                if ((i & 8) != 0) {
                    z2 = selectAllSelected.isContinueEnabled;
                }
                return selectAllSelected.copy(z, list, str, z2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final boolean getIsAllSelected() {
                return this.isAllSelected;
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> component2() {
                return this.viewTypes;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getAccessibilityText() {
                return this.accessibilityText;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final boolean getIsContinueEnabled() {
                return this.isContinueEnabled;
            }

            @NotNull
            public final SelectAllSelected copy(boolean isAllSelected, @NotNull List<? extends MADiffUtilAdapterItem> viewTypes, @NotNull String accessibilityText, boolean isContinueEnabled) {
                Intrinsics.checkNotNullParameter(viewTypes, "viewTypes");
                Intrinsics.checkNotNullParameter(accessibilityText, "accessibilityText");
                return new SelectAllSelected(isAllSelected, viewTypes, accessibilityText, isContinueEnabled);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof SelectAllSelected)) {
                    return false;
                }
                SelectAllSelected selectAllSelected = (SelectAllSelected) other;
                return this.isAllSelected == selectAllSelected.isAllSelected && Intrinsics.areEqual(this.viewTypes, selectAllSelected.viewTypes) && Intrinsics.areEqual(this.accessibilityText, selectAllSelected.accessibilityText) && this.isContinueEnabled == selectAllSelected.isContinueEnabled;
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
                return (((((Boolean.hashCode(this.isAllSelected) * 31) + this.viewTypes.hashCode()) * 31) + this.accessibilityText.hashCode()) * 31) + Boolean.hashCode(this.isContinueEnabled);
            }

            public final boolean isAllSelected() {
                return this.isAllSelected;
            }

            @Override // com.disney.wdpro.ma.orion.ui.party.change.ui.OrionChangePartyViewModel.UIState
            /* JADX INFO: renamed from: isContinueEnabled */
            public boolean getIsContinueEnabled() {
                return this.isContinueEnabled;
            }

            @NotNull
            public String toString() {
                return "SelectAllSelected(isAllSelected=" + this.isAllSelected + ", viewTypes=" + this.viewTypes + ", accessibilityText=" + this.accessibilityText + ", isContinueEnabled=" + this.isContinueEnabled + ")";
            }
        }

        public /* synthetic */ UIState(boolean z, DefaultConstructorMarker defaultConstructorMarker) {
            this(z);
        }

        /* JADX INFO: renamed from: isContinueEnabled, reason: from getter */
        public boolean getIsContinueEnabled() {
            return this.isContinueEnabled;
        }

        private UIState(boolean z) {
            this.isContinueEnabled = z;
        }

        public /* synthetic */ UIState(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? false : z, null);
        }

        @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0016\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u001d\u001a\u00020\tHÆ\u0003J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003JM\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0002\u0010\r\u001a\u00020\u0005HÆ\u0001J\u0013\u0010!\u001a\u00020\u00052\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020'HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\r\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0013¨\u0006("}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/change/ui/OrionChangePartyViewModel$UIState$Error;", "Lcom/disney/wdpro/ma/orion/ui/party/change/ui/OrionChangePartyViewModel$UIState;", "error", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;", "goBackOnDismiss", "", "loaderConfig", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;", "throwable", "", "retryTask", "Lkotlin/Function0;", "", "isContinueEnabled", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;ZLcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;Ljava/lang/Throwable;Lkotlin/jvm/functions/Function0;Z)V", "getError", "()Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;", "getGoBackOnDismiss", "()Z", "getLoaderConfig", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;", "getThrowable", "()Ljava/lang/Throwable;", "getRetryTask", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Error extends UIState {
            public static final int $stable = 8;

            @NotNull
            private final OrionErrors error;
            private final boolean goBackOnDismiss;
            private final boolean isContinueEnabled;

            @Nullable
            private final OrionFullScreenLoaderConfig loaderConfig;

            @NotNull
            private final Function0<Unit> retryTask;

            @NotNull
            private final Throwable throwable;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Error(@NotNull OrionErrors orionErrors, boolean z, @Nullable OrionFullScreenLoaderConfig orionFullScreenLoaderConfig, @NotNull Throwable th, @NotNull Function0<Unit> function0, boolean z2) {
                super(false, 1, null);
                Intrinsics.checkNotNullParameter(orionErrors, "error");
                Intrinsics.checkNotNullParameter(th, "throwable");
                Intrinsics.checkNotNullParameter(function0, "retryTask");
                this.error = orionErrors;
                this.goBackOnDismiss = z;
                this.loaderConfig = orionFullScreenLoaderConfig;
                this.throwable = th;
                this.retryTask = function0;
                this.isContinueEnabled = z2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Error copy$default(Error error, OrionErrors orionErrors, boolean z, OrionFullScreenLoaderConfig orionFullScreenLoaderConfig, Throwable th, Function0 function0, boolean z2, int i, Object obj) {
                if ((i & 1) != 0) {
                    orionErrors = error.error;
                }
                if ((i & 2) != 0) {
                    z = error.goBackOnDismiss;
                }
                if ((i & 4) != 0) {
                    orionFullScreenLoaderConfig = error.loaderConfig;
                }
                if ((i & 8) != 0) {
                    th = error.throwable;
                }
                if ((i & 16) != 0) {
                    function0 = error.retryTask;
                }
                if ((i & 32) != 0) {
                    z2 = error.isContinueEnabled;
                }
                Function0 function1 = function0;
                boolean z3 = z2;
                return error.copy(orionErrors, z, orionFullScreenLoaderConfig, th, function1, z3);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionErrors getError() {
                return this.error;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final boolean getGoBackOnDismiss() {
                return this.goBackOnDismiss;
            }

            @Nullable
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final OrionFullScreenLoaderConfig getLoaderConfig() {
                return this.loaderConfig;
            }

            @NotNull
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final Throwable getThrowable() {
                return this.throwable;
            }

            @NotNull
            public final Function0<Unit> component5() {
                return this.retryTask;
            }

            /* JADX INFO: renamed from: component6, reason: from getter */
            public final boolean getIsContinueEnabled() {
                return this.isContinueEnabled;
            }

            @NotNull
            public final Error copy(@NotNull OrionErrors error, boolean goBackOnDismiss, @Nullable OrionFullScreenLoaderConfig loaderConfig, @NotNull Throwable throwable, @NotNull Function0<Unit> retryTask, boolean isContinueEnabled) {
                Intrinsics.checkNotNullParameter(error, "error");
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                Intrinsics.checkNotNullParameter(retryTask, "retryTask");
                return new Error(error, goBackOnDismiss, loaderConfig, throwable, retryTask, isContinueEnabled);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Error)) {
                    return false;
                }
                Error error = (Error) other;
                return Intrinsics.areEqual(this.error, error.error) && this.goBackOnDismiss == error.goBackOnDismiss && Intrinsics.areEqual(this.loaderConfig, error.loaderConfig) && Intrinsics.areEqual(this.throwable, error.throwable) && Intrinsics.areEqual(this.retryTask, error.retryTask) && this.isContinueEnabled == error.isContinueEnabled;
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
                int iHashCode = ((this.error.hashCode() * 31) + Boolean.hashCode(this.goBackOnDismiss)) * 31;
                OrionFullScreenLoaderConfig orionFullScreenLoaderConfig = this.loaderConfig;
                return ((((((iHashCode + (orionFullScreenLoaderConfig == null ? 0 : orionFullScreenLoaderConfig.hashCode())) * 31) + this.throwable.hashCode()) * 31) + this.retryTask.hashCode()) * 31) + Boolean.hashCode(this.isContinueEnabled);
            }

            @Override // com.disney.wdpro.ma.orion.ui.party.change.ui.OrionChangePartyViewModel.UIState
            /* JADX INFO: renamed from: isContinueEnabled */
            public boolean getIsContinueEnabled() {
                return this.isContinueEnabled;
            }

            @NotNull
            public String toString() {
                return "Error(error=" + this.error + ", goBackOnDismiss=" + this.goBackOnDismiss + ", loaderConfig=" + this.loaderConfig + ", throwable=" + this.throwable + ", retryTask=" + this.retryTask + ", isContinueEnabled=" + this.isContinueEnabled + ")";
            }

            public /* synthetic */ Error(OrionErrors orionErrors, boolean z, OrionFullScreenLoaderConfig orionFullScreenLoaderConfig, Throwable th, Function0 function0, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(orionErrors, (i & 2) != 0 ? true : z, (i & 4) != 0 ? null : orionFullScreenLoaderConfig, th, (i & 16) != 0 ? new Function0() { // from class: com.disney.wdpro.ma.orion.ui.party.change.ui.g
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                } : function0, (i & 32) != 0 ? false : z2);
            }
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.party.change.ui.OrionChangePartyViewModel$initFlow$2, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function0<Unit> {
        AnonymousClass2(Object obj) {
            super(0, obj, OrionChangePartyViewModel.class, "onAddAGuestClicked", "onAddAGuestClicked()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m634invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m634invoke() {
            ((OrionChangePartyViewModel) ((CallableReference) this).receiver).onAddAGuestClicked();
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.party.change.ui.OrionChangePartyViewModel$retrieveAllGuests$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.party.change.ui.OrionChangePartyViewModel$retrieveAllGuests$1", f = "OrionChangePartyViewModel.kt", i = {}, l = {399}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nOrionChangePartyViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionChangePartyViewModel.kt\ncom/disney/wdpro/ma/orion/ui/party/change/ui/OrionChangePartyViewModel$retrieveAllGuests$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,517:1\n1761#2,3:518\n*S KotlinDebug\n*F\n+ 1 OrionChangePartyViewModel.kt\ncom/disney/wdpro/ma/orion/ui/party/change/ui/OrionChangePartyViewModel$retrieveAllGuests$1\n*L\n415#1:518,3\n*E\n"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $forceCacheUpdate;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.party.change.ui.OrionChangePartyViewModel$retrieveAllGuests$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        static final /* synthetic */ class C00021 extends AdaptedFunctionReference implements Function0<Unit> {
            C00021(Object obj) {
                super(0, obj, OrionChangePartyViewModel.class, "retrieveAllGuests", "retrieveAllGuests(Z)V", 0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m635invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m635invoke() {
                OrionChangePartyViewModel.retrieveAllGuests$default((OrionChangePartyViewModel) ((AdaptedFunctionReference) this).receiver, false, 1, null);
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.party.change.ui.OrionChangePartyViewModel$retrieveAllGuests$1$2, reason: invalid class name */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        static final /* synthetic */ class AnonymousClass2 extends AdaptedFunctionReference implements Function0<Unit> {
            AnonymousClass2(Object obj) {
                super(0, obj, OrionChangePartyViewModel.class, "retrieveAllGuests", "retrieveAllGuests(Z)V", 0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m636invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m636invoke() {
                OrionChangePartyViewModel.retrieveAllGuests$default((OrionChangePartyViewModel) ((AdaptedFunctionReference) this).receiver, false, 1, null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(boolean z, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$forceCacheUpdate = z;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionChangePartyViewModel.this.new AnonymousClass1(this.$forceCacheUpdate, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object guests;
            String str;
            boolean z;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            OrionPartySelectionScreenContent orionPartySelectionScreenContent = null;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OrionPartyProductFlowFactory.OrionPartyProductFlow orionPartyProductFlow = OrionChangePartyViewModel.this.productFlow;
                if (orionPartyProductFlow == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("productFlow");
                    orionPartyProductFlow = null;
                }
                if (!(orionPartyProductFlow instanceof OrionPartyProductFlowFactory.OrionPartyProductFlow.OrionGenie) && (str = OrionChangePartyViewModel.this.parkId) != null && str.length() == 0) {
                    OrionErrors.UnableToDisplay unableToDisplay = OrionErrors.UnableToDisplay.INSTANCE;
                    OrionChangePartyViewModel.this.crashHelper.recordHandledException(new IllegalStateException("Guest Retrieval Error: parkId is null or empty"));
                    OrionChangePartyViewModel orionChangePartyViewModel = OrionChangePartyViewModel.this;
                    OrionPartySelectionScreenContent orionPartySelectionScreenContent2 = orionChangePartyViewModel.screenContent;
                    if (orionPartySelectionScreenContent2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                        orionPartySelectionScreenContent2 = null;
                    }
                    OrionPartySelectionScreenContent.PartySelectionGate unableToRetrieveGuestsMessage = orionPartySelectionScreenContent2.getUnableToRetrieveGuestsMessage();
                    OrionPartySelectionScreenContent orionPartySelectionScreenContent3 = OrionChangePartyViewModel.this.screenContent;
                    if (orionPartySelectionScreenContent3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                    } else {
                        orionPartySelectionScreenContent = orionPartySelectionScreenContent3;
                    }
                    orionChangePartyViewModel.onUnableToRetrieveGuests(unableToRetrieveGuestsMessage, unableToDisplay, new OrionFullScreenLoaderConfig(false, orionPartySelectionScreenContent.getLoader().getText(), R.style.OnlyFadeOutAnimation, null, null, null, 56, null), MAStackTraceAtCurrentLocation.Companion.getThrowable(), new C00021(OrionChangePartyViewModel.this));
                    return Unit.INSTANCE;
                }
                OrionGuestsRepository orionGuestsRepository = OrionChangePartyViewModel.this.orionGuestsRepository;
                String str2 = OrionChangePartyViewModel.this.parkId;
                OrionChangePartyNavData orionChangePartyNavData = OrionChangePartyViewModel.this.navData;
                if (orionChangePartyNavData == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("navData");
                    orionChangePartyNavData = null;
                }
                String productId = orionChangePartyNavData.getProductId();
                OrionChangePartyNavData orionChangePartyNavData2 = OrionChangePartyViewModel.this.navData;
                if (orionChangePartyNavData2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("navData");
                    orionChangePartyNavData2 = null;
                }
                OrionProductType productType = orionChangePartyNavData2.getProductType();
                OrionChangePartyNavData orionChangePartyNavData3 = OrionChangePartyViewModel.this.navData;
                if (orionChangePartyNavData3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("navData");
                    orionChangePartyNavData3 = null;
                }
                OrionFacilityInfo facilityInfo = orionChangePartyNavData3.getFacilityInfo();
                String id = facilityInfo != null ? facilityInfo.getId() : null;
                boolean z2 = this.$forceCacheUpdate;
                OrionChangePartyNavData orionChangePartyNavData4 = OrionChangePartyViewModel.this.navData;
                if (orionChangePartyNavData4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("navData");
                    orionChangePartyNavData4 = null;
                }
                boolean useItineraryCache = orionChangePartyNavData4.getUseItineraryCache();
                OrionChangePartyNavData orionChangePartyNavData5 = OrionChangePartyViewModel.this.navData;
                if (orionChangePartyNavData5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("navData");
                    orionChangePartyNavData5 = null;
                }
                String originalFacilityId = orionChangePartyNavData5.getOriginalFacilityId();
                this.label = 1;
                guests = orionGuestsRepository.getGuests(str2, productId, productType, id, z2, useItineraryCache, originalFacilityId, this);
                if (guests == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                guests = obj;
            }
            Result.Success success = (Result) guests;
            if (success instanceof Result.Success) {
                Result.Success success2 = success;
                OrionGuests orionGuests = (OrionGuests) success2.getData();
                OrionChangePartyViewModel.this.maxPartyLimiter.setSelectionLimit(orionGuests.getSelectionLimit());
                List listPlus = CollectionsKt.plus(CollectionsKt.plus(orionGuests.getEligibleGuests(), orionGuests.getIneligibleGuests()), orionGuests.getNeedsGenieGuests());
                List listPlus2 = CollectionsKt.plus(orionGuests.getIneligibleGuests(), orionGuests.getNeedsGenieGuests());
                List eligibleGuests = orionGuests.getEligibleGuests();
                if (!(eligibleGuests instanceof Collection) || !eligibleGuests.isEmpty()) {
                    Iterator it = eligibleGuests.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z = false;
                            break;
                        }
                        if (((OrionGuestModel) it.next()).isAccountHolder()) {
                            z = true;
                            break;
                        }
                    }
                } else {
                    z = false;
                    break;
                }
                String ineligibleReasonGroup = OrionChangePartyViewModel.this.accessibilityEligibleGuestHelper.getIneligibleReasonGroup(orionGuests.getIneligibleGuests());
                OrionChangePartyAnalyticsHelper orionChangePartyAnalyticsHelper = OrionChangePartyViewModel.this.analyticsHelper;
                OrionChangePartyNavData orionChangePartyNavData6 = OrionChangePartyViewModel.this.navData;
                if (orionChangePartyNavData6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("navData");
                    orionChangePartyNavData6 = null;
                }
                boolean zIsOnboarded = orionChangePartyNavData6.isOnboarded();
                int size = orionGuests.getEligibleGuests().size();
                int size2 = listPlus2.size();
                OrionChangePartyNavData orionChangePartyNavData7 = OrionChangePartyViewModel.this.navData;
                if (orionChangePartyNavData7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("navData");
                    orionChangePartyNavData7 = null;
                }
                orionChangePartyAnalyticsHelper.trackStateChangePartyScreenLoad(z, zIsOnboarded, size, size2, orionChangePartyNavData7.getSelectedIds().size(), listPlus.size(), TimeExtensionsKt.toLocalDateTime(OrionChangePartyViewModel.this.time), ineligibleReasonGroup);
                OrionChangePartyViewModel orionChangePartyViewModel2 = OrionChangePartyViewModel.this;
                OrionGuestToOrionPartySelectUIMapper orionGuestToOrionPartySelectUIMapper = orionChangePartyViewModel2.mapper;
                OrionPartySelectionScreenContent orionPartySelectionScreenContent4 = OrionChangePartyViewModel.this.screenContent;
                if (orionPartySelectionScreenContent4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                    orionPartySelectionScreenContent4 = null;
                }
                List<OrionGuestModel> eligibleGuests2 = ((OrionGuests) success2.getData()).getEligibleGuests();
                OrionChangePartyNavData orionChangePartyNavData8 = OrionChangePartyViewModel.this.navData;
                if (orionChangePartyNavData8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("navData");
                    orionChangePartyNavData8 = null;
                }
                List<OrionPartySelectUIModel> map = orionGuestToOrionPartySelectUIMapper.map(orionPartySelectionScreenContent4, eligibleGuests2, new OrionGuestToOrionPartySelectUIMapper.OrionSelectionState.PreSelectedGuestsSelected(CollectionsKt.toList(orionChangePartyNavData8.getSelectedIds())));
                OrionGuestToOrionPartySelectUIMapper orionGuestToOrionPartySelectUIMapper2 = OrionChangePartyViewModel.this.mapper;
                OrionPartySelectionScreenContent orionPartySelectionScreenContent5 = OrionChangePartyViewModel.this.screenContent;
                if (orionPartySelectionScreenContent5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                    orionPartySelectionScreenContent5 = null;
                }
                List<OrionGuestModel> needsGenieGuests = ((OrionGuests) success2.getData()).getNeedsGenieGuests();
                OrionGuestToOrionPartySelectUIMapper.OrionSelectionState.NoGuestsSelected noGuestsSelected = OrionGuestToOrionPartySelectUIMapper.OrionSelectionState.NoGuestsSelected.INSTANCE;
                List<OrionPartySelectUIModel> map2 = orionGuestToOrionPartySelectUIMapper2.map(orionPartySelectionScreenContent5, needsGenieGuests, noGuestsSelected);
                OrionGuestToOrionPartySelectUIMapper orionGuestToOrionPartySelectUIMapper3 = OrionChangePartyViewModel.this.mapper;
                OrionPartySelectionScreenContent orionPartySelectionScreenContent6 = OrionChangePartyViewModel.this.screenContent;
                if (orionPartySelectionScreenContent6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                } else {
                    orionPartySelectionScreenContent = orionPartySelectionScreenContent6;
                }
                orionChangePartyViewModel2.onAllGuestsReceived(map, map2, orionGuestToOrionPartySelectUIMapper3.map(orionPartySelectionScreenContent, ((OrionGuests) success2.getData()).getIneligibleGuests(), noGuestsSelected), ((OrionGuests) success2.getData()).getSegments());
            } else {
                if (!(success instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                OrionErrors.General general = new OrionErrors.General(true);
                OrionChangePartyViewModel.this.crashHelper.recordHandledException(new IllegalStateException("Guests Retrieval Error: Result Failure"));
                OrionChangePartyViewModel.this.analyticsHelper.trackActionUserAlert(general, 0);
                OrionChangePartyViewModel orionChangePartyViewModel3 = OrionChangePartyViewModel.this;
                OrionPartySelectionScreenContent orionPartySelectionScreenContent7 = orionChangePartyViewModel3.screenContent;
                if (orionPartySelectionScreenContent7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                    orionPartySelectionScreenContent7 = null;
                }
                OrionPartySelectionScreenContent.PartySelectionGate unableToRetrieveGuestsMessage2 = orionPartySelectionScreenContent7.getUnableToRetrieveGuestsMessage();
                OrionPartySelectionScreenContent orionPartySelectionScreenContent8 = OrionChangePartyViewModel.this.screenContent;
                if (orionPartySelectionScreenContent8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                } else {
                    orionPartySelectionScreenContent = orionPartySelectionScreenContent8;
                }
                orionChangePartyViewModel3.onUnableToRetrieveGuests(unableToRetrieveGuestsMessage2, general, new OrionFullScreenLoaderConfig(false, orionPartySelectionScreenContent.getLoader().getText(), R.style.OnlyFadeOutAnimation, null, null, null, 56, null), ((Result.Failure) success).getException(), new AnonymousClass2(OrionChangePartyViewModel.this));
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public OrionChangePartyViewModel(@NotNull x xVar, @NotNull OrionPartyManager orionPartyManager, @NotNull OrionMaxPartyLimiter orionMaxPartyLimiter, @NotNull MAScreenContentRepository<OrionPartySelectionScreenContent> mAScreenContentRepository, @NotNull l lVar, @NotNull OrionGuestsRepository orionGuestsRepository, @NotNull OrionPartyViewTypeFactoryProvider orionPartyViewTypeFactoryProvider, @NotNull OrionPartyProductFlowFactory orionPartyProductFlowFactory, @NotNull OrionUnableToDisplayScreenFactory orionUnableToDisplayScreenFactory, @NotNull o oVar, @NotNull OrionChangePartyAnalyticsHelper orionChangePartyAnalyticsHelper, @NotNull OrionGuestToOrionPartySelectUIMapper orionGuestToOrionPartySelectUIMapper, @NotNull OrionPartyAccessibilityEligibleGuestHelper orionPartyAccessibilityEligibleGuestHelper, @NotNull OrionFinishChangePartyActivityHelper orionFinishChangePartyActivityHelper, @NotNull ScreenNavigationHelper screenNavigationHelper, @NotNull OrionExternalDeepLinkFactory orionExternalDeepLinkFactory, @NotNull OrionSegmentToMAPricingSegmentsSectionDataMapper orionSegmentToMAPricingSegmentsSectionDataMapper) {
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(orionPartyManager, "partyManager");
        Intrinsics.checkNotNullParameter(orionMaxPartyLimiter, "maxPartyLimiter");
        Intrinsics.checkNotNullParameter(mAScreenContentRepository, "contentRepository");
        Intrinsics.checkNotNullParameter(lVar, "facilityRepository");
        Intrinsics.checkNotNullParameter(orionGuestsRepository, "orionGuestsRepository");
        Intrinsics.checkNotNullParameter(orionPartyViewTypeFactoryProvider, "viewTypeFactoryProvider");
        Intrinsics.checkNotNullParameter(orionPartyProductFlowFactory, "productFlowFactory");
        Intrinsics.checkNotNullParameter(orionUnableToDisplayScreenFactory, "unableToDisplayScreenFactory");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(orionChangePartyAnalyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(orionGuestToOrionPartySelectUIMapper, "mapper");
        Intrinsics.checkNotNullParameter(orionPartyAccessibilityEligibleGuestHelper, "accessibilityEligibleGuestHelper");
        Intrinsics.checkNotNullParameter(orionFinishChangePartyActivityHelper, "finishChangePartyActivityHelper");
        Intrinsics.checkNotNullParameter(screenNavigationHelper, "screenNavigationHelper");
        Intrinsics.checkNotNullParameter(orionExternalDeepLinkFactory, "deepLinkFactory");
        Intrinsics.checkNotNullParameter(orionSegmentToMAPricingSegmentsSectionDataMapper, "orionSegmentsMapper");
        this.time = xVar;
        this.partyManager = orionPartyManager;
        this.maxPartyLimiter = orionMaxPartyLimiter;
        this.contentRepository = mAScreenContentRepository;
        this.facilityRepository = lVar;
        this.orionGuestsRepository = orionGuestsRepository;
        this.viewTypeFactoryProvider = orionPartyViewTypeFactoryProvider;
        this.productFlowFactory = orionPartyProductFlowFactory;
        this.unableToDisplayScreenFactory = orionUnableToDisplayScreenFactory;
        this.crashHelper = oVar;
        this.analyticsHelper = orionChangePartyAnalyticsHelper;
        this.mapper = orionGuestToOrionPartySelectUIMapper;
        this.accessibilityEligibleGuestHelper = orionPartyAccessibilityEligibleGuestHelper;
        this.finishChangePartyActivityHelper = orionFinishChangePartyActivityHelper;
        this.screenNavigationHelper = screenNavigationHelper;
        this.deepLinkFactory = orionExternalDeepLinkFactory;
        this.orionSegmentsMapper = orionSegmentToMAPricingSegmentsSectionDataMapper;
        this.segments = CollectionsKt.emptyList();
        this.stateLiveData = new r0<>();
    }

    private final OrionPartyGuestListProvider.DefaultPartyGuestListProvider getDefaultPartyGuestListProvider() {
        return new OrionPartyGuestListProvider.DefaultPartyGuestListProvider(this.partyManager.getSelectedParty(), this.partyManager.getUnselectedParty(), SetsKt.plus(this.partyManager.getNeedsGeniePlusGuests(), this.partyManager.getNotEligibleGuests()));
    }

    private final boolean hasMultiplePricingSegments(Set<com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel> set, List<OrionSegment> list) {
        Object next;
        ArrayList arrayList = new ArrayList();
        for (com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel orionGuestModel : set) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                List guests = ((OrionSegment) next).getGuests();
                if (!(guests instanceof Collection) || !guests.isEmpty()) {
                    Iterator it2 = guests.iterator();
                    while (it2.hasNext()) {
                        if (Intrinsics.areEqual(orionGuestModel.getGuestId(), ((OrionGuestModel) it2.next()).getGuestId())) {
                            break;
                        }
                    }
                }
            }
            OrionSegment orionSegment = (OrionSegment) next;
            String key = orionSegment != null ? orionSegment.getKey() : null;
            if (key != null) {
                arrayList.add(key);
            }
        }
        return CollectionsKt.distinct(arrayList).size() > 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onAddAGuestClicked() {
        com.disney.wdpro.aligator.c navigator = this.screenNavigationHelper.getNavigator();
        if (navigator != null) {
            navigator.o(this.deepLinkFactory.getNavigationEntry(OrionExternalDeepLinkFactory.OrionDeepLinkConfig.AddGuest.INSTANCE));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onAllGuestsReceived(List<OrionPartySelectUIModel> eligibleGuests, List<OrionPartySelectUIModel> needsGenieGuests, List<OrionPartySelectUIModel> ineligibleGuests, List<OrionSegment> segments) {
        if (segments != null) {
            this.segments = segments;
        }
        this.partyManager.initPartyManager(eligibleGuests, needsGenieGuests, ineligibleGuests);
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
        this.stateLiveData.setValue(new UIState.AllGuestsRetrieved(orionPartyViewTypeFactory.create(orionPartyProductFlow, getDefaultPartyGuestListProvider()), this.partyManager.isAllGuestsSelected(), this.partyManager.hasSelectedGuests()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onContinuePressed$lambda$1(OrionChangePartyViewModel orionChangePartyViewModel) {
        Set<OrionPartyUIModel> selectedParty = orionChangePartyViewModel.partyManager.getSelectedParty();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(selectedParty, 10));
        Iterator<T> it = selectedParty.iterator();
        while (it.hasNext()) {
            arrayList.add(orionChangePartyViewModel.toOrionGuestModel((OrionPartyUIModel) it.next()));
        }
        orionChangePartyViewModel.finishChangePartyActivityHelper.finishActivity(new OrionChangePartyActivityResult.ChangeParty(CollectionsKt.toSet(arrayList)));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onUnableToRetrieveGuests(OrionPartySelectionScreenContent.PartySelectionGate content, OrionErrors error, OrionFullScreenLoaderConfig loaderConfig, Throwable throwable, Function0<Unit> retryTask) {
        this.stateLiveData.setValue(new UIState.GuestRetrievalError(content.getPageTitle(), this.unableToDisplayScreenFactory.getScreen(new OrionUnableToDisplayScreenFactory.ScreenConfig(content.getInformationMessage().getAssetType(), content.getInformationMessage().getText())), error, loaderConfig, true, throwable, retryTask));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void onUnderMaxPartySizeVerified(Function0<Unit> task) throws NoWhenBranchMatchedException {
        MaxPartyState maxPartyStateCalculateMaxPartyState = this.maxPartyLimiter.calculateMaxPartyState(this.partyManager.getSelectedPartyCount());
        if (Intrinsics.areEqual(maxPartyStateCalculateMaxPartyState, MaxPartyState.BelowLimit.INSTANCE)) {
            task.invoke();
            return;
        }
        if (!(maxPartyStateCalculateMaxPartyState instanceof MaxPartyState.AboveLimit)) {
            throw new NoWhenBranchMatchedException();
        }
        MaxPartyState.AboveLimit aboveLimit = (MaxPartyState.AboveLimit) maxPartyStateCalculateMaxPartyState;
        OrionErrors.PartyLimitReached partyLimitReached = new OrionErrors.PartyLimitReached(aboveLimit.getSizeLimit());
        this.analyticsHelper.trackActionMaxPartySizeExceeded(partyLimitReached, this.partyManager.getSelectedPartyCount(), aboveLimit.getSizeLimit());
        this.stateLiveData.setValue(new UIState.Error(partyLimitReached, false, null, MAStackTraceAtCurrentLocation.Companion.getThrowable(), null, true, 20, null));
    }

    private final void retrieveAllGuests(boolean forceCacheUpdate) {
        i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(forceCacheUpdate, null), 3, (Object) null);
    }

    static /* synthetic */ void retrieveAllGuests$default(OrionChangePartyViewModel orionChangePartyViewModel, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        orionChangePartyViewModel.retrieveAllGuests(z);
    }

    private final com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel toOrionGuestModel(OrionPartyUIModel orionPartyUIModel) {
        boolean zIsAccountHolder = orionPartyUIModel.isAccountHolder();
        String guestId = orionPartyUIModel.getGuestId();
        MAAssetType imageAssetType = orionPartyUIModel.getImageAssetType();
        String displayedText = orionPartyUIModel.getDisplayedText();
        boolean zIsCastIssuedPass = orionPartyUIModel.isCastIssuedPass();
        OrionAdmissionType admissionType = orionPartyUIModel.getAdmissionType();
        OrionPartyUIModel.OrionEligibilityState eligibilityState = orionPartyUIModel.getEligibilityState();
        OrionPartyUIModel.OrionEligibilityState.NotEligible notEligible = eligibilityState instanceof OrionPartyUIModel.OrionEligibilityState.NotEligible ? (OrionPartyUIModel.OrionEligibilityState.NotEligible) eligibilityState : null;
        return new com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel(zIsAccountHolder, guestId, imageAssetType, displayedText, zIsCastIssuedPass, null, admissionType, notEligible != null ? new com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel.PartyIneligibleReasonInfo(notEligible.getNotEligibleReason(), notEligible.getAdditionalReasonInfo()) : null);
    }

    @NotNull
    public /* bridge */ List<OrionSegment> filterBy(@NotNull List<OrionSegment> list, @NotNull Set<String> set) {
        return super.filterBy(list, set);
    }

    @NotNull
    public final m0<UIState> getStateChanges() {
        return this.stateLiveData;
    }

    public final void initFlow(@NotNull OrionChangePartyNavData navData) {
        String ancestorThemePark;
        String oneSourceParkId;
        OrionPartyProductFlowFactory.OrionPartyProductFlow orionPartyProductFlow;
        String ancestorThemePark2;
        String name;
        String dbId;
        Intrinsics.checkNotNullParameter(navData, "navData");
        Result.Failure screenContent = this.contentRepository.getScreenContent();
        if (screenContent instanceof Result.Failure) {
            this.stateLiveData.setValue(new UIState.Error(new OrionErrors.General(false), false, null, screenContent.getException(), null, false, 22, null));
            return;
        }
        if (!(screenContent instanceof Result.Success)) {
            throw new NoWhenBranchMatchedException();
        }
        this.screenContent = (OrionPartySelectionScreenContent) ((Result.Success) screenContent).getData();
        r0<UIState> r0Var = this.stateLiveData;
        OrionPartySelectionScreenContent orionPartySelectionScreenContent = this.screenContent;
        if (orionPartySelectionScreenContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionPartySelectionScreenContent = null;
        }
        TextWithAccessibility pageTitle = orionPartySelectionScreenContent.getPageTitle();
        OrionPartySelectionScreenContent orionPartySelectionScreenContent2 = this.screenContent;
        if (orionPartySelectionScreenContent2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionPartySelectionScreenContent2 = null;
        }
        r0Var.setValue(new UIState.ScreenContentObtained(pageTitle, new OrionFullScreenLoaderConfig(false, orionPartySelectionScreenContent2.getLoader().getText(), R.style.OnlyFadeOutAnimation, null, null, null, 56, null)));
        this.navData = navData;
        OrionFacilityInfo facilityInfo = navData.getFacilityInfo();
        if (facilityInfo != null && (dbId = facilityInfo.getDbId()) != null) {
            this.facility = this.facilityRepository.findWithId(dbId);
        }
        OrionPartyProductFlowFactory orionPartyProductFlowFactory = this.productFlowFactory;
        OrionProductType productType = navData.getProductType();
        OrionFacilityInfo facilityInfo2 = navData.getFacilityInfo();
        OrionPartySelectionScreenContent orionPartySelectionScreenContent3 = this.screenContent;
        if (orionPartySelectionScreenContent3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionPartySelectionScreenContent3 = null;
        }
        TextWithAccessibility genieProductText = orionPartySelectionScreenContent3.getGenieProductText();
        OrionPartySelectionScreenContent orionPartySelectionScreenContent4 = this.screenContent;
        if (orionPartySelectionScreenContent4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionPartySelectionScreenContent4 = null;
        }
        this.productFlow = orionPartyProductFlowFactory.createProductFlow(productType, facilityInfo2, genieProductText, orionPartySelectionScreenContent4.getHeightRequirementAccessibility());
        Facility facility = this.facility;
        if (facility == null || (ancestorThemePark = facility.getAncestorThemePark()) == null) {
            ancestorThemePark = "";
        }
        this.parkName = ancestorThemePark;
        Facility facility2 = this.facility;
        if (facility2 == null || (oneSourceParkId = FacilityExtensionsKt.getOneSourceParkId(facility2)) == null) {
            oneSourceParkId = "";
        }
        this.parkId = oneSourceParkId;
        OrionPartyViewTypeFactoryProvider orionPartyViewTypeFactoryProvider = this.viewTypeFactoryProvider;
        OrionPartySelectionScreenContent orionPartySelectionScreenContent5 = this.screenContent;
        if (orionPartySelectionScreenContent5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionPartySelectionScreenContent5 = null;
        }
        this.viewTypeFactory = orionPartyViewTypeFactoryProvider.getPartyScreenFactory(new OrionPartyViewTypeFactoryProvider.MAPartyScreenType.ChangeParty(orionPartySelectionScreenContent5, new AnonymousClass2(this)));
        OrionChangePartyAnalyticsHelper orionChangePartyAnalyticsHelper = this.analyticsHelper;
        OrionPartyProductFlowFactory.OrionPartyProductFlow orionPartyProductFlow2 = this.productFlow;
        if (orionPartyProductFlow2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("productFlow");
            orionPartyProductFlow = null;
        } else {
            orionPartyProductFlow = orionPartyProductFlow2;
        }
        OrionFacilityInfo facilityInfo3 = navData.getFacilityInfo();
        OrionFacilityInfo orionFacilityInfo = facilityInfo3 == null ? new OrionFacilityInfo("", "", null, 4, null) : facilityInfo3;
        Facility facility3 = this.facility;
        String str = (facility3 == null || (name = facility3.getName()) == null) ? "" : name;
        LocalDate localDate = TimeExtensionsKt.toLocalDate(this.time);
        LocalTime availTime = navData.getAvailTime();
        Facility facility4 = this.facility;
        orionChangePartyAnalyticsHelper.init(orionPartyProductFlow, orionFacilityInfo, str, localDate, availTime, (facility4 == null || (ancestorThemePark2 = facility4.getAncestorThemePark()) == null) ? "" : ancestorThemePark2);
        retrieveAllGuests$default(this, false, 1, null);
        this.isInitialized = true;
    }

    public final void onContinuePressed() {
        Set<OrionPartyUIModel> selectedParty = this.partyManager.getSelectedParty();
        boolean z = false;
        if (!(selectedParty instanceof Collection) || !selectedParty.isEmpty()) {
            Iterator<T> it = selectedParty.iterator();
            while (it.hasNext()) {
                if (((OrionPartyUIModel) it.next()).isAccountHolder()) {
                    z = true;
                    break;
                }
            }
        }
        this.analyticsHelper.trackActionContinue(z, this.partyManager.getSelectedPartyCount(), this.partyManager.getAllSelectableGuestsCount(), TimeExtensionsKt.toLocalDateTime(this.time));
        onUnderMaxPartySizeVerified(new Function0() { // from class: com.disney.wdpro.ma.orion.ui.party.change.ui.f
            public final Object invoke() {
                return OrionChangePartyViewModel.onContinuePressed$lambda$1(this.a);
            }
        });
    }

    public final void onLinkAGuestResult(boolean isLinkingSuccess) {
        if (this.isInitialized) {
            if (!isLinkingSuccess) {
                this.stateLiveData.setValue(new UIState.Error(new OrionErrors.General(false), false, null, MAStackTraceAtCurrentLocation.Companion.getThrowable(), null, this.partyManager.hasSelectedGuests(), 22, null));
                return;
            }
            r0<UIState> r0Var = this.stateLiveData;
            OrionPartySelectionScreenContent orionPartySelectionScreenContent = this.screenContent;
            OrionPartySelectionScreenContent orionPartySelectionScreenContent2 = null;
            if (orionPartySelectionScreenContent == null) {
                Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                orionPartySelectionScreenContent = null;
            }
            TextWithAccessibility pageTitle = orionPartySelectionScreenContent.getPageTitle();
            OrionPartySelectionScreenContent orionPartySelectionScreenContent3 = this.screenContent;
            if (orionPartySelectionScreenContent3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            } else {
                orionPartySelectionScreenContent2 = orionPartySelectionScreenContent3;
            }
            r0Var.setValue(new UIState.AddAGuestResult(pageTitle, new OrionFullScreenLoaderConfig(false, orionPartySelectionScreenContent2.getLoader().getText(), R.style.OnlyFadeOutAnimation, null, null, null, 56, null)));
            retrieveAllGuests(true);
        }
    }

    public final void resumeFlow() {
        OrionPartyViewTypeFactory orionPartyViewTypeFactory = this.viewTypeFactory;
        OrionPartySelectionScreenContent orionPartySelectionScreenContent = null;
        if (orionPartyViewTypeFactory == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewTypeFactory");
            orionPartyViewTypeFactory = null;
        }
        OrionPartyProductFlowFactory.OrionPartyProductFlow orionPartyProductFlow = this.productFlow;
        if (orionPartyProductFlow == null) {
            Intrinsics.throwUninitializedPropertyAccessException("productFlow");
            orionPartyProductFlow = null;
        }
        List<MADiffUtilAdapterItem> listCreate = orionPartyViewTypeFactory.create(orionPartyProductFlow, getDefaultPartyGuestListProvider());
        r0<UIState> r0Var = this.stateLiveData;
        boolean zHasSelectedGuests = this.partyManager.hasSelectedGuests();
        OrionPartySelectionScreenContent orionPartySelectionScreenContent2 = this.screenContent;
        if (orionPartySelectionScreenContent2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
        } else {
            orionPartySelectionScreenContent = orionPartySelectionScreenContent2;
        }
        r0Var.setValue(new UIState.ResumeScreenState(listCreate, zHasSelectedGuests, orionPartySelectionScreenContent.getPageTitle()));
    }

    public final void selectAll(boolean isSelected) {
        this.partyManager.setAllPartyMembers(isSelected);
        OrionPartyViewTypeFactory orionPartyViewTypeFactory = this.viewTypeFactory;
        OrionPartySelectionScreenContent orionPartySelectionScreenContent = null;
        if (orionPartyViewTypeFactory == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewTypeFactory");
            orionPartyViewTypeFactory = null;
        }
        OrionPartyProductFlowFactory.OrionPartyProductFlow orionPartyProductFlow = this.productFlow;
        if (orionPartyProductFlow == null) {
            Intrinsics.throwUninitializedPropertyAccessException("productFlow");
            orionPartyProductFlow = null;
        }
        List<MADiffUtilAdapterItem> listCreate = orionPartyViewTypeFactory.create(orionPartyProductFlow, getDefaultPartyGuestListProvider());
        OrionPartyAccessibilityEligibleGuestHelper orionPartyAccessibilityEligibleGuestHelper = this.accessibilityEligibleGuestHelper;
        OrionPartySelectionScreenContent orionPartySelectionScreenContent2 = this.screenContent;
        if (orionPartySelectionScreenContent2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
        } else {
            orionPartySelectionScreenContent = orionPartySelectionScreenContent2;
        }
        String selectAllMessage = orionPartyAccessibilityEligibleGuestHelper.getSelectAllMessage(orionPartySelectionScreenContent.getSelectAllCta(), isSelected);
        boolean zHasSelectedGuests = this.partyManager.hasSelectedGuests();
        this.stateLiveData.setValue(new UIState.SelectAllSelected(zHasSelectedGuests, listCreate, selectAllMessage, zHasSelectedGuests));
        this.analyticsHelper.trackActionSelectAll(isSelected, this.partyManager.getSelectedPartyCount(), TimeExtensionsKt.toLocalDateTime(this.time));
    }

    public final void selectGuest(@NotNull String guestId, boolean isSelected) {
        String displayedText;
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        this.partyManager.getGuest(guestId);
        this.partyManager.selectGuest(guestId, isSelected);
        OrionPartyViewTypeFactory orionPartyViewTypeFactory = this.viewTypeFactory;
        OrionPartyAccessibilityScreenContent orionPartyAccessibilityScreenContent = null;
        if (orionPartyViewTypeFactory == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewTypeFactory");
            orionPartyViewTypeFactory = null;
        }
        OrionPartyProductFlowFactory.OrionPartyProductFlow orionPartyProductFlow = this.productFlow;
        if (orionPartyProductFlow == null) {
            Intrinsics.throwUninitializedPropertyAccessException("productFlow");
            orionPartyProductFlow = null;
        }
        List<MADiffUtilAdapterItem> listCreate = orionPartyViewTypeFactory.create(orionPartyProductFlow, getDefaultPartyGuestListProvider());
        int selectedPartyCount = this.partyManager.getSelectedPartyCount();
        OrionPartySelectUIModel guest = this.partyManager.getGuest(guestId);
        if (guest == null || (displayedText = guest.getDisplayedText()) == null) {
            displayedText = "";
        }
        OrionPartyAccessibilityEligibleGuestHelper orionPartyAccessibilityEligibleGuestHelper = this.accessibilityEligibleGuestHelper;
        OrionPartyAccessibilityScreenContent orionPartyAccessibilityScreenContent2 = this.screenContent;
        if (orionPartyAccessibilityScreenContent2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
        } else {
            orionPartyAccessibilityScreenContent = orionPartyAccessibilityScreenContent2;
        }
        this.stateLiveData.setValue(new UIState.GuestSelected(this.maxPartyLimiter.isBelowLimit(this.partyManager.getSelectedPartyCount()), listCreate, this.accessibilityEligibleGuestHelper.getFocusId(isSelected, selectedPartyCount), orionPartyAccessibilityEligibleGuestHelper.getGuestOnClickMessage(isSelected, displayedText, selectedPartyCount, orionPartyAccessibilityScreenContent), this.partyManager.hasSelectedGuests()));
        this.analyticsHelper.trackActionGuestSelection(isSelected);
    }
}
