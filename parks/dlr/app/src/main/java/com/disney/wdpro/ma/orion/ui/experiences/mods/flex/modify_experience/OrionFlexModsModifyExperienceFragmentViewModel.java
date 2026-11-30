package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionScreenContentRepository;
import com.disney.wdpro.ma.orion.cms.dynamicdata.mods.flex.modify_experience.OrionFlexModsModifyExperienceScreenContent;
import com.disney.wdpro.ma.orion.compose.ui.OrionModifyExperienceCardDataConfig;
import com.disney.wdpro.ma.orion.compose.ui.experiences.modify.OrionClosedExperienceDataConfig;
import com.disney.wdpro.ma.orion.domain.repositories.booking.genie_plus.mods.OrionFlexModsExperiencesAvailabilityRepository;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionModificationExperiences;
import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrors;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.OrionFlexModsFacilityInfo;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.analytics.OrionFlexModsModifyExperienceAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.config.OrionFlexModsModifyExperienceNavData;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.transformers.MAFacilityToOrionFlexModsFacilityInfo;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.usecase.OrionFetchFlexPlanInformationUseCase;
import com.disney.wdpro.ma.orion.ui.experiences.wait_times.OrionRealTimeWaitTimesUseCase;
import com.disney.wdpro.ma.support.banner.BannerAction;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.facility.MAFacilityRepository;
import com.disney.wdpro.ma.support.facility.model.MAFacility;
import com.disney.wdpro.ma.support.itinerary.cache.MAEntitlementGuestDetails;
import com.disney.wdpro.ma.support.itinerary.cache.MAItinerary;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import zm0.s0;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000Ú\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0001\u0018\u00002\u00020\u0001:\u0005lmnopBk\b\u0007\u0012\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J(\u0010\u001f\u001a\u0012\u0012\u0004\u0012\u00020\u001d0\u001cj\b\u0012\u0004\u0012\u00020\u001d`\u001e2\u0006\u0010\u001b\u001a\u00020\u001aH\u0082@¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b(\u0010'J\u0017\u0010)\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b)\u0010'J>\u00102\u001a\u0002012\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020\u001d2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020*0-2\u0006\u0010/\u001a\u00020*2\u0006\u00100\u001a\u00020\u001aH\u0082@¢\u0006\u0004\b2\u00103J\u0018\u00104\u001a\u00020!2\u0006\u0010%\u001a\u00020$H\u0082@¢\u0006\u0004\b4\u00105J\u0015\u00109\u001a\u0002082\u0006\u00107\u001a\u000206¢\u0006\u0004\b9\u0010:J!\u0010<\u001a\u00020!2\b\b\u0002\u00100\u001a\u00020\u001a2\b\b\u0002\u0010;\u001a\u00020\u001a¢\u0006\u0004\b<\u0010=R \u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010>R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010?R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010>R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010@R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010AR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010BR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010CR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010DR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010ER\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010FR\u001c\u0010I\u001a\b\u0012\u0004\u0012\u00020H0G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u001d\u0010L\u001a\b\u0012\u0004\u0012\u00020H0K8\u0006¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010OR\u001c\u0010R\u001a\b\u0012\u0004\u0012\u00020Q0P8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u001d\u0010U\u001a\b\u0012\u0004\u0012\u00020Q0T8\u0006¢\u0006\f\n\u0004\bU\u0010V\u001a\u0004\bW\u0010XR\u0018\u0010Z\u001a\u0004\u0018\u00010Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u001c\u0010]\u001a\b\u0012\u0004\u0012\u0002010\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u001d\u0010`\u001a\b\u0012\u0004\u0012\u00020\u001a0_8\u0006¢\u0006\f\n\u0004\b`\u0010a\u001a\u0004\bb\u0010cR\u0016\u0010d\u001a\u00020\u00048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bd\u0010eR\u0016\u0010f\u001a\u0002068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bf\u0010gR\u0016\u0010h\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u0017\u0010k\u001a\b\u0012\u0004\u0012\u0002010_8F¢\u0006\u0006\u001a\u0004\bj\u0010c¨\u0006q"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionFlexModsModifyExperienceFragmentViewModel;", "Landroidx/lifecycle/r1;", "Lsk0/a;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionScreenContentRepository;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent;", "contentRepository", "Lcom/disney/wdpro/ma/orion/ui/experiences/wait_times/OrionRealTimeWaitTimesUseCase;", "waitTimeUseCase", "Lcom/disney/wdpro/ma/orion/domain/repositories/booking/genie_plus/mods/OrionFlexModsExperiencesAvailabilityRepository;", "experiencesAvailabilityRepository", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionFlexModsModifyExperienceComposeUIModelFactory;", "composeUiModelFactory", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/transformers/MAFacilityToOrionFlexModsFacilityInfo;", "flexModsFacilityInfoMapper", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/analytics/OrionFlexModsModifyExperienceAnalyticsHelper;", "analyticHelper", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/usecase/OrionFetchFlexPlanInformationUseCase;", "itineraryCachePlanInformationUseCase", "Lcom/disney/wdpro/ma/support/facility/MAFacilityRepository;", "facilityRepository", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "screenNavigationHelper", "<init>", "(Lsk0/a;Lcom/disney/wdpro/ma/orion/ui/experiences/wait_times/OrionRealTimeWaitTimesUseCase;Lsk0/a;Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionFlexModsModifyExperienceComposeUIModelFactory;Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/transformers/MAFacilityToOrionFlexModsFacilityInfo;Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/analytics/OrionFlexModsModifyExperienceAnalyticsHelper;Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/usecase/OrionFetchFlexPlanInformationUseCase;Lcom/disney/wdpro/ma/support/facility/MAFacilityRepository;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;)V", "", "forceRefresh", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionFlexModsModifyExperienceFragmentViewModel$OrionItineraryPlanInformation;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "fetchPlanInformation", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "setLoading", "()V", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionModificationExperiences;", "modificationExperiences", "doesExperiencesExist", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionModificationExperiences;)Z", "onlyClosedEntertainments", "hasNoExperiences", "", "parkId", "planInformation", "", OrionDeepLinkConstants.ONBOARDED_GUEST_ID_KEY, OrionDeepLinkConstants.EXPERIENCE_ID_KEY, "useServiceCache", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionFlexModsModifyExperienceFragmentViewModel$UiState;", "getExperiences", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionFlexModsModifyExperienceFragmentViewModel$OrionItineraryPlanInformation;Ljava/util/List;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "trackStateModifySelectExperienceScreenLoad", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionModificationExperiences;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/config/OrionFlexModsModifyExperienceNavData;", "data", "Lkotlinx/coroutines/f2;", "initFlow", "(Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/config/OrionFlexModsModifyExperienceNavData;)Lkotlinx/coroutines/f2;", "showFullScreenLoader", "loadAvailability", "(ZZ)V", "Lsk0/a;", "Lcom/disney/wdpro/ma/orion/ui/experiences/wait_times/OrionRealTimeWaitTimesUseCase;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionFlexModsModifyExperienceComposeUIModelFactory;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/transformers/MAFacilityToOrionFlexModsFacilityInfo;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/analytics/OrionFlexModsModifyExperienceAnalyticsHelper;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/usecase/OrionFetchFlexPlanInformationUseCase;", "Lcom/disney/wdpro/ma/support/facility/MAFacilityRepository;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "Lzm0/c0;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionFlexModsModifyExperienceFragmentViewModel$ModifyExperienceScreenEventStates;", "_screenEvent", "Lzm0/c0;", "Lzm0/h0;", "screenEvent", "Lzm0/h0;", "getScreenEvent", "()Lzm0/h0;", "Lzm0/d0;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionFlexModsModifyExperienceFragmentViewModel$ModifyExperienceState;", "_screenTitleEvent", "Lzm0/d0;", "Lkotlinx/coroutines/flow/StateFlow;", "screenTitleEvent", "Lkotlinx/coroutines/flow/StateFlow;", "getScreenTitleEvent", "()Lkotlinx/coroutines/flow/StateFlow;", "Lcom/disney/wdpro/ma/support/facility/model/MAFacility$MAThemePark;", "themePark", "Lcom/disney/wdpro/ma/support/facility/model/MAFacility$MAThemePark;", "Landroidx/lifecycle/r0;", "_composeScreenState", "Landroidx/lifecycle/r0;", "Landroidx/lifecycle/m0;", "waitTimeReceiver", "Landroidx/lifecycle/m0;", "getWaitTimeReceiver", "()Landroidx/lifecycle/m0;", "screenContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent;", "navData", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/config/OrionFlexModsModifyExperienceNavData;", "initialized", "Z", "getComposeScreenState", "composeScreenState", "UiState", "ModifyExperienceScreenEventStates", "ModifyExperienceState", "OrionItineraryPlanInformation", "PlanBookedTime", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionFlexModsModifyExperienceFragmentViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionFlexModsModifyExperienceFragmentViewModel.kt\ncom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionFlexModsModifyExperienceFragmentViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n*L\n1#1,354:1\n1563#2:355\n1634#2,3:356\n62#3,2:359\n62#3,2:361\n*S KotlinDebug\n*F\n+ 1 OrionFlexModsModifyExperienceFragmentViewModel.kt\ncom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionFlexModsModifyExperienceFragmentViewModel\n*L\n206#1:355\n206#1:356,3\n327#1:359,2\n337#1:361,2\n*E\n"})
public final class OrionFlexModsModifyExperienceFragmentViewModel extends r1 {
    public static final int $stable = 8;

    @NotNull
    private r0<UiState> _composeScreenState;

    @NotNull
    private zm0.c0<ModifyExperienceScreenEventStates> _screenEvent;

    @NotNull
    private zm0.d0<ModifyExperienceState> _screenTitleEvent;

    @NotNull
    private final OrionFlexModsModifyExperienceAnalyticsHelper analyticHelper;

    @NotNull
    private final OrionFlexModsModifyExperienceComposeUIModelFactory composeUiModelFactory;

    @NotNull
    private final sk0.a<OrionScreenContentRepository<OrionFlexModsModifyExperienceScreenContent>> contentRepository;

    @NotNull
    private final com.disney.wdpro.analytics.o crashHelper;

    @NotNull
    private final sk0.a<OrionFlexModsExperiencesAvailabilityRepository> experiencesAvailabilityRepository;

    @NotNull
    private final MAFacilityRepository facilityRepository;

    @NotNull
    private final MAFacilityToOrionFlexModsFacilityInfo flexModsFacilityInfoMapper;
    private boolean initialized;

    @NotNull
    private final OrionFetchFlexPlanInformationUseCase itineraryCachePlanInformationUseCase;
    private OrionFlexModsModifyExperienceNavData navData;
    private OrionFlexModsModifyExperienceScreenContent screenContent;

    @NotNull
    private final zm0.h0<ModifyExperienceScreenEventStates> screenEvent;

    @NotNull
    private final ScreenNavigationHelper screenNavigationHelper;

    @NotNull
    private final StateFlow<ModifyExperienceState> screenTitleEvent;

    @Nullable
    private MAFacility.MAThemePark themePark;

    @NotNull
    private final m0<Boolean> waitTimeReceiver;

    @NotNull
    private final OrionRealTimeWaitTimesUseCase waitTimeUseCase;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionFlexModsModifyExperienceFragmentViewModel$ModifyExperienceScreenEventStates;", "", "<init>", "()V", "ScreenContentReceived", "ModifyExperienceError", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionFlexModsModifyExperienceFragmentViewModel$ModifyExperienceScreenEventStates$ModifyExperienceError;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionFlexModsModifyExperienceFragmentViewModel$ModifyExperienceScreenEventStates$ScreenContentReceived;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class ModifyExperienceScreenEventStates {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0004HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionFlexModsModifyExperienceFragmentViewModel$ModifyExperienceScreenEventStates$ScreenContentReceived;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionFlexModsModifyExperienceFragmentViewModel$ModifyExperienceScreenEventStates;", "ptrStates", "", "", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "<init>", "(Ljava/util/Map;)V", "getPtrStates", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ScreenContentReceived extends ModifyExperienceScreenEventStates {
            public static final int $stable = 8;

            @NotNull
            private final Map<String, TextWithAccessibility> ptrStates;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ScreenContentReceived(@NotNull Map<String, TextWithAccessibility> map) {
                super(null);
                Intrinsics.checkNotNullParameter(map, "ptrStates");
                this.ptrStates = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ ScreenContentReceived copy$default(ScreenContentReceived screenContentReceived, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = screenContentReceived.ptrStates;
                }
                return screenContentReceived.copy(map);
            }

            @NotNull
            public final Map<String, TextWithAccessibility> component1() {
                return this.ptrStates;
            }

            @NotNull
            public final ScreenContentReceived copy(@NotNull Map<String, TextWithAccessibility> ptrStates) {
                Intrinsics.checkNotNullParameter(ptrStates, "ptrStates");
                return new ScreenContentReceived(ptrStates);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ScreenContentReceived) && Intrinsics.areEqual(this.ptrStates, ((ScreenContentReceived) other).ptrStates);
            }

            @NotNull
            public final Map<String, TextWithAccessibility> getPtrStates() {
                return this.ptrStates;
            }

            public int hashCode() {
                return this.ptrStates.hashCode();
            }

            @NotNull
            public String toString() {
                return "ScreenContentReceived(ptrStates=" + this.ptrStates + ")";
            }
        }

        public /* synthetic */ ModifyExperienceScreenEventStates(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private ModifyExperienceScreenEventStates() {
        }

        @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\u0017\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007HÆ\u0003J5\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001f\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionFlexModsModifyExperienceFragmentViewModel$ModifyExperienceScreenEventStates$ModifyExperienceError;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionFlexModsModifyExperienceFragmentViewModel$ModifyExperienceScreenEventStates;", "errorType", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;", "throwable", "", "bannerActionListener", "Lkotlin/Function1;", "Lcom/disney/wdpro/ma/support/banner/BannerAction;", "", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;Ljava/lang/Throwable;Lkotlin/jvm/functions/Function1;)V", "getErrorType", "()Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;", "getThrowable", "()Ljava/lang/Throwable;", "getBannerActionListener", "()Lkotlin/jvm/functions/Function1;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ModifyExperienceError extends ModifyExperienceScreenEventStates {
            public static final int $stable = 8;

            @Nullable
            private final Function1<BannerAction, Unit> bannerActionListener;

            @NotNull
            private final OrionErrors errorType;

            @NotNull
            private final Throwable throwable;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ModifyExperienceError(@NotNull OrionErrors orionErrors, @NotNull Throwable th, @Nullable Function1<? super BannerAction, Unit> function1) {
                super(null);
                Intrinsics.checkNotNullParameter(orionErrors, "errorType");
                Intrinsics.checkNotNullParameter(th, "throwable");
                this.errorType = orionErrors;
                this.throwable = th;
                this.bannerActionListener = function1;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ ModifyExperienceError copy$default(ModifyExperienceError modifyExperienceError, OrionErrors orionErrors, Throwable th, Function1 function1, int i, Object obj) {
                if ((i & 1) != 0) {
                    orionErrors = modifyExperienceError.errorType;
                }
                if ((i & 2) != 0) {
                    th = modifyExperienceError.throwable;
                }
                if ((i & 4) != 0) {
                    function1 = modifyExperienceError.bannerActionListener;
                }
                return modifyExperienceError.copy(orionErrors, th, function1);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionErrors getErrorType() {
                return this.errorType;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final Throwable getThrowable() {
                return this.throwable;
            }

            @Nullable
            public final Function1<BannerAction, Unit> component3() {
                return this.bannerActionListener;
            }

            @NotNull
            public final ModifyExperienceError copy(@NotNull OrionErrors errorType, @NotNull Throwable throwable, @Nullable Function1<? super BannerAction, Unit> bannerActionListener) {
                Intrinsics.checkNotNullParameter(errorType, "errorType");
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                return new ModifyExperienceError(errorType, throwable, bannerActionListener);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ModifyExperienceError)) {
                    return false;
                }
                ModifyExperienceError modifyExperienceError = (ModifyExperienceError) other;
                return Intrinsics.areEqual(this.errorType, modifyExperienceError.errorType) && Intrinsics.areEqual(this.throwable, modifyExperienceError.throwable) && Intrinsics.areEqual(this.bannerActionListener, modifyExperienceError.bannerActionListener);
            }

            @Nullable
            public final Function1<BannerAction, Unit> getBannerActionListener() {
                return this.bannerActionListener;
            }

            @NotNull
            public final OrionErrors getErrorType() {
                return this.errorType;
            }

            @NotNull
            public final Throwable getThrowable() {
                return this.throwable;
            }

            public int hashCode() {
                int iHashCode = ((this.errorType.hashCode() * 31) + this.throwable.hashCode()) * 31;
                Function1<BannerAction, Unit> function1 = this.bannerActionListener;
                return iHashCode + (function1 == null ? 0 : function1.hashCode());
            }

            @NotNull
            public String toString() {
                return "ModifyExperienceError(errorType=" + this.errorType + ", throwable=" + this.throwable + ", bannerActionListener=" + this.bannerActionListener + ")";
            }

            public /* synthetic */ ModifyExperienceError(OrionErrors orionErrors, Throwable th, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(orionErrors, th, (i & 4) != 0 ? null : function1);
            }
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionFlexModsModifyExperienceFragmentViewModel$ModifyExperienceState;", "", "title", "", "<init>", "(Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ModifyExperienceState {
        public static final int $stable = 0;

        @NotNull
        private final String title;

        public ModifyExperienceState(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "title");
            this.title = str;
        }

        public static /* synthetic */ ModifyExperienceState copy$default(ModifyExperienceState modifyExperienceState, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = modifyExperienceState.title;
            }
            return modifyExperienceState.copy(str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        public final ModifyExperienceState copy(@NotNull String title) {
            Intrinsics.checkNotNullParameter(title, "title");
            return new ModifyExperienceState(title);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ModifyExperienceState) && Intrinsics.areEqual(this.title, ((ModifyExperienceState) other).title);
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            return this.title.hashCode();
        }

        @NotNull
        public String toString() {
            return "ModifyExperienceState(title=" + this.title + ")";
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0004HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0004HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionFlexModsModifyExperienceFragmentViewModel$OrionItineraryPlanInformation;", "", OrionDeepLinkConstants.GUEST_IDS_KEY, "", "", "bookedTime", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionFlexModsModifyExperienceFragmentViewModel$PlanBookedTime;", "originalPlanId", "<init>", "(Ljava/util/List;Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionFlexModsModifyExperienceFragmentViewModel$PlanBookedTime;Ljava/lang/String;)V", "getGuestIds", "()Ljava/util/List;", "getBookedTime", "()Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionFlexModsModifyExperienceFragmentViewModel$PlanBookedTime;", "getOriginalPlanId", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionItineraryPlanInformation {
        public static final int $stable = 8;

        @NotNull
        private final PlanBookedTime bookedTime;

        @NotNull
        private final List<String> guestIds;

        @NotNull
        private final String originalPlanId;

        public OrionItineraryPlanInformation(@NotNull List<String> list, @NotNull PlanBookedTime planBookedTime, @NotNull String str) {
            Intrinsics.checkNotNullParameter(list, OrionDeepLinkConstants.GUEST_IDS_KEY);
            Intrinsics.checkNotNullParameter(planBookedTime, "bookedTime");
            Intrinsics.checkNotNullParameter(str, "originalPlanId");
            this.guestIds = list;
            this.bookedTime = planBookedTime;
            this.originalPlanId = str;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OrionItineraryPlanInformation copy$default(OrionItineraryPlanInformation orionItineraryPlanInformation, List list, PlanBookedTime planBookedTime, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                list = orionItineraryPlanInformation.guestIds;
            }
            if ((i & 2) != 0) {
                planBookedTime = orionItineraryPlanInformation.bookedTime;
            }
            if ((i & 4) != 0) {
                str = orionItineraryPlanInformation.originalPlanId;
            }
            return orionItineraryPlanInformation.copy(list, planBookedTime, str);
        }

        @NotNull
        public final List<String> component1() {
            return this.guestIds;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final PlanBookedTime getBookedTime() {
            return this.bookedTime;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getOriginalPlanId() {
            return this.originalPlanId;
        }

        @NotNull
        public final OrionItineraryPlanInformation copy(@NotNull List<String> guestIds, @NotNull PlanBookedTime bookedTime, @NotNull String originalPlanId) {
            Intrinsics.checkNotNullParameter(guestIds, OrionDeepLinkConstants.GUEST_IDS_KEY);
            Intrinsics.checkNotNullParameter(bookedTime, "bookedTime");
            Intrinsics.checkNotNullParameter(originalPlanId, "originalPlanId");
            return new OrionItineraryPlanInformation(guestIds, bookedTime, originalPlanId);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionItineraryPlanInformation)) {
                return false;
            }
            OrionItineraryPlanInformation orionItineraryPlanInformation = (OrionItineraryPlanInformation) other;
            return Intrinsics.areEqual(this.guestIds, orionItineraryPlanInformation.guestIds) && Intrinsics.areEqual(this.bookedTime, orionItineraryPlanInformation.bookedTime) && Intrinsics.areEqual(this.originalPlanId, orionItineraryPlanInformation.originalPlanId);
        }

        @NotNull
        public final PlanBookedTime getBookedTime() {
            return this.bookedTime;
        }

        @NotNull
        public final List<String> getGuestIds() {
            return this.guestIds;
        }

        @NotNull
        public final String getOriginalPlanId() {
            return this.originalPlanId;
        }

        public int hashCode() {
            return (((this.guestIds.hashCode() * 31) + this.bookedTime.hashCode()) * 31) + this.originalPlanId.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionItineraryPlanInformation(guestIds=" + this.guestIds + ", bookedTime=" + this.bookedTime + ", originalPlanId=" + this.originalPlanId + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionFlexModsModifyExperienceFragmentViewModel$PlanBookedTime;", "", "startDateTime", "Ljava/time/LocalDateTime;", "endDateTime", "<init>", "(Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;)V", "getStartDateTime", "()Ljava/time/LocalDateTime;", "getEndDateTime", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PlanBookedTime {
        public static final int $stable = 8;

        @Nullable
        private final LocalDateTime endDateTime;

        @Nullable
        private final LocalDateTime startDateTime;

        public PlanBookedTime(@Nullable LocalDateTime localDateTime, @Nullable LocalDateTime localDateTime2) {
            this.startDateTime = localDateTime;
            this.endDateTime = localDateTime2;
        }

        public static /* synthetic */ PlanBookedTime copy$default(PlanBookedTime planBookedTime, LocalDateTime localDateTime, LocalDateTime localDateTime2, int i, Object obj) {
            if ((i & 1) != 0) {
                localDateTime = planBookedTime.startDateTime;
            }
            if ((i & 2) != 0) {
                localDateTime2 = planBookedTime.endDateTime;
            }
            return planBookedTime.copy(localDateTime, localDateTime2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final LocalDateTime getStartDateTime() {
            return this.startDateTime;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final LocalDateTime getEndDateTime() {
            return this.endDateTime;
        }

        @NotNull
        public final PlanBookedTime copy(@Nullable LocalDateTime startDateTime, @Nullable LocalDateTime endDateTime) {
            return new PlanBookedTime(startDateTime, endDateTime);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PlanBookedTime)) {
                return false;
            }
            PlanBookedTime planBookedTime = (PlanBookedTime) other;
            return Intrinsics.areEqual(this.startDateTime, planBookedTime.startDateTime) && Intrinsics.areEqual(this.endDateTime, planBookedTime.endDateTime);
        }

        @Nullable
        public final LocalDateTime getEndDateTime() {
            return this.endDateTime;
        }

        @Nullable
        public final LocalDateTime getStartDateTime() {
            return this.startDateTime;
        }

        public int hashCode() {
            LocalDateTime localDateTime = this.startDateTime;
            int iHashCode = (localDateTime == null ? 0 : localDateTime.hashCode()) * 31;
            LocalDateTime localDateTime2 = this.endDateTime;
            return iHashCode + (localDateTime2 != null ? localDateTime2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "PlanBookedTime(startDateTime=" + this.startDateTime + ", endDateTime=" + this.endDateTime + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0007\u0004\u0005\u0006\u0007\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0007\u000b\f\r\u000e\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionFlexModsModifyExperienceFragmentViewModel$UiState;", "", "<init>", "()V", "Initialized", "Loading", "ExperiencesRetrieved", "AvailabilityServiceFailure", "NoExperiences", "OnAccessibleRefresh", "Error", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionFlexModsModifyExperienceFragmentViewModel$UiState$AvailabilityServiceFailure;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionFlexModsModifyExperienceFragmentViewModel$UiState$Error;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionFlexModsModifyExperienceFragmentViewModel$UiState$ExperiencesRetrieved;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionFlexModsModifyExperienceFragmentViewModel$UiState$Initialized;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionFlexModsModifyExperienceFragmentViewModel$UiState$Loading;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionFlexModsModifyExperienceFragmentViewModel$UiState$NoExperiences;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionFlexModsModifyExperienceFragmentViewModel$UiState$OnAccessibleRefresh;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class UiState {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionFlexModsModifyExperienceFragmentViewModel$UiState$AvailabilityServiceFailure;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionFlexModsModifyExperienceFragmentViewModel$UiState;", "screenContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent$ModsExperiencesLoadingFailedError;", "throwable", "", "reloadTipBoardTask", "Lkotlin/Function0;", "", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent$ModsExperiencesLoadingFailedError;Ljava/lang/Throwable;Lkotlin/jvm/functions/Function0;)V", "getScreenContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent$ModsExperiencesLoadingFailedError;", "getThrowable", "()Ljava/lang/Throwable;", "getReloadTipBoardTask", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class AvailabilityServiceFailure extends UiState {
            public static final int $stable = 8;

            @NotNull
            private final Function0<Unit> reloadTipBoardTask;

            @NotNull
            private final OrionFlexModsModifyExperienceScreenContent.ModsExperiencesLoadingFailedError screenContent;

            @NotNull
            private final Throwable throwable;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AvailabilityServiceFailure(@NotNull OrionFlexModsModifyExperienceScreenContent.ModsExperiencesLoadingFailedError modsExperiencesLoadingFailedError, @NotNull Throwable th, @NotNull Function0<Unit> function0) {
                super(null);
                Intrinsics.checkNotNullParameter(modsExperiencesLoadingFailedError, "screenContent");
                Intrinsics.checkNotNullParameter(th, "throwable");
                Intrinsics.checkNotNullParameter(function0, "reloadTipBoardTask");
                this.screenContent = modsExperiencesLoadingFailedError;
                this.throwable = th;
                this.reloadTipBoardTask = function0;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ AvailabilityServiceFailure copy$default(AvailabilityServiceFailure availabilityServiceFailure, OrionFlexModsModifyExperienceScreenContent.ModsExperiencesLoadingFailedError modsExperiencesLoadingFailedError, Throwable th, Function0 function0, int i, Object obj) {
                if ((i & 1) != 0) {
                    modsExperiencesLoadingFailedError = availabilityServiceFailure.screenContent;
                }
                if ((i & 2) != 0) {
                    th = availabilityServiceFailure.throwable;
                }
                if ((i & 4) != 0) {
                    function0 = availabilityServiceFailure.reloadTipBoardTask;
                }
                return availabilityServiceFailure.copy(modsExperiencesLoadingFailedError, th, function0);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionFlexModsModifyExperienceScreenContent.ModsExperiencesLoadingFailedError getScreenContent() {
                return this.screenContent;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final Throwable getThrowable() {
                return this.throwable;
            }

            @NotNull
            public final Function0<Unit> component3() {
                return this.reloadTipBoardTask;
            }

            @NotNull
            public final AvailabilityServiceFailure copy(@NotNull OrionFlexModsModifyExperienceScreenContent.ModsExperiencesLoadingFailedError screenContent, @NotNull Throwable throwable, @NotNull Function0<Unit> reloadTipBoardTask) {
                Intrinsics.checkNotNullParameter(screenContent, "screenContent");
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                Intrinsics.checkNotNullParameter(reloadTipBoardTask, "reloadTipBoardTask");
                return new AvailabilityServiceFailure(screenContent, throwable, reloadTipBoardTask);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof AvailabilityServiceFailure)) {
                    return false;
                }
                AvailabilityServiceFailure availabilityServiceFailure = (AvailabilityServiceFailure) other;
                return Intrinsics.areEqual(this.screenContent, availabilityServiceFailure.screenContent) && Intrinsics.areEqual(this.throwable, availabilityServiceFailure.throwable) && Intrinsics.areEqual(this.reloadTipBoardTask, availabilityServiceFailure.reloadTipBoardTask);
            }

            @NotNull
            public final Function0<Unit> getReloadTipBoardTask() {
                return this.reloadTipBoardTask;
            }

            @NotNull
            public final OrionFlexModsModifyExperienceScreenContent.ModsExperiencesLoadingFailedError getScreenContent() {
                return this.screenContent;
            }

            @NotNull
            public final Throwable getThrowable() {
                return this.throwable;
            }

            public int hashCode() {
                return (((this.screenContent.hashCode() * 31) + this.throwable.hashCode()) * 31) + this.reloadTipBoardTask.hashCode();
            }

            @NotNull
            public String toString() {
                return "AvailabilityServiceFailure(screenContent=" + this.screenContent + ", throwable=" + this.throwable + ", reloadTipBoardTask=" + this.reloadTipBoardTask + ")";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionFlexModsModifyExperienceFragmentViewModel$UiState$Initialized;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionFlexModsModifyExperienceFragmentViewModel$UiState;", "<init>", "()V", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Initialized extends UiState {
            public static final int $stable = 0;

            @NotNull
            public static final Initialized INSTANCE = new Initialized();

            private Initialized() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionFlexModsModifyExperienceFragmentViewModel$UiState$Loading;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionFlexModsModifyExperienceFragmentViewModel$UiState;", "loadingText", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getLoadingText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Loading extends UiState {
            public static final int $stable = 8;

            @NotNull
            private final TextWithAccessibility loadingText;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Loading(@NotNull TextWithAccessibility textWithAccessibility) {
                super(null);
                Intrinsics.checkNotNullParameter(textWithAccessibility, "loadingText");
                this.loadingText = textWithAccessibility;
            }

            public static /* synthetic */ Loading copy$default(Loading loading, TextWithAccessibility textWithAccessibility, int i, Object obj) {
                if ((i & 1) != 0) {
                    textWithAccessibility = loading.loadingText;
                }
                return loading.copy(textWithAccessibility);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final TextWithAccessibility getLoadingText() {
                return this.loadingText;
            }

            @NotNull
            public final Loading copy(@NotNull TextWithAccessibility loadingText) {
                Intrinsics.checkNotNullParameter(loadingText, "loadingText");
                return new Loading(loadingText);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Loading) && Intrinsics.areEqual(this.loadingText, ((Loading) other).loadingText);
            }

            @NotNull
            public final TextWithAccessibility getLoadingText() {
                return this.loadingText;
            }

            public int hashCode() {
                return this.loadingText.hashCode();
            }

            @NotNull
            public String toString() {
                return "Loading(loadingText=" + this.loadingText + ")";
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionFlexModsModifyExperienceFragmentViewModel$UiState$NoExperiences;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionFlexModsModifyExperienceFragmentViewModel$UiState;", "screenContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent$ModsNoExperiences;", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent$ModsNoExperiences;)V", "getScreenContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent$ModsNoExperiences;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class NoExperiences extends UiState {
            public static final int $stable = 8;

            @NotNull
            private final OrionFlexModsModifyExperienceScreenContent.ModsNoExperiences screenContent;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public NoExperiences(@NotNull OrionFlexModsModifyExperienceScreenContent.ModsNoExperiences modsNoExperiences) {
                super(null);
                Intrinsics.checkNotNullParameter(modsNoExperiences, "screenContent");
                this.screenContent = modsNoExperiences;
            }

            public static /* synthetic */ NoExperiences copy$default(NoExperiences noExperiences, OrionFlexModsModifyExperienceScreenContent.ModsNoExperiences modsNoExperiences, int i, Object obj) {
                if ((i & 1) != 0) {
                    modsNoExperiences = noExperiences.screenContent;
                }
                return noExperiences.copy(modsNoExperiences);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionFlexModsModifyExperienceScreenContent.ModsNoExperiences getScreenContent() {
                return this.screenContent;
            }

            @NotNull
            public final NoExperiences copy(@NotNull OrionFlexModsModifyExperienceScreenContent.ModsNoExperiences screenContent) {
                Intrinsics.checkNotNullParameter(screenContent, "screenContent");
                return new NoExperiences(screenContent);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof NoExperiences) && Intrinsics.areEqual(this.screenContent, ((NoExperiences) other).screenContent);
            }

            @NotNull
            public final OrionFlexModsModifyExperienceScreenContent.ModsNoExperiences getScreenContent() {
                return this.screenContent;
            }

            public int hashCode() {
                return this.screenContent.hashCode();
            }

            @NotNull
            public String toString() {
                return "NoExperiences(screenContent=" + this.screenContent + ")";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionFlexModsModifyExperienceFragmentViewModel$UiState$OnAccessibleRefresh;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionFlexModsModifyExperienceFragmentViewModel$UiState;", "<init>", "()V", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class OnAccessibleRefresh extends UiState {
            public static final int $stable = 0;

            @NotNull
            public static final OnAccessibleRefresh INSTANCE = new OnAccessibleRefresh();

            private OnAccessibleRefresh() {
                super(null);
            }
        }

        public /* synthetic */ UiState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private UiState() {
        }

        @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0017\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005HÆ\u0003J+\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001f\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionFlexModsModifyExperienceFragmentViewModel$UiState$Error;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionFlexModsModifyExperienceFragmentViewModel$UiState;", "errorType", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;", "bannerActionListener", "Lkotlin/Function1;", "Lcom/disney/wdpro/ma/support/banner/BannerAction;", "", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;Lkotlin/jvm/functions/Function1;)V", "getErrorType", "()Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;", "getBannerActionListener", "()Lkotlin/jvm/functions/Function1;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Error extends UiState {
            public static final int $stable = 8;

            @Nullable
            private final Function1<BannerAction, Unit> bannerActionListener;

            @NotNull
            private final OrionErrors errorType;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Error(@NotNull OrionErrors orionErrors, @Nullable Function1<? super BannerAction, Unit> function1) {
                super(null);
                Intrinsics.checkNotNullParameter(orionErrors, "errorType");
                this.errorType = orionErrors;
                this.bannerActionListener = function1;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Error copy$default(Error error, OrionErrors orionErrors, Function1 function1, int i, Object obj) {
                if ((i & 1) != 0) {
                    orionErrors = error.errorType;
                }
                if ((i & 2) != 0) {
                    function1 = error.bannerActionListener;
                }
                return error.copy(orionErrors, function1);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionErrors getErrorType() {
                return this.errorType;
            }

            @Nullable
            public final Function1<BannerAction, Unit> component2() {
                return this.bannerActionListener;
            }

            @NotNull
            public final Error copy(@NotNull OrionErrors errorType, @Nullable Function1<? super BannerAction, Unit> bannerActionListener) {
                Intrinsics.checkNotNullParameter(errorType, "errorType");
                return new Error(errorType, bannerActionListener);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Error)) {
                    return false;
                }
                Error error = (Error) other;
                return Intrinsics.areEqual(this.errorType, error.errorType) && Intrinsics.areEqual(this.bannerActionListener, error.bannerActionListener);
            }

            @Nullable
            public final Function1<BannerAction, Unit> getBannerActionListener() {
                return this.bannerActionListener;
            }

            @NotNull
            public final OrionErrors getErrorType() {
                return this.errorType;
            }

            public int hashCode() {
                int iHashCode = this.errorType.hashCode() * 31;
                Function1<BannerAction, Unit> function1 = this.bannerActionListener;
                return iHashCode + (function1 == null ? 0 : function1.hashCode());
            }

            @NotNull
            public String toString() {
                return "Error(errorType=" + this.errorType + ", bannerActionListener=" + this.bannerActionListener + ")";
            }

            public /* synthetic */ Error(OrionErrors orionErrors, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(orionErrors, (i & 2) != 0 ? null : function1);
            }
        }

        @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\t\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\t\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00070\tHÆ\u0003J\u000f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00070\tHÆ\u0003J\u0011\u0010(\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\tHÆ\u0003J\t\u0010)\u001a\u00020\u000eHÆ\u0003J\t\u0010*\u001a\u00020\u0010HÆ\u0003J\t\u0010+\u001a\u00020\u000eHÆ\u0003Jy\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\t2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u000eHÆ\u0001J\u0013\u0010-\u001a\u00020\u000e2\b\u0010.\u001a\u0004\u0018\u00010/HÖ\u0003J\t\u00100\u001a\u000201HÖ\u0001J\t\u00102\u001a\u000203HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001bR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u0011\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001f¨\u00064"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionFlexModsModifyExperienceFragmentViewModel$UiState$ExperiencesRetrieved;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionFlexModsModifyExperienceFragmentViewModel$UiState;", "headers", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionModifyExperienceHeaders;", "subHeaders", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionModifyExperienceSubHeaders;", "currentExperienceItem", "Lcom/disney/wdpro/ma/orion/compose/ui/OrionModifyExperienceCardDataConfig;", "preferredExperienceItems", "", "otherExperienceItems", "unavailableItems", "Lcom/disney/wdpro/ma/orion/compose/ui/experiences/modify/OrionClosedExperienceDataConfig;", "displaySubsectionHeadings", "", "legalDisclaimer", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "refreshedUsingCache", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionModifyExperienceHeaders;Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionModifyExperienceSubHeaders;Lcom/disney/wdpro/ma/orion/compose/ui/OrionModifyExperienceCardDataConfig;Ljava/util/List;Ljava/util/List;Ljava/util/List;ZLcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Z)V", "getHeaders", "()Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionModifyExperienceHeaders;", "getSubHeaders", "()Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionModifyExperienceSubHeaders;", "getCurrentExperienceItem", "()Lcom/disney/wdpro/ma/orion/compose/ui/OrionModifyExperienceCardDataConfig;", "getPreferredExperienceItems", "()Ljava/util/List;", "getOtherExperienceItems", "getUnavailableItems", "getDisplaySubsectionHeadings", "()Z", "getLegalDisclaimer", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getRefreshedUsingCache", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ExperiencesRetrieved extends UiState {
            public static final int $stable = 8;

            @Nullable
            private final OrionModifyExperienceCardDataConfig currentExperienceItem;
            private final boolean displaySubsectionHeadings;

            @NotNull
            private final OrionModifyExperienceHeaders headers;

            @NotNull
            private final TextWithAccessibility legalDisclaimer;

            @NotNull
            private final List<OrionModifyExperienceCardDataConfig> otherExperienceItems;

            @NotNull
            private final List<OrionModifyExperienceCardDataConfig> preferredExperienceItems;
            private final boolean refreshedUsingCache;

            @NotNull
            private final OrionModifyExperienceSubHeaders subHeaders;

            @Nullable
            private final List<OrionClosedExperienceDataConfig> unavailableItems;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ExperiencesRetrieved(@NotNull OrionModifyExperienceHeaders orionModifyExperienceHeaders, @NotNull OrionModifyExperienceSubHeaders orionModifyExperienceSubHeaders, @Nullable OrionModifyExperienceCardDataConfig orionModifyExperienceCardDataConfig, @NotNull List<OrionModifyExperienceCardDataConfig> list, @NotNull List<OrionModifyExperienceCardDataConfig> list2, @Nullable List<OrionClosedExperienceDataConfig> list3, boolean z, @NotNull TextWithAccessibility textWithAccessibility, boolean z2) {
                super(null);
                Intrinsics.checkNotNullParameter(orionModifyExperienceHeaders, "headers");
                Intrinsics.checkNotNullParameter(orionModifyExperienceSubHeaders, "subHeaders");
                Intrinsics.checkNotNullParameter(list, "preferredExperienceItems");
                Intrinsics.checkNotNullParameter(list2, "otherExperienceItems");
                Intrinsics.checkNotNullParameter(textWithAccessibility, "legalDisclaimer");
                this.headers = orionModifyExperienceHeaders;
                this.subHeaders = orionModifyExperienceSubHeaders;
                this.currentExperienceItem = orionModifyExperienceCardDataConfig;
                this.preferredExperienceItems = list;
                this.otherExperienceItems = list2;
                this.unavailableItems = list3;
                this.displaySubsectionHeadings = z;
                this.legalDisclaimer = textWithAccessibility;
                this.refreshedUsingCache = z2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ ExperiencesRetrieved copy$default(ExperiencesRetrieved experiencesRetrieved, OrionModifyExperienceHeaders orionModifyExperienceHeaders, OrionModifyExperienceSubHeaders orionModifyExperienceSubHeaders, OrionModifyExperienceCardDataConfig orionModifyExperienceCardDataConfig, List list, List list2, List list3, boolean z, TextWithAccessibility textWithAccessibility, boolean z2, int i, Object obj) {
                if ((i & 1) != 0) {
                    orionModifyExperienceHeaders = experiencesRetrieved.headers;
                }
                if ((i & 2) != 0) {
                    orionModifyExperienceSubHeaders = experiencesRetrieved.subHeaders;
                }
                if ((i & 4) != 0) {
                    orionModifyExperienceCardDataConfig = experiencesRetrieved.currentExperienceItem;
                }
                if ((i & 8) != 0) {
                    list = experiencesRetrieved.preferredExperienceItems;
                }
                if ((i & 16) != 0) {
                    list2 = experiencesRetrieved.otherExperienceItems;
                }
                if ((i & 32) != 0) {
                    list3 = experiencesRetrieved.unavailableItems;
                }
                if ((i & 64) != 0) {
                    z = experiencesRetrieved.displaySubsectionHeadings;
                }
                if ((i & 128) != 0) {
                    textWithAccessibility = experiencesRetrieved.legalDisclaimer;
                }
                if ((i & 256) != 0) {
                    z2 = experiencesRetrieved.refreshedUsingCache;
                }
                TextWithAccessibility textWithAccessibility2 = textWithAccessibility;
                boolean z3 = z2;
                List list4 = list3;
                boolean z4 = z;
                List list5 = list2;
                OrionModifyExperienceCardDataConfig orionModifyExperienceCardDataConfig2 = orionModifyExperienceCardDataConfig;
                return experiencesRetrieved.copy(orionModifyExperienceHeaders, orionModifyExperienceSubHeaders, orionModifyExperienceCardDataConfig2, list, list5, list4, z4, textWithAccessibility2, z3);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionModifyExperienceHeaders getHeaders() {
                return this.headers;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final OrionModifyExperienceSubHeaders getSubHeaders() {
                return this.subHeaders;
            }

            @Nullable
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final OrionModifyExperienceCardDataConfig getCurrentExperienceItem() {
                return this.currentExperienceItem;
            }

            @NotNull
            public final List<OrionModifyExperienceCardDataConfig> component4() {
                return this.preferredExperienceItems;
            }

            @NotNull
            public final List<OrionModifyExperienceCardDataConfig> component5() {
                return this.otherExperienceItems;
            }

            @Nullable
            public final List<OrionClosedExperienceDataConfig> component6() {
                return this.unavailableItems;
            }

            /* JADX INFO: renamed from: component7, reason: from getter */
            public final boolean getDisplaySubsectionHeadings() {
                return this.displaySubsectionHeadings;
            }

            @NotNull
            /* JADX INFO: renamed from: component8, reason: from getter */
            public final TextWithAccessibility getLegalDisclaimer() {
                return this.legalDisclaimer;
            }

            /* JADX INFO: renamed from: component9, reason: from getter */
            public final boolean getRefreshedUsingCache() {
                return this.refreshedUsingCache;
            }

            @NotNull
            public final ExperiencesRetrieved copy(@NotNull OrionModifyExperienceHeaders headers, @NotNull OrionModifyExperienceSubHeaders subHeaders, @Nullable OrionModifyExperienceCardDataConfig currentExperienceItem, @NotNull List<OrionModifyExperienceCardDataConfig> preferredExperienceItems, @NotNull List<OrionModifyExperienceCardDataConfig> otherExperienceItems, @Nullable List<OrionClosedExperienceDataConfig> unavailableItems, boolean displaySubsectionHeadings, @NotNull TextWithAccessibility legalDisclaimer, boolean refreshedUsingCache) {
                Intrinsics.checkNotNullParameter(headers, "headers");
                Intrinsics.checkNotNullParameter(subHeaders, "subHeaders");
                Intrinsics.checkNotNullParameter(preferredExperienceItems, "preferredExperienceItems");
                Intrinsics.checkNotNullParameter(otherExperienceItems, "otherExperienceItems");
                Intrinsics.checkNotNullParameter(legalDisclaimer, "legalDisclaimer");
                return new ExperiencesRetrieved(headers, subHeaders, currentExperienceItem, preferredExperienceItems, otherExperienceItems, unavailableItems, displaySubsectionHeadings, legalDisclaimer, refreshedUsingCache);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ExperiencesRetrieved)) {
                    return false;
                }
                ExperiencesRetrieved experiencesRetrieved = (ExperiencesRetrieved) other;
                return Intrinsics.areEqual(this.headers, experiencesRetrieved.headers) && Intrinsics.areEqual(this.subHeaders, experiencesRetrieved.subHeaders) && Intrinsics.areEqual(this.currentExperienceItem, experiencesRetrieved.currentExperienceItem) && Intrinsics.areEqual(this.preferredExperienceItems, experiencesRetrieved.preferredExperienceItems) && Intrinsics.areEqual(this.otherExperienceItems, experiencesRetrieved.otherExperienceItems) && Intrinsics.areEqual(this.unavailableItems, experiencesRetrieved.unavailableItems) && this.displaySubsectionHeadings == experiencesRetrieved.displaySubsectionHeadings && Intrinsics.areEqual(this.legalDisclaimer, experiencesRetrieved.legalDisclaimer) && this.refreshedUsingCache == experiencesRetrieved.refreshedUsingCache;
            }

            @Nullable
            public final OrionModifyExperienceCardDataConfig getCurrentExperienceItem() {
                return this.currentExperienceItem;
            }

            public final boolean getDisplaySubsectionHeadings() {
                return this.displaySubsectionHeadings;
            }

            @NotNull
            public final OrionModifyExperienceHeaders getHeaders() {
                return this.headers;
            }

            @NotNull
            public final TextWithAccessibility getLegalDisclaimer() {
                return this.legalDisclaimer;
            }

            @NotNull
            public final List<OrionModifyExperienceCardDataConfig> getOtherExperienceItems() {
                return this.otherExperienceItems;
            }

            @NotNull
            public final List<OrionModifyExperienceCardDataConfig> getPreferredExperienceItems() {
                return this.preferredExperienceItems;
            }

            public final boolean getRefreshedUsingCache() {
                return this.refreshedUsingCache;
            }

            @NotNull
            public final OrionModifyExperienceSubHeaders getSubHeaders() {
                return this.subHeaders;
            }

            @Nullable
            public final List<OrionClosedExperienceDataConfig> getUnavailableItems() {
                return this.unavailableItems;
            }

            public int hashCode() {
                int iHashCode = ((this.headers.hashCode() * 31) + this.subHeaders.hashCode()) * 31;
                OrionModifyExperienceCardDataConfig orionModifyExperienceCardDataConfig = this.currentExperienceItem;
                int iHashCode2 = (((((iHashCode + (orionModifyExperienceCardDataConfig == null ? 0 : orionModifyExperienceCardDataConfig.hashCode())) * 31) + this.preferredExperienceItems.hashCode()) * 31) + this.otherExperienceItems.hashCode()) * 31;
                List<OrionClosedExperienceDataConfig> list = this.unavailableItems;
                return ((((((iHashCode2 + (list != null ? list.hashCode() : 0)) * 31) + Boolean.hashCode(this.displaySubsectionHeadings)) * 31) + this.legalDisclaimer.hashCode()) * 31) + Boolean.hashCode(this.refreshedUsingCache);
            }

            @NotNull
            public String toString() {
                return "ExperiencesRetrieved(headers=" + this.headers + ", subHeaders=" + this.subHeaders + ", currentExperienceItem=" + this.currentExperienceItem + ", preferredExperienceItems=" + this.preferredExperienceItems + ", otherExperienceItems=" + this.otherExperienceItems + ", unavailableItems=" + this.unavailableItems + ", displaySubsectionHeadings=" + this.displaySubsectionHeadings + ", legalDisclaimer=" + this.legalDisclaimer + ", refreshedUsingCache=" + this.refreshedUsingCache + ")";
            }

            public /* synthetic */ ExperiencesRetrieved(OrionModifyExperienceHeaders orionModifyExperienceHeaders, OrionModifyExperienceSubHeaders orionModifyExperienceSubHeaders, OrionModifyExperienceCardDataConfig orionModifyExperienceCardDataConfig, List list, List list2, List list3, boolean z, TextWithAccessibility textWithAccessibility, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(orionModifyExperienceHeaders, orionModifyExperienceSubHeaders, orionModifyExperienceCardDataConfig, list, list2, list3, z, textWithAccessibility, (i & 256) != 0 ? false : z2);
            }
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.OrionFlexModsModifyExperienceFragmentViewModel$fetchPlanInformation$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.OrionFlexModsModifyExperienceFragmentViewModel", f = "OrionFlexModsModifyExperienceFragmentViewModel.kt", i = {0}, l = {196}, m = "fetchPlanInformation", n = {"forceRefresh"}, s = {"Z$0"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OrionFlexModsModifyExperienceFragmentViewModel.this.fetchPlanInformation(false, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.OrionFlexModsModifyExperienceFragmentViewModel$getExperiences$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionFlexModsModifyExperienceFragmentViewModel$UiState;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionFlexModsModifyExperienceFragmentViewModel$UiState;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.OrionFlexModsModifyExperienceFragmentViewModel$getExperiences$2", f = "OrionFlexModsModifyExperienceFragmentViewModel.kt", i = {1}, l = {283, 297}, m = "invokeSuspend", n = {"experiencesResponse"}, s = {"L$0"}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super UiState>, Object> {
        final /* synthetic */ String $experienceId;
        final /* synthetic */ List<String> $onboardedGuestIds;
        final /* synthetic */ String $parkId;
        final /* synthetic */ OrionItineraryPlanInformation $planInformation;
        final /* synthetic */ boolean $useServiceCache;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, OrionItineraryPlanInformation orionItineraryPlanInformation, List<String> list, String str2, boolean z, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$parkId = str;
            this.$planInformation = orionItineraryPlanInformation;
            this.$onboardedGuestIds = list;
            this.$experienceId = str2;
            this.$useServiceCache = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(OrionFlexModsModifyExperienceFragmentViewModel orionFlexModsModifyExperienceFragmentViewModel) {
            OrionFlexModsModifyExperienceFragmentViewModel.loadAvailability$default(orionFlexModsModifyExperienceFragmentViewModel, false, false, 3, null);
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionFlexModsModifyExperienceFragmentViewModel.this.new AnonymousClass2(this.$parkId, this.$planInformation, this.$onboardedGuestIds, this.$experienceId, this.$useServiceCache, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:29:0x00b6  */
        /* JADX WARN: Code duplicated, block: B:30:0x00bb  */
        /* JADX WARN: Code duplicated, block: B:33:0x00c4  */
        /* JADX WARN: Code duplicated, block: B:34:0x00cb  */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            AnonymousClass2 anonymousClass2;
            Result result;
            OrionFlexModsModifyExperienceScreenContent orionFlexModsModifyExperienceScreenContent;
            OrionFlexModsModifyExperienceScreenContent orionFlexModsModifyExperienceScreenContent2;
            OrionFlexModsModifyExperienceNavData orionFlexModsModifyExperienceNavData;
            OrionFlexModsModifyExperienceNavData orionFlexModsModifyExperienceNavData2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            OrionFlexModsModifyExperienceScreenContent orionFlexModsModifyExperienceScreenContent3 = null;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OrionFlexModsExperiencesAvailabilityRepository orionFlexModsExperiencesAvailabilityRepository = (OrionFlexModsExperiencesAvailabilityRepository) OrionFlexModsModifyExperienceFragmentViewModel.this.experiencesAvailabilityRepository.get();
                String str = this.$parkId;
                List<String> guestIds = this.$planInformation.getGuestIds();
                List<String> list = this.$onboardedGuestIds;
                String str2 = this.$experienceId;
                boolean z = this.$useServiceCache;
                this.label = 1;
                anonymousClass2 = this;
                obj = orionFlexModsExperiencesAvailabilityRepository.getExperiences(str, guestIds, list, str2, z, anonymousClass2);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                anonymousClass2 = this;
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                result = (Result) this.L$0;
                ResultKt.throwOnFailure(obj);
                anonymousClass2 = this;
            }
            OrionFlexModsModifyExperienceComposeUIModelFactory orionFlexModsModifyExperienceComposeUIModelFactory = OrionFlexModsModifyExperienceFragmentViewModel.this.composeUiModelFactory;
            MAFacility.MAThemePark mAThemePark = OrionFlexModsModifyExperienceFragmentViewModel.this.themePark;
            OrionModificationExperiences orionModificationExperiences = (OrionModificationExperiences) ((Result.Success) result).getData();
            PlanBookedTime bookedTime = anonymousClass2.$planInformation.getBookedTime();
            orionFlexModsModifyExperienceScreenContent = OrionFlexModsModifyExperienceFragmentViewModel.this.screenContent;
            if (orionFlexModsModifyExperienceScreenContent == null) {
                Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                orionFlexModsModifyExperienceScreenContent2 = null;
            } else {
                orionFlexModsModifyExperienceScreenContent2 = orionFlexModsModifyExperienceScreenContent;
            }
            orionFlexModsModifyExperienceNavData = OrionFlexModsModifyExperienceFragmentViewModel.this.navData;
            if (orionFlexModsModifyExperienceNavData == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navData");
                orionFlexModsModifyExperienceNavData2 = null;
            } else {
                orionFlexModsModifyExperienceNavData2 = orionFlexModsModifyExperienceNavData;
            }
            return orionFlexModsModifyExperienceComposeUIModelFactory.getComposeUiModel(mAThemePark, orionModificationExperiences, bookedTime, orionFlexModsModifyExperienceScreenContent2, orionFlexModsModifyExperienceNavData2, anonymousClass2.$planInformation.getOriginalPlanId(), anonymousClass2.$planInformation.getGuestIds());
            Result result2 = (Result) obj;
            if (!(result2 instanceof Result.Success)) {
                if (!(result2 instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                OrionFlexModsModifyExperienceScreenContent orionFlexModsModifyExperienceScreenContent4 = OrionFlexModsModifyExperienceFragmentViewModel.this.screenContent;
                if (orionFlexModsModifyExperienceScreenContent4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                } else {
                    orionFlexModsModifyExperienceScreenContent3 = orionFlexModsModifyExperienceScreenContent4;
                }
                OrionFlexModsModifyExperienceScreenContent.ModsExperiencesLoadingFailedError experiencesLoadingFailedError = orionFlexModsModifyExperienceScreenContent3.getExperiencesLoadingFailedError();
                Exception exception = ((Result.Failure) result2).getException();
                final OrionFlexModsModifyExperienceFragmentViewModel orionFlexModsModifyExperienceFragmentViewModel = OrionFlexModsModifyExperienceFragmentViewModel.this;
                return new UiState.AvailabilityServiceFailure(experiencesLoadingFailedError, exception, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.p
                    public final Object invoke() {
                        return OrionFlexModsModifyExperienceFragmentViewModel.AnonymousClass2.invokeSuspend$lambda$0(orionFlexModsModifyExperienceFragmentViewModel);
                    }
                });
            }
            Result.Success success = (Result.Success) result2;
            if (OrionFlexModsModifyExperienceFragmentViewModel.this.hasNoExperiences((OrionModificationExperiences) success.getData())) {
                OrionFlexModsModifyExperienceScreenContent orionFlexModsModifyExperienceScreenContent5 = OrionFlexModsModifyExperienceFragmentViewModel.this.screenContent;
                if (orionFlexModsModifyExperienceScreenContent5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                } else {
                    orionFlexModsModifyExperienceScreenContent3 = orionFlexModsModifyExperienceScreenContent5;
                }
                return new UiState.NoExperiences(orionFlexModsModifyExperienceScreenContent3.getNoExperiences());
            }
            OrionFlexModsModifyExperienceFragmentViewModel orionFlexModsModifyExperienceFragmentViewModel2 = OrionFlexModsModifyExperienceFragmentViewModel.this;
            OrionModificationExperiences orionModificationExperiences2 = (OrionModificationExperiences) success.getData();
            anonymousClass2.L$0 = result2;
            anonymousClass2.label = 2;
            if (orionFlexModsModifyExperienceFragmentViewModel2.trackStateModifySelectExperienceScreenLoad(orionModificationExperiences2, anonymousClass2) != coroutine_suspended) {
                result = result2;
                OrionFlexModsModifyExperienceComposeUIModelFactory orionFlexModsModifyExperienceComposeUIModelFactory2 = OrionFlexModsModifyExperienceFragmentViewModel.this.composeUiModelFactory;
                MAFacility.MAThemePark mAThemePark2 = OrionFlexModsModifyExperienceFragmentViewModel.this.themePark;
                OrionModificationExperiences orionModificationExperiences3 = (OrionModificationExperiences) ((Result.Success) result).getData();
                PlanBookedTime bookedTime2 = anonymousClass2.$planInformation.getBookedTime();
                orionFlexModsModifyExperienceScreenContent = OrionFlexModsModifyExperienceFragmentViewModel.this.screenContent;
                if (orionFlexModsModifyExperienceScreenContent == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                    orionFlexModsModifyExperienceScreenContent2 = null;
                } else {
                    orionFlexModsModifyExperienceScreenContent2 = orionFlexModsModifyExperienceScreenContent;
                }
                orionFlexModsModifyExperienceNavData = OrionFlexModsModifyExperienceFragmentViewModel.this.navData;
                if (orionFlexModsModifyExperienceNavData == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("navData");
                    orionFlexModsModifyExperienceNavData2 = null;
                } else {
                    orionFlexModsModifyExperienceNavData2 = orionFlexModsModifyExperienceNavData;
                }
                return orionFlexModsModifyExperienceComposeUIModelFactory2.getComposeUiModel(mAThemePark2, orionModificationExperiences3, bookedTime2, orionFlexModsModifyExperienceScreenContent2, orionFlexModsModifyExperienceNavData2, anonymousClass2.$planInformation.getOriginalPlanId(), anonymousClass2.$planInformation.getGuestIds());
            }
            return coroutine_suspended;
        }

        public final Object invoke(p0 p0Var, Continuation<? super UiState> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.OrionFlexModsModifyExperienceFragmentViewModel$initFlow$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.OrionFlexModsModifyExperienceFragmentViewModel$initFlow$1", f = "OrionFlexModsModifyExperienceFragmentViewModel.kt", i = {0, 1, 2}, l = {161, 167, 176}, m = "invokeSuspend", n = {"result", "result", "result"}, s = {"L$0", "L$0", "L$0"}, v = 1)
    static final class C00921 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ OrionFlexModsModifyExperienceNavData $data;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00921(OrionFlexModsModifyExperienceNavData orionFlexModsModifyExperienceNavData, Continuation<? super C00921> continuation) {
            super(2, continuation);
            this.$data = orionFlexModsModifyExperienceNavData;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionFlexModsModifyExperienceFragmentViewModel.this.new C00921(this.$data, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:26:0x00ac  */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x00c3, code lost:
        
            if (r15.emit(r8, r14) == r0) goto L35;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x00f6, code lost:
        
            if (r15.emit(r8, r14) == r0) goto L35;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Result screenContent;
            OrionFlexModsModifyExperienceScreenContent orionFlexModsModifyExperienceScreenContent;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (OrionFlexModsModifyExperienceFragmentViewModel.this.initialized) {
                    return Unit.INSTANCE;
                }
                OrionFlexModsModifyExperienceFragmentViewModel.this.navData = this.$data;
                screenContent = ((OrionScreenContentRepository) OrionFlexModsModifyExperienceFragmentViewModel.this.contentRepository.get()).getScreenContent();
                if (screenContent instanceof Result.Success) {
                    OrionFlexModsModifyExperienceFragmentViewModel.this.screenContent = (OrionFlexModsModifyExperienceScreenContent) ((Result.Success) screenContent).getData();
                    zm0.d0 d0Var = OrionFlexModsModifyExperienceFragmentViewModel.this._screenTitleEvent;
                    OrionFlexModsModifyExperienceScreenContent orionFlexModsModifyExperienceScreenContent2 = OrionFlexModsModifyExperienceFragmentViewModel.this.screenContent;
                    if (orionFlexModsModifyExperienceScreenContent2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                        orionFlexModsModifyExperienceScreenContent2 = null;
                    }
                    ModifyExperienceState modifyExperienceState = new ModifyExperienceState(orionFlexModsModifyExperienceScreenContent2.getScreenTitle().getText());
                    this.L$0 = SpillingKt.nullOutSpilledVariable(screenContent);
                    this.label = 1;
                    if (d0Var.emit(modifyExperienceState, this) != coroutine_suspended) {
                        zm0.c0 c0Var = OrionFlexModsModifyExperienceFragmentViewModel.this._screenEvent;
                        orionFlexModsModifyExperienceScreenContent = OrionFlexModsModifyExperienceFragmentViewModel.this.screenContent;
                        if (orionFlexModsModifyExperienceScreenContent == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                            orionFlexModsModifyExperienceScreenContent = null;
                        }
                        ModifyExperienceScreenEventStates.ScreenContentReceived screenContentReceived = new ModifyExperienceScreenEventStates.ScreenContentReceived(orionFlexModsModifyExperienceScreenContent.getPtrStates());
                        this.L$0 = SpillingKt.nullOutSpilledVariable(screenContent);
                        this.label = 2;
                    }
                } else {
                    if (!(screenContent instanceof Result.Failure)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    zm0.c0 c0Var2 = OrionFlexModsModifyExperienceFragmentViewModel.this._screenEvent;
                    ModifyExperienceScreenEventStates.ModifyExperienceError modifyExperienceError = new ModifyExperienceScreenEventStates.ModifyExperienceError(new OrionErrors.General(false), ((Result.Failure) screenContent).getException(), null, 4, null);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(screenContent);
                    this.label = 3;
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                screenContent = (Result) this.L$0;
                ResultKt.throwOnFailure(obj);
                zm0.c0 c0Var3 = OrionFlexModsModifyExperienceFragmentViewModel.this._screenEvent;
                orionFlexModsModifyExperienceScreenContent = OrionFlexModsModifyExperienceFragmentViewModel.this.screenContent;
                if (orionFlexModsModifyExperienceScreenContent == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                    orionFlexModsModifyExperienceScreenContent = null;
                }
                ModifyExperienceScreenEventStates.ScreenContentReceived screenContentReceived2 = new ModifyExperienceScreenEventStates.ScreenContentReceived(orionFlexModsModifyExperienceScreenContent.getPtrStates());
                this.L$0 = SpillingKt.nullOutSpilledVariable(screenContent);
                this.label = 2;
            } else if (i == 2) {
                ResultKt.throwOnFailure(obj);
                OrionFlexModsModifyExperienceFragmentViewModel.loadAvailability$default(OrionFlexModsModifyExperienceFragmentViewModel.this, false, false, 3, null);
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            OrionFlexModsModifyExperienceFragmentViewModel.this.initialized = true;
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.OrionFlexModsModifyExperienceFragmentViewModel$loadAvailability$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.OrionFlexModsModifyExperienceFragmentViewModel$loadAvailability$1", f = "OrionFlexModsModifyExperienceFragmentViewModel.kt", i = {1, 2, 2, 3, 3}, l = {233, 237, 239, 248}, m = "invokeSuspend", n = {"parkId", "parkId", "bookedTimeResult", "parkId", "bookedTimeResult"}, s = {"L$0", "L$0", "L$1", "L$0", "L$1"}, v = 1)
    static final class C00931 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $showFullScreenLoader;
        final /* synthetic */ boolean $useServiceCache;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ OrionFlexModsModifyExperienceFragmentViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00931(boolean z, OrionFlexModsModifyExperienceFragmentViewModel orionFlexModsModifyExperienceFragmentViewModel, boolean z2, Continuation<? super C00931> continuation) {
            super(2, continuation);
            this.$showFullScreenLoader = z;
            this.this$0 = orionFlexModsModifyExperienceFragmentViewModel;
            this.$useServiceCache = z2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(OrionFlexModsModifyExperienceFragmentViewModel orionFlexModsModifyExperienceFragmentViewModel, BannerAction bannerAction) {
            orionFlexModsModifyExperienceFragmentViewModel.screenNavigationHelper.finishContainingActivity();
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C00931(this.$showFullScreenLoader, this.this$0, this.$useServiceCache, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:36:0x00e2  */
        /* JADX WARN: Code duplicated, block: B:38:0x00f5  */
        /* JADX WARN: Code duplicated, block: B:41:0x0105  */
        /* JADX WARN: Code duplicated, block: B:42:0x0109  */
        /* JADX WARN: Code duplicated, block: B:47:0x0130  */
        /* JADX WARN: Code duplicated, block: B:49:0x0134  */
        /* JADX WARN: Code duplicated, block: B:55:0x017a  */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x012a, code lost:
        
            if (r0 == r7) goto L51;
         */
        /* JADX WARN: Code restructure failed: missing block: B:50:0x0166, code lost:
        
            if (r3.emit(r4, r17) == r7) goto L51;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            OrionFlexModsModifyExperienceFragmentViewModel orionFlexModsModifyExperienceFragmentViewModel;
            Object mAThemeParkFromFacilityId;
            String oneSourceId;
            Object objFetchPlanInformation;
            r0 r0Var;
            String str;
            Result.Success success;
            OrionFlexModsModifyExperienceNavData orionFlexModsModifyExperienceNavData;
            OrionFlexModsModifyExperienceNavData orionFlexModsModifyExperienceNavData2;
            Object experiences;
            UiState error;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            boolean z = false;
            int i2 = 2;
            OrionFlexModsModifyExperienceNavData orionFlexModsModifyExperienceNavData3 = null;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.$showFullScreenLoader) {
                    this.this$0.setLoading();
                }
                orionFlexModsModifyExperienceFragmentViewModel = this.this$0;
                MAFacilityRepository mAFacilityRepository = orionFlexModsModifyExperienceFragmentViewModel.facilityRepository;
                OrionFlexModsModifyExperienceNavData orionFlexModsModifyExperienceNavData4 = this.this$0.navData;
                if (orionFlexModsModifyExperienceNavData4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("navData");
                    orionFlexModsModifyExperienceNavData4 = null;
                }
                String dbId = orionFlexModsModifyExperienceNavData4.getFacilityInfo().getDbId();
                this.L$0 = orionFlexModsModifyExperienceFragmentViewModel;
                this.label = 1;
                mAThemeParkFromFacilityId = mAFacilityRepository.getMAThemeParkFromFacilityId(dbId, this);
                if (mAThemeParkFromFacilityId != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        r0 r0Var2 = (r0) this.L$2;
                        ResultKt.throwOnFailure(obj);
                        r0Var = r0Var2;
                        experiences = obj;
                        error = (UiState) experiences;
                        r0Var.setValue(error);
                        return Unit.INSTANCE;
                    }
                    if (i != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r0 r0Var3 = (r0) this.L$2;
                    ResultKt.throwOnFailure(obj);
                    r0Var = r0Var3;
                    z = z;
                    error = new UiState.Error(new OrionErrors.General(z, 1, null), orionFlexModsModifyExperienceNavData3, i2, orionFlexModsModifyExperienceNavData3);
                    r0Var.setValue(error);
                    return Unit.INSTANCE;
                }
                r0 r0Var4 = (r0) this.L$1;
                String str2 = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
                r0Var = r0Var4;
                str = str2;
                objFetchPlanInformation = obj;
                success = (Result) objFetchPlanInformation;
                if (success instanceof Result.Success) {
                    OrionFlexModsModifyExperienceFragmentViewModel orionFlexModsModifyExperienceFragmentViewModel2 = this.this$0;
                    OrionItineraryPlanInformation orionItineraryPlanInformation = (OrionItineraryPlanInformation) success.getData();
                    orionFlexModsModifyExperienceNavData = this.this$0.navData;
                    if (orionFlexModsModifyExperienceNavData == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("navData");
                        orionFlexModsModifyExperienceNavData = null;
                    }
                    List<String> onboardedGuestIds = orionFlexModsModifyExperienceNavData.getOnboardedGuestIds();
                    orionFlexModsModifyExperienceNavData2 = this.this$0.navData;
                    if (orionFlexModsModifyExperienceNavData2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("navData");
                    } else {
                        orionFlexModsModifyExperienceNavData3 = orionFlexModsModifyExperienceNavData2;
                    }
                    String id = orionFlexModsModifyExperienceNavData3.getFacilityInfo().getId();
                    boolean z2 = this.$useServiceCache;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(success);
                    this.L$2 = r0Var;
                    this.label = 3;
                    experiences = orionFlexModsModifyExperienceFragmentViewModel2.getExperiences(str, orionItineraryPlanInformation, onboardedGuestIds, id, z2, this);
                } else {
                    if (success instanceof Result.Failure) {
                        throw new NoWhenBranchMatchedException();
                    }
                    zm0.c0 c0Var = this.this$0._screenEvent;
                    OrionErrors.General general = new OrionErrors.General(z);
                    Exception exception = ((Result.Failure) success).getException();
                    final OrionFlexModsModifyExperienceFragmentViewModel orionFlexModsModifyExperienceFragmentViewModel3 = this.this$0;
                    ModifyExperienceScreenEventStates.ModifyExperienceError modifyExperienceError = new ModifyExperienceScreenEventStates.ModifyExperienceError(general, exception, new Function1() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.q
                        public final Object invoke(Object obj2) {
                            return OrionFlexModsModifyExperienceFragmentViewModel.C00931.invokeSuspend$lambda$0(orionFlexModsModifyExperienceFragmentViewModel3, (BannerAction) obj2);
                        }
                    });
                    this.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(success);
                    this.L$2 = r0Var;
                    this.label = 4;
                }
                return coroutine_suspended;
            }
            orionFlexModsModifyExperienceFragmentViewModel = (OrionFlexModsModifyExperienceFragmentViewModel) this.L$0;
            ResultKt.throwOnFailure(obj);
            mAThemeParkFromFacilityId = obj;
            orionFlexModsModifyExperienceFragmentViewModel.themePark = (MAFacility.MAThemePark) com.disney.wdpro.ma.support.core.result.ResultKt.getDataOrReportCrashAndNull((Result) mAThemeParkFromFacilityId, this.this$0.crashHelper);
            MAFacility.MAThemePark mAThemePark = this.this$0.themePark;
            if (mAThemePark == null || (oneSourceId = mAThemePark.getOneSourceId()) == null) {
                oneSourceId = "";
            }
            String str3 = oneSourceId;
            r0 r0Var5 = this.this$0._composeScreenState;
            OrionFlexModsModifyExperienceFragmentViewModel orionFlexModsModifyExperienceFragmentViewModel4 = this.this$0;
            boolean z3 = !this.$useServiceCache;
            this.L$0 = str3;
            this.L$1 = r0Var5;
            this.label = 2;
            objFetchPlanInformation = orionFlexModsModifyExperienceFragmentViewModel4.fetchPlanInformation(z3, this);
            if (objFetchPlanInformation != coroutine_suspended) {
                r0Var = r0Var5;
                str = str3;
                success = (Result) objFetchPlanInformation;
                if (success instanceof Result.Success) {
                    OrionFlexModsModifyExperienceFragmentViewModel orionFlexModsModifyExperienceFragmentViewModel5 = this.this$0;
                    OrionItineraryPlanInformation orionItineraryPlanInformation2 = (OrionItineraryPlanInformation) success.getData();
                    orionFlexModsModifyExperienceNavData = this.this$0.navData;
                    if (orionFlexModsModifyExperienceNavData == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("navData");
                        orionFlexModsModifyExperienceNavData = null;
                    }
                    List<String> onboardedGuestIds2 = orionFlexModsModifyExperienceNavData.getOnboardedGuestIds();
                    orionFlexModsModifyExperienceNavData2 = this.this$0.navData;
                    if (orionFlexModsModifyExperienceNavData2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("navData");
                    } else {
                        orionFlexModsModifyExperienceNavData3 = orionFlexModsModifyExperienceNavData2;
                    }
                    String id2 = orionFlexModsModifyExperienceNavData3.getFacilityInfo().getId();
                    boolean z4 = this.$useServiceCache;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(success);
                    this.L$2 = r0Var;
                    this.label = 3;
                    experiences = orionFlexModsModifyExperienceFragmentViewModel5.getExperiences(str, orionItineraryPlanInformation2, onboardedGuestIds2, id2, z4, this);
                } else {
                    if (success instanceof Result.Failure) {
                        throw new NoWhenBranchMatchedException();
                    }
                    zm0.c0 c0Var2 = this.this$0._screenEvent;
                    OrionErrors.General general2 = new OrionErrors.General(z);
                    Exception exception2 = ((Result.Failure) success).getException();
                    final OrionFlexModsModifyExperienceFragmentViewModel orionFlexModsModifyExperienceFragmentViewModel6 = this.this$0;
                    ModifyExperienceScreenEventStates.ModifyExperienceError modifyExperienceError2 = new ModifyExperienceScreenEventStates.ModifyExperienceError(general2, exception2, new Function1() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.q
                        public final Object invoke(Object obj2) {
                            return OrionFlexModsModifyExperienceFragmentViewModel.C00931.invokeSuspend$lambda$0(orionFlexModsModifyExperienceFragmentViewModel6, (BannerAction) obj2);
                        }
                    });
                    this.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(success);
                    this.L$2 = r0Var;
                    this.label = 4;
                }
            }
            return coroutine_suspended;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.OrionFlexModsModifyExperienceFragmentViewModel$trackStateModifySelectExperienceScreenLoad$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.OrionFlexModsModifyExperienceFragmentViewModel", f = "OrionFlexModsModifyExperienceFragmentViewModel.kt", i = {0, 0, 0, 0, 1, 1, 1, 1}, l = {326, 333}, m = "trackStateModifySelectExperienceScreenLoad", n = {"modificationExperiences", "facility", "originalPlanData", "oneSourceId", "modificationExperiences", "facility", "originalPlanData", "oneSourceId"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3"}, v = 1)
    static final class C00941 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C00941(Continuation<? super C00941> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OrionFlexModsModifyExperienceFragmentViewModel.this.trackStateModifySelectExperienceScreenLoad(null, this);
        }
    }

    @Inject
    public OrionFlexModsModifyExperienceFragmentViewModel(@NotNull sk0.a<OrionScreenContentRepository<OrionFlexModsModifyExperienceScreenContent>> aVar, @NotNull OrionRealTimeWaitTimesUseCase orionRealTimeWaitTimesUseCase, @NotNull sk0.a<OrionFlexModsExperiencesAvailabilityRepository> aVar2, @NotNull OrionFlexModsModifyExperienceComposeUIModelFactory orionFlexModsModifyExperienceComposeUIModelFactory, @NotNull MAFacilityToOrionFlexModsFacilityInfo mAFacilityToOrionFlexModsFacilityInfo, @NotNull OrionFlexModsModifyExperienceAnalyticsHelper orionFlexModsModifyExperienceAnalyticsHelper, @NotNull OrionFetchFlexPlanInformationUseCase orionFetchFlexPlanInformationUseCase, @NotNull MAFacilityRepository mAFacilityRepository, @NotNull com.disney.wdpro.analytics.o oVar, @NotNull ScreenNavigationHelper screenNavigationHelper) {
        Intrinsics.checkNotNullParameter(aVar, "contentRepository");
        Intrinsics.checkNotNullParameter(orionRealTimeWaitTimesUseCase, "waitTimeUseCase");
        Intrinsics.checkNotNullParameter(aVar2, "experiencesAvailabilityRepository");
        Intrinsics.checkNotNullParameter(orionFlexModsModifyExperienceComposeUIModelFactory, "composeUiModelFactory");
        Intrinsics.checkNotNullParameter(mAFacilityToOrionFlexModsFacilityInfo, "flexModsFacilityInfoMapper");
        Intrinsics.checkNotNullParameter(orionFlexModsModifyExperienceAnalyticsHelper, "analyticHelper");
        Intrinsics.checkNotNullParameter(orionFetchFlexPlanInformationUseCase, "itineraryCachePlanInformationUseCase");
        Intrinsics.checkNotNullParameter(mAFacilityRepository, "facilityRepository");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(screenNavigationHelper, "screenNavigationHelper");
        this.contentRepository = aVar;
        this.waitTimeUseCase = orionRealTimeWaitTimesUseCase;
        this.experiencesAvailabilityRepository = aVar2;
        this.composeUiModelFactory = orionFlexModsModifyExperienceComposeUIModelFactory;
        this.flexModsFacilityInfoMapper = mAFacilityToOrionFlexModsFacilityInfo;
        this.analyticHelper = orionFlexModsModifyExperienceAnalyticsHelper;
        this.itineraryCachePlanInformationUseCase = orionFetchFlexPlanInformationUseCase;
        this.facilityRepository = mAFacilityRepository;
        this.crashHelper = oVar;
        this.screenNavigationHelper = screenNavigationHelper;
        zm0.c0<ModifyExperienceScreenEventStates> c0VarB = zm0.j0.b(0, 0, (ym0.a) null, 7, (Object) null);
        this._screenEvent = c0VarB;
        this.screenEvent = zm0.k.b(c0VarB);
        zm0.d0<ModifyExperienceState> d0VarA = s0.a(new ModifyExperienceState(""));
        this._screenTitleEvent = d0VarA;
        this.screenTitleEvent = zm0.k.c(d0VarA);
        this._composeScreenState = new r0<>();
        this.waitTimeReceiver = com.disney.wdpro.commons.livedata.k.b(orionRealTimeWaitTimesUseCase.receiveWaitTimes(), new Function1() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.o
            public final Object invoke(Object obj) {
                return Boolean.valueOf(OrionFlexModsModifyExperienceFragmentViewModel.waitTimeReceiver$lambda$0(this.a, (Map) obj));
            }
        });
    }

    private final boolean doesExperiencesExist(OrionModificationExperiences modificationExperiences) {
        return (modificationExperiences.getPreferredExperiences().isEmpty() && modificationExperiences.getExperiences().isEmpty() && modificationExperiences.getClosedExperiences().isEmpty()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object fetchPlanInformation(boolean z, Continuation<? super Result<OrionItineraryPlanInformation>> continuation) throws NoWhenBranchMatchedException {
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
        Object objInvoke = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objInvoke);
            OrionFetchFlexPlanInformationUseCase orionFetchFlexPlanInformationUseCase = this.itineraryCachePlanInformationUseCase;
            OrionFlexModsModifyExperienceNavData orionFlexModsModifyExperienceNavData = this.navData;
            OrionFlexModsModifyExperienceNavData orionFlexModsModifyExperienceNavData2 = null;
            if (orionFlexModsModifyExperienceNavData == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navData");
                orionFlexModsModifyExperienceNavData = null;
            }
            String dbId = orionFlexModsModifyExperienceNavData.getFacilityInfo().getDbId();
            OrionFlexModsModifyExperienceNavData orionFlexModsModifyExperienceNavData3 = this.navData;
            if (orionFlexModsModifyExperienceNavData3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navData");
            } else {
                orionFlexModsModifyExperienceNavData2 = orionFlexModsModifyExperienceNavData3;
            }
            String originalPlanId = orionFlexModsModifyExperienceNavData2.getOriginalPlanId();
            anonymousClass1.Z$0 = z;
            anonymousClass1.label = 1;
            objInvoke = orionFetchFlexPlanInformationUseCase.invoke(dbId, originalPlanId, z, anonymousClass1);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objInvoke);
        }
        Result.Success success = (Result) objInvoke;
        if (!(success instanceof Result.Success)) {
            if (success instanceof Result.Failure) {
                return success;
            }
            throw new NoWhenBranchMatchedException();
        }
        Result.Success success2 = success;
        List guests = ((MAItinerary.MAEntitlementPlan.MALineEntitlementPlan) success2.getData()).getGuests();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(guests, 10));
        Iterator it = guests.iterator();
        while (it.hasNext()) {
            arrayList.add(((MAEntitlementGuestDetails) it.next()).getGuestId());
        }
        return new Result.Success(new OrionItineraryPlanInformation(arrayList, new PlanBookedTime(((MAItinerary.MAEntitlementPlan.MALineEntitlementPlan) success2.getData()).getStartDateTime(), ((MAItinerary.MAEntitlementPlan.MALineEntitlementPlan) success2.getData()).getEndDateTime()), ((MAItinerary.MAEntitlementPlan.MALineEntitlementPlan) success2.getData()).getId()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getExperiences(String str, OrionItineraryPlanInformation orionItineraryPlanInformation, List<String> list, String str2, boolean z, Continuation<? super UiState> continuation) {
        return kotlinx.coroutines.i.g(g1.b(), new AnonymousClass2(str, orionItineraryPlanInformation, list, str2, z, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean hasNoExperiences(OrionModificationExperiences modificationExperiences) {
        return !doesExperiencesExist(modificationExperiences) || onlyClosedEntertainments(modificationExperiences);
    }

    public static /* synthetic */ void loadAvailability$default(OrionFlexModsModifyExperienceFragmentViewModel orionFlexModsModifyExperienceFragmentViewModel, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = true;
        }
        orionFlexModsModifyExperienceFragmentViewModel.loadAvailability(z, z2);
    }

    private final boolean onlyClosedEntertainments(OrionModificationExperiences modificationExperiences) {
        return modificationExperiences.getPreferredExperiences().isEmpty() && modificationExperiences.getExperiences().isEmpty() && !modificationExperiences.getClosedExperiences().isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setLoading() {
        r0<UiState> r0Var = this._composeScreenState;
        OrionFlexModsModifyExperienceScreenContent orionFlexModsModifyExperienceScreenContent = this.screenContent;
        if (orionFlexModsModifyExperienceScreenContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionFlexModsModifyExperienceScreenContent = null;
        }
        r0Var.setValue(new UiState.Loading(orionFlexModsModifyExperienceScreenContent.getLoadingExperiences()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:40:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:43:0x0108  */
    /* JADX WARN: Code duplicated, block: B:44:0x010e  */
    /* JADX WARN: Code duplicated, block: B:47:0x0118  */
    /* JADX WARN: Code duplicated, block: B:48:0x011d  */
    /* JADX WARN: Code duplicated, block: B:51:0x0129  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object trackStateModifySelectExperienceScreenLoad(OrionModificationExperiences orionModificationExperiences, Continuation<? super Unit> continuation) {
        C00941 c00941;
        Ref.ObjectRef objectRef;
        Ref.ObjectRef objectRef2;
        Ref.ObjectRef objectRef3;
        OrionModificationExperiences orionModificationExperiences2;
        Ref.ObjectRef objectRef4;
        Ref.ObjectRef objectRef5;
        Ref.ObjectRef objectRef6;
        OrionModificationExperiences orionModificationExperiences3;
        Result.Success success;
        OrionFlexModsFacilityInfo orionFlexModsFacilityInfo;
        String experienceName;
        OrionFlexModsModifyExperienceNavData orionFlexModsModifyExperienceNavData;
        OrionFlexModsModifyExperienceNavData orionFlexModsModifyExperienceNavData2;
        if (continuation instanceof C00941) {
            c00941 = (C00941) continuation;
            int i = c00941.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00941.label = i - Integer.MIN_VALUE;
            } else {
                c00941 = new C00941(continuation);
            }
        } else {
            c00941 = new C00941(continuation);
        }
        Object objInvoke = c00941.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00941.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objInvoke);
            Ref.ObjectRef objectRef7 = new Ref.ObjectRef();
            Ref.ObjectRef objectRef8 = new Ref.ObjectRef();
            Ref.ObjectRef objectRef9 = new Ref.ObjectRef();
            MAFacilityRepository mAFacilityRepository = this.facilityRepository;
            OrionFlexModsModifyExperienceNavData orionFlexModsModifyExperienceNavData3 = this.navData;
            if (orionFlexModsModifyExperienceNavData3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navData");
                orionFlexModsModifyExperienceNavData3 = null;
            }
            String dbId = orionFlexModsModifyExperienceNavData3.getFacilityInfo().getDbId();
            c00941.L$0 = orionModificationExperiences;
            c00941.L$1 = objectRef7;
            c00941.L$2 = objectRef8;
            c00941.L$3 = objectRef9;
            c00941.label = 1;
            Object objFindWithIdSuspend = mAFacilityRepository.findWithIdSuspend(dbId, c00941);
            if (objFindWithIdSuspend != coroutine_suspended) {
                objectRef = objectRef7;
                objInvoke = objFindWithIdSuspend;
                objectRef2 = objectRef8;
                objectRef3 = objectRef9;
                orionModificationExperiences2 = orionModificationExperiences;
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            objectRef3 = (Ref.ObjectRef) c00941.L$3;
            objectRef2 = (Ref.ObjectRef) c00941.L$2;
            objectRef = (Ref.ObjectRef) c00941.L$1;
            orionModificationExperiences2 = (OrionModificationExperiences) c00941.L$0;
            ResultKt.throwOnFailure(objInvoke);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef4 = (Ref.ObjectRef) c00941.L$3;
            objectRef5 = (Ref.ObjectRef) c00941.L$2;
            objectRef6 = (Ref.ObjectRef) c00941.L$1;
            OrionModificationExperiences orionModificationExperiences4 = (OrionModificationExperiences) c00941.L$0;
            ResultKt.throwOnFailure(objInvoke);
            orionModificationExperiences3 = orionModificationExperiences4;
        }
        success = (Result) objInvoke;
        if (success instanceof Result.Success) {
            objectRef5.element = (MAItinerary.MAEntitlementPlan.MALineEntitlementPlan) success.getData();
        }
        OrionFlexModsModifyExperienceAnalyticsHelper orionFlexModsModifyExperienceAnalyticsHelper = this.analyticHelper;
        orionFlexModsFacilityInfo = (OrionFlexModsFacilityInfo) objectRef6.element;
        if (orionFlexModsFacilityInfo != null) {
            experienceName = orionFlexModsFacilityInfo.getExperienceName();
        } else {
            experienceName = null;
        }
        String str = (String) objectRef4.element;
        orionFlexModsModifyExperienceNavData = this.navData;
        if (orionFlexModsModifyExperienceNavData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            orionFlexModsModifyExperienceNavData2 = null;
        } else {
            orionFlexModsModifyExperienceNavData2 = orionFlexModsModifyExperienceNavData;
        }
        MAItinerary.MAEntitlementPlan mAEntitlementPlan = (MAItinerary.MAEntitlementPlan) objectRef5.element;
        OrionFlexModsFacilityInfo orionFlexModsFacilityInfo2 = (OrionFlexModsFacilityInfo) objectRef6.element;
        orionFlexModsModifyExperienceAnalyticsHelper.trackStateModifySelectExperienceScreenLoad(experienceName, str, orionFlexModsModifyExperienceNavData2, mAEntitlementPlan, orionFlexModsFacilityInfo2 != null ? orionFlexModsFacilityInfo2.getParkName() : null, orionModificationExperiences3);
        return Unit.INSTANCE;
        Result.Success success2 = (Result) objInvoke;
        if (success2 instanceof Result.Success) {
            MAFacility mAFacility = (MAFacility) success2.getData();
            objectRef3.element = mAFacility.getOneSourceId();
            OrionFlexModsFacilityInfo map = this.flexModsFacilityInfoMapper.map(mAFacility);
            if (map != null) {
                objectRef.element = map;
            }
        }
        OrionFetchFlexPlanInformationUseCase orionFetchFlexPlanInformationUseCase = this.itineraryCachePlanInformationUseCase;
        OrionFlexModsModifyExperienceNavData orionFlexModsModifyExperienceNavData4 = this.navData;
        if (orionFlexModsModifyExperienceNavData4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            orionFlexModsModifyExperienceNavData4 = null;
        }
        String dbId2 = orionFlexModsModifyExperienceNavData4.getFacilityInfo().getDbId();
        OrionFlexModsModifyExperienceNavData orionFlexModsModifyExperienceNavData5 = this.navData;
        if (orionFlexModsModifyExperienceNavData5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            orionFlexModsModifyExperienceNavData5 = null;
        }
        String originalPlanId = orionFlexModsModifyExperienceNavData5.getOriginalPlanId();
        c00941.L$0 = orionModificationExperiences2;
        c00941.L$1 = objectRef;
        c00941.L$2 = objectRef2;
        c00941.L$3 = objectRef3;
        c00941.label = 2;
        objInvoke = orionFetchFlexPlanInformationUseCase.invoke(dbId2, originalPlanId, true, c00941);
        if (objInvoke != coroutine_suspended) {
            objectRef4 = objectRef3;
            objectRef5 = objectRef2;
            objectRef6 = objectRef;
            orionModificationExperiences3 = orionModificationExperiences2;
            success = (Result) objInvoke;
            if (success instanceof Result.Success) {
                objectRef5.element = (MAItinerary.MAEntitlementPlan.MALineEntitlementPlan) success.getData();
            }
            OrionFlexModsModifyExperienceAnalyticsHelper orionFlexModsModifyExperienceAnalyticsHelper2 = this.analyticHelper;
            orionFlexModsFacilityInfo = (OrionFlexModsFacilityInfo) objectRef6.element;
            if (orionFlexModsFacilityInfo != null) {
                experienceName = orionFlexModsFacilityInfo.getExperienceName();
            } else {
                experienceName = null;
            }
            String str2 = (String) objectRef4.element;
            orionFlexModsModifyExperienceNavData = this.navData;
            if (orionFlexModsModifyExperienceNavData == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navData");
                orionFlexModsModifyExperienceNavData2 = null;
            } else {
                orionFlexModsModifyExperienceNavData2 = orionFlexModsModifyExperienceNavData;
            }
            MAItinerary.MAEntitlementPlan mAEntitlementPlan2 = (MAItinerary.MAEntitlementPlan) objectRef5.element;
            OrionFlexModsFacilityInfo orionFlexModsFacilityInfo3 = (OrionFlexModsFacilityInfo) objectRef6.element;
            orionFlexModsModifyExperienceAnalyticsHelper2.trackStateModifySelectExperienceScreenLoad(experienceName, str2, orionFlexModsModifyExperienceNavData2, mAEntitlementPlan2, orionFlexModsFacilityInfo3 != null ? orionFlexModsFacilityInfo3.getParkName() : null, orionModificationExperiences3);
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean waitTimeReceiver$lambda$0(OrionFlexModsModifyExperienceFragmentViewModel orionFlexModsModifyExperienceFragmentViewModel, Map map) {
        Intrinsics.checkNotNullParameter(map, "it");
        return orionFlexModsModifyExperienceFragmentViewModel._composeScreenState.getValue() instanceof UiState.ExperiencesRetrieved;
    }

    @NotNull
    public final m0<UiState> getComposeScreenState() {
        return this._composeScreenState;
    }

    @NotNull
    public final zm0.h0<ModifyExperienceScreenEventStates> getScreenEvent() {
        return this.screenEvent;
    }

    @NotNull
    public final StateFlow<ModifyExperienceState> getScreenTitleEvent() {
        return this.screenTitleEvent;
    }

    @NotNull
    public final m0<Boolean> getWaitTimeReceiver() {
        return this.waitTimeReceiver;
    }

    @NotNull
    public final f2 initFlow(@NotNull OrionFlexModsModifyExperienceNavData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00921(data, null), 3, (Object) null);
    }

    public final void loadAvailability(boolean useServiceCache, boolean showFullScreenLoader) {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00931(showFullScreenLoader, this, useServiceCache, null), 3, (Object) null);
    }
}
