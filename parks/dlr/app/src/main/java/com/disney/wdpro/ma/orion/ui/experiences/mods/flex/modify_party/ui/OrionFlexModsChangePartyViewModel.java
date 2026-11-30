package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.ui;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.ma.orion.cms.dynamicdata.mods.flex.modify_party.OrionFlexModsModifyPartyAccessibilityScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.mods.flex.modify_party.OrionFlexModsModifyPartyScreenContent;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.common.enums.OrionAdmissionType;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFullScreenLoaderConfig;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrors;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.OrionFlexModsChangePartyViewTypeFactory;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.OrionFlexModsChangePartyViewTypeFactoryProvider;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.accessibility.OrionFlexModsPartyAccessibilityEligibleGuestHelper;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.analytics.OrionFlexModsChangePartyCTAsAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.analytics.OrionFlexModsChangePartyPageLoadAnalytics;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.mappers.OrionGuestToOrionFlexModsPartySelectUIMapper;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.navigation.OrionFinishFlexModsChangePartyActivityHelper;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.navigation.OrionFlexModsChangePartyActivityResult;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.navigation.OrionFlexModsChangePartyNavData;
import com.disney.wdpro.ma.orion.ui.party.common.MaxPartyState;
import com.disney.wdpro.ma.orion.ui.party.common.OrionMaxPartyLimiter;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyGuestListProvider;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyManager;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyUIModel;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.factories.screen.OrionUnableToDisplayScreenFactory;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.guest.OrionPartySelectUIModel;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.MAStackTraceAtCurrentLocation;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MAScreenContentRepository;
import com.disney.wdpro.ma.support.facility.MAFacilityRepository;
import com.disney.wdpro.ma.support.facility.model.MAFacility;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import java.util.ArrayList;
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
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000Ü\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 p2\u00020\u0001:\u0002qpBg\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0018\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001bH\u0082@¢\u0006\u0004\b\u001e\u0010\u001fJ\u0013\u0010\"\u001a\u00020!*\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u001d\u0010&\u001a\u00020\u001d2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001d0$H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u001dH\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b+\u0010,J9\u00102\u001a\u00020\u001d2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020.0-2\f\u00100\u001a\b\u0012\u0004\u0012\u00020.0-2\f\u00101\u001a\b\u0012\u0004\u0012\u00020.0-H\u0002¢\u0006\u0004\b2\u00103J=\u0010=\u001a\u00020\u001d2\u0006\u00105\u001a\u0002042\u0006\u00107\u001a\u0002062\u0006\u00109\u001a\u0002082\u0006\u0010;\u001a\u00020:2\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u001d0$H\u0002¢\u0006\u0004\b=\u0010>J\u0013\u0010A\u001a\b\u0012\u0004\u0012\u00020@0?¢\u0006\u0004\bA\u0010BJ\u0015\u0010E\u001a\u00020\u001d2\u0006\u0010D\u001a\u00020C¢\u0006\u0004\bE\u0010FJ\r\u0010G\u001a\u00020\u001d¢\u0006\u0004\bG\u0010)J\u001d\u0010K\u001a\u00020\u001d2\u0006\u0010H\u001a\u00020\u001b2\u0006\u0010J\u001a\u00020I¢\u0006\u0004\bK\u0010LJ\u0015\u0010M\u001a\u00020\u001d2\u0006\u0010J\u001a\u00020I¢\u0006\u0004\bM\u0010NJ\r\u0010O\u001a\u00020\u001d¢\u0006\u0004\bO\u0010)R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010PR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010QR\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010RR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010SR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010TR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010UR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010VR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010WR\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010XR\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010YR\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010ZR\u0016\u0010\\\u001a\u00020[8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\\\u0010]R\u0016\u0010^\u001a\u00020\u00078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b^\u0010_R\u0016\u0010D\u001a\u00020C8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bD\u0010`R\u0016\u0010b\u001a\u00020a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bb\u0010cR\u0016\u0010d\u001a\u00020a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bd\u0010cR\u0018\u0010e\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0018\u0010g\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010fR\u0018\u0010i\u001a\u0004\u0018\u00010h8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010jR\u0016\u0010k\u001a\u00020I8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010lR\u001a\u0010n\u001a\b\u0012\u0004\u0012\u00020@0m8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010o¨\u0006r"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/ui/OrionFlexModsChangePartyViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyManager;", "partyManager", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionMaxPartyLimiter;", "maxPartyLimiter", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MAScreenContentRepository;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_party/OrionFlexModsModifyPartyScreenContent;", "contentRepository", "Lcom/disney/wdpro/ma/support/facility/MAFacilityRepository;", "facilityRepository", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/OrionFlexModsChangePartyViewTypeFactoryProvider;", "viewTypeFactoryProvider", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/factories/screen/OrionUnableToDisplayScreenFactory;", "unableToDisplayScreenFactory", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/mappers/OrionGuestToOrionFlexModsPartySelectUIMapper;", "mapper", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/accessibility/OrionFlexModsPartyAccessibilityEligibleGuestHelper;", "accessibilityEligibleGuestHelper", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/navigation/OrionFinishFlexModsChangePartyActivityHelper;", "finishChangePartyActivityHelper", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/analytics/OrionFlexModsChangePartyPageLoadAnalytics;", "pageLoadAnalytics", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/analytics/OrionFlexModsChangePartyCTAsAnalyticsHelper;", "ctasAnalyticsHelper", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyManager;Lcom/disney/wdpro/ma/orion/ui/party/common/OrionMaxPartyLimiter;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MAScreenContentRepository;Lcom/disney/wdpro/ma/support/facility/MAFacilityRepository;Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/OrionFlexModsChangePartyViewTypeFactoryProvider;Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/factories/screen/OrionUnableToDisplayScreenFactory;Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/mappers/OrionGuestToOrionFlexModsPartySelectUIMapper;Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/accessibility/OrionFlexModsPartyAccessibilityEligibleGuestHelper;Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/navigation/OrionFinishFlexModsChangePartyActivityHelper;Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/analytics/OrionFlexModsChangePartyPageLoadAnalytics;Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/analytics/OrionFlexModsChangePartyCTAsAnalyticsHelper;)V", "", "dbId", "", "fetchFacility", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyUIModel;", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "toOrionGuestModel", "(Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyUIModel;)Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "Lkotlin/Function0;", "task", "onUnderMaxPartySizeVerified", "(Lkotlin/jvm/functions/Function0;)V", "displayGuests", "()V", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyGuestListProvider$DefaultPartyGuestListProvider;", "getDefaultPartyGuestListProvider", "()Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyGuestListProvider$DefaultPartyGuestListProvider;", "", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/guest/OrionPartySelectUIModel;", "eligibleGuests", "needsGenieGuests", "ineligibleGuests", "onAllGuestsReceived", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_party/OrionFlexModsModifyPartyScreenContent$PartySelectionGate;", "content", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;", "error", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;", "loaderConfig", "", "throwable", "retryTask", "onUnableToRetrieveGuests", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_party/OrionFlexModsModifyPartyScreenContent$PartySelectionGate;Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;Ljava/lang/Throwable;Lkotlin/jvm/functions/Function0;)V", "Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/ui/OrionFlexModsChangePartyViewModel$UIState;", "getStateChanges", "()Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/navigation/OrionFlexModsChangePartyNavData;", "navData", "initFlow", "(Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/navigation/OrionFlexModsChangePartyNavData;)V", "resumeFlow", "guestId", "", "isSelected", "selectGuest", "(Ljava/lang/String;Z)V", "selectAll", "(Z)V", "onContinuePressed", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyManager;", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionMaxPartyLimiter;", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MAScreenContentRepository;", "Lcom/disney/wdpro/ma/support/facility/MAFacilityRepository;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/OrionFlexModsChangePartyViewTypeFactoryProvider;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/factories/screen/OrionUnableToDisplayScreenFactory;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/mappers/OrionGuestToOrionFlexModsPartySelectUIMapper;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/accessibility/OrionFlexModsPartyAccessibilityEligibleGuestHelper;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/navigation/OrionFinishFlexModsChangePartyActivityHelper;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/analytics/OrionFlexModsChangePartyPageLoadAnalytics;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/analytics/OrionFlexModsChangePartyCTAsAnalyticsHelper;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/OrionFlexModsChangePartyViewTypeFactory;", "viewTypeFactory", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/OrionFlexModsChangePartyViewTypeFactory;", "screenContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_party/OrionFlexModsModifyPartyScreenContent;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/navigation/OrionFlexModsChangePartyNavData;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "experienceName", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "description", "parkName", "Ljava/lang/String;", "parkId", "Lcom/disney/wdpro/ma/support/facility/model/MAFacility;", "facility", "Lcom/disney/wdpro/ma/support/facility/model/MAFacility;", "isInitialized", "Z", "Landroidx/lifecycle/r0;", "stateLiveData", "Landroidx/lifecycle/r0;", "Companion", "UIState", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionFlexModsChangePartyViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionFlexModsChangePartyViewModel.kt\ncom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/ui/OrionFlexModsChangePartyViewModel\n+ 2 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,375:1\n62#2,2:376\n1563#3:378\n1634#3,3:379\n*S KotlinDebug\n*F\n+ 1 OrionFlexModsChangePartyViewModel.kt\ncom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/ui/OrionFlexModsChangePartyViewModel\n*L\n182#1:376,2\n272#1:378\n272#1:379,3\n*E\n"})
public final class OrionFlexModsChangePartyViewModel extends r1 {

    @NotNull
    private static final String LOADER_TAG = "OrionFlexModsChangePartyLoader";

    @NotNull
    private final OrionFlexModsPartyAccessibilityEligibleGuestHelper accessibilityEligibleGuestHelper;

    @NotNull
    private final MAScreenContentRepository<OrionFlexModsModifyPartyScreenContent> contentRepository;

    @NotNull
    private final OrionFlexModsChangePartyCTAsAnalyticsHelper ctasAnalyticsHelper;
    private TextWithAccessibility description;
    private TextWithAccessibility experienceName;

    @Nullable
    private MAFacility facility;

    @NotNull
    private final MAFacilityRepository facilityRepository;

    @NotNull
    private final OrionFinishFlexModsChangePartyActivityHelper finishChangePartyActivityHelper;
    private boolean isInitialized;

    @NotNull
    private final OrionGuestToOrionFlexModsPartySelectUIMapper mapper;

    @NotNull
    private final OrionMaxPartyLimiter maxPartyLimiter;
    private OrionFlexModsChangePartyNavData navData;

    @NotNull
    private final OrionFlexModsChangePartyPageLoadAnalytics pageLoadAnalytics;

    @Nullable
    private String parkId;

    @Nullable
    private String parkName;

    @NotNull
    private final OrionPartyManager partyManager;
    private OrionFlexModsModifyPartyScreenContent screenContent;

    @NotNull
    private final r0<UIState> stateLiveData;

    @NotNull
    private final OrionUnableToDisplayScreenFactory unableToDisplayScreenFactory;
    private OrionFlexModsChangePartyViewTypeFactory viewTypeFactory;

    @NotNull
    private final OrionFlexModsChangePartyViewTypeFactoryProvider viewTypeFactoryProvider;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\b\u0007\b\t\n\u000b\f\r\u000eB\u0013\b\u0004\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006\u0082\u0001\b\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/ui/OrionFlexModsChangePartyViewModel$UIState;", "", "isContinueEnabled", "", "<init>", "(Z)V", "()Z", "Loading", "ScreenContentObtained", "AllGuestsRetrieved", "GuestSelected", "SelectAllSelected", "ResumeScreenState", "GuestRetrievalError", "Error", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/ui/OrionFlexModsChangePartyViewModel$UIState$AllGuestsRetrieved;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/ui/OrionFlexModsChangePartyViewModel$UIState$Error;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/ui/OrionFlexModsChangePartyViewModel$UIState$GuestRetrievalError;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/ui/OrionFlexModsChangePartyViewModel$UIState$GuestSelected;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/ui/OrionFlexModsChangePartyViewModel$UIState$Loading;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/ui/OrionFlexModsChangePartyViewModel$UIState$ResumeScreenState;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/ui/OrionFlexModsChangePartyViewModel$UIState$ScreenContentObtained;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/ui/OrionFlexModsChangePartyViewModel$UIState$SelectAllSelected;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class UIState {
        public static final int $stable = 0;
        private final boolean isContinueEnabled;

        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\bHÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J7\u0010\u0015\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\t\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u000e¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/ui/OrionFlexModsChangePartyViewModel$UIState$AllGuestsRetrieved;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/ui/OrionFlexModsChangePartyViewModel$UIState;", "viewTypes", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "isAllGuestsSelected", "", "continueCta", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "isContinueEnabled", "<init>", "(Ljava/util/List;ZLcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Z)V", "getViewTypes", "()Ljava/util/List;", "()Z", "getContinueCta", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class AllGuestsRetrieved extends UIState {
            public static final int $stable = 8;

            @NotNull
            private final TextWithAccessibility continueCta;
            private final boolean isAllGuestsSelected;
            private final boolean isContinueEnabled;

            @NotNull
            private final List<MADiffUtilAdapterItem> viewTypes;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AllGuestsRetrieved(@NotNull List<? extends MADiffUtilAdapterItem> list, boolean z, @NotNull TextWithAccessibility textWithAccessibility, boolean z2) {
                super(false, 1, null);
                Intrinsics.checkNotNullParameter(list, "viewTypes");
                Intrinsics.checkNotNullParameter(textWithAccessibility, "continueCta");
                this.viewTypes = list;
                this.isAllGuestsSelected = z;
                this.continueCta = textWithAccessibility;
                this.isContinueEnabled = z2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ AllGuestsRetrieved copy$default(AllGuestsRetrieved allGuestsRetrieved, List list, boolean z, TextWithAccessibility textWithAccessibility, boolean z2, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = allGuestsRetrieved.viewTypes;
                }
                if ((i & 2) != 0) {
                    z = allGuestsRetrieved.isAllGuestsSelected;
                }
                if ((i & 4) != 0) {
                    textWithAccessibility = allGuestsRetrieved.continueCta;
                }
                if ((i & 8) != 0) {
                    z2 = allGuestsRetrieved.isContinueEnabled;
                }
                return allGuestsRetrieved.copy(list, z, textWithAccessibility, z2);
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> component1() {
                return this.viewTypes;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final boolean getIsAllGuestsSelected() {
                return this.isAllGuestsSelected;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final TextWithAccessibility getContinueCta() {
                return this.continueCta;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final boolean getIsContinueEnabled() {
                return this.isContinueEnabled;
            }

            @NotNull
            public final AllGuestsRetrieved copy(@NotNull List<? extends MADiffUtilAdapterItem> viewTypes, boolean isAllGuestsSelected, @NotNull TextWithAccessibility continueCta, boolean isContinueEnabled) {
                Intrinsics.checkNotNullParameter(viewTypes, "viewTypes");
                Intrinsics.checkNotNullParameter(continueCta, "continueCta");
                return new AllGuestsRetrieved(viewTypes, isAllGuestsSelected, continueCta, isContinueEnabled);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof AllGuestsRetrieved)) {
                    return false;
                }
                AllGuestsRetrieved allGuestsRetrieved = (AllGuestsRetrieved) other;
                return Intrinsics.areEqual(this.viewTypes, allGuestsRetrieved.viewTypes) && this.isAllGuestsSelected == allGuestsRetrieved.isAllGuestsSelected && Intrinsics.areEqual(this.continueCta, allGuestsRetrieved.continueCta) && this.isContinueEnabled == allGuestsRetrieved.isContinueEnabled;
            }

            @NotNull
            public final TextWithAccessibility getContinueCta() {
                return this.continueCta;
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> getViewTypes() {
                return this.viewTypes;
            }

            public int hashCode() {
                return (((((this.viewTypes.hashCode() * 31) + Boolean.hashCode(this.isAllGuestsSelected)) * 31) + this.continueCta.hashCode()) * 31) + Boolean.hashCode(this.isContinueEnabled);
            }

            public final boolean isAllGuestsSelected() {
                return this.isAllGuestsSelected;
            }

            @Override // com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.ui.OrionFlexModsChangePartyViewModel.UIState
            /* JADX INFO: renamed from: isContinueEnabled */
            public boolean getIsContinueEnabled() {
                return this.isContinueEnabled;
            }

            @NotNull
            public String toString() {
                return "AllGuestsRetrieved(viewTypes=" + this.viewTypes + ", isAllGuestsSelected=" + this.isAllGuestsSelected + ", continueCta=" + this.continueCta + ", isContinueEnabled=" + this.isContinueEnabled + ")";
            }
        }

        @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u001a\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010$\u001a\u00020\bHÆ\u0003J\t\u0010%\u001a\u00020\nHÆ\u0003J\t\u0010&\u001a\u00020\fHÆ\u0003J\t\u0010'\u001a\u00020\u000eHÆ\u0003J\u000f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010HÆ\u0003J[\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010HÆ\u0001J\u0013\u0010*\u001a\u00020\f2\b\u0010+\u001a\u0004\u0018\u00010,HÖ\u0003J\t\u0010-\u001a\u00020.HÖ\u0001J\t\u0010/\u001a\u000200HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u00061"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/ui/OrionFlexModsChangePartyViewModel$UIState$GuestRetrievalError;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/ui/OrionFlexModsChangePartyViewModel$UIState;", "snowballHeaderText", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "viewTypes", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "error", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;", "loaderConfig", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;", "goBackOnDismiss", "", "throwable", "", "retryTask", "Lkotlin/Function0;", "", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/List;Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;ZLjava/lang/Throwable;Lkotlin/jvm/functions/Function0;)V", "getSnowballHeaderText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getViewTypes", "()Ljava/util/List;", "getError", "()Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;", "getLoaderConfig", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;", "getGoBackOnDismiss", "()Z", "getThrowable", "()Ljava/lang/Throwable;", "getRetryTask", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J\t\u0010\u0018\u001a\u00020\nHÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003JA\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u00032\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\bHÖ\u0001J\t\u0010\u001f\u001a\u00020\nHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u000eR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u000b\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u000e¨\u0006 "}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/ui/OrionFlexModsChangePartyViewModel$UIState$GuestSelected;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/ui/OrionFlexModsChangePartyViewModel$UIState;", "isUnderMaxPartySize", "", "viewTypes", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "accessibilityFocusId", "", "accessibilityMessage", "", "isContinueEnabled", "<init>", "(ZLjava/util/List;ILjava/lang/String;Z)V", "()Z", "getViewTypes", "()Ljava/util/List;", "getAccessibilityFocusId", "()I", "getAccessibilityMessage", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "", "hashCode", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

            @Override // com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.ui.OrionFlexModsChangePartyViewModel.UIState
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

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/ui/OrionFlexModsChangePartyViewModel$UIState$Loading;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/ui/OrionFlexModsChangePartyViewModel$UIState;", "loaderConfig", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;)V", "getLoaderConfig", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0012\u001a\u00020\bHÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\rR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/ui/OrionFlexModsChangePartyViewModel$UIState$ResumeScreenState;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/ui/OrionFlexModsChangePartyViewModel$UIState;", "viewTypes", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "isContinueEnabled", "", "screenTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "<init>", "(Ljava/util/List;ZLcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getViewTypes", "()Ljava/util/List;", "()Z", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

            @Override // com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.ui.OrionFlexModsChangePartyViewModel.UIState
            /* JADX INFO: renamed from: isContinueEnabled */
            public boolean getIsContinueEnabled() {
                return this.isContinueEnabled;
            }

            @NotNull
            public String toString() {
                return "ResumeScreenState(viewTypes=" + this.viewTypes + ", isContinueEnabled=" + this.isContinueEnabled + ", screenTitle=" + this.screenTitle + ")";
            }
        }

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/ui/OrionFlexModsChangePartyViewModel$UIState$ScreenContentObtained;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/ui/OrionFlexModsChangePartyViewModel$UIState;", "screenTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "loaderConfig", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;)V", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getLoaderConfig", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\bHÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J7\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\t\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\f¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/ui/OrionFlexModsChangePartyViewModel$UIState$SelectAllSelected;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/ui/OrionFlexModsChangePartyViewModel$UIState;", "isAllSelected", "", "viewTypes", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "accessibilityText", "", "isContinueEnabled", "<init>", "(ZLjava/util/List;Ljava/lang/String;Z)V", "()Z", "getViewTypes", "()Ljava/util/List;", "getAccessibilityText", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

            @Override // com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.ui.OrionFlexModsChangePartyViewModel.UIState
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

        @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0016\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u001d\u001a\u00020\tHÆ\u0003J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003JM\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0002\u0010\r\u001a\u00020\u0005HÆ\u0001J\u0013\u0010!\u001a\u00020\u00052\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020'HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\r\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0013¨\u0006("}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/ui/OrionFlexModsChangePartyViewModel$UIState$Error;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/ui/OrionFlexModsChangePartyViewModel$UIState;", "error", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;", "goBackOnDismiss", "", "loaderConfig", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;", "throwable", "", "retryTask", "Lkotlin/Function0;", "", "isContinueEnabled", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;ZLcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;Ljava/lang/Throwable;Lkotlin/jvm/functions/Function0;Z)V", "getError", "()Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;", "getGoBackOnDismiss", "()Z", "getLoaderConfig", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;", "getThrowable", "()Ljava/lang/Throwable;", "getRetryTask", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

            @Override // com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.ui.OrionFlexModsChangePartyViewModel.UIState
            /* JADX INFO: renamed from: isContinueEnabled */
            public boolean getIsContinueEnabled() {
                return this.isContinueEnabled;
            }

            @NotNull
            public String toString() {
                return "Error(error=" + this.error + ", goBackOnDismiss=" + this.goBackOnDismiss + ", loaderConfig=" + this.loaderConfig + ", throwable=" + this.throwable + ", retryTask=" + this.retryTask + ", isContinueEnabled=" + this.isContinueEnabled + ")";
            }

            public /* synthetic */ Error(OrionErrors orionErrors, boolean z, OrionFullScreenLoaderConfig orionFullScreenLoaderConfig, Throwable th, Function0 function0, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(orionErrors, (i & 2) != 0 ? true : z, (i & 4) != 0 ? null : orionFullScreenLoaderConfig, th, (i & 16) != 0 ? new Function0() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.ui.g
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                } : function0, (i & 32) != 0 ? false : z2);
            }
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.ui.OrionFlexModsChangePartyViewModel$fetchFacility$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.ui.OrionFlexModsChangePartyViewModel", f = "OrionFlexModsChangePartyViewModel.kt", i = {0}, l = {182}, m = "fetchFacility", n = {"dbId"}, s = {"L$0"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OrionFlexModsChangePartyViewModel.this.fetchFacility(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.ui.OrionFlexModsChangePartyViewModel$initFlow$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.ui.OrionFlexModsChangePartyViewModel$initFlow$1", f = "OrionFlexModsChangePartyViewModel.kt", i = {0, 0}, l = {169}, m = "invokeSuspend", n = {"it", "$i$a$-let-OrionFlexModsChangePartyViewModel$initFlow$1$1"}, s = {"L$0", "I$0"}, v = 1)
    static final class C00951 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ OrionFlexModsChangePartyNavData $navData;
        int I$0;
        Object L$0;
        int label;
        final /* synthetic */ OrionFlexModsChangePartyViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00951(OrionFlexModsChangePartyNavData orionFlexModsChangePartyNavData, OrionFlexModsChangePartyViewModel orionFlexModsChangePartyViewModel, Continuation<? super C00951> continuation) {
            super(2, continuation);
            this.$navData = orionFlexModsChangePartyNavData;
            this.this$0 = orionFlexModsChangePartyViewModel;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C00951(this.$navData, this.this$0, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            String dbId;
            String name;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OrionFacilityInfo facilityInfo = this.$navData.getFacilityInfo();
                if (facilityInfo != null && (dbId = facilityInfo.getDbId()) != null) {
                    OrionFlexModsChangePartyViewModel orionFlexModsChangePartyViewModel = this.this$0;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(dbId);
                    this.I$0 = 0;
                    this.label = 1;
                    if (orionFlexModsChangePartyViewModel.fetchFacility(dbId, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            OrionFlexModsChangePartyViewModel orionFlexModsChangePartyViewModel2 = this.this$0;
            MAFacility mAFacility = this.this$0.facility;
            if (mAFacility == null || (name = mAFacility.getName()) == null) {
                name = "";
            }
            orionFlexModsChangePartyViewModel2.experienceName = new TextWithAccessibility(name, (String) null, 2, (DefaultConstructorMarker) null);
            this.this$0.displayGuests();
            OrionFlexModsChangePartyPageLoadAnalytics orionFlexModsChangePartyPageLoadAnalytics = this.this$0.pageLoadAnalytics;
            MAFacility mAFacility2 = this.this$0.facility;
            orionFlexModsChangePartyPageLoadAnalytics.track(mAFacility2 != null ? mAFacility2.getName() : null, this.this$0.parkName, this.$navData);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public OrionFlexModsChangePartyViewModel(@NotNull OrionPartyManager orionPartyManager, @NotNull OrionMaxPartyLimiter orionMaxPartyLimiter, @NotNull MAScreenContentRepository<OrionFlexModsModifyPartyScreenContent> mAScreenContentRepository, @NotNull MAFacilityRepository mAFacilityRepository, @NotNull OrionFlexModsChangePartyViewTypeFactoryProvider orionFlexModsChangePartyViewTypeFactoryProvider, @NotNull OrionUnableToDisplayScreenFactory orionUnableToDisplayScreenFactory, @NotNull OrionGuestToOrionFlexModsPartySelectUIMapper orionGuestToOrionFlexModsPartySelectUIMapper, @NotNull OrionFlexModsPartyAccessibilityEligibleGuestHelper orionFlexModsPartyAccessibilityEligibleGuestHelper, @NotNull OrionFinishFlexModsChangePartyActivityHelper orionFinishFlexModsChangePartyActivityHelper, @NotNull OrionFlexModsChangePartyPageLoadAnalytics orionFlexModsChangePartyPageLoadAnalytics, @NotNull OrionFlexModsChangePartyCTAsAnalyticsHelper orionFlexModsChangePartyCTAsAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(orionPartyManager, "partyManager");
        Intrinsics.checkNotNullParameter(orionMaxPartyLimiter, "maxPartyLimiter");
        Intrinsics.checkNotNullParameter(mAScreenContentRepository, "contentRepository");
        Intrinsics.checkNotNullParameter(mAFacilityRepository, "facilityRepository");
        Intrinsics.checkNotNullParameter(orionFlexModsChangePartyViewTypeFactoryProvider, "viewTypeFactoryProvider");
        Intrinsics.checkNotNullParameter(orionUnableToDisplayScreenFactory, "unableToDisplayScreenFactory");
        Intrinsics.checkNotNullParameter(orionGuestToOrionFlexModsPartySelectUIMapper, "mapper");
        Intrinsics.checkNotNullParameter(orionFlexModsPartyAccessibilityEligibleGuestHelper, "accessibilityEligibleGuestHelper");
        Intrinsics.checkNotNullParameter(orionFinishFlexModsChangePartyActivityHelper, "finishChangePartyActivityHelper");
        Intrinsics.checkNotNullParameter(orionFlexModsChangePartyPageLoadAnalytics, "pageLoadAnalytics");
        Intrinsics.checkNotNullParameter(orionFlexModsChangePartyCTAsAnalyticsHelper, "ctasAnalyticsHelper");
        this.partyManager = orionPartyManager;
        this.maxPartyLimiter = orionMaxPartyLimiter;
        this.contentRepository = mAScreenContentRepository;
        this.facilityRepository = mAFacilityRepository;
        this.viewTypeFactoryProvider = orionFlexModsChangePartyViewTypeFactoryProvider;
        this.unableToDisplayScreenFactory = orionUnableToDisplayScreenFactory;
        this.mapper = orionGuestToOrionFlexModsPartySelectUIMapper;
        this.accessibilityEligibleGuestHelper = orionFlexModsPartyAccessibilityEligibleGuestHelper;
        this.finishChangePartyActivityHelper = orionFinishFlexModsChangePartyActivityHelper;
        this.pageLoadAnalytics = orionFlexModsChangePartyPageLoadAnalytics;
        this.ctasAnalyticsHelper = orionFlexModsChangePartyCTAsAnalyticsHelper;
        this.stateLiveData = new r0<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void displayGuests() {
        OrionGuestToOrionFlexModsPartySelectUIMapper orionGuestToOrionFlexModsPartySelectUIMapper = this.mapper;
        OrionFlexModsModifyPartyScreenContent orionFlexModsModifyPartyScreenContent = this.screenContent;
        OrionFlexModsChangePartyNavData orionFlexModsChangePartyNavData = null;
        if (orionFlexModsModifyPartyScreenContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionFlexModsModifyPartyScreenContent = null;
        }
        OrionFlexModsChangePartyNavData orionFlexModsChangePartyNavData2 = this.navData;
        if (orionFlexModsChangePartyNavData2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            orionFlexModsChangePartyNavData2 = null;
        }
        List<OrionGuestModel> eligibleGuests = orionFlexModsChangePartyNavData2.getEligibleGuests();
        OrionFlexModsChangePartyNavData orionFlexModsChangePartyNavData3 = this.navData;
        if (orionFlexModsChangePartyNavData3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            orionFlexModsChangePartyNavData3 = null;
        }
        List<OrionPartySelectUIModel> map = orionGuestToOrionFlexModsPartySelectUIMapper.map(orionFlexModsModifyPartyScreenContent, eligibleGuests, new OrionGuestToOrionFlexModsPartySelectUIMapper.OrionSelectionState.PreSelectedGuestsSelected(CollectionsKt.toList(orionFlexModsChangePartyNavData3.getSelectedIds())));
        List<OrionPartySelectUIModel> listEmptyList = CollectionsKt.emptyList();
        OrionGuestToOrionFlexModsPartySelectUIMapper orionGuestToOrionFlexModsPartySelectUIMapper2 = this.mapper;
        OrionFlexModsModifyPartyScreenContent orionFlexModsModifyPartyScreenContent2 = this.screenContent;
        if (orionFlexModsModifyPartyScreenContent2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionFlexModsModifyPartyScreenContent2 = null;
        }
        OrionFlexModsChangePartyNavData orionFlexModsChangePartyNavData4 = this.navData;
        if (orionFlexModsChangePartyNavData4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
        } else {
            orionFlexModsChangePartyNavData = orionFlexModsChangePartyNavData4;
        }
        onAllGuestsReceived(map, listEmptyList, orionGuestToOrionFlexModsPartySelectUIMapper2.map(orionFlexModsModifyPartyScreenContent2, orionFlexModsChangePartyNavData.getIneligibleGuests(), OrionGuestToOrionFlexModsPartySelectUIMapper.OrionSelectionState.NoGuestsSelected.INSTANCE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object fetchFacility(String str, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objFindWithIdSuspend = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objFindWithIdSuspend);
            MAFacilityRepository mAFacilityRepository = this.facilityRepository;
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(str);
            anonymousClass1.label = 1;
            objFindWithIdSuspend = mAFacilityRepository.findWithIdSuspend(str, anonymousClass1);
            if (objFindWithIdSuspend == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objFindWithIdSuspend);
        }
        Result.Success success = (Result) objFindWithIdSuspend;
        if (success instanceof Result.Success) {
            MAFacility.MAAttraction mAAttraction = (MAFacility) success.getData();
            this.facility = mAAttraction;
            if (mAAttraction instanceof MAFacility.MAAttraction) {
                MAFacility.MAAttraction mAAttraction2 = mAAttraction;
                this.parkName = mAAttraction2.getParkName();
                this.parkId = mAAttraction2.getParkId();
            } else if (mAAttraction instanceof MAFacility.MAEntertainment) {
                MAFacility.MAEntertainment mAEntertainment = (MAFacility.MAEntertainment) mAAttraction;
                this.parkName = mAEntertainment.getParkName();
                this.parkId = mAEntertainment.getParkId();
            } else {
                this.parkName = null;
                this.parkId = null;
            }
        }
        return Unit.INSTANCE;
    }

    private final OrionPartyGuestListProvider.DefaultPartyGuestListProvider getDefaultPartyGuestListProvider() {
        return new OrionPartyGuestListProvider.DefaultPartyGuestListProvider(this.partyManager.getSelectedParty(), this.partyManager.getUnselectedParty(), SetsKt.plus(this.partyManager.getNeedsGeniePlusGuests(), this.partyManager.getNotEligibleGuests()));
    }

    private final void onAllGuestsReceived(List<OrionPartySelectUIModel> eligibleGuests, List<OrionPartySelectUIModel> needsGenieGuests, List<OrionPartySelectUIModel> ineligibleGuests) {
        this.partyManager.initPartyManager(eligibleGuests, needsGenieGuests, ineligibleGuests);
        OrionFlexModsChangePartyViewTypeFactory orionFlexModsChangePartyViewTypeFactory = this.viewTypeFactory;
        OrionFlexModsModifyPartyScreenContent orionFlexModsModifyPartyScreenContent = null;
        if (orionFlexModsChangePartyViewTypeFactory == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewTypeFactory");
            orionFlexModsChangePartyViewTypeFactory = null;
        }
        TextWithAccessibility textWithAccessibility = this.experienceName;
        if (textWithAccessibility == null) {
            Intrinsics.throwUninitializedPropertyAccessException("experienceName");
            textWithAccessibility = null;
        }
        TextWithAccessibility textWithAccessibility2 = this.description;
        if (textWithAccessibility2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("description");
            textWithAccessibility2 = null;
        }
        List<MADiffUtilAdapterItem> listCreate = orionFlexModsChangePartyViewTypeFactory.create(textWithAccessibility, textWithAccessibility2, getDefaultPartyGuestListProvider());
        r0<UIState> r0Var = this.stateLiveData;
        boolean zIsAllGuestsSelected = this.partyManager.isAllGuestsSelected();
        OrionFlexModsModifyPartyScreenContent orionFlexModsModifyPartyScreenContent2 = this.screenContent;
        if (orionFlexModsModifyPartyScreenContent2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
        } else {
            orionFlexModsModifyPartyScreenContent = orionFlexModsModifyPartyScreenContent2;
        }
        r0Var.setValue(new UIState.AllGuestsRetrieved(listCreate, zIsAllGuestsSelected, orionFlexModsModifyPartyScreenContent.getContinueCta(), this.partyManager.hasSelectedGuests()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onContinuePressed$lambda$0(OrionFlexModsChangePartyViewModel orionFlexModsChangePartyViewModel) {
        Set<OrionPartyUIModel> selectedParty = orionFlexModsChangePartyViewModel.partyManager.getSelectedParty();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(selectedParty, 10));
        Iterator<T> it = selectedParty.iterator();
        while (it.hasNext()) {
            arrayList.add(orionFlexModsChangePartyViewModel.toOrionGuestModel((OrionPartyUIModel) it.next()));
        }
        orionFlexModsChangePartyViewModel.finishChangePartyActivityHelper.finishActivity(new OrionFlexModsChangePartyActivityResult.ChangeParty(CollectionsKt.toSet(arrayList)));
        return Unit.INSTANCE;
    }

    private final void onUnableToRetrieveGuests(OrionFlexModsModifyPartyScreenContent.PartySelectionGate content, OrionErrors error, OrionFullScreenLoaderConfig loaderConfig, Throwable throwable, Function0<Unit> retryTask) {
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
        this.stateLiveData.setValue(new UIState.Error(new OrionErrors.PartyLimitReached(((MaxPartyState.AboveLimit) maxPartyStateCalculateMaxPartyState).getSizeLimit()), false, null, MAStackTraceAtCurrentLocation.Companion.getThrowable(), null, true, 20, null));
    }

    private final OrionGuestModel toOrionGuestModel(OrionPartyUIModel orionPartyUIModel) {
        boolean zIsAccountHolder = orionPartyUIModel.isAccountHolder();
        String guestId = orionPartyUIModel.getGuestId();
        MAAssetType imageAssetType = orionPartyUIModel.getImageAssetType();
        String displayedText = orionPartyUIModel.getDisplayedText();
        boolean zIsCastIssuedPass = orionPartyUIModel.isCastIssuedPass();
        OrionAdmissionType admissionType = orionPartyUIModel.getAdmissionType();
        OrionPartyUIModel.OrionEligibilityState eligibilityState = orionPartyUIModel.getEligibilityState();
        OrionPartyUIModel.OrionEligibilityState.NotEligible notEligible = eligibilityState instanceof OrionPartyUIModel.OrionEligibilityState.NotEligible ? (OrionPartyUIModel.OrionEligibilityState.NotEligible) eligibilityState : null;
        return new OrionGuestModel(zIsAccountHolder, guestId, imageAssetType, displayedText, zIsCastIssuedPass, null, admissionType, notEligible != null ? new OrionGuestModel.PartyIneligibleReasonInfo(notEligible.getNotEligibleReason(), notEligible.getAdditionalReasonInfo()) : null);
    }

    @NotNull
    public final m0<UIState> getStateChanges() {
        return this.stateLiveData;
    }

    public final void initFlow(@NotNull OrionFlexModsChangePartyNavData navData) {
        Intrinsics.checkNotNullParameter(navData, "navData");
        Result.Failure screenContent = this.contentRepository.getScreenContent();
        if (screenContent instanceof Result.Failure) {
            this.stateLiveData.setValue(new UIState.Error(new OrionErrors.General(false), false, null, screenContent.getException(), null, false, 22, null));
            return;
        }
        if (!(screenContent instanceof Result.Success)) {
            throw new NoWhenBranchMatchedException();
        }
        this.screenContent = (OrionFlexModsModifyPartyScreenContent) ((Result.Success) screenContent).getData();
        r0<UIState> r0Var = this.stateLiveData;
        OrionFlexModsModifyPartyScreenContent orionFlexModsModifyPartyScreenContent = this.screenContent;
        if (orionFlexModsModifyPartyScreenContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionFlexModsModifyPartyScreenContent = null;
        }
        TextWithAccessibility pageTitle = orionFlexModsModifyPartyScreenContent.getPageTitle();
        OrionFlexModsModifyPartyScreenContent orionFlexModsModifyPartyScreenContent2 = this.screenContent;
        if (orionFlexModsModifyPartyScreenContent2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionFlexModsModifyPartyScreenContent2 = null;
        }
        r0Var.setValue(new UIState.ScreenContentObtained(pageTitle, new OrionFullScreenLoaderConfig(false, orionFlexModsModifyPartyScreenContent2.getLoader().getText(), R.style.OnlyFadeOutAnimation, null, null, LOADER_TAG, 24, null)));
        this.navData = navData;
        OrionFlexModsChangePartyViewTypeFactoryProvider orionFlexModsChangePartyViewTypeFactoryProvider = this.viewTypeFactoryProvider;
        OrionFlexModsModifyPartyScreenContent orionFlexModsModifyPartyScreenContent3 = this.screenContent;
        if (orionFlexModsModifyPartyScreenContent3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionFlexModsModifyPartyScreenContent3 = null;
        }
        this.viewTypeFactory = orionFlexModsChangePartyViewTypeFactoryProvider.getPartyScreenFactory(orionFlexModsModifyPartyScreenContent3);
        OrionFlexModsModifyPartyScreenContent orionFlexModsModifyPartyScreenContent4 = this.screenContent;
        if (orionFlexModsModifyPartyScreenContent4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionFlexModsModifyPartyScreenContent4 = null;
        }
        this.description = orionFlexModsModifyPartyScreenContent4.getModificationMessage();
        i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00951(navData, this, null), 3, (Object) null);
        this.isInitialized = true;
    }

    public final void onContinuePressed() {
        onUnderMaxPartySizeVerified(new Function0() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.ui.f
            public final Object invoke() {
                return OrionFlexModsChangePartyViewModel.onContinuePressed$lambda$0(this.a);
            }
        });
        this.ctasAnalyticsHelper.trackConfirm();
    }

    public final void resumeFlow() {
        OrionFlexModsChangePartyViewTypeFactory orionFlexModsChangePartyViewTypeFactory = this.viewTypeFactory;
        OrionFlexModsModifyPartyScreenContent orionFlexModsModifyPartyScreenContent = null;
        if (orionFlexModsChangePartyViewTypeFactory == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewTypeFactory");
            orionFlexModsChangePartyViewTypeFactory = null;
        }
        TextWithAccessibility textWithAccessibility = this.experienceName;
        if (textWithAccessibility == null) {
            Intrinsics.throwUninitializedPropertyAccessException("experienceName");
            textWithAccessibility = null;
        }
        TextWithAccessibility textWithAccessibility2 = this.description;
        if (textWithAccessibility2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("description");
            textWithAccessibility2 = null;
        }
        List<MADiffUtilAdapterItem> listCreate = orionFlexModsChangePartyViewTypeFactory.create(textWithAccessibility, textWithAccessibility2, getDefaultPartyGuestListProvider());
        r0<UIState> r0Var = this.stateLiveData;
        boolean zHasSelectedGuests = this.partyManager.hasSelectedGuests();
        OrionFlexModsModifyPartyScreenContent orionFlexModsModifyPartyScreenContent2 = this.screenContent;
        if (orionFlexModsModifyPartyScreenContent2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
        } else {
            orionFlexModsModifyPartyScreenContent = orionFlexModsModifyPartyScreenContent2;
        }
        r0Var.setValue(new UIState.ResumeScreenState(listCreate, zHasSelectedGuests, orionFlexModsModifyPartyScreenContent.getPageTitle()));
    }

    public final void selectAll(boolean isSelected) {
        this.partyManager.setAllPartyMembers(isSelected);
        OrionFlexModsChangePartyViewTypeFactory orionFlexModsChangePartyViewTypeFactory = this.viewTypeFactory;
        OrionFlexModsModifyPartyScreenContent orionFlexModsModifyPartyScreenContent = null;
        if (orionFlexModsChangePartyViewTypeFactory == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewTypeFactory");
            orionFlexModsChangePartyViewTypeFactory = null;
        }
        TextWithAccessibility textWithAccessibility = this.experienceName;
        if (textWithAccessibility == null) {
            Intrinsics.throwUninitializedPropertyAccessException("experienceName");
            textWithAccessibility = null;
        }
        TextWithAccessibility textWithAccessibility2 = this.description;
        if (textWithAccessibility2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("description");
            textWithAccessibility2 = null;
        }
        List<MADiffUtilAdapterItem> listCreate = orionFlexModsChangePartyViewTypeFactory.create(textWithAccessibility, textWithAccessibility2, getDefaultPartyGuestListProvider());
        OrionFlexModsPartyAccessibilityEligibleGuestHelper orionFlexModsPartyAccessibilityEligibleGuestHelper = this.accessibilityEligibleGuestHelper;
        OrionFlexModsModifyPartyScreenContent orionFlexModsModifyPartyScreenContent2 = this.screenContent;
        if (orionFlexModsModifyPartyScreenContent2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
        } else {
            orionFlexModsModifyPartyScreenContent = orionFlexModsModifyPartyScreenContent2;
        }
        String selectAllMessage = orionFlexModsPartyAccessibilityEligibleGuestHelper.getSelectAllMessage(orionFlexModsModifyPartyScreenContent.getSelectAllCta(), isSelected);
        boolean zHasSelectedGuests = this.partyManager.hasSelectedGuests();
        this.stateLiveData.setValue(new UIState.SelectAllSelected(zHasSelectedGuests, listCreate, selectAllMessage, zHasSelectedGuests));
        this.ctasAnalyticsHelper.trackSelectAll(isSelected);
    }

    public final void selectGuest(@NotNull String guestId, boolean isSelected) {
        String displayedText;
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        this.partyManager.getGuest(guestId);
        this.partyManager.selectGuest(guestId, isSelected);
        OrionFlexModsChangePartyViewTypeFactory orionFlexModsChangePartyViewTypeFactory = this.viewTypeFactory;
        OrionFlexModsModifyPartyAccessibilityScreenContent orionFlexModsModifyPartyAccessibilityScreenContent = null;
        if (orionFlexModsChangePartyViewTypeFactory == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewTypeFactory");
            orionFlexModsChangePartyViewTypeFactory = null;
        }
        TextWithAccessibility textWithAccessibility = this.experienceName;
        if (textWithAccessibility == null) {
            Intrinsics.throwUninitializedPropertyAccessException("experienceName");
            textWithAccessibility = null;
        }
        TextWithAccessibility textWithAccessibility2 = this.description;
        if (textWithAccessibility2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("description");
            textWithAccessibility2 = null;
        }
        List<MADiffUtilAdapterItem> listCreate = orionFlexModsChangePartyViewTypeFactory.create(textWithAccessibility, textWithAccessibility2, getDefaultPartyGuestListProvider());
        int selectedPartyCount = this.partyManager.getSelectedPartyCount();
        OrionPartySelectUIModel guest = this.partyManager.getGuest(guestId);
        if (guest == null || (displayedText = guest.getDisplayedText()) == null) {
            displayedText = "";
        }
        OrionFlexModsPartyAccessibilityEligibleGuestHelper orionFlexModsPartyAccessibilityEligibleGuestHelper = this.accessibilityEligibleGuestHelper;
        OrionFlexModsModifyPartyAccessibilityScreenContent orionFlexModsModifyPartyAccessibilityScreenContent2 = this.screenContent;
        if (orionFlexModsModifyPartyAccessibilityScreenContent2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
        } else {
            orionFlexModsModifyPartyAccessibilityScreenContent = orionFlexModsModifyPartyAccessibilityScreenContent2;
        }
        this.stateLiveData.setValue(new UIState.GuestSelected(this.maxPartyLimiter.isBelowLimit(this.partyManager.getSelectedPartyCount()), listCreate, this.accessibilityEligibleGuestHelper.getFocusId(isSelected, selectedPartyCount), orionFlexModsPartyAccessibilityEligibleGuestHelper.getGuestOnClickMessage(isSelected, displayedText, selectedPartyCount, orionFlexModsModifyPartyAccessibilityScreenContent), this.partyManager.hasSelectedGuests()));
        this.ctasAnalyticsHelper.trackSelectGuest(isSelected);
    }
}
