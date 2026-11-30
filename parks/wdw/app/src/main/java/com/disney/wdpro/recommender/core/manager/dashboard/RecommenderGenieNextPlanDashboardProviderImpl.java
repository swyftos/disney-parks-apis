package com.disney.wdpro.recommender.core.manager.dashboard;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.lifecycle.r0;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.t;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.eservices_ui.commons.domain.ResortCardManager;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.itinerary_cache.couchbase.MyPlansDashboardRepository;
import com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository;
import com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryCacheApiClient;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.recommender.cms.database.dto.model.DashboardData;
import com.disney.wdpro.recommender.cms.database.dto.model.DashboardTypeData;
import com.disney.wdpro.recommender.cms.database.dto.model.ItineraryData;
import com.disney.wdpro.recommender.cms.recommended_activities.RecommenderRAActivityContent;
import com.disney.wdpro.recommender.cms.recommended_activities.RecommenderRAContentRepository;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.core.analytics.AnalyticsUtils;
import com.disney.wdpro.recommender.core.analytics.GlobalAnalytics;
import com.disney.wdpro.recommender.core.analytics.itinerary.RecommenderRACardAnalyticsHelper;
import com.disney.wdpro.recommender.core.di.RecommenderEntryPoint;
import com.disney.wdpro.recommender.core.di.genie_day.GenieDayOrderInfoRepository;
import com.disney.wdpro.recommender.core.extensions.ThrowableExtensionsKt;
import com.disney.wdpro.recommender.core.manager.FacilityManager;
import com.disney.wdpro.recommender.core.manager.dashboard.usecase.RecommenderCanAddTSRToDashboardUseCase;
import com.disney.wdpro.recommender.core.model.UIRecommenderItem;
import com.disney.wdpro.recommender.core.repository.RecommenderGetHomeTileRepository;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import com.disney.wdpro.recommender.core.viewmodels.OldOnboardingViewModel;
import com.disney.wdpro.recommender.domain.location.RecommenderLocationRegionRepository;
import com.disney.wdpro.recommender.domain.recommended_activities.RecommenderIsRAVisibleUseCase;
import com.disney.wdpro.recommender.services.model.Conflict;
import com.disney.wdpro.recommender.services.model.ConflictBehavior;
import com.disney.wdpro.recommender.services.model.DateTimeRange;
import com.disney.wdpro.recommender.services.model.DineWalkUp;
import com.disney.wdpro.recommender.services.model.EAExperience;
import com.disney.wdpro.recommender.services.model.GetItineraryResponse;
import com.disney.wdpro.recommender.services.model.ILinkedGuest;
import com.disney.wdpro.recommender.services.model.Itinerary;
import com.disney.wdpro.recommender.services.model.ItineraryItem;
import com.disney.wdpro.recommender.services.model.ItineraryQueuePosition;
import com.disney.wdpro.recommender.services.model.ItineraryRecommendedActivityResponse;
import com.disney.wdpro.recommender.services.model.LinkedGuest;
import com.disney.wdpro.recommender.services.model.MobileOrder;
import com.disney.wdpro.recommender.services.model.NextAvailEAExperience;
import com.disney.wdpro.recommender.services.model.Note;
import com.disney.wdpro.recommender.services.model.ParkPassTicketCount;
import com.disney.wdpro.recommender.services.model.PriorityOrderConstantsGenieCards;
import com.disney.wdpro.recommender.services.model.Queue;
import com.disney.wdpro.recommender.services.model.QueueBoardingGroupType;
import com.disney.wdpro.recommender.services.model.QueueDayPhase;
import com.disney.wdpro.recommender.services.model.Resort;
import com.disney.wdpro.recommender.services.model.V1ItineraryResponse;
import com.disney.wdpro.recommender.services.model.V3Itinerary;
import com.disney.wdpro.recommender.services.model.V3ItineraryItemConflict;
import com.disney.wdpro.recommender.services.model.V3ItineraryItemConflictType;
import com.disney.wdpro.recommender.services.model.V3WhyThis;
import com.disney.wdpro.recommender.services.utils.IDateTimeUtils;
import com.disney.wdpro.recommender.ui.itinerary.factory.RecommenderTempRecommendedActivitiesStateFactory;
import com.disney.wdpro.recommender.ui.itinerary.recommended_activities.RecommenderRAUIItemFactory;
import com.disney.wdpro.recommender.ui.model.transformer.ItineraryItemAdapterTransformer;
import com.disney.wdpro.recommender.ui.model.transformer.ItineraryItemTransformer;
import com.disney.wdpro.recommender.ui.utils.PicassoUtils;
import com.disney.wdpro.service.business.DestinationCode;
import com.disney.wdpro.service.model.Profile;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000¤\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b+\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0007\u0018\u0000 ¦\u00012\u00020\u0001:\u0002¦\u0001Bë\u0001\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010#\u001a\u00020\"\u0012\u0006\u0010%\u001a\u00020$\u0012\u0006\u0010'\u001a\u00020&\u0012\u0006\u0010)\u001a\u00020(\u0012\u0006\u0010+\u001a\u00020*\u0012\u0006\u0010-\u001a\u00020,\u0012\u0006\u0010/\u001a\u00020.\u0012\u0006\u00101\u001a\u000200\u0012\u0006\u00103\u001a\u000202\u0012\u0006\u00105\u001a\u000204\u0012\u0006\u00107\u001a\u000206\u0012\u0006\u00109\u001a\u000208¢\u0006\u0004\b:\u0010;J\u000f\u0010=\u001a\u00020<H\u0002¢\u0006\u0004\b=\u0010>J\u0018\u0010A\u001a\u00020<2\u0006\u0010@\u001a\u00020?H\u0082@¢\u0006\u0004\bA\u0010BJ\u0017\u0010C\u001a\u00020<2\u0006\u0010@\u001a\u00020?H\u0002¢\u0006\u0004\bC\u0010DJ#\u0010J\u001a\u00020I2\u0006\u0010F\u001a\u00020E2\n\b\u0002\u0010H\u001a\u0004\u0018\u00010GH\u0002¢\u0006\u0004\bJ\u0010KJ'\u0010P\u001a\u00020<2\u0006\u0010M\u001a\u00020L2\u0006\u0010N\u001a\u00020I2\u0006\u0010O\u001a\u00020IH\u0002¢\u0006\u0004\bP\u0010QJ\u0018\u0010R\u001a\u00020<2\u0006\u0010@\u001a\u00020?H\u0082@¢\u0006\u0004\bR\u0010BJ\u0017\u0010V\u001a\u00020U2\u0006\u0010T\u001a\u00020SH\u0002¢\u0006\u0004\bV\u0010WJ\u0019\u0010Z\u001a\u0004\u0018\u00010Y2\u0006\u0010X\u001a\u00020UH\u0002¢\u0006\u0004\bZ\u0010[J\u001e\u0010_\u001a\b\u0012\u0004\u0012\u00020^0]2\u0006\u0010\\\u001a\u00020IH\u0082@¢\u0006\u0004\b_\u0010`J\u0019\u0010b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010a\u0018\u00010]H\u0002¢\u0006\u0004\bb\u0010cJ \u0010f\u001a\u00020<2\u0006\u0010e\u001a\u00020d2\u0006\u0010@\u001a\u00020?H\u0082@¢\u0006\u0004\bf\u0010gJ\u0017\u0010h\u001a\u00020<2\u0006\u0010@\u001a\u00020?H\u0016¢\u0006\u0004\bh\u0010DR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010iR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010jR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010kR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010lR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010mR\u0016\u0010\r\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010nR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010oR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010pR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010qR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010rR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010sR\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010tR\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010uR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010vR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010wR\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010xR\u0014\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010yR\u0014\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010zR\u0014\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010{R\u0014\u0010)\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010|R\u0014\u0010+\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010}R\u0014\u0010-\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010~R\u0014\u0010/\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010\u007fR\u0015\u00101\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b1\u0010\u0080\u0001R\u0015\u00103\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b3\u0010\u0081\u0001R\u0015\u00105\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b5\u0010\u0082\u0001R\u0015\u00107\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b7\u0010\u0083\u0001R\u0015\u00109\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b9\u0010\u0084\u0001R\u0019\u0010\u0085\u0001\u001a\u00020I8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R\u0019\u0010\u0087\u0001\u001a\u00020I8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0086\u0001R\u0019\u0010\u0088\u0001\u001a\u00020I8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0086\u0001R\u0017\u0010e\u001a\u00020d8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\be\u0010\u0089\u0001R/\u0010\u008a\u0001\u001a\u00020\u00068\u0006@\u0006X\u0087.¢\u0006\u001e\n\u0005\b\u008a\u0001\u0010k\u0012\u0005\b\u008f\u0001\u0010>\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001\"\u0006\b\u008d\u0001\u0010\u008e\u0001R#\u0010\u0092\u0001\u001a\f\u0012\u0005\u0012\u00030\u0091\u0001\u0018\u00010\u0090\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0093\u0001R#\u0010\u0095\u0001\u001a\f\u0012\u0005\u0012\u00030\u0094\u0001\u0018\u00010\u0090\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0093\u0001R\u0019\u0010\u0096\u0001\u001a\u00020I8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0086\u0001R\u0019\u0010\u0097\u0001\u001a\u00020I8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0086\u0001R\u001b\u0010\u0098\u0001\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0099\u0001R*\u0010\u009f\u0001\u001a\u00020I2\u0007\u0010\u009a\u0001\u001a\u00020I8V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b\u009b\u0001\u0010\u009c\u0001\"\u0006\b\u009d\u0001\u0010\u009e\u0001R*\u0010¢\u0001\u001a\u00020I2\u0007\u0010\u009a\u0001\u001a\u00020I8V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b \u0001\u0010\u009c\u0001\"\u0006\b¡\u0001\u0010\u009e\u0001R*\u0010¥\u0001\u001a\u00020I2\u0007\u0010\u009a\u0001\u001a\u00020I8V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b£\u0001\u0010\u009c\u0001\"\u0006\b¤\u0001\u0010\u009e\u0001¨\u0006§\u0001"}, d2 = {"Lcom/disney/wdpro/recommender/core/manager/dashboard/RecommenderGenieNextPlanDashboardProviderImpl;", "Lcom/disney/wdpro/recommender/core/manager/dashboard/RecommenderGenieNextPlanDashboardProvider;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "recommenderThemer", "Landroid/content/SharedPreferences;", "sharedPreferences", "Lcom/disney/wdpro/itinerary_cache/domain/interactor/ItineraryCacheApiClient;", "itineraryCacheApiClient", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/recommender/services/utils/IDateTimeUtils;", "dateTimeUtils", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "facilityManager", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "viewModel", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/service/business/DestinationCode;", "destinationCode", "Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;", "picassoUtils", "Lcom/disney/wdpro/eservices_ui/commons/domain/ResortCardManager;", "resortCardManager", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansDashboardRepository;", "myPlansDashboardRepository", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "profileManager", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;", "myPlansRepository", "Lcom/disney/wdpro/recommender/core/analytics/GlobalAnalytics;", "globalAnalytics", "Lcom/disney/wdpro/recommender/domain/recommended_activities/RecommenderIsRAVisibleUseCase;", "recommenderIsRAVisibleUseCase", "Lcom/disney/wdpro/recommender/ui/itinerary/recommended_activities/RecommenderRAUIItemFactory;", "recommenderRAUIRecommenderItemFactory", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderRACardAnalyticsHelper;", "recommenderRACardAnalyticsHelper", "Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;", "analyticsUtils", "Lcom/disney/wdpro/recommender/domain/location/RecommenderLocationRegionRepository;", "locationRegionRepository", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/recommender/ui/itinerary/factory/RecommenderTempRecommendedActivitiesStateFactory;", "recommenderTempRecommendedActivitiesStateFactory", "Lcom/disney/wdpro/recommender/cms/recommended_activities/RecommenderRAContentRepository;", "recommenderRAContentRepository", "Lcom/disney/wdpro/recommender/core/manager/dashboard/usecase/RecommenderCanAddTSRToDashboardUseCase;", "recommenderCanAddTSRToDashboardUseCase", "Lcom/disney/wdpro/recommender/core/repository/RecommenderGetHomeTileRepository;", "getHomeTileRepository", "Lcom/disney/wdpro/recommender/core/di/genie_day/GenieDayOrderInfoRepository;", "orderInfoRepository", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;Landroid/content/SharedPreferences;Lcom/disney/wdpro/itinerary_cache/domain/interactor/ItineraryCacheApiClient;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/recommender/services/utils/IDateTimeUtils;Lcom/disney/wdpro/commons/utils/a;Lcom/disney/wdpro/recommender/core/manager/FacilityManager;Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/service/business/DestinationCode;Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;Lcom/disney/wdpro/eservices_ui/commons/domain/ResortCardManager;Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansDashboardRepository;Lcom/disney/wdpro/profile_ui/manager/ProfileManager;Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;Lcom/disney/wdpro/recommender/core/analytics/GlobalAnalytics;Lcom/disney/wdpro/recommender/domain/recommended_activities/RecommenderIsRAVisibleUseCase;Lcom/disney/wdpro/recommender/ui/itinerary/recommended_activities/RecommenderRAUIItemFactory;Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderRACardAnalyticsHelper;Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;Lcom/disney/wdpro/recommender/domain/location/RecommenderLocationRegionRepository;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/recommender/ui/itinerary/factory/RecommenderTempRecommendedActivitiesStateFactory;Lcom/disney/wdpro/recommender/cms/recommended_activities/RecommenderRAContentRepository;Lcom/disney/wdpro/recommender/core/manager/dashboard/usecase/RecommenderCanAddTSRToDashboardUseCase;Lcom/disney/wdpro/recommender/core/repository/RecommenderGetHomeTileRepository;Lcom/disney/wdpro/recommender/core/di/genie_day/GenieDayOrderInfoRepository;)V", "", "provideDashboardInfoIfReady", "()V", "Lcom/disney/wdpro/recommender/core/manager/dashboard/RecommenderGenieNextPlanDashboardListener;", "callback", "provideDashboardInfo", "(Lcom/disney/wdpro/recommender/core/manager/dashboard/RecommenderGenieNextPlanDashboardListener;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "userNotAuthenticatedResponse", "(Lcom/disney/wdpro/recommender/core/manager/dashboard/RecommenderGenieNextPlanDashboardListener;)V", "Lcom/disney/wdpro/recommender/services/model/ItineraryItem;", "parkPassItineraryItem", "Ljava/util/Date;", "existingItineraryItemDate", "", "shouldAddIDCParkPass", "(Lcom/disney/wdpro/recommender/services/model/ItineraryItem;Ljava/util/Date;)Z", "Lcom/disney/wdpro/recommender/services/model/V1ItineraryResponse;", "response", "hasOnboarded", "hasFuturePlans", "processGetHomeTileResponse", "(Lcom/disney/wdpro/recommender/services/model/V1ItineraryResponse;ZZ)V", "notifyFailure", "", "density", "", "getDrawableFolder", "(F)Ljava/lang/String;", "dashboardType", "Lcom/disney/wdpro/recommender/cms/database/dto/model/DashboardTypeData;", "retrieveDashboardType", "(Ljava/lang/String;)Lcom/disney/wdpro/recommender/cms/database/dto/model/DashboardTypeData;", "hasTitle", "", "Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;", "getRecommendedActivitiesList", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/recommender/cms/recommended_activities/RecommenderRAActivityContent;", "getRACmsContentIfRACardsWhereReturned", "()Ljava/util/List;", "", "mockDataId", "provideMockResponse", "(ILcom/disney/wdpro/recommender/core/manager/dashboard/RecommenderGenieNextPlanDashboardListener;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRecommenderGenieNextPlanDataModel", "Landroid/content/Context;", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "Landroid/content/SharedPreferences;", "Lcom/disney/wdpro/itinerary_cache/domain/interactor/ItineraryCacheApiClient;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/recommender/services/utils/IDateTimeUtils;", "Lcom/disney/wdpro/commons/utils/a;", "Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/disney/wdpro/service/business/DestinationCode;", "Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;", "Lcom/disney/wdpro/eservices_ui/commons/domain/ResortCardManager;", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansDashboardRepository;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;", "Lcom/disney/wdpro/recommender/core/analytics/GlobalAnalytics;", "Lcom/disney/wdpro/recommender/domain/recommended_activities/RecommenderIsRAVisibleUseCase;", "Lcom/disney/wdpro/recommender/ui/itinerary/recommended_activities/RecommenderRAUIItemFactory;", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderRACardAnalyticsHelper;", "Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;", "Lcom/disney/wdpro/recommender/domain/location/RecommenderLocationRegionRepository;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/recommender/ui/itinerary/factory/RecommenderTempRecommendedActivitiesStateFactory;", "Lcom/disney/wdpro/recommender/cms/recommended_activities/RecommenderRAContentRepository;", "Lcom/disney/wdpro/recommender/core/manager/dashboard/usecase/RecommenderCanAddTSRToDashboardUseCase;", "Lcom/disney/wdpro/recommender/core/repository/RecommenderGetHomeTileRepository;", "Lcom/disney/wdpro/recommender/core/di/genie_day/GenieDayOrderInfoRepository;", "_useMockData", "Z", "_useMockTimer", "_useMockOnboardingMaxCount", "I", "sharedPreferencesV2", "getSharedPreferencesV2", "()Landroid/content/SharedPreferences;", "setSharedPreferencesV2", "(Landroid/content/SharedPreferences;)V", "getSharedPreferencesV2$annotations", "Lcom/disney/wdpro/dash/g;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/DashboardData;", "dashboardDataResult", "Lcom/disney/wdpro/dash/g;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/ItineraryData;", "itineraryDataResult", "retrievedDashboardDocuments", "retrievedItineraryDocuments", "dataModelCallback", "Lcom/disney/wdpro/recommender/core/manager/dashboard/RecommenderGenieNextPlanDashboardListener;", "value", "getUseMockData", "()Z", "setUseMockData", "(Z)V", "useMockData", "getUseMockTimer", "setUseMockTimer", "useMockTimer", "getUseMockOnboardingMaxCount", "setUseMockOnboardingMaxCount", "useMockOnboardingMaxCount", "Companion", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommenderGenieNextPlanDashboardProviderImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderGenieNextPlanDashboardProviderImpl.kt\ncom/disney/wdpro/recommender/core/manager/dashboard/RecommenderGenieNextPlanDashboardProviderImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1507:1\n1617#2,9:1508\n1869#2:1517\n1870#2:1519\n1626#2:1520\n1788#2,4:1521\n1788#2,4:1525\n774#2:1530\n865#2,2:1531\n1869#2,2:1533\n1563#2:1535\n1634#2,3:1536\n1#3:1518\n1#3:1529\n*S KotlinDebug\n*F\n+ 1 RecommenderGenieNextPlanDashboardProviderImpl.kt\ncom/disney/wdpro/recommender/core/manager/dashboard/RecommenderGenieNextPlanDashboardProviderImpl\n*L\n632#1:1508,9\n632#1:1517\n632#1:1519\n632#1:1520\n645#1:1521,4\n665#1:1525,4\n834#1:1530\n834#1:1531,2\n846#1:1533,2\n859#1:1535\n859#1:1536,3\n632#1:1518\n*E\n"})
public final class RecommenderGenieNextPlanDashboardProviderImpl implements RecommenderGenieNextPlanDashboardProvider {

    @NotNull
    private static final String DATE_2020_12_24 = "2020-12-24";

    @NotNull
    private static final String DATE_2021_03_24 = "2021-03-24";

    @NotNull
    private static final String DATE_2021_04_28 = "2021-04-28";

    @NotNull
    private static final String DATE_2021_05_24 = "2021-05-24";

    @NotNull
    private static final String DATE_2021_05_29 = "2021-05-29";

    @NotNull
    private static final String DB_BACKGROUND_GRADIENTE_START = "F0F0FF";

    @NotNull
    private static final String DB_BACKGROUND_GRADIENT_END = "D4E8FF";
    private static final boolean DB_DARK_MODE_FALSE = false;

    @NotNull
    private static final String DB_MY_FUTURE_PLAN_TITLE = "My Future Plans";

    @NotNull
    private static final String DB_MY_GENIE_DAY_SECONDARY_CTA_TITLE = "My Genie Day";

    @NotNull
    private static final String DB_ONBOARDING_BACKGROUND_GRADIENT_END = "2860DE";

    @NotNull
    private static final String DB_ONBOARDING_BACKGROUND_GRADIENT_START = "202076";

    @NotNull
    private static final String DB_ONBOARDING_BACKGROUND_IMAGE_TYPE = "imageUrl";

    @NotNull
    private static final String DB_ONBOARDING_BACKGROUND_URL = "https://cdn1.parksmedia.wdprapps.disney.com/vision-dam/digital/parks-platform/parks-standard-assets/genie/homescreen/Genie_HomeFeed_ModuleBackground_xxxhdpi.png";
    private static final boolean DB_ONBOARDING_DARK_MODE_TRUE = true;

    @NotNull
    private static final String DB_ONBOARDING_PRIMARY_CTA_DEEP_LINK = "mdx://merlin/onboarding?version=2";

    @NotNull
    private static final String DB_ONBOARDING_PRIMARY_CTA_TITLE = "Learn More";

    @NotNull
    private static final String DB_ONBOARDING_SECONDARY_CTA_DEEP_LINK = "mdx://magicaccess/mygenieday?tab=tip";

    @NotNull
    private static final String DB_ONBOARDING_SECONDARY_CTA_TITLE = "Go To Tip Board";

    @NotNull
    private static final String DB_ONBOARDING_SUB_TITLE_FUTURE_PLANS = "Come back on the first day of your trip to transform your interests into a fun, flexible adventure.";

    @NotNull
    private static final String DB_ONBOARDING_SUB_TITLE_NOT_LOGGED_IN = "Use the new Genie feature to help organize your visit, so you can wait less for the things you want to do";

    @NotNull
    private static final String DB_ONBOARDING_SUB_TITLE_NOT_ONBOARDING = "Share what you'd like to do and Genie will craft a fun, flexible day.";

    @NotNull
    private static final String DB_ONBOARDING_TITLE_FUTURE_PLANS = "Unleash Genie During Your Visit";

    @NotNull
    private static final String DB_ONBOARDING_TITLE_NOT_LOGGED_IN = "Craft Your Day the Easy Way";

    @NotNull
    private static final String DB_ONBOARDING_TITLE_NOT_ONBOARDING = "Optimize Your Visit with Genie";

    @NotNull
    private static final String DB_SECONDARY_CTA_DEEP_LINK = "wdw://parkhours";

    @NotNull
    private static final String DB_TODAY_PLAN_TITLE = "Today's Plans";

    @NotNull
    private static final String DB_VIEW_ALL_CTA_TITLE = "View All";

    @NotNull
    private static final String LETTER_T = "T";

    @NotNull
    private static final String MOCK_EXPERIENCE_ID_ATTRACTION_1 = "80010190;entityType=Attraction";

    @NotNull
    private static final String MOCK_EXPERIENCE_ID_ATTRACTION_2 = "16767263;entityType=Attraction";

    @NotNull
    private static final String MOCK_EXPERIENCE_ID_ATTRACTION_3 = "80010176;entityType=Attraction";

    @NotNull
    private static final String MOCK_EXPERIENCE_ID_ATTRACTION_4 = "19263736;entityType=Attraction";

    @NotNull
    private static final String MOCK_EXPERIENCE_ID_ATTRACTION_5 = "80010110;entityType=Attraction";

    @NotNull
    private static final String MOCK_EXPERIENCE_ID_ENTERTAINMENT = "18498503;entityType=Entertainment";

    @NotNull
    private static final String MOCK_EXPERIENCE_ID_ENTERTAINMENT_2 = "80010848;entityType=Entertainment";

    @NotNull
    private static final String MOCK_EXPERIENCE_ID_ITEM_2 = "80007944;entityType=theme-park";

    @NotNull
    private static final String MOCK_EXPERIENCE_ID_MERCHANDISE_FACILITY_1 = "210507;entityType=MerchandiseFacility";

    @NotNull
    private static final String MOCK_EXPERIENCE_ID_RESTAURANT_1 = "18436515;entityType=restaurant";

    @NotNull
    private static final String MOCK_EXPERIENCE_ID_RESTAURANT_2 = "90002426;entityType=restaurant";

    @NotNull
    private static final String MOCK_EXPERIENCE_ID_RESTAURANT_3 = "16660079;entityType=restaurant";
    private static final boolean MOCK_IS_ACCEPTING_JOINS_TRUE = true;
    private static final boolean MOCK_IS_EXISTING_PLAN_FALSE = false;
    private static final boolean MOCK_IS_EXISTING_PLAN_TRUE = true;
    private static final boolean MOCK_IS_PARK_ELIGIBLE_FALSE = false;

    @NotNull
    private static final String MOCK_ITINERARY_ID_00001 = "00001";

    @NotNull
    private static final String MOCK_ITINERARY_ID_00003 = "00003";

    @NotNull
    private static final String MOCK_ITINERARY_ID_ITEM_1 = "mockItem1";

    @NotNull
    private static final String MOCK_ITINERARY_ID_ITEM_2 = "mockItem2";

    @NotNull
    private static final String MOCK_ITINERARY_ID_ITEM_3 = "mockItem3";
    private static final float MOCK_PRICE_PERSON_5F = 5.0f;

    @NotNull
    private static final String MOCK_PRODUCT_ID = "mockProductId1";
    private static final int MOCK_QUEUE_CURRENT_ARRIVING_GROUP_END = 15;
    private static final int MOCK_QUEUE_CURRENT_ARRIVING_GROUP_START = 12;

    @NotNull
    private static final String MOCK_QUEUE_ID = "123";

    @NotNull
    private static final String MOCK_QUEUE_NAME = "Under the Sea ~ Journey of The Little Mermaid";
    private static final int MOCK_QUEUE_POSITION_990 = 990;

    @NotNull
    private static final String MOCK_QUEUE_POSITION_ID_HASH = "positionID1";
    private static final int MOCK_QUEUE_POSITION_PROGRESS = 42;
    private static final int MOCK_WAIT_TIME_40 = 40;
    private static final int MOCK_WAIT_TIME_60 = 60;

    @NotNull
    private static final String TIME_10_00_AM = "10:00 AM";

    @NotNull
    private static final String TIME_10_30_AM = "10:30 AM";

    @NotNull
    private static final String TIME_11_15_AM = "11:15 AM";

    @NotNull
    private static final String TIME_11_45_AM = "11:45 AM";

    @NotNull
    private static final String TIME_12_00_PM = "12:00 PM";

    @NotNull
    private static final String TIME_1_00_AM = "1:00 AM";

    @NotNull
    private static final String TIME_22_00_00 = "22:00:00";

    @NotNull
    private static final String TIME_3_00_PM = "3:00 PM";

    @NotNull
    private static final String TIME_4_25_PM = "4:25 PM";

    @NotNull
    private static final String TIME_5_00_PM = "5:00 PM";

    @NotNull
    private static final String TIME_7_00_PM = "7:00 PM";

    @NotNull
    private static final String TIME_7_15_PM = "7:15 PM";

    @NotNull
    private static final String TIME_9_15_AM = "9:15 AM";

    @NotNull
    private static final String TIME_9_45_AM = "9:45 AM";
    public static final long UPDATE_DELAY = 5000;
    private boolean _useMockData;
    private boolean _useMockOnboardingMaxCount;
    private boolean _useMockTimer;

    @NotNull
    private final AnalyticsUtils analyticsUtils;

    @NotNull
    private final com.disney.wdpro.commons.utils.a appVersionUtils;

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final Context context;

    @NotNull
    private final o crashHelper;

    @Nullable
    private com.disney.wdpro.dash.g<DashboardData> dashboardDataResult;

    @Nullable
    private RecommenderGenieNextPlanDashboardListener dataModelCallback;

    @NotNull
    private IDateTimeUtils dateTimeUtils;

    @NotNull
    private final DestinationCode destinationCode;

    @NotNull
    private final FacilityManager facilityManager;

    @NotNull
    private final RecommenderGetHomeTileRepository getHomeTileRepository;

    @NotNull
    private final GlobalAnalytics globalAnalytics;

    @NotNull
    private final ItineraryCacheApiClient itineraryCacheApiClient;

    @Nullable
    private com.disney.wdpro.dash.g<ItineraryData> itineraryDataResult;

    @NotNull
    private final RecommenderLocationRegionRepository locationRegionRepository;
    private int mockDataId;

    @NotNull
    private final MyPlansDashboardRepository myPlansDashboardRepository;

    @NotNull
    private final MyPlansRepository myPlansRepository;

    @NotNull
    private final GenieDayOrderInfoRepository orderInfoRepository;

    @NotNull
    private final PicassoUtils picassoUtils;

    @NotNull
    private final ProfileManager profileManager;

    @NotNull
    private final RecommenderCanAddTSRToDashboardUseCase recommenderCanAddTSRToDashboardUseCase;

    @NotNull
    private final RecommenderIsRAVisibleUseCase recommenderIsRAVisibleUseCase;

    @NotNull
    private final RecommenderRACardAnalyticsHelper recommenderRACardAnalyticsHelper;

    @NotNull
    private final RecommenderRAContentRepository recommenderRAContentRepository;

    @NotNull
    private final RecommenderRAUIItemFactory recommenderRAUIRecommenderItemFactory;

    @NotNull
    private final RecommenderTempRecommendedActivitiesStateFactory recommenderTempRecommendedActivitiesStateFactory;

    @NotNull
    private final RecommenderThemer recommenderThemer;

    @NotNull
    private final ResortCardManager resortCardManager;
    private boolean retrievedDashboardDocuments;
    private boolean retrievedItineraryDocuments;

    @NotNull
    private final SharedPreferences sharedPreferences;

    @Inject
    public SharedPreferences sharedPreferencesV2;

    @NotNull
    private final x time;

    @NotNull
    private final OldOnboardingViewModel viewModel;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieNextPlanDashboardProviderImpl$getRecommendedActivitiesList$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieNextPlanDashboardProviderImpl", f = "RecommenderGenieNextPlanDashboardProviderImpl.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {803, 836}, m = "getRecommendedActivitiesList", n = {"itineraryDate", "vqTypeEnum", "parkId", "selectedParkName", RecommenderThemerConstants.PARTY_MAKEUP, "raCardTrackingContent", "hasTitle", "itineraryDate", "vqTypeEnum", "parkId", "selectedParkName", RecommenderThemerConstants.PARTY_MAKEUP, "raCardTrackingContent", "recommendedActivities", "$this$filter$iv", "$this$filterTo$iv$iv", "destination$iv$iv", "element$iv$iv", "rAItem", RecommenderThemerConstants.TYPE, "hasTitle", "$i$f$filter", "$i$f$filterTo", "$i$a$-filter-RecommenderGenieNextPlanDashboardProviderImpl$getRecommendedActivitiesList$2", "$i$a$-let-RecommenderGenieNextPlanDashboardProviderImpl$getRecommendedActivitiesList$2$canShowRACard$1"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$11", "L$12", "L$13", "Z$0", "I$0", "I$1", "I$2", "I$3"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$12;
        Object L$13;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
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
            return RecommenderGenieNextPlanDashboardProviderImpl.this.getRecommendedActivitiesList(false, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieNextPlanDashboardProviderImpl$notifyFailure$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieNextPlanDashboardProviderImpl$notifyFailure$2", f = "RecommenderGenieNextPlanDashboardProviderImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ RecommenderGenieNextPlanDashboardListener $callback;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(RecommenderGenieNextPlanDashboardListener recommenderGenieNextPlanDashboardListener, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$callback = recommenderGenieNextPlanDashboardListener;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$callback, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            t<RecommenderGenieNextPlanDataRefreshResult> tVar = new t<RecommenderGenieNextPlanDataRefreshResult>() { // from class: com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieNextPlanDashboardProviderImpl$notifyFailure$2$response$1
            };
            tVar.setResult(false);
            this.$callback.onChange(tVar);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieNextPlanDashboardProviderImpl$provideDashboardInfo$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieNextPlanDashboardProviderImpl$provideDashboardInfo$2", f = "RecommenderGenieNextPlanDashboardProviderImpl.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6}, l = {228, 233, 301, 308, 479, 523, 547}, m = "invokeSuspend", n = {"$this$coroutineScope", "minAppVersion", "hasMinAppVersion", "$this$coroutineScope", "minAppVersion", "hasMinAppVersion", "$this$coroutineScope", "minAppVersion", "nextPlanItineraryItems", "hasFuturePlans", "filterPlansDate", "guestLocatorGroups", "params", "itineraryCacheItems", "earliestIDCDate", "dateOutputFormatter", "getHomeTileDate", "hasMinAppVersion", "hasOnboarded", "showRACard", "$this$coroutineScope", "minAppVersion", "nextPlanItineraryItems", "hasFuturePlans", "filterPlansDate", "guestLocatorGroups", "params", "itineraryCacheItems", "earliestIDCDate", "dateOutputFormatter", "getHomeTileDate", "regionIds", "hasMinAppVersion", "hasOnboarded", "showRACard", "$this$coroutineScope", "minAppVersion", "nextPlanItineraryItems", "hasFuturePlans", "filterPlansDate", "guestLocatorGroups", "params", "itineraryCacheItems", "earliestIDCDate", "dateOutputFormatter", "getHomeTileDate", "regionIds", "guestAffiliations", "response", "hasPlanForToday", "filteredItineraryCacheItems", "convertedItineraryCacheEntities", "dineItemsFromItineraryCache", "itineraryItemsIDs", "hasMinAppVersion", "hasOnboarded", "showRACard", "$this$coroutineScope", "minAppVersion", "nextPlanItineraryItems", "hasFuturePlans", "filterPlansDate", "dashboardTypeData", "refreshResponse", "hasMinAppVersion", "hasOnboarded", "showRACard", "hasTitle", "$this$coroutineScope", "minAppVersion", "nextPlanItineraryItems", "hasFuturePlans", "filterPlansDate", "dashboardTypeData", "refreshResponse", "recommendedActivities", "drawableFolder", "hasMinAppVersion", "hasOnboarded", "showRACard", "hasTitle"}, s = {"L$0", "L$1", "I$0", "L$0", "L$1", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "L$18", "I$0", "Z$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "I$0", "I$1", "I$2", "I$3"}, v = 1)
    @SourceDebugExtension({"SMAP\nRecommenderGenieNextPlanDashboardProviderImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderGenieNextPlanDashboardProviderImpl.kt\ncom/disney/wdpro/recommender/core/manager/dashboard/RecommenderGenieNextPlanDashboardProviderImpl$provideDashboardInfo$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1507:1\n774#2:1508\n865#2:1509\n1761#2,3:1510\n866#2:1513\n827#2:1514\n855#2,2:1515\n2423#2,14:1517\n774#2:1531\n865#2,2:1532\n827#2:1534\n855#2,2:1535\n1056#2:1537\n774#2:1538\n865#2,2:1539\n827#2:1541\n855#2,2:1542\n774#2:1544\n865#2,2:1545\n1869#2:1547\n295#2,2:1548\n295#2,2:1550\n1870#2:1552\n1761#2,3:1553\n1869#2:1556\n1870#2:1558\n1563#2:1559\n1634#2,3:1560\n1869#2,2:1563\n1788#2,4:1565\n1#3:1557\n*S KotlinDebug\n*F\n+ 1 RecommenderGenieNextPlanDashboardProviderImpl.kt\ncom/disney/wdpro/recommender/core/manager/dashboard/RecommenderGenieNextPlanDashboardProviderImpl$provideDashboardInfo$2\n*L\n282#1:1508\n282#1:1509\n282#1:1510,3\n282#1:1513\n285#1:1514\n285#1:1515,2\n287#1:1517,14\n356#1:1531\n356#1:1532,2\n368#1:1534\n368#1:1535,2\n369#1:1537\n374#1:1538\n374#1:1539,2\n389#1:1541\n389#1:1542,2\n411#1:1544\n411#1:1545,2\n414#1:1547\n416#1:1548,2\n424#1:1550,2\n414#1:1552\n440#1:1553,3\n441#1:1556\n441#1:1558\n452#1:1559\n452#1:1560,3\n453#1:1563,2\n521#1:1565,4\n*E\n"})
    static final class C00082 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ RecommenderGenieNextPlanDashboardListener $callback;
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$12;
        Object L$13;
        Object L$14;
        Object L$15;
        Object L$16;
        Object L$17;
        Object L$18;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        boolean Z$0;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieNextPlanDashboardProviderImpl$provideDashboardInfo$2$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieNextPlanDashboardProviderImpl$provideDashboardInfo$2$1", f = "RecommenderGenieNextPlanDashboardProviderImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ RecommenderGenieNextPlanDashboardProviderImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(RecommenderGenieNextPlanDashboardProviderImpl recommenderGenieNextPlanDashboardProviderImpl, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = recommenderGenieNextPlanDashboardProviderImpl;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.viewModel.onNewUser();
                this.this$0.viewModel.clearLocalPreferences(true);
                this.this$0.sharedPreferences.edit().putString(RecommenderConstants.LAST_USER_ID, this.this$0.authenticationManager.getUserSwid()).apply();
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieNextPlanDashboardProviderImpl$provideDashboardInfo$2$13, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieNextPlanDashboardProviderImpl$provideDashboardInfo$2$13", f = "RecommenderGenieNextPlanDashboardProviderImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        @SourceDebugExtension({"SMAP\nRecommenderGenieNextPlanDashboardProviderImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderGenieNextPlanDashboardProviderImpl.kt\ncom/disney/wdpro/recommender/core/manager/dashboard/RecommenderGenieNextPlanDashboardProviderImpl$provideDashboardInfo$2$13\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,1507:1\n827#2:1508\n855#2:1509\n856#2:1512\n12767#3,2:1510\n*S KotlinDebug\n*F\n+ 1 RecommenderGenieNextPlanDashboardProviderImpl.kt\ncom/disney/wdpro/recommender/core/manager/dashboard/RecommenderGenieNextPlanDashboardProviderImpl$provideDashboardInfo$2$13\n*L\n481#1:1508\n481#1:1509\n481#1:1512\n490#1:1510,2\n*E\n"})
        static final class AnonymousClass13 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ Ref.ObjectRef<List<ItineraryItem>> $nextPlanItineraryItems;
            int label;
            final /* synthetic */ RecommenderGenieNextPlanDashboardProviderImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass13(RecommenderGenieNextPlanDashboardProviderImpl recommenderGenieNextPlanDashboardProviderImpl, Ref.ObjectRef<List<ItineraryItem>> objectRef, Continuation<? super AnonymousClass13> continuation) {
                super(2, continuation);
                this.this$0 = recommenderGenieNextPlanDashboardProviderImpl;
                this.$nextPlanItineraryItems = objectRef;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass13(this.this$0, this.$nextPlanItineraryItems, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                String[] guestIds;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Profile aggregatedProfile = this.this$0.profileManager.getAggregatedProfile();
                Ref.ObjectRef<List<ItineraryItem>> objectRef = this.$nextPlanItineraryItems;
                Iterable iterable = (Iterable) objectRef.element;
                RecommenderGenieNextPlanDashboardProviderImpl recommenderGenieNextPlanDashboardProviderImpl = this.this$0;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : iterable) {
                    ItineraryItem itineraryItem = (ItineraryItem) obj2;
                    IDateTimeUtils iDateTimeUtils = recommenderGenieNextPlanDashboardProviderImpl.dateTimeUtils;
                    DateTimeRange arrivalTimeRange = itineraryItem.getArrivalTimeRange();
                    if (arrivalTimeRange == null && (arrivalTimeRange = itineraryItem.getExperienceTimeRange()) == null) {
                        arrivalTimeRange = itineraryItem.getValidDateRange();
                    }
                    if (!iDateTimeUtils.isExpired(arrivalTimeRange, recommenderGenieNextPlanDashboardProviderImpl.crashHelper) || itineraryItem.getItemType() == ItineraryItem.ItemType.PP) {
                        if (recommenderGenieNextPlanDashboardProviderImpl.destinationCode == DestinationCode.WDW && itineraryItem.getItemType() == ItineraryItem.ItemType.PP && (guestIds = itineraryItem.getGuestIds()) != null) {
                            for (String str : guestIds) {
                                if (!Intrinsics.areEqual(str, aggregatedProfile != null ? aggregatedProfile.getXid() : null)) {
                                }
                            }
                        }
                        arrayList.add(obj2);
                        break;
                    }
                }
                objectRef.element = CollectionsKt.toMutableList(arrayList);
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieNextPlanDashboardProviderImpl$provideDashboardInfo$2$15, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieNextPlanDashboardProviderImpl$provideDashboardInfo$2$15", f = "RecommenderGenieNextPlanDashboardProviderImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class AnonymousClass15 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ RecommenderGenieNextPlanDashboardListener $callback;
            final /* synthetic */ RecommenderGenieNextPlanDashboardProviderImpl$provideDashboardInfo$2$refreshResponse$1 $refreshResponse;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass15(RecommenderGenieNextPlanDashboardProviderImpl$provideDashboardInfo$2$refreshResponse$1 recommenderGenieNextPlanDashboardProviderImpl$provideDashboardInfo$2$refreshResponse$1, RecommenderGenieNextPlanDashboardListener recommenderGenieNextPlanDashboardListener, Continuation<? super AnonymousClass15> continuation) {
                super(2, continuation);
                this.$refreshResponse = recommenderGenieNextPlanDashboardProviderImpl$provideDashboardInfo$2$refreshResponse$1;
                this.$callback = recommenderGenieNextPlanDashboardListener;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass15(this.$refreshResponse, this.$callback, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                setResult(true);
                this.$callback.onChange(this.$refreshResponse);
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00082(RecommenderGenieNextPlanDashboardListener recommenderGenieNextPlanDashboardListener, Continuation<? super C00082> continuation) {
            super(2, continuation);
            this.$callback = recommenderGenieNextPlanDashboardListener;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invokeSuspend$lambda$13(ItineraryItem itineraryItem) {
            return itineraryItem.getItemType() == ItineraryItem.ItemType.PP;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C00082 c00082 = RecommenderGenieNextPlanDashboardProviderImpl.this.new C00082(this.$callback, continuation);
            c00082.L$0 = obj;
            return c00082;
        }

        /* JADX WARN: Code duplicated, block: B:105:0x03aa  */
        /* JADX WARN: Code duplicated, block: B:106:0x03ac A[Catch: Exception -> 0x0a5e, TryCatch #5 {Exception -> 0x0a5e, blocks: (B:86:0x0353, B:87:0x035d, B:90:0x0364, B:96:0x0372, B:97:0x037f, B:103:0x03a0, B:115:0x03d7, B:121:0x03f0, B:120:0x03e2, B:106:0x03ac, B:109:0x03b7, B:110:0x03be, B:113:0x03d1), top: B:427:0x0353 }] */
        /* JADX WARN: Code duplicated, block: B:108:0x03b6  */
        /* JADX WARN: Code duplicated, block: B:109:0x03b7 A[Catch: Exception -> 0x0a5e, TryCatch #5 {Exception -> 0x0a5e, blocks: (B:86:0x0353, B:87:0x035d, B:90:0x0364, B:96:0x0372, B:97:0x037f, B:103:0x03a0, B:115:0x03d7, B:121:0x03f0, B:120:0x03e2, B:106:0x03ac, B:109:0x03b7, B:110:0x03be, B:113:0x03d1), top: B:427:0x0353 }] */
        /* JADX WARN: Code duplicated, block: B:112:0x03cf  */
        /* JADX WARN: Code duplicated, block: B:117:0x03db A[Catch: Exception -> 0x036d, TRY_ENTER, TRY_LEAVE, TryCatch #0 {Exception -> 0x036d, blocks: (B:92:0x0368, B:99:0x0385, B:101:0x039c, B:117:0x03db), top: B:417:0x0368 }] */
        /* JADX WARN: Code duplicated, block: B:120:0x03e2 A[Catch: Exception -> 0x0a5e, TRY_ENTER, TryCatch #5 {Exception -> 0x0a5e, blocks: (B:86:0x0353, B:87:0x035d, B:90:0x0364, B:96:0x0372, B:97:0x037f, B:103:0x03a0, B:115:0x03d7, B:121:0x03f0, B:120:0x03e2, B:106:0x03ac, B:109:0x03b7, B:110:0x03be, B:113:0x03d1), top: B:427:0x0353 }] */
        /* JADX WARN: Code duplicated, block: B:124:0x0472  */
        /* JADX WARN: Code duplicated, block: B:130:0x04ca  */
        /* JADX WARN: Code duplicated, block: B:145:0x052c  */
        /* JADX WARN: Code duplicated, block: B:151:0x0540 A[Catch: Exception -> 0x054b, TRY_LEAVE, TryCatch #14 {Exception -> 0x054b, blocks: (B:149:0x053a, B:151:0x0540, B:160:0x0555, B:162:0x055b), top: B:444:0x053a }] */
        /* JADX WARN: Code duplicated, block: B:155:0x0549  */
        /* JADX WARN: Code duplicated, block: B:160:0x0555 A[Catch: Exception -> 0x054b, TRY_ENTER, TryCatch #14 {Exception -> 0x054b, blocks: (B:149:0x053a, B:151:0x0540, B:160:0x0555, B:162:0x055b), top: B:444:0x053a }] */
        /* JADX WARN: Code duplicated, block: B:164:0x0563 A[Catch: Exception -> 0x0a36, TRY_ENTER, TryCatch #3 {Exception -> 0x0a36, blocks: (B:147:0x0534, B:158:0x054d, B:165:0x0568, B:164:0x0563), top: B:423:0x0534 }] */
        /* JADX WARN: Code duplicated, block: B:169:0x0574 A[Catch: Exception -> 0x05a5, TryCatch #9 {Exception -> 0x05a5, blocks: (B:167:0x056e, B:169:0x0574, B:171:0x057a), top: B:435:0x056e }] */
        /* JADX WARN: Code duplicated, block: B:179:0x05aa  */
        /* JADX WARN: Code duplicated, block: B:182:0x05b2 A[Catch: Exception -> 0x05a0, TRY_ENTER, TRY_LEAVE, TryCatch #4 {Exception -> 0x05a0, blocks: (B:173:0x058e, B:182:0x05b2, B:186:0x05cf, B:188:0x05d5, B:194:0x05e3), top: B:425:0x058e }] */
        /* JADX WARN: Code duplicated, block: B:184:0x05c9 A[Catch: Exception -> 0x0a2d, TRY_ENTER, TRY_LEAVE, TryCatch #1 {Exception -> 0x0a2d, blocks: (B:180:0x05ae, B:184:0x05c9, B:192:0x05dd), top: B:419:0x05ae }] */
        /* JADX WARN: Code duplicated, block: B:186:0x05cf A[Catch: Exception -> 0x05a0, TRY_ENTER, TryCatch #4 {Exception -> 0x05a0, blocks: (B:173:0x058e, B:182:0x05b2, B:186:0x05cf, B:188:0x05d5, B:194:0x05e3), top: B:425:0x058e }] */
        /* JADX WARN: Code duplicated, block: B:192:0x05dd A[Catch: Exception -> 0x0a2d, TRY_ENTER, TRY_LEAVE, TryCatch #1 {Exception -> 0x0a2d, blocks: (B:180:0x05ae, B:184:0x05c9, B:192:0x05dd), top: B:419:0x05ae }] */
        /* JADX WARN: Code duplicated, block: B:198:0x05ec  */
        /* JADX WARN: Code duplicated, block: B:207:0x0611 A[Catch: Exception -> 0x0654, TryCatch #20 {Exception -> 0x0654, blocks: (B:199:0x05ed, B:205:0x0604, B:207:0x0611, B:208:0x0620, B:210:0x0626), top: B:456:0x05ed }] */
        /* JADX WARN: Code duplicated, block: B:210:0x0626 A[Catch: Exception -> 0x0654, TRY_LEAVE, TryCatch #20 {Exception -> 0x0654, blocks: (B:199:0x05ed, B:205:0x0604, B:207:0x0611, B:208:0x0620, B:210:0x0626), top: B:456:0x05ed }] */
        /* JADX WARN: Code duplicated, block: B:214:0x0642 A[Catch: Exception -> 0x064c, TryCatch #12 {Exception -> 0x064c, blocks: (B:212:0x0638, B:214:0x0642, B:221:0x0658, B:223:0x0665, B:224:0x0677, B:226:0x067d, B:228:0x0688, B:230:0x068c, B:233:0x0691, B:234:0x0695, B:235:0x06ad, B:237:0x06b3, B:239:0x071a, B:241:0x0726, B:242:0x0733, B:244:0x0739, B:246:0x0744, B:247:0x0748, B:249:0x0790, B:251:0x079a, B:255:0x07a1, B:257:0x07aa, B:258:0x07be, B:260:0x07c4, B:262:0x07d3, B:263:0x07d7, B:264:0x07e1, B:266:0x07e7, B:268:0x07f5, B:269:0x07f9, B:271:0x07ff, B:276:0x0824, B:278:0x0828, B:280:0x0836, B:282:0x083e, B:284:0x0846, B:285:0x084e, B:287:0x0854, B:291:0x086b, B:293:0x086f, B:295:0x088c, B:297:0x089a, B:298:0x08a6, B:300:0x08ae, B:309:0x08d1, B:310:0x08db, B:312:0x08e1, B:314:0x08ef, B:316:0x08ff, B:318:0x090d, B:320:0x0913, B:321:0x091b, B:322:0x092e, B:324:0x0934, B:325:0x0942, B:326:0x094c, B:328:0x0952, B:330:0x0960, B:332:0x0964, B:334:0x096c, B:337:0x0975, B:339:0x097f, B:340:0x0987, B:342:0x0995, B:343:0x099d, B:303:0x08b8, B:304:0x08bc, B:306:0x08c2), top: B:441:0x0638 }] */
        /* JADX WARN: Code duplicated, block: B:222:0x0661  */
        /* JADX WARN: Code duplicated, block: B:226:0x067d A[Catch: Exception -> 0x064c, TryCatch #12 {Exception -> 0x064c, blocks: (B:212:0x0638, B:214:0x0642, B:221:0x0658, B:223:0x0665, B:224:0x0677, B:226:0x067d, B:228:0x0688, B:230:0x068c, B:233:0x0691, B:234:0x0695, B:235:0x06ad, B:237:0x06b3, B:239:0x071a, B:241:0x0726, B:242:0x0733, B:244:0x0739, B:246:0x0744, B:247:0x0748, B:249:0x0790, B:251:0x079a, B:255:0x07a1, B:257:0x07aa, B:258:0x07be, B:260:0x07c4, B:262:0x07d3, B:263:0x07d7, B:264:0x07e1, B:266:0x07e7, B:268:0x07f5, B:269:0x07f9, B:271:0x07ff, B:276:0x0824, B:278:0x0828, B:280:0x0836, B:282:0x083e, B:284:0x0846, B:285:0x084e, B:287:0x0854, B:291:0x086b, B:293:0x086f, B:295:0x088c, B:297:0x089a, B:298:0x08a6, B:300:0x08ae, B:309:0x08d1, B:310:0x08db, B:312:0x08e1, B:314:0x08ef, B:316:0x08ff, B:318:0x090d, B:320:0x0913, B:321:0x091b, B:322:0x092e, B:324:0x0934, B:325:0x0942, B:326:0x094c, B:328:0x0952, B:330:0x0960, B:332:0x0964, B:334:0x096c, B:337:0x0975, B:339:0x097f, B:340:0x0987, B:342:0x0995, B:343:0x099d, B:303:0x08b8, B:304:0x08bc, B:306:0x08c2), top: B:441:0x0638 }] */
        /* JADX WARN: Code duplicated, block: B:237:0x06b3 A[Catch: Exception -> 0x064c, TryCatch #12 {Exception -> 0x064c, blocks: (B:212:0x0638, B:214:0x0642, B:221:0x0658, B:223:0x0665, B:224:0x0677, B:226:0x067d, B:228:0x0688, B:230:0x068c, B:233:0x0691, B:234:0x0695, B:235:0x06ad, B:237:0x06b3, B:239:0x071a, B:241:0x0726, B:242:0x0733, B:244:0x0739, B:246:0x0744, B:247:0x0748, B:249:0x0790, B:251:0x079a, B:255:0x07a1, B:257:0x07aa, B:258:0x07be, B:260:0x07c4, B:262:0x07d3, B:263:0x07d7, B:264:0x07e1, B:266:0x07e7, B:268:0x07f5, B:269:0x07f9, B:271:0x07ff, B:276:0x0824, B:278:0x0828, B:280:0x0836, B:282:0x083e, B:284:0x0846, B:285:0x084e, B:287:0x0854, B:291:0x086b, B:293:0x086f, B:295:0x088c, B:297:0x089a, B:298:0x08a6, B:300:0x08ae, B:309:0x08d1, B:310:0x08db, B:312:0x08e1, B:314:0x08ef, B:316:0x08ff, B:318:0x090d, B:320:0x0913, B:321:0x091b, B:322:0x092e, B:324:0x0934, B:325:0x0942, B:326:0x094c, B:328:0x0952, B:330:0x0960, B:332:0x0964, B:334:0x096c, B:337:0x0975, B:339:0x097f, B:340:0x0987, B:342:0x0995, B:343:0x099d, B:303:0x08b8, B:304:0x08bc, B:306:0x08c2), top: B:441:0x0638 }] */
        /* JADX WARN: Code duplicated, block: B:239:0x071a A[Catch: Exception -> 0x064c, TryCatch #12 {Exception -> 0x064c, blocks: (B:212:0x0638, B:214:0x0642, B:221:0x0658, B:223:0x0665, B:224:0x0677, B:226:0x067d, B:228:0x0688, B:230:0x068c, B:233:0x0691, B:234:0x0695, B:235:0x06ad, B:237:0x06b3, B:239:0x071a, B:241:0x0726, B:242:0x0733, B:244:0x0739, B:246:0x0744, B:247:0x0748, B:249:0x0790, B:251:0x079a, B:255:0x07a1, B:257:0x07aa, B:258:0x07be, B:260:0x07c4, B:262:0x07d3, B:263:0x07d7, B:264:0x07e1, B:266:0x07e7, B:268:0x07f5, B:269:0x07f9, B:271:0x07ff, B:276:0x0824, B:278:0x0828, B:280:0x0836, B:282:0x083e, B:284:0x0846, B:285:0x084e, B:287:0x0854, B:291:0x086b, B:293:0x086f, B:295:0x088c, B:297:0x089a, B:298:0x08a6, B:300:0x08ae, B:309:0x08d1, B:310:0x08db, B:312:0x08e1, B:314:0x08ef, B:316:0x08ff, B:318:0x090d, B:320:0x0913, B:321:0x091b, B:322:0x092e, B:324:0x0934, B:325:0x0942, B:326:0x094c, B:328:0x0952, B:330:0x0960, B:332:0x0964, B:334:0x096c, B:337:0x0975, B:339:0x097f, B:340:0x0987, B:342:0x0995, B:343:0x099d, B:303:0x08b8, B:304:0x08bc, B:306:0x08c2), top: B:441:0x0638 }] */
        /* JADX WARN: Code duplicated, block: B:244:0x0739 A[Catch: Exception -> 0x064c, TryCatch #12 {Exception -> 0x064c, blocks: (B:212:0x0638, B:214:0x0642, B:221:0x0658, B:223:0x0665, B:224:0x0677, B:226:0x067d, B:228:0x0688, B:230:0x068c, B:233:0x0691, B:234:0x0695, B:235:0x06ad, B:237:0x06b3, B:239:0x071a, B:241:0x0726, B:242:0x0733, B:244:0x0739, B:246:0x0744, B:247:0x0748, B:249:0x0790, B:251:0x079a, B:255:0x07a1, B:257:0x07aa, B:258:0x07be, B:260:0x07c4, B:262:0x07d3, B:263:0x07d7, B:264:0x07e1, B:266:0x07e7, B:268:0x07f5, B:269:0x07f9, B:271:0x07ff, B:276:0x0824, B:278:0x0828, B:280:0x0836, B:282:0x083e, B:284:0x0846, B:285:0x084e, B:287:0x0854, B:291:0x086b, B:293:0x086f, B:295:0x088c, B:297:0x089a, B:298:0x08a6, B:300:0x08ae, B:309:0x08d1, B:310:0x08db, B:312:0x08e1, B:314:0x08ef, B:316:0x08ff, B:318:0x090d, B:320:0x0913, B:321:0x091b, B:322:0x092e, B:324:0x0934, B:325:0x0942, B:326:0x094c, B:328:0x0952, B:330:0x0960, B:332:0x0964, B:334:0x096c, B:337:0x0975, B:339:0x097f, B:340:0x0987, B:342:0x0995, B:343:0x099d, B:303:0x08b8, B:304:0x08bc, B:306:0x08c2), top: B:441:0x0638 }] */
        /* JADX WARN: Code duplicated, block: B:249:0x0790 A[Catch: Exception -> 0x064c, TryCatch #12 {Exception -> 0x064c, blocks: (B:212:0x0638, B:214:0x0642, B:221:0x0658, B:223:0x0665, B:224:0x0677, B:226:0x067d, B:228:0x0688, B:230:0x068c, B:233:0x0691, B:234:0x0695, B:235:0x06ad, B:237:0x06b3, B:239:0x071a, B:241:0x0726, B:242:0x0733, B:244:0x0739, B:246:0x0744, B:247:0x0748, B:249:0x0790, B:251:0x079a, B:255:0x07a1, B:257:0x07aa, B:258:0x07be, B:260:0x07c4, B:262:0x07d3, B:263:0x07d7, B:264:0x07e1, B:266:0x07e7, B:268:0x07f5, B:269:0x07f9, B:271:0x07ff, B:276:0x0824, B:278:0x0828, B:280:0x0836, B:282:0x083e, B:284:0x0846, B:285:0x084e, B:287:0x0854, B:291:0x086b, B:293:0x086f, B:295:0x088c, B:297:0x089a, B:298:0x08a6, B:300:0x08ae, B:309:0x08d1, B:310:0x08db, B:312:0x08e1, B:314:0x08ef, B:316:0x08ff, B:318:0x090d, B:320:0x0913, B:321:0x091b, B:322:0x092e, B:324:0x0934, B:325:0x0942, B:326:0x094c, B:328:0x0952, B:330:0x0960, B:332:0x0964, B:334:0x096c, B:337:0x0975, B:339:0x097f, B:340:0x0987, B:342:0x0995, B:343:0x099d, B:303:0x08b8, B:304:0x08bc, B:306:0x08c2), top: B:441:0x0638 }] */
        /* JADX WARN: Code duplicated, block: B:251:0x079a A[Catch: Exception -> 0x064c, TryCatch #12 {Exception -> 0x064c, blocks: (B:212:0x0638, B:214:0x0642, B:221:0x0658, B:223:0x0665, B:224:0x0677, B:226:0x067d, B:228:0x0688, B:230:0x068c, B:233:0x0691, B:234:0x0695, B:235:0x06ad, B:237:0x06b3, B:239:0x071a, B:241:0x0726, B:242:0x0733, B:244:0x0739, B:246:0x0744, B:247:0x0748, B:249:0x0790, B:251:0x079a, B:255:0x07a1, B:257:0x07aa, B:258:0x07be, B:260:0x07c4, B:262:0x07d3, B:263:0x07d7, B:264:0x07e1, B:266:0x07e7, B:268:0x07f5, B:269:0x07f9, B:271:0x07ff, B:276:0x0824, B:278:0x0828, B:280:0x0836, B:282:0x083e, B:284:0x0846, B:285:0x084e, B:287:0x0854, B:291:0x086b, B:293:0x086f, B:295:0x088c, B:297:0x089a, B:298:0x08a6, B:300:0x08ae, B:309:0x08d1, B:310:0x08db, B:312:0x08e1, B:314:0x08ef, B:316:0x08ff, B:318:0x090d, B:320:0x0913, B:321:0x091b, B:322:0x092e, B:324:0x0934, B:325:0x0942, B:326:0x094c, B:328:0x0952, B:330:0x0960, B:332:0x0964, B:334:0x096c, B:337:0x0975, B:339:0x097f, B:340:0x0987, B:342:0x0995, B:343:0x099d, B:303:0x08b8, B:304:0x08bc, B:306:0x08c2), top: B:441:0x0638 }] */
        /* JADX WARN: Code duplicated, block: B:254:0x07a0  */
        /* JADX WARN: Code duplicated, block: B:257:0x07aa A[Catch: Exception -> 0x064c, TryCatch #12 {Exception -> 0x064c, blocks: (B:212:0x0638, B:214:0x0642, B:221:0x0658, B:223:0x0665, B:224:0x0677, B:226:0x067d, B:228:0x0688, B:230:0x068c, B:233:0x0691, B:234:0x0695, B:235:0x06ad, B:237:0x06b3, B:239:0x071a, B:241:0x0726, B:242:0x0733, B:244:0x0739, B:246:0x0744, B:247:0x0748, B:249:0x0790, B:251:0x079a, B:255:0x07a1, B:257:0x07aa, B:258:0x07be, B:260:0x07c4, B:262:0x07d3, B:263:0x07d7, B:264:0x07e1, B:266:0x07e7, B:268:0x07f5, B:269:0x07f9, B:271:0x07ff, B:276:0x0824, B:278:0x0828, B:280:0x0836, B:282:0x083e, B:284:0x0846, B:285:0x084e, B:287:0x0854, B:291:0x086b, B:293:0x086f, B:295:0x088c, B:297:0x089a, B:298:0x08a6, B:300:0x08ae, B:309:0x08d1, B:310:0x08db, B:312:0x08e1, B:314:0x08ef, B:316:0x08ff, B:318:0x090d, B:320:0x0913, B:321:0x091b, B:322:0x092e, B:324:0x0934, B:325:0x0942, B:326:0x094c, B:328:0x0952, B:330:0x0960, B:332:0x0964, B:334:0x096c, B:337:0x0975, B:339:0x097f, B:340:0x0987, B:342:0x0995, B:343:0x099d, B:303:0x08b8, B:304:0x08bc, B:306:0x08c2), top: B:441:0x0638 }] */
        /* JADX WARN: Code duplicated, block: B:260:0x07c4 A[Catch: Exception -> 0x064c, TryCatch #12 {Exception -> 0x064c, blocks: (B:212:0x0638, B:214:0x0642, B:221:0x0658, B:223:0x0665, B:224:0x0677, B:226:0x067d, B:228:0x0688, B:230:0x068c, B:233:0x0691, B:234:0x0695, B:235:0x06ad, B:237:0x06b3, B:239:0x071a, B:241:0x0726, B:242:0x0733, B:244:0x0739, B:246:0x0744, B:247:0x0748, B:249:0x0790, B:251:0x079a, B:255:0x07a1, B:257:0x07aa, B:258:0x07be, B:260:0x07c4, B:262:0x07d3, B:263:0x07d7, B:264:0x07e1, B:266:0x07e7, B:268:0x07f5, B:269:0x07f9, B:271:0x07ff, B:276:0x0824, B:278:0x0828, B:280:0x0836, B:282:0x083e, B:284:0x0846, B:285:0x084e, B:287:0x0854, B:291:0x086b, B:293:0x086f, B:295:0x088c, B:297:0x089a, B:298:0x08a6, B:300:0x08ae, B:309:0x08d1, B:310:0x08db, B:312:0x08e1, B:314:0x08ef, B:316:0x08ff, B:318:0x090d, B:320:0x0913, B:321:0x091b, B:322:0x092e, B:324:0x0934, B:325:0x0942, B:326:0x094c, B:328:0x0952, B:330:0x0960, B:332:0x0964, B:334:0x096c, B:337:0x0975, B:339:0x097f, B:340:0x0987, B:342:0x0995, B:343:0x099d, B:303:0x08b8, B:304:0x08bc, B:306:0x08c2), top: B:441:0x0638 }] */
        /* JADX WARN: Code duplicated, block: B:266:0x07e7 A[Catch: Exception -> 0x064c, TryCatch #12 {Exception -> 0x064c, blocks: (B:212:0x0638, B:214:0x0642, B:221:0x0658, B:223:0x0665, B:224:0x0677, B:226:0x067d, B:228:0x0688, B:230:0x068c, B:233:0x0691, B:234:0x0695, B:235:0x06ad, B:237:0x06b3, B:239:0x071a, B:241:0x0726, B:242:0x0733, B:244:0x0739, B:246:0x0744, B:247:0x0748, B:249:0x0790, B:251:0x079a, B:255:0x07a1, B:257:0x07aa, B:258:0x07be, B:260:0x07c4, B:262:0x07d3, B:263:0x07d7, B:264:0x07e1, B:266:0x07e7, B:268:0x07f5, B:269:0x07f9, B:271:0x07ff, B:276:0x0824, B:278:0x0828, B:280:0x0836, B:282:0x083e, B:284:0x0846, B:285:0x084e, B:287:0x0854, B:291:0x086b, B:293:0x086f, B:295:0x088c, B:297:0x089a, B:298:0x08a6, B:300:0x08ae, B:309:0x08d1, B:310:0x08db, B:312:0x08e1, B:314:0x08ef, B:316:0x08ff, B:318:0x090d, B:320:0x0913, B:321:0x091b, B:322:0x092e, B:324:0x0934, B:325:0x0942, B:326:0x094c, B:328:0x0952, B:330:0x0960, B:332:0x0964, B:334:0x096c, B:337:0x0975, B:339:0x097f, B:340:0x0987, B:342:0x0995, B:343:0x099d, B:303:0x08b8, B:304:0x08bc, B:306:0x08c2), top: B:441:0x0638 }] */
        /* JADX WARN: Code duplicated, block: B:268:0x07f5 A[Catch: Exception -> 0x064c, TryCatch #12 {Exception -> 0x064c, blocks: (B:212:0x0638, B:214:0x0642, B:221:0x0658, B:223:0x0665, B:224:0x0677, B:226:0x067d, B:228:0x0688, B:230:0x068c, B:233:0x0691, B:234:0x0695, B:235:0x06ad, B:237:0x06b3, B:239:0x071a, B:241:0x0726, B:242:0x0733, B:244:0x0739, B:246:0x0744, B:247:0x0748, B:249:0x0790, B:251:0x079a, B:255:0x07a1, B:257:0x07aa, B:258:0x07be, B:260:0x07c4, B:262:0x07d3, B:263:0x07d7, B:264:0x07e1, B:266:0x07e7, B:268:0x07f5, B:269:0x07f9, B:271:0x07ff, B:276:0x0824, B:278:0x0828, B:280:0x0836, B:282:0x083e, B:284:0x0846, B:285:0x084e, B:287:0x0854, B:291:0x086b, B:293:0x086f, B:295:0x088c, B:297:0x089a, B:298:0x08a6, B:300:0x08ae, B:309:0x08d1, B:310:0x08db, B:312:0x08e1, B:314:0x08ef, B:316:0x08ff, B:318:0x090d, B:320:0x0913, B:321:0x091b, B:322:0x092e, B:324:0x0934, B:325:0x0942, B:326:0x094c, B:328:0x0952, B:330:0x0960, B:332:0x0964, B:334:0x096c, B:337:0x0975, B:339:0x097f, B:340:0x0987, B:342:0x0995, B:343:0x099d, B:303:0x08b8, B:304:0x08bc, B:306:0x08c2), top: B:441:0x0638 }] */
        /* JADX WARN: Code duplicated, block: B:271:0x07ff A[Catch: Exception -> 0x064c, TryCatch #12 {Exception -> 0x064c, blocks: (B:212:0x0638, B:214:0x0642, B:221:0x0658, B:223:0x0665, B:224:0x0677, B:226:0x067d, B:228:0x0688, B:230:0x068c, B:233:0x0691, B:234:0x0695, B:235:0x06ad, B:237:0x06b3, B:239:0x071a, B:241:0x0726, B:242:0x0733, B:244:0x0739, B:246:0x0744, B:247:0x0748, B:249:0x0790, B:251:0x079a, B:255:0x07a1, B:257:0x07aa, B:258:0x07be, B:260:0x07c4, B:262:0x07d3, B:263:0x07d7, B:264:0x07e1, B:266:0x07e7, B:268:0x07f5, B:269:0x07f9, B:271:0x07ff, B:276:0x0824, B:278:0x0828, B:280:0x0836, B:282:0x083e, B:284:0x0846, B:285:0x084e, B:287:0x0854, B:291:0x086b, B:293:0x086f, B:295:0x088c, B:297:0x089a, B:298:0x08a6, B:300:0x08ae, B:309:0x08d1, B:310:0x08db, B:312:0x08e1, B:314:0x08ef, B:316:0x08ff, B:318:0x090d, B:320:0x0913, B:321:0x091b, B:322:0x092e, B:324:0x0934, B:325:0x0942, B:326:0x094c, B:328:0x0952, B:330:0x0960, B:332:0x0964, B:334:0x096c, B:337:0x0975, B:339:0x097f, B:340:0x0987, B:342:0x0995, B:343:0x099d, B:303:0x08b8, B:304:0x08bc, B:306:0x08c2), top: B:441:0x0638 }] */
        /* JADX WARN: Code duplicated, block: B:274:0x081a A[LOOP:7: B:269:0x07f9->B:274:0x081a, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:278:0x0828 A[Catch: Exception -> 0x064c, TryCatch #12 {Exception -> 0x064c, blocks: (B:212:0x0638, B:214:0x0642, B:221:0x0658, B:223:0x0665, B:224:0x0677, B:226:0x067d, B:228:0x0688, B:230:0x068c, B:233:0x0691, B:234:0x0695, B:235:0x06ad, B:237:0x06b3, B:239:0x071a, B:241:0x0726, B:242:0x0733, B:244:0x0739, B:246:0x0744, B:247:0x0748, B:249:0x0790, B:251:0x079a, B:255:0x07a1, B:257:0x07aa, B:258:0x07be, B:260:0x07c4, B:262:0x07d3, B:263:0x07d7, B:264:0x07e1, B:266:0x07e7, B:268:0x07f5, B:269:0x07f9, B:271:0x07ff, B:276:0x0824, B:278:0x0828, B:280:0x0836, B:282:0x083e, B:284:0x0846, B:285:0x084e, B:287:0x0854, B:291:0x086b, B:293:0x086f, B:295:0x088c, B:297:0x089a, B:298:0x08a6, B:300:0x08ae, B:309:0x08d1, B:310:0x08db, B:312:0x08e1, B:314:0x08ef, B:316:0x08ff, B:318:0x090d, B:320:0x0913, B:321:0x091b, B:322:0x092e, B:324:0x0934, B:325:0x0942, B:326:0x094c, B:328:0x0952, B:330:0x0960, B:332:0x0964, B:334:0x096c, B:337:0x0975, B:339:0x097f, B:340:0x0987, B:342:0x0995, B:343:0x099d, B:303:0x08b8, B:304:0x08bc, B:306:0x08c2), top: B:441:0x0638 }] */
        /* JADX WARN: Code duplicated, block: B:279:0x0832  */
        /* JADX WARN: Code duplicated, block: B:282:0x083e A[Catch: Exception -> 0x064c, TryCatch #12 {Exception -> 0x064c, blocks: (B:212:0x0638, B:214:0x0642, B:221:0x0658, B:223:0x0665, B:224:0x0677, B:226:0x067d, B:228:0x0688, B:230:0x068c, B:233:0x0691, B:234:0x0695, B:235:0x06ad, B:237:0x06b3, B:239:0x071a, B:241:0x0726, B:242:0x0733, B:244:0x0739, B:246:0x0744, B:247:0x0748, B:249:0x0790, B:251:0x079a, B:255:0x07a1, B:257:0x07aa, B:258:0x07be, B:260:0x07c4, B:262:0x07d3, B:263:0x07d7, B:264:0x07e1, B:266:0x07e7, B:268:0x07f5, B:269:0x07f9, B:271:0x07ff, B:276:0x0824, B:278:0x0828, B:280:0x0836, B:282:0x083e, B:284:0x0846, B:285:0x084e, B:287:0x0854, B:291:0x086b, B:293:0x086f, B:295:0x088c, B:297:0x089a, B:298:0x08a6, B:300:0x08ae, B:309:0x08d1, B:310:0x08db, B:312:0x08e1, B:314:0x08ef, B:316:0x08ff, B:318:0x090d, B:320:0x0913, B:321:0x091b, B:322:0x092e, B:324:0x0934, B:325:0x0942, B:326:0x094c, B:328:0x0952, B:330:0x0960, B:332:0x0964, B:334:0x096c, B:337:0x0975, B:339:0x097f, B:340:0x0987, B:342:0x0995, B:343:0x099d, B:303:0x08b8, B:304:0x08bc, B:306:0x08c2), top: B:441:0x0638 }] */
        /* JADX WARN: Code duplicated, block: B:293:0x086f A[Catch: Exception -> 0x064c, TryCatch #12 {Exception -> 0x064c, blocks: (B:212:0x0638, B:214:0x0642, B:221:0x0658, B:223:0x0665, B:224:0x0677, B:226:0x067d, B:228:0x0688, B:230:0x068c, B:233:0x0691, B:234:0x0695, B:235:0x06ad, B:237:0x06b3, B:239:0x071a, B:241:0x0726, B:242:0x0733, B:244:0x0739, B:246:0x0744, B:247:0x0748, B:249:0x0790, B:251:0x079a, B:255:0x07a1, B:257:0x07aa, B:258:0x07be, B:260:0x07c4, B:262:0x07d3, B:263:0x07d7, B:264:0x07e1, B:266:0x07e7, B:268:0x07f5, B:269:0x07f9, B:271:0x07ff, B:276:0x0824, B:278:0x0828, B:280:0x0836, B:282:0x083e, B:284:0x0846, B:285:0x084e, B:287:0x0854, B:291:0x086b, B:293:0x086f, B:295:0x088c, B:297:0x089a, B:298:0x08a6, B:300:0x08ae, B:309:0x08d1, B:310:0x08db, B:312:0x08e1, B:314:0x08ef, B:316:0x08ff, B:318:0x090d, B:320:0x0913, B:321:0x091b, B:322:0x092e, B:324:0x0934, B:325:0x0942, B:326:0x094c, B:328:0x0952, B:330:0x0960, B:332:0x0964, B:334:0x096c, B:337:0x0975, B:339:0x097f, B:340:0x0987, B:342:0x0995, B:343:0x099d, B:303:0x08b8, B:304:0x08bc, B:306:0x08c2), top: B:441:0x0638 }] */
        /* JADX WARN: Code duplicated, block: B:297:0x089a A[Catch: Exception -> 0x064c, TryCatch #12 {Exception -> 0x064c, blocks: (B:212:0x0638, B:214:0x0642, B:221:0x0658, B:223:0x0665, B:224:0x0677, B:226:0x067d, B:228:0x0688, B:230:0x068c, B:233:0x0691, B:234:0x0695, B:235:0x06ad, B:237:0x06b3, B:239:0x071a, B:241:0x0726, B:242:0x0733, B:244:0x0739, B:246:0x0744, B:247:0x0748, B:249:0x0790, B:251:0x079a, B:255:0x07a1, B:257:0x07aa, B:258:0x07be, B:260:0x07c4, B:262:0x07d3, B:263:0x07d7, B:264:0x07e1, B:266:0x07e7, B:268:0x07f5, B:269:0x07f9, B:271:0x07ff, B:276:0x0824, B:278:0x0828, B:280:0x0836, B:282:0x083e, B:284:0x0846, B:285:0x084e, B:287:0x0854, B:291:0x086b, B:293:0x086f, B:295:0x088c, B:297:0x089a, B:298:0x08a6, B:300:0x08ae, B:309:0x08d1, B:310:0x08db, B:312:0x08e1, B:314:0x08ef, B:316:0x08ff, B:318:0x090d, B:320:0x0913, B:321:0x091b, B:322:0x092e, B:324:0x0934, B:325:0x0942, B:326:0x094c, B:328:0x0952, B:330:0x0960, B:332:0x0964, B:334:0x096c, B:337:0x0975, B:339:0x097f, B:340:0x0987, B:342:0x0995, B:343:0x099d, B:303:0x08b8, B:304:0x08bc, B:306:0x08c2), top: B:441:0x0638 }] */
        /* JADX WARN: Code duplicated, block: B:300:0x08ae A[Catch: Exception -> 0x064c, TryCatch #12 {Exception -> 0x064c, blocks: (B:212:0x0638, B:214:0x0642, B:221:0x0658, B:223:0x0665, B:224:0x0677, B:226:0x067d, B:228:0x0688, B:230:0x068c, B:233:0x0691, B:234:0x0695, B:235:0x06ad, B:237:0x06b3, B:239:0x071a, B:241:0x0726, B:242:0x0733, B:244:0x0739, B:246:0x0744, B:247:0x0748, B:249:0x0790, B:251:0x079a, B:255:0x07a1, B:257:0x07aa, B:258:0x07be, B:260:0x07c4, B:262:0x07d3, B:263:0x07d7, B:264:0x07e1, B:266:0x07e7, B:268:0x07f5, B:269:0x07f9, B:271:0x07ff, B:276:0x0824, B:278:0x0828, B:280:0x0836, B:282:0x083e, B:284:0x0846, B:285:0x084e, B:287:0x0854, B:291:0x086b, B:293:0x086f, B:295:0x088c, B:297:0x089a, B:298:0x08a6, B:300:0x08ae, B:309:0x08d1, B:310:0x08db, B:312:0x08e1, B:314:0x08ef, B:316:0x08ff, B:318:0x090d, B:320:0x0913, B:321:0x091b, B:322:0x092e, B:324:0x0934, B:325:0x0942, B:326:0x094c, B:328:0x0952, B:330:0x0960, B:332:0x0964, B:334:0x096c, B:337:0x0975, B:339:0x097f, B:340:0x0987, B:342:0x0995, B:343:0x099d, B:303:0x08b8, B:304:0x08bc, B:306:0x08c2), top: B:441:0x0638 }] */
        /* JADX WARN: Code duplicated, block: B:303:0x08b8 A[Catch: Exception -> 0x064c, TryCatch #12 {Exception -> 0x064c, blocks: (B:212:0x0638, B:214:0x0642, B:221:0x0658, B:223:0x0665, B:224:0x0677, B:226:0x067d, B:228:0x0688, B:230:0x068c, B:233:0x0691, B:234:0x0695, B:235:0x06ad, B:237:0x06b3, B:239:0x071a, B:241:0x0726, B:242:0x0733, B:244:0x0739, B:246:0x0744, B:247:0x0748, B:249:0x0790, B:251:0x079a, B:255:0x07a1, B:257:0x07aa, B:258:0x07be, B:260:0x07c4, B:262:0x07d3, B:263:0x07d7, B:264:0x07e1, B:266:0x07e7, B:268:0x07f5, B:269:0x07f9, B:271:0x07ff, B:276:0x0824, B:278:0x0828, B:280:0x0836, B:282:0x083e, B:284:0x0846, B:285:0x084e, B:287:0x0854, B:291:0x086b, B:293:0x086f, B:295:0x088c, B:297:0x089a, B:298:0x08a6, B:300:0x08ae, B:309:0x08d1, B:310:0x08db, B:312:0x08e1, B:314:0x08ef, B:316:0x08ff, B:318:0x090d, B:320:0x0913, B:321:0x091b, B:322:0x092e, B:324:0x0934, B:325:0x0942, B:326:0x094c, B:328:0x0952, B:330:0x0960, B:332:0x0964, B:334:0x096c, B:337:0x0975, B:339:0x097f, B:340:0x0987, B:342:0x0995, B:343:0x099d, B:303:0x08b8, B:304:0x08bc, B:306:0x08c2), top: B:441:0x0638 }] */
        /* JADX WARN: Code duplicated, block: B:306:0x08c2 A[Catch: Exception -> 0x064c, TryCatch #12 {Exception -> 0x064c, blocks: (B:212:0x0638, B:214:0x0642, B:221:0x0658, B:223:0x0665, B:224:0x0677, B:226:0x067d, B:228:0x0688, B:230:0x068c, B:233:0x0691, B:234:0x0695, B:235:0x06ad, B:237:0x06b3, B:239:0x071a, B:241:0x0726, B:242:0x0733, B:244:0x0739, B:246:0x0744, B:247:0x0748, B:249:0x0790, B:251:0x079a, B:255:0x07a1, B:257:0x07aa, B:258:0x07be, B:260:0x07c4, B:262:0x07d3, B:263:0x07d7, B:264:0x07e1, B:266:0x07e7, B:268:0x07f5, B:269:0x07f9, B:271:0x07ff, B:276:0x0824, B:278:0x0828, B:280:0x0836, B:282:0x083e, B:284:0x0846, B:285:0x084e, B:287:0x0854, B:291:0x086b, B:293:0x086f, B:295:0x088c, B:297:0x089a, B:298:0x08a6, B:300:0x08ae, B:309:0x08d1, B:310:0x08db, B:312:0x08e1, B:314:0x08ef, B:316:0x08ff, B:318:0x090d, B:320:0x0913, B:321:0x091b, B:322:0x092e, B:324:0x0934, B:325:0x0942, B:326:0x094c, B:328:0x0952, B:330:0x0960, B:332:0x0964, B:334:0x096c, B:337:0x0975, B:339:0x097f, B:340:0x0987, B:342:0x0995, B:343:0x099d, B:303:0x08b8, B:304:0x08bc, B:306:0x08c2), top: B:441:0x0638 }] */
        /* JADX WARN: Code duplicated, block: B:312:0x08e1 A[Catch: Exception -> 0x064c, TryCatch #12 {Exception -> 0x064c, blocks: (B:212:0x0638, B:214:0x0642, B:221:0x0658, B:223:0x0665, B:224:0x0677, B:226:0x067d, B:228:0x0688, B:230:0x068c, B:233:0x0691, B:234:0x0695, B:235:0x06ad, B:237:0x06b3, B:239:0x071a, B:241:0x0726, B:242:0x0733, B:244:0x0739, B:246:0x0744, B:247:0x0748, B:249:0x0790, B:251:0x079a, B:255:0x07a1, B:257:0x07aa, B:258:0x07be, B:260:0x07c4, B:262:0x07d3, B:263:0x07d7, B:264:0x07e1, B:266:0x07e7, B:268:0x07f5, B:269:0x07f9, B:271:0x07ff, B:276:0x0824, B:278:0x0828, B:280:0x0836, B:282:0x083e, B:284:0x0846, B:285:0x084e, B:287:0x0854, B:291:0x086b, B:293:0x086f, B:295:0x088c, B:297:0x089a, B:298:0x08a6, B:300:0x08ae, B:309:0x08d1, B:310:0x08db, B:312:0x08e1, B:314:0x08ef, B:316:0x08ff, B:318:0x090d, B:320:0x0913, B:321:0x091b, B:322:0x092e, B:324:0x0934, B:325:0x0942, B:326:0x094c, B:328:0x0952, B:330:0x0960, B:332:0x0964, B:334:0x096c, B:337:0x0975, B:339:0x097f, B:340:0x0987, B:342:0x0995, B:343:0x099d, B:303:0x08b8, B:304:0x08bc, B:306:0x08c2), top: B:441:0x0638 }] */
        /* JADX WARN: Code duplicated, block: B:316:0x08ff A[Catch: Exception -> 0x064c, TryCatch #12 {Exception -> 0x064c, blocks: (B:212:0x0638, B:214:0x0642, B:221:0x0658, B:223:0x0665, B:224:0x0677, B:226:0x067d, B:228:0x0688, B:230:0x068c, B:233:0x0691, B:234:0x0695, B:235:0x06ad, B:237:0x06b3, B:239:0x071a, B:241:0x0726, B:242:0x0733, B:244:0x0739, B:246:0x0744, B:247:0x0748, B:249:0x0790, B:251:0x079a, B:255:0x07a1, B:257:0x07aa, B:258:0x07be, B:260:0x07c4, B:262:0x07d3, B:263:0x07d7, B:264:0x07e1, B:266:0x07e7, B:268:0x07f5, B:269:0x07f9, B:271:0x07ff, B:276:0x0824, B:278:0x0828, B:280:0x0836, B:282:0x083e, B:284:0x0846, B:285:0x084e, B:287:0x0854, B:291:0x086b, B:293:0x086f, B:295:0x088c, B:297:0x089a, B:298:0x08a6, B:300:0x08ae, B:309:0x08d1, B:310:0x08db, B:312:0x08e1, B:314:0x08ef, B:316:0x08ff, B:318:0x090d, B:320:0x0913, B:321:0x091b, B:322:0x092e, B:324:0x0934, B:325:0x0942, B:326:0x094c, B:328:0x0952, B:330:0x0960, B:332:0x0964, B:334:0x096c, B:337:0x0975, B:339:0x097f, B:340:0x0987, B:342:0x0995, B:343:0x099d, B:303:0x08b8, B:304:0x08bc, B:306:0x08c2), top: B:441:0x0638 }] */
        /* JADX WARN: Code duplicated, block: B:317:0x090c  */
        /* JADX WARN: Code duplicated, block: B:324:0x0934 A[Catch: Exception -> 0x064c, LOOP:10: B:322:0x092e->B:324:0x0934, LOOP_END, TryCatch #12 {Exception -> 0x064c, blocks: (B:212:0x0638, B:214:0x0642, B:221:0x0658, B:223:0x0665, B:224:0x0677, B:226:0x067d, B:228:0x0688, B:230:0x068c, B:233:0x0691, B:234:0x0695, B:235:0x06ad, B:237:0x06b3, B:239:0x071a, B:241:0x0726, B:242:0x0733, B:244:0x0739, B:246:0x0744, B:247:0x0748, B:249:0x0790, B:251:0x079a, B:255:0x07a1, B:257:0x07aa, B:258:0x07be, B:260:0x07c4, B:262:0x07d3, B:263:0x07d7, B:264:0x07e1, B:266:0x07e7, B:268:0x07f5, B:269:0x07f9, B:271:0x07ff, B:276:0x0824, B:278:0x0828, B:280:0x0836, B:282:0x083e, B:284:0x0846, B:285:0x084e, B:287:0x0854, B:291:0x086b, B:293:0x086f, B:295:0x088c, B:297:0x089a, B:298:0x08a6, B:300:0x08ae, B:309:0x08d1, B:310:0x08db, B:312:0x08e1, B:314:0x08ef, B:316:0x08ff, B:318:0x090d, B:320:0x0913, B:321:0x091b, B:322:0x092e, B:324:0x0934, B:325:0x0942, B:326:0x094c, B:328:0x0952, B:330:0x0960, B:332:0x0964, B:334:0x096c, B:337:0x0975, B:339:0x097f, B:340:0x0987, B:342:0x0995, B:343:0x099d, B:303:0x08b8, B:304:0x08bc, B:306:0x08c2), top: B:441:0x0638 }] */
        /* JADX WARN: Code duplicated, block: B:328:0x0952 A[Catch: Exception -> 0x064c, TryCatch #12 {Exception -> 0x064c, blocks: (B:212:0x0638, B:214:0x0642, B:221:0x0658, B:223:0x0665, B:224:0x0677, B:226:0x067d, B:228:0x0688, B:230:0x068c, B:233:0x0691, B:234:0x0695, B:235:0x06ad, B:237:0x06b3, B:239:0x071a, B:241:0x0726, B:242:0x0733, B:244:0x0739, B:246:0x0744, B:247:0x0748, B:249:0x0790, B:251:0x079a, B:255:0x07a1, B:257:0x07aa, B:258:0x07be, B:260:0x07c4, B:262:0x07d3, B:263:0x07d7, B:264:0x07e1, B:266:0x07e7, B:268:0x07f5, B:269:0x07f9, B:271:0x07ff, B:276:0x0824, B:278:0x0828, B:280:0x0836, B:282:0x083e, B:284:0x0846, B:285:0x084e, B:287:0x0854, B:291:0x086b, B:293:0x086f, B:295:0x088c, B:297:0x089a, B:298:0x08a6, B:300:0x08ae, B:309:0x08d1, B:310:0x08db, B:312:0x08e1, B:314:0x08ef, B:316:0x08ff, B:318:0x090d, B:320:0x0913, B:321:0x091b, B:322:0x092e, B:324:0x0934, B:325:0x0942, B:326:0x094c, B:328:0x0952, B:330:0x0960, B:332:0x0964, B:334:0x096c, B:337:0x0975, B:339:0x097f, B:340:0x0987, B:342:0x0995, B:343:0x099d, B:303:0x08b8, B:304:0x08bc, B:306:0x08c2), top: B:441:0x0638 }] */
        /* JADX WARN: Code duplicated, block: B:373:0x0a71  */
        /* JADX WARN: Code duplicated, block: B:375:0x0a7c  */
        /* JADX WARN: Code duplicated, block: B:376:0x0a7e  */
        /* JADX WARN: Code duplicated, block: B:379:0x0a91  */
        /* JADX WARN: Code duplicated, block: B:381:0x0a9b  */
        /* JADX WARN: Code duplicated, block: B:382:0x0aa4  */
        /* JADX WARN: Code duplicated, block: B:385:0x0ac5  */
        /* JADX WARN: Code duplicated, block: B:389:0x0ad2  */
        /* JADX WARN: Code duplicated, block: B:392:0x0add  */
        /* JADX WARN: Code duplicated, block: B:394:0x0aed  */
        /* JADX WARN: Code duplicated, block: B:400:0x0b00  */
        /* JADX WARN: Code duplicated, block: B:403:0x0b4c  */
        /* JADX WARN: Code duplicated, block: B:406:0x0b55  */
        /* JADX WARN: Code duplicated, block: B:409:0x0b7c  */
        /* JADX WARN: Code duplicated, block: B:410:0x0b7f  */
        /* JADX WARN: Code duplicated, block: B:417:0x0368 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:435:0x056e A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:437:0x0507 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:444:0x053a A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:458:0x05f3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:468:0x0af4 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:472:0x0645 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:474:0x0688 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:479:0x0677 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:485:0x071d A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:487:0x0744 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:489:0x0733 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:492:0x07d3 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:494:0x07be A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:498:0x0886 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:500:0x0886 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:501:0x0819 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:502:0x081f A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:507:0x08ef A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:508:0x0913 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:510:0x08db A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:511:0x08db A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:515:0x0960 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:523:0x094c A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:529:0x08d1 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:530:0x08d0 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:531:? A[LOOP:12: B:304:0x08bc->B:531:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:538:0x039c A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:540:0x037f A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:89:0x0363  */
        /* JADX WARN: Code duplicated, block: B:96:0x0372 A[Catch: Exception -> 0x0a5e, PHI: r0
  0x0372: PHI (r0v36 java.util.List) = (r0v33 java.util.List), (r0v34 java.util.List) binds: [B:91:0x0366, B:92:0x0368] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #5 {Exception -> 0x0a5e, blocks: (B:86:0x0353, B:87:0x035d, B:90:0x0364, B:96:0x0372, B:97:0x037f, B:103:0x03a0, B:115:0x03d7, B:121:0x03f0, B:120:0x03e2, B:106:0x03ac, B:109:0x03b7, B:110:0x03be, B:113:0x03d1), top: B:427:0x0353 }] */
        /* JADX WARN: Code duplicated, block: B:99:0x0385 A[Catch: Exception -> 0x036d, TRY_ENTER, TryCatch #0 {Exception -> 0x036d, blocks: (B:92:0x0368, B:99:0x0385, B:101:0x039c, B:117:0x03db), top: B:417:0x0368 }] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v123 */
        /* JADX WARN: Type inference failed for: r0v131, types: [boolean, int] */
        /* JADX WARN: Type inference failed for: r0v133 */
        /* JADX WARN: Type inference failed for: r0v171, types: [int] */
        /* JADX WARN: Type inference failed for: r0v174 */
        /* JADX WARN: Type inference failed for: r0v197 */
        /* JADX WARN: Type inference failed for: r0v198 */
        /* JADX WARN: Type inference failed for: r0v199 */
        /* JADX WARN: Type inference failed for: r0v200 */
        /* JADX WARN: Type inference failed for: r4v0 */
        /* JADX WARN: Type inference failed for: r4v10 */
        /* JADX WARN: Type inference failed for: r4v13, types: [int] */
        /* JADX WARN: Type inference failed for: r4v15 */
        /* JADX WARN: Type inference failed for: r4v16 */
        /* JADX WARN: Type inference failed for: r4v17 */
        /* JADX WARN: Type inference failed for: r4v18 */
        /* JADX WARN: Type inference failed for: r4v19 */
        /* JADX WARN: Type inference failed for: r4v21 */
        /* JADX WARN: Type inference failed for: r4v22 */
        /* JADX WARN: Type inference failed for: r4v23 */
        /* JADX WARN: Type inference failed for: r4v24 */
        /* JADX WARN: Type inference failed for: r4v25, types: [boolean] */
        /* JADX WARN: Type inference failed for: r4v27 */
        /* JADX WARN: Type inference failed for: r4v28, types: [int] */
        /* JADX WARN: Type inference failed for: r4v29 */
        /* JADX WARN: Type inference failed for: r4v30, types: [boolean] */
        /* JADX WARN: Type inference failed for: r4v31, types: [int] */
        /* JADX WARN: Type inference failed for: r4v32 */
        /* JADX WARN: Type inference failed for: r4v39 */
        /* JADX WARN: Type inference failed for: r4v40 */
        /* JADX WARN: Type inference failed for: r4v41 */
        /* JADX WARN: Type inference failed for: r4v42 */
        /* JADX WARN: Type inference failed for: r4v43 */
        /* JADX WARN: Type inference failed for: r4v44 */
        /* JADX WARN: Type inference failed for: r4v45 */
        /* JADX WARN: Type inference failed for: r4v46 */
        /* JADX WARN: Type inference failed for: r4v47 */
        /* JADX WARN: Type inference failed for: r4v48 */
        /* JADX WARN: Type inference failed for: r4v49 */
        /* JADX WARN: Type inference failed for: r4v50 */
        /* JADX WARN: Type inference failed for: r4v51 */
        /* JADX WARN: Type inference failed for: r4v52 */
        /* JADX WARN: Type inference failed for: r4v53 */
        /* JADX WARN: Type inference failed for: r4v54 */
        /* JADX WARN: Type inference failed for: r4v55 */
        /* JADX WARN: Type inference failed for: r4v56 */
        /* JADX WARN: Type inference failed for: r4v57 */
        /* JADX WARN: Type inference failed for: r4v58 */
        /* JADX WARN: Type inference failed for: r5v0 */
        /* JADX WARN: Type inference failed for: r5v1, types: [int] */
        /* JADX WARN: Type inference failed for: r5v10, types: [int] */
        /* JADX WARN: Type inference failed for: r5v11 */
        /* JADX WARN: Type inference failed for: r5v12, types: [int] */
        /* JADX WARN: Type inference failed for: r5v13, types: [int] */
        /* JADX WARN: Type inference failed for: r5v14 */
        /* JADX WARN: Type inference failed for: r5v16 */
        /* JADX WARN: Type inference failed for: r5v17 */
        /* JADX WARN: Type inference failed for: r5v18 */
        /* JADX WARN: Type inference failed for: r5v19 */
        /* JADX WARN: Type inference failed for: r5v2 */
        /* JADX WARN: Type inference failed for: r5v20 */
        /* JADX WARN: Type inference failed for: r5v21 */
        /* JADX WARN: Type inference failed for: r5v22 */
        /* JADX WARN: Type inference failed for: r5v23 */
        /* JADX WARN: Type inference failed for: r5v24 */
        /* JADX WARN: Type inference failed for: r5v25 */
        /* JADX WARN: Type inference failed for: r5v26 */
        /* JADX WARN: Type inference failed for: r5v27 */
        /* JADX WARN: Type inference failed for: r5v28 */
        /* JADX WARN: Type inference failed for: r5v29 */
        /* JADX WARN: Type inference failed for: r5v4, types: [int] */
        /* JADX WARN: Type inference failed for: r5v6 */
        /* JADX WARN: Type inference failed for: r5v7, types: [int] */
        /* JADX WARN: Type inference failed for: r5v9 */
        /* JADX WARN: Type inference failed for: r6v84, types: [com.disney.wdpro.commons.t, com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieNextPlanDashboardProviderImpl$provideDashboardInfo$2$refreshResponse$1, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r6v93 */
        /* JADX WARN: Type inference failed for: r6v94 */
        /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r6v63 java.lang.Object, still in use, count: 2, list:
              (r6v63 java.lang.Object) from 0x086b: PHI (r6 I:??) = (r6v60 java.lang.Object), (r6v63 java.lang.Object) binds: [B:290:0x086a, B:289:0x0869] A[DONT_GENERATE, DONT_INLINE]
              (r6v63 java.lang.Object) from 0x0859: CHECK_CAST (com.disney.wdpro.recommender.services.model.ItineraryItem) (r6v63 java.lang.Object)
            	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
            	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
            	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
            	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
            	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
            	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
            	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
            	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
            	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r44) {
            /*
                Method dump skipped, instruction units count: 3156
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieNextPlanDashboardProviderImpl.C00082.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieNextPlanDashboardProviderImpl$provideMockResponse$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieNextPlanDashboardProviderImpl", f = "RecommenderGenieNextPlanDashboardProviderImpl.kt", i = {0, 0}, l = {883}, m = "provideMockResponse", n = {"callback", "mockDataId"}, s = {"L$0", "I$0"}, v = 1)
    static final class C00091 extends ContinuationImpl {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C00091(Continuation<? super C00091> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RecommenderGenieNextPlanDashboardProviderImpl.this.provideMockResponse(0, null, this);
        }
    }

    @Inject
    public RecommenderGenieNextPlanDashboardProviderImpl(@NotNull Context context, @NotNull RecommenderThemer recommenderThemer, @NotNull SharedPreferences sharedPreferences, @NotNull ItineraryCacheApiClient itineraryCacheApiClient, @NotNull x xVar, @NotNull IDateTimeUtils iDateTimeUtils, @NotNull com.disney.wdpro.commons.utils.a aVar, @NotNull FacilityManager facilityManager, @NotNull OldOnboardingViewModel oldOnboardingViewModel, @NotNull AuthenticationManager authenticationManager, @NotNull DestinationCode destinationCode, @NotNull PicassoUtils picassoUtils, @NotNull ResortCardManager resortCardManager, @NotNull MyPlansDashboardRepository myPlansDashboardRepository, @NotNull ProfileManager profileManager, @NotNull MyPlansRepository myPlansRepository, @NotNull GlobalAnalytics globalAnalytics, @NotNull RecommenderIsRAVisibleUseCase recommenderIsRAVisibleUseCase, @NotNull RecommenderRAUIItemFactory recommenderRAUIItemFactory, @NotNull RecommenderRACardAnalyticsHelper recommenderRACardAnalyticsHelper, @NotNull AnalyticsUtils analyticsUtils, @NotNull RecommenderLocationRegionRepository recommenderLocationRegionRepository, @NotNull o oVar, @NotNull RecommenderTempRecommendedActivitiesStateFactory recommenderTempRecommendedActivitiesStateFactory, @NotNull RecommenderRAContentRepository recommenderRAContentRepository, @NotNull RecommenderCanAddTSRToDashboardUseCase recommenderCanAddTSRToDashboardUseCase, @NotNull RecommenderGetHomeTileRepository recommenderGetHomeTileRepository, @NotNull GenieDayOrderInfoRepository genieDayOrderInfoRepository) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(recommenderThemer, "recommenderThemer");
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        Intrinsics.checkNotNullParameter(itineraryCacheApiClient, "itineraryCacheApiClient");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(iDateTimeUtils, "dateTimeUtils");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        Intrinsics.checkNotNullParameter(facilityManager, "facilityManager");
        Intrinsics.checkNotNullParameter(oldOnboardingViewModel, "viewModel");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(destinationCode, "destinationCode");
        Intrinsics.checkNotNullParameter(picassoUtils, "picassoUtils");
        Intrinsics.checkNotNullParameter(resortCardManager, "resortCardManager");
        Intrinsics.checkNotNullParameter(myPlansDashboardRepository, "myPlansDashboardRepository");
        Intrinsics.checkNotNullParameter(profileManager, "profileManager");
        Intrinsics.checkNotNullParameter(myPlansRepository, "myPlansRepository");
        Intrinsics.checkNotNullParameter(globalAnalytics, "globalAnalytics");
        Intrinsics.checkNotNullParameter(recommenderIsRAVisibleUseCase, "recommenderIsRAVisibleUseCase");
        Intrinsics.checkNotNullParameter(recommenderRAUIItemFactory, "recommenderRAUIRecommenderItemFactory");
        Intrinsics.checkNotNullParameter(recommenderRACardAnalyticsHelper, "recommenderRACardAnalyticsHelper");
        Intrinsics.checkNotNullParameter(analyticsUtils, "analyticsUtils");
        Intrinsics.checkNotNullParameter(recommenderLocationRegionRepository, "locationRegionRepository");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(recommenderTempRecommendedActivitiesStateFactory, "recommenderTempRecommendedActivitiesStateFactory");
        Intrinsics.checkNotNullParameter(recommenderRAContentRepository, "recommenderRAContentRepository");
        Intrinsics.checkNotNullParameter(recommenderCanAddTSRToDashboardUseCase, "recommenderCanAddTSRToDashboardUseCase");
        Intrinsics.checkNotNullParameter(recommenderGetHomeTileRepository, "getHomeTileRepository");
        Intrinsics.checkNotNullParameter(genieDayOrderInfoRepository, "orderInfoRepository");
        this.context = context;
        this.recommenderThemer = recommenderThemer;
        this.sharedPreferences = sharedPreferences;
        this.itineraryCacheApiClient = itineraryCacheApiClient;
        this.time = xVar;
        this.dateTimeUtils = iDateTimeUtils;
        this.appVersionUtils = aVar;
        this.facilityManager = facilityManager;
        this.viewModel = oldOnboardingViewModel;
        this.authenticationManager = authenticationManager;
        this.destinationCode = destinationCode;
        this.picassoUtils = picassoUtils;
        this.resortCardManager = resortCardManager;
        this.myPlansDashboardRepository = myPlansDashboardRepository;
        this.profileManager = profileManager;
        this.myPlansRepository = myPlansRepository;
        this.globalAnalytics = globalAnalytics;
        this.recommenderIsRAVisibleUseCase = recommenderIsRAVisibleUseCase;
        this.recommenderRAUIRecommenderItemFactory = recommenderRAUIItemFactory;
        this.recommenderRACardAnalyticsHelper = recommenderRACardAnalyticsHelper;
        this.analyticsUtils = analyticsUtils;
        this.locationRegionRepository = recommenderLocationRegionRepository;
        this.crashHelper = oVar;
        this.recommenderTempRecommendedActivitiesStateFactory = recommenderTempRecommendedActivitiesStateFactory;
        this.recommenderRAContentRepository = recommenderRAContentRepository;
        this.recommenderCanAddTSRToDashboardUseCase = recommenderCanAddTSRToDashboardUseCase;
        this.getHomeTileRepository = recommenderGetHomeTileRepository;
        this.orderInfoRepository = genieDayOrderInfoRepository;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getDrawableFolder(float density) {
        double d = density;
        if (d < 1.5d) {
            return RecommenderConstants.DRAWABLE_MDPI;
        }
        if (d < 2.0d) {
            return RecommenderConstants.DRAWABLE_HDPI;
        }
        if (d < 3.0d) {
            return RecommenderConstants.DRAWABLE_XHDPI;
        }
        if (d < 4.0d) {
            return RecommenderConstants.DRAWABLE_XXHDPI;
        }
        return d >= 4.0d ? RecommenderConstants.DRAWABLE_XXXHDPI : RecommenderConstants.DRAWABLE_HDPI;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<RecommenderRAActivityContent> getRACmsContentIfRACardsWhereReturned() {
        List list = (List) this.viewModel.recommendedActivities$recommender_lib_release().getValue();
        if (list == null) {
            return null;
        }
        List<ItineraryRecommendedActivityResponse> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (ItineraryRecommendedActivityResponse itineraryRecommendedActivityResponse : list2) {
            String type = itineraryRecommendedActivityResponse.getOnboardingActivityType() != null ? itineraryRecommendedActivityResponse.getType() + RecommenderConstants.POINT + itineraryRecommendedActivityResponse.getOnboardingActivityType() : itineraryRecommendedActivityResponse.getType();
            RecommenderRAContentRepository recommenderRAContentRepository = this.recommenderRAContentRepository;
            ItineraryRecommendedActivityResponse.RecommendedActivityActions recommendedActivityActions = itineraryRecommendedActivityResponse.getRecommendedActivityActions();
            Object objMo30getRecommendedActivityDatagIAlus = recommenderRAContentRepository.mo30getRecommendedActivityDatagIAlus(type, recommendedActivityActions != null ? recommendedActivityActions.getActivities() : null);
            Throwable th = Result.exceptionOrNull-impl(objMo30getRecommendedActivityDatagIAlus);
            if (th != null) {
                this.crashHelper.recordHandledException(ThrowableExtensionsKt.asException(th));
            }
            if (Result.isFailure-impl(objMo30getRecommendedActivityDatagIAlus)) {
                objMo30getRecommendedActivityDatagIAlus = null;
            }
            arrayList.add((RecommenderRAActivityContent) objMo30getRecommendedActivityDatagIAlus);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:60:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:62:0x020b  */
    /* JADX WARN: Code duplicated, block: B:65:0x0274  */
    /* JADX WARN: Code duplicated, block: B:67:0x029b  */
    /* JADX WARN: Code duplicated, block: B:69:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:65:0x0274 -> B:14:0x008b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:67:0x029b -> B:68:0x02ae). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object getRecommendedActivitiesList(boolean r32, kotlin.coroutines.Continuation<? super java.util.List<? extends com.disney.wdpro.recommender.core.model.UIRecommenderItem>> r33) {
        /*
            Method dump skipped, instruction units count: 770
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieNextPlanDashboardProviderImpl.getRecommendedActivitiesList(boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getRecommenderGenieNextPlanDataModel$lambda$0$0(RecommenderGenieNextPlanDashboardProviderImpl recommenderGenieNextPlanDashboardProviderImpl, com.disney.wdpro.dash.g gVar) {
        recommenderGenieNextPlanDashboardProviderImpl.retrievedDashboardDocuments = true;
        recommenderGenieNextPlanDashboardProviderImpl.provideDashboardInfoIfReady();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getRecommenderGenieNextPlanDataModel$lambda$1$0(RecommenderGenieNextPlanDashboardProviderImpl recommenderGenieNextPlanDashboardProviderImpl, com.disney.wdpro.dash.g gVar) {
        recommenderGenieNextPlanDashboardProviderImpl.retrievedItineraryDocuments = true;
        recommenderGenieNextPlanDashboardProviderImpl.provideDashboardInfoIfReady();
    }

    public static /* synthetic */ void getSharedPreferencesV2$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object notifyFailure(RecommenderGenieNextPlanDashboardListener recommenderGenieNextPlanDashboardListener, Continuation<? super Unit> continuation) {
        Object objG = kotlinx.coroutines.i.g(g1.c(), new AnonymousClass2(recommenderGenieNextPlanDashboardListener, null), continuation);
        return objG == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objG : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void processGetHomeTileResponse(V1ItineraryResponse response, boolean hasOnboarded, boolean hasFuturePlans) {
        List mutableList;
        Integer numValueOf;
        List items;
        Boolean failureToLoadItinerary;
        List items2;
        int i;
        List items3;
        ItineraryItemAdapterTransformer itineraryItemAdapterTransformer = new ItineraryItemAdapterTransformer(this.context, this.recommenderThemer, (List) this.viewModel.linkedGuests$recommender_lib_release().getValue(), this.viewModel, this.crashHelper, (RecommenderEntryPoint) null, 32, (DefaultConstructorMarker) null);
        V3Itinerary itinerary = response.getItinerary();
        Integer numValueOf2 = null;
        if (itinerary == null || (items3 = itinerary.getItems()) == null) {
            mutableList = null;
        } else {
            ArrayList arrayList = new ArrayList();
            Iterator it = items3.iterator();
            while (it.hasNext()) {
                boolean z = hasFuturePlans;
                UIRecommenderItem uIRecommenderItemTransform$default = ItineraryItemTransformer.transform$default(itineraryItemAdapterTransformer, (ItineraryItem) it.next(), true, z, (List) null, 8, (Object) null);
                if (uIRecommenderItemTransform$default != null) {
                    arrayList.add(uIRecommenderItemTransform$default);
                }
                hasFuturePlans = z;
            }
            mutableList = CollectionsKt.toMutableList(arrayList);
        }
        List list = mutableList;
        if (list != null && !list.isEmpty()) {
            this.viewModel.itinerary$recommender_lib_release().postValue(response.getItinerary());
            this.viewModel.updateSelectedDateAndParkInfo$recommender_lib_release(response.getItinerary());
        }
        this.viewModel.hasOnboarded$recommender_lib_release().postValue(Boolean.valueOf(hasOnboarded));
        r0<List<ILinkedGuest>> r0VarLinkedGuests$recommender_lib_release = this.viewModel.linkedGuests$recommender_lib_release();
        List guests = response.getGuests();
        r0VarLinkedGuests$recommender_lib_release.postValue(guests != null ? CollectionsKt.filterNotNull(guests) : null);
        r0<Integer> r0VarParkPassCount$recommender_lib_release = this.viewModel.parkPassCount$recommender_lib_release();
        V3Itinerary itinerary2 = response.getItinerary();
        int i2 = 0;
        if (itinerary2 == null || (items2 = itinerary2.getItems()) == null) {
            numValueOf = null;
        } else {
            List list2 = items2;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                i = 0;
            } else {
                Iterator it2 = list2.iterator();
                i = 0;
                while (it2.hasNext()) {
                    if (((ItineraryItem) it2.next()).getItemType() == ItineraryItem.ItemType.PP && (i = i + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            numValueOf = Integer.valueOf(i);
        }
        r0VarParkPassCount$recommender_lib_release.postValue(numValueOf);
        this.viewModel.isParkHopEligible$recommender_lib_release().postValue(response.isParkHopEligible());
        r0<Boolean> r0VarItineraryErrored$recommender_lib_release = this.viewModel.itineraryErrored$recommender_lib_release();
        V3Itinerary itinerary3 = response.getItinerary();
        r0VarItineraryErrored$recommender_lib_release.postValue(Boolean.valueOf((itinerary3 == null || (failureToLoadItinerary = itinerary3.getFailureToLoadItinerary()) == null) ? false : failureToLoadItinerary.booleanValue()));
        this.viewModel.earliestBookingParty$recommender_lib_release().postValue(response.getEarliestOnboardedParty());
        this.viewModel.mostRecentBookedParty$recommender_lib_release().postValue(response.getMostRecentOnboardedParty());
        this.viewModel.earliestBookingTime$recommender_lib_release().postValue(response.getEarliestBookingTime());
        this.viewModel.guestType$recommender_lib_release().postValue(response.getGuestType());
        this.viewModel.geniePlusPrice$recommender_lib_release().postValue(response.getGeniePlusPrice());
        this.viewModel.recommendedActivities$recommender_lib_release().postValue(response.getRecommendedActivities());
        this.viewModel.hasGeniePlus$recommender_lib_release().postValue(response.getHasGeniePlus());
        this.viewModel.geniePlusFeatures$recommender_lib_release().postValue(response.getGeniePlusFeatures());
        this.viewModel.heightToggle$recommender_lib_release().postValue(response.getHeightConsiderationsSelected());
        this.viewModel.accessibilityToggle$recommender_lib_release().postValue(response.getShowAccessibilitySelected());
        this.viewModel.setBookingFlow$recommender_lib_release(response.getBookingFlow());
        r0<Integer> r0VarParkPassCount$recommender_lib_release2 = this.viewModel.parkPassCount$recommender_lib_release();
        V3Itinerary itinerary4 = response.getItinerary();
        if (itinerary4 != null && (items = itinerary4.getItems()) != null) {
            List list3 = items;
            if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                Iterator it3 = list3.iterator();
                while (it3.hasNext()) {
                    if (((ItineraryItem) it3.next()).getItemType() == ItineraryItem.ItemType.PP && (i2 = i2 + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            numValueOf2 = Integer.valueOf(i2);
        }
        r0VarParkPassCount$recommender_lib_release2.postValue(numValueOf2);
        this.viewModel.hasEnteredPark$recommender_lib_release().postValue(response.getHasEnteredPark());
        this.viewModel.getDynamicData$recommender_lib_release().postValue(response.getDynamicData());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object provideDashboardInfo(RecommenderGenieNextPlanDashboardListener recommenderGenieNextPlanDashboardListener, Continuation<? super Unit> continuation) {
        Object objG = q0.g(new C00082(recommenderGenieNextPlanDashboardListener, null), continuation);
        return objG == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objG : Unit.INSTANCE;
    }

    private final void provideDashboardInfoIfReady() {
        if (this.retrievedDashboardDocuments && this.retrievedItineraryDocuments && this.dataModelCallback != null) {
            if (getSharedPreferencesV2().getBoolean(RecommenderConstants.SHARED_PREFS_IGNORE_REFRESH_HOME_TILE, false)) {
                getSharedPreferencesV2().edit().putBoolean(RecommenderConstants.SHARED_PREFS_IGNORE_REFRESH_HOME_TILE, false).apply();
                return;
            }
            RecommenderGenieNextPlanDashboardListener recommenderGenieNextPlanDashboardListener = this.dataModelCallback;
            if (recommenderGenieNextPlanDashboardListener != null) {
                this.retrievedDashboardDocuments = false;
                this.retrievedItineraryDocuments = false;
                kotlinx.coroutines.i.d(q0.a(g1.b()), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new RecommenderGenieNextPlanDashboardProviderImpl$provideDashboardInfoIfReady$1$1(this, recommenderGenieNextPlanDashboardListener, null), 3, (Object) null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object provideMockResponse(int i, RecommenderGenieNextPlanDashboardListener recommenderGenieNextPlanDashboardListener, Continuation<? super Unit> continuation) {
        C00091 c00091;
        RecommenderGenieNextPlanDashboardListener recommenderGenieNextPlanDashboardListener2;
        Object recommendedActivitiesList;
        int i2;
        if (continuation instanceof C00091) {
            c00091 = (C00091) continuation;
            int i3 = c00091.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c00091.label = i3 - Integer.MIN_VALUE;
            } else {
                c00091 = new C00091(continuation);
            }
        } else {
            c00091 = new C00091(continuation);
        }
        Object obj = c00091.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = c00091.label;
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj);
            recommenderGenieNextPlanDashboardListener2 = recommenderGenieNextPlanDashboardListener;
            c00091.L$0 = recommenderGenieNextPlanDashboardListener2;
            c00091.I$0 = i;
            c00091.label = 1;
            recommendedActivitiesList = getRecommendedActivitiesList(false, c00091);
            if (recommendedActivitiesList == coroutine_suspended) {
                return coroutine_suspended;
            }
            i2 = i;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i2 = c00091.I$0;
            RecommenderGenieNextPlanDashboardListener recommenderGenieNextPlanDashboardListener3 = (RecommenderGenieNextPlanDashboardListener) c00091.L$0;
            ResultKt.throwOnFailure(obj);
            recommendedActivitiesList = obj;
            recommenderGenieNextPlanDashboardListener2 = recommenderGenieNextPlanDashboardListener3;
        }
        List list = (List) recommendedActivitiesList;
        switch (i2) {
            case 1:
                String drawableFolder = getDrawableFolder(this.context.getResources().getDisplayMetrics().density);
                t<RecommenderGenieNextPlanDataRefreshResult> tVar = new t<RecommenderGenieNextPlanDataRefreshResult>() { // from class: com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieNextPlanDashboardProviderImpl$provideMockResponse$response$1
                };
                tVar.setResult(new RecommenderGenieNextPlanDataRefreshResult(true, new RecommenderGenieNextPlanDataModelImpl(CollectionsKt.emptyList(), retrieveDashboardType(RecommenderConstants.DASHBOARD_NEXT_PLANS_NOT_LOGGED_IN), false, false, drawableFolder, this.context, this.time, this.dateTimeUtils, this.recommenderThemer, this.facilityManager, this.viewModel, this.picassoUtils, this.appVersionUtils, list, this.crashHelper)));
                tVar.setResult(true);
                recommenderGenieNextPlanDashboardListener2.onChange(tVar);
                break;
            case 2:
                String drawableFolder2 = getDrawableFolder(this.context.getResources().getDisplayMetrics().density);
                t<RecommenderGenieNextPlanDataRefreshResult> tVar2 = new t<RecommenderGenieNextPlanDataRefreshResult>() { // from class: com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieNextPlanDashboardProviderImpl$provideMockResponse$response$2
                };
                DashboardTypeData dashboardTypeDataRetrieveDashboardType = retrieveDashboardType(RecommenderConstants.DASHBOARD_NEXT_PLANS_NOT_ONBOARDED);
                GetItineraryResponse getItineraryResponse = new GetItineraryResponse(false, new Itinerary(new ArrayList(), DATE_2021_03_24, MOCK_ITINERARY_ID_00001, (List) null, (List) null, (Boolean) null, (Boolean) null, (Boolean) null, 248, (DefaultConstructorMarker) null), (LinkedGuest[]) null, Boxing.boxBoolean(false));
                tVar2.setResult(new RecommenderGenieNextPlanDataRefreshResult(true, new RecommenderGenieNextPlanDataModelImpl(getItineraryResponse.getItinerary().getItems(), dashboardTypeDataRetrieveDashboardType, true, getItineraryResponse.getHasOnboarded(), drawableFolder2, this.context, this.time, this.dateTimeUtils, this.recommenderThemer, this.facilityManager, this.viewModel, this.picassoUtils, this.appVersionUtils, list, this.crashHelper)));
                tVar2.setResult(true);
                recommenderGenieNextPlanDashboardListener2.onChange(tVar2);
                break;
            case 3:
                String drawableFolder3 = getDrawableFolder(this.context.getResources().getDisplayMetrics().density);
                t<RecommenderGenieNextPlanDataRefreshResult> tVar3 = new t<RecommenderGenieNextPlanDataRefreshResult>() { // from class: com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieNextPlanDashboardProviderImpl$provideMockResponse$response$3
                };
                DashboardTypeData dashboardTypeDataRetrieveDashboardType2 = retrieveDashboardType(RecommenderConstants.DASHBOARD_NEXT_PLANS_FUTURE_PLANS);
                GetItineraryResponse getItineraryResponse2 = new GetItineraryResponse(false, new Itinerary(CollectionsKt.mutableListOf(new ItineraryItem[]{new ItineraryItem(MOCK_ITINERARY_ID_ITEM_1, true, (String) null, MOCK_EXPERIENCE_ID_RESTAURANT_1, (String) null, (Boolean) null, ItineraryItem.ItemType.TSR, (ItineraryItem.ItemSubType) null, (Boolean) null, (Boolean) null, new DateTimeRange(DATE_2021_04_28, (String) null, TIME_7_00_PM, (String) null, 10, (DefaultConstructorMarker) null), (DateTimeRange) null, (DateTimeRange) null, (String[]) null, (Resort) null, (V3ItineraryItemConflict) null, (ItineraryQueuePosition) null, (Integer) null, (String) null, (EAExperience) null, (NextAvailEAExperience) null, (Queue) null, (Boolean) null, (Boolean) null, (Note) null, (DineWalkUp) null, (MobileOrder) null, (Boolean) null, (Boolean) null, (V3WhyThis) null, (String) null, (ParkPassTicketCount) null, (Map) null, (Boolean) null, (Boolean) null, (String) null, (Double) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (ItineraryItem.ParkPassSlot) null, (List) null, -1100, 2047, (DefaultConstructorMarker) null), new ItineraryItem(MOCK_ITINERARY_ID_ITEM_2, true, (String) null, "80007944;entityType=theme-park", (String) null, (Boolean) null, ItineraryItem.ItemType.PP, (ItineraryItem.ItemSubType) null, (Boolean) null, (Boolean) null, (DateTimeRange) null, (DateTimeRange) null, new DateTimeRange(DATE_2021_04_28, DATE_2021_04_28, (String) null, (String) null, MOCK_QUEUE_CURRENT_ARRIVING_GROUP_START, (DefaultConstructorMarker) null), (String[]) null, (Resort) null, (V3ItineraryItemConflict) null, (ItineraryQueuePosition) null, (Integer) null, (String) null, (EAExperience) null, (NextAvailEAExperience) null, (Queue) null, (Boolean) null, (Boolean) null, (Note) null, (DineWalkUp) null, (MobileOrder) null, (Boolean) null, (Boolean) null, (V3WhyThis) null, (String) null, (ParkPassTicketCount) null, (Map) null, (Boolean) null, (Boolean) null, (String) null, (Double) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (ItineraryItem.ParkPassSlot) null, (List) null, -4172, 2047, (DefaultConstructorMarker) null)}), DATE_2021_03_24, MOCK_ITINERARY_ID_00001, (List) null, (List) null, (Boolean) null, (Boolean) null, (Boolean) null, 248, (DefaultConstructorMarker) null), (LinkedGuest[]) null, Boxing.boxBoolean(false));
                tVar3.setResult(new RecommenderGenieNextPlanDataRefreshResult(true, new RecommenderGenieNextPlanDataModelImpl(getItineraryResponse2.getItinerary().getItems(), dashboardTypeDataRetrieveDashboardType2, true, getItineraryResponse2.getHasOnboarded(), drawableFolder3, this.context, this.time, this.dateTimeUtils, this.recommenderThemer, this.facilityManager, this.viewModel, this.picassoUtils, this.appVersionUtils, list, this.crashHelper)));
                tVar3.setResult(true);
                recommenderGenieNextPlanDashboardListener2.onChange(tVar3);
                break;
            case 4:
                String drawableFolder4 = getDrawableFolder(this.context.getResources().getDisplayMetrics().density);
                t<RecommenderGenieNextPlanDataRefreshResult> tVar4 = new t<RecommenderGenieNextPlanDataRefreshResult>() { // from class: com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieNextPlanDashboardProviderImpl$provideMockResponse$response$4
                };
                DashboardTypeData dashboardTypeDataRetrieveDashboardType3 = retrieveDashboardType(RecommenderConstants.DASHBOARD_NEXT_PLANS_HAS_ONBOARDED);
                GetItineraryResponse getItineraryResponse3 = new GetItineraryResponse(true, new Itinerary(CollectionsKt.mutableListOf(new ItineraryItem[]{new ItineraryItem(MOCK_ITINERARY_ID_ITEM_1, false, (String) null, MOCK_EXPERIENCE_ID_RESTAURANT_2, (String) null, (Boolean) null, ItineraryItem.ItemType.MOR, (ItineraryItem.ItemSubType) null, (Boolean) null, (Boolean) null, new DateTimeRange((String) null, (String) null, TIME_11_15_AM, TIME_11_45_AM, 3, (DefaultConstructorMarker) null), (DateTimeRange) null, (DateTimeRange) null, (String[]) null, (Resort) null, (V3ItineraryItemConflict) null, (ItineraryQueuePosition) null, (Integer) null, (String) null, (EAExperience) null, (NextAvailEAExperience) null, (Queue) null, (Boolean) null, (Boolean) null, (Note) null, (DineWalkUp) null, (MobileOrder) null, (Boolean) null, (Boolean) null, (V3WhyThis) null, (String) null, (ParkPassTicketCount) null, (Map) null, (Boolean) null, (Boolean) null, (String) null, (Double) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (ItineraryItem.ParkPassSlot) null, (List) null, -1100, 2047, (DefaultConstructorMarker) null), new ItineraryItem(MOCK_ITINERARY_ID_ITEM_2, false, (String) null, MOCK_EXPERIENCE_ID_ENTERTAINMENT_2, (String) null, (Boolean) null, ItineraryItem.ItemType.STANDBY, (ItineraryItem.ItemSubType) null, (Boolean) null, (Boolean) null, new DateTimeRange((String) null, (String) null, TIME_10_00_AM, TIME_10_30_AM, 3, (DefaultConstructorMarker) null), (DateTimeRange) null, (DateTimeRange) null, (String[]) null, (Resort) null, (V3ItineraryItemConflict) null, (ItineraryQueuePosition) null, (Integer) null, (String) null, (EAExperience) null, (NextAvailEAExperience) null, (Queue) null, (Boolean) null, (Boolean) null, (Note) null, (DineWalkUp) null, (MobileOrder) null, (Boolean) null, (Boolean) null, (V3WhyThis) null, (String) null, (ParkPassTicketCount) null, (Map) null, (Boolean) null, (Boolean) null, (String) null, (Double) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (ItineraryItem.ParkPassSlot) null, (List) null, -1100, 2047, (DefaultConstructorMarker) null), new ItineraryItem(MOCK_ITINERARY_ID_ITEM_3, false, (String) null, MOCK_EXPERIENCE_ID_ATTRACTION_4, (String) null, (Boolean) null, ItineraryItem.ItemType.VQ, (ItineraryItem.ItemSubType) null, (Boolean) null, (Boolean) null, (DateTimeRange) null, (DateTimeRange) null, (DateTimeRange) null, (String[]) null, (Resort) null, (V3ItineraryItemConflict) null, (ItineraryQueuePosition) null, (Integer) null, (String) null, (EAExperience) null, (NextAvailEAExperience) null, new Queue((String) null, (String) null, (Integer) null, (Integer) null, Boxing.boxBoolean(false), MOCK_EXPERIENCE_ID_ATTRACTION_4, TIME_22_00_00, (String) null, Boxing.boxInt(45), (Integer) null, (QueueDayPhase) null, (String) null, (Boolean) null, (Boolean) null, (String) null, (Boolean) null, (Boolean) null, 130703, (DefaultConstructorMarker) null), (Boolean) null, (Boolean) null, (Note) null, (DineWalkUp) null, (MobileOrder) null, (Boolean) null, (Boolean) null, (V3WhyThis) null, (String) null, (ParkPassTicketCount) null, (Map) null, (Boolean) null, (Boolean) null, (String) null, (Double) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (ItineraryItem.ParkPassSlot) null, (List) null, -2097228, 2047, (DefaultConstructorMarker) null)}), DATE_2020_12_24, MOCK_ITINERARY_ID_00001, (List) null, (List) null, (Boolean) null, (Boolean) null, (Boolean) null, 248, (DefaultConstructorMarker) null), (LinkedGuest[]) null, Boxing.boxBoolean(false));
                tVar4.setResult(new RecommenderGenieNextPlanDataRefreshResult(true, new RecommenderGenieNextPlanDataModelImpl(getItineraryResponse3.getItinerary().getItems(), dashboardTypeDataRetrieveDashboardType3, true, getItineraryResponse3.getHasOnboarded(), drawableFolder4, this.context, this.time, this.dateTimeUtils, this.recommenderThemer, this.facilityManager, this.viewModel, this.picassoUtils, this.appVersionUtils, list, this.crashHelper)));
                tVar4.setResult(true);
                recommenderGenieNextPlanDashboardListener2.onChange(tVar4);
                break;
            case 5:
                String drawableFolder5 = getDrawableFolder(this.context.getResources().getDisplayMetrics().density);
                t<RecommenderGenieNextPlanDataRefreshResult> tVar5 = new t<RecommenderGenieNextPlanDataRefreshResult>() { // from class: com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieNextPlanDashboardProviderImpl$provideMockResponse$response$5
                };
                DashboardTypeData dashboardTypeDataRetrieveDashboardType4 = retrieveDashboardType(RecommenderConstants.DASHBOARD_NEXT_PLANS_HAS_ONBOARDED);
                DateTimeRange dateTimeRange = new DateTimeRange((String) null, (String) null, TIME_5_00_PM, (String) null, 11, (DefaultConstructorMarker) null);
                DateTimeRange dateTimeRange2 = new DateTimeRange((String) null, (String) null, TIME_7_00_PM, (String) null, 11, (DefaultConstructorMarker) null);
                GetItineraryResponse getItineraryResponse4 = new GetItineraryResponse(true, new Itinerary(CollectionsKt.mutableListOf(new ItineraryItem[]{new ItineraryItem(MOCK_ITINERARY_ID_ITEM_1, false, (String) null, MOCK_EXPERIENCE_ID_ATTRACTION_4, (String) null, (Boolean) null, ItineraryItem.ItemType.VQ, (ItineraryItem.ItemSubType) null, (Boolean) null, (Boolean) null, (DateTimeRange) null, (DateTimeRange) null, (DateTimeRange) null, (String[]) null, (Resort) null, (V3ItineraryItemConflict) null, new ItineraryQueuePosition(new Queue(MOCK_QUEUE_ID, "Rise of the Resistance", Boxing.boxInt(MOCK_QUEUE_CURRENT_ARRIVING_GROUP_START), Boxing.boxInt(MOCK_QUEUE_CURRENT_ARRIVING_GROUP_END), (Boolean) null, MOCK_EXPERIENCE_ID_ATTRACTION_4, (String) null, "wdw.virtual-queue_content-page.1_0.en_us.vq_evergreen", (Integer) null, (Integer) null, (QueueDayPhase) null, (String) null, (Boolean) null, (Boolean) null, (String) null, (Boolean) null, (Boolean) null, 130560, (DefaultConstructorMarker) null), MOCK_QUEUE_POSITION_ID_HASH, Boxing.boxBoolean(false), TIME_7_00_PM, (Integer) null, MOCK_QUEUE_ID, Boxing.boxInt(MOCK_QUEUE_POSITION_PROGRESS), (String) null, Boxing.boxInt(MOCK_QUEUE_POSITION_990), (Boolean) null, (String) null, QueueBoardingGroupType.PRIMARY, Boxing.boxInt(40), (Boolean) null, (String) null, (ItineraryQueuePosition.VQPositionDisplayFields) null, 57488, (DefaultConstructorMarker) null), (Integer) null, (String) null, (EAExperience) null, (NextAvailEAExperience) null, new Queue((String) null, (String) null, (Integer) null, (Integer) null, Boxing.boxBoolean(false), MOCK_EXPERIENCE_ID_ATTRACTION_4, (String) null, (String) null, (Integer) null, (Integer) null, (QueueDayPhase) null, (String) null, (Boolean) null, (Boolean) null, (String) null, (Boolean) null, (Boolean) null, 131023, (DefaultConstructorMarker) null), (Boolean) null, (Boolean) null, (Note) null, (DineWalkUp) null, (MobileOrder) null, (Boolean) null, (Boolean) null, (V3WhyThis) null, (String) null, (ParkPassTicketCount) null, (Map) null, (Boolean) null, (Boolean) null, (String) null, (Double) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (ItineraryItem.ParkPassSlot) null, (List) null, -2162764, 2047, (DefaultConstructorMarker) null), new ItineraryItem(MOCK_ITINERARY_ID_ITEM_2, true, (String) null, MOCK_EXPERIENCE_ID_RESTAURANT_3, (String) null, (Boolean) null, ItineraryItem.ItemType.WUDP, (ItineraryItem.ItemSubType) null, (Boolean) null, (Boolean) null, dateTimeRange, (DateTimeRange) null, (DateTimeRange) null, (String[]) null, (Resort) null, (V3ItineraryItemConflict) null, (ItineraryQueuePosition) null, Boxing.boxInt(5), (String) null, (EAExperience) null, (NextAvailEAExperience) null, (Queue) null, (Boolean) null, (Boolean) null, (Note) null, (DineWalkUp) null, (MobileOrder) null, (Boolean) null, (Boolean) null, (V3WhyThis) null, (String) null, (ParkPassTicketCount) null, (Map) null, (Boolean) null, (Boolean) null, (String) null, (Double) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (ItineraryItem.ParkPassSlot) null, (List) null, -132172, 2047, (DefaultConstructorMarker) null), new ItineraryItem(MOCK_ITINERARY_ID_ITEM_3, false, (String) null, MOCK_EXPERIENCE_ID_MERCHANDISE_FACILITY_1, (String) null, (Boolean) null, ItineraryItem.ItemType.NDRE, (ItineraryItem.ItemSubType) null, (Boolean) null, (Boolean) null, dateTimeRange2, (DateTimeRange) null, (DateTimeRange) null, (String[]) null, (Resort) null, (V3ItineraryItemConflict) null, (ItineraryQueuePosition) null, Boxing.boxInt(45), (String) null, (EAExperience) null, (NextAvailEAExperience) null, (Queue) null, (Boolean) null, (Boolean) null, (Note) null, (DineWalkUp) null, (MobileOrder) null, (Boolean) null, (Boolean) null, (V3WhyThis) null, (String) null, (ParkPassTicketCount) null, (Map) null, (Boolean) null, (Boolean) null, (String) null, (Double) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (ItineraryItem.ParkPassSlot) null, (List) null, -132172, 2047, (DefaultConstructorMarker) null)}), DATE_2020_12_24, MOCK_ITINERARY_ID_00001, (List) null, (List) null, (Boolean) null, (Boolean) null, (Boolean) null, 248, (DefaultConstructorMarker) null), (LinkedGuest[]) null, Boxing.boxBoolean(false));
                tVar5.setResult(new RecommenderGenieNextPlanDataRefreshResult(true, new RecommenderGenieNextPlanDataModelImpl(getItineraryResponse4.getItinerary().getItems(), dashboardTypeDataRetrieveDashboardType4, true, getItineraryResponse4.getHasOnboarded(), drawableFolder5, this.context, this.time, this.dateTimeUtils, this.recommenderThemer, this.facilityManager, this.viewModel, this.picassoUtils, this.appVersionUtils, list, this.crashHelper)));
                tVar5.setResult(true);
                recommenderGenieNextPlanDashboardListener2.onChange(tVar5);
                break;
            case 6:
                String drawableFolder6 = getDrawableFolder(this.context.getResources().getDisplayMetrics().density);
                t<RecommenderGenieNextPlanDataRefreshResult> tVar6 = new t<RecommenderGenieNextPlanDataRefreshResult>() { // from class: com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieNextPlanDashboardProviderImpl$provideMockResponse$response$6
                };
                DashboardTypeData dashboardTypeDataRetrieveDashboardType5 = retrieveDashboardType(RecommenderConstants.DASHBOARD_NEXT_PLANS_HAS_ONBOARDED);
                DateTimeRange dateTimeRange3 = new DateTimeRange((String) null, (String) null, TIME_12_00_PM, TIME_1_00_AM, 3, (DefaultConstructorMarker) null);
                GetItineraryResponse getItineraryResponse5 = new GetItineraryResponse(true, new Itinerary(CollectionsKt.mutableListOf(new ItineraryItem[]{new ItineraryItem(MOCK_ITINERARY_ID_ITEM_1, false, (String) null, MOCK_EXPERIENCE_ID_ATTRACTION_1, (String) null, (Boolean) null, ItineraryItem.ItemType.VQ, (ItineraryItem.ItemSubType) null, (Boolean) null, (Boolean) null, (DateTimeRange) null, (DateTimeRange) null, (DateTimeRange) null, (String[]) null, (Resort) null, (V3ItineraryItemConflict) null, (ItineraryQueuePosition) null, (Integer) null, (String) null, (EAExperience) null, (NextAvailEAExperience) null, new Queue((String) null, (String) null, (Integer) null, (Integer) null, Boxing.boxBoolean(true), MOCK_EXPERIENCE_ID_ATTRACTION_1, (String) null, (String) null, (Integer) null, (Integer) null, (QueueDayPhase) null, (String) null, (Boolean) null, (Boolean) null, (String) null, (Boolean) null, (Boolean) null, 131023, (DefaultConstructorMarker) null), (Boolean) null, (Boolean) null, (Note) null, (DineWalkUp) null, (MobileOrder) null, (Boolean) null, (Boolean) null, (V3WhyThis) null, (String) null, (ParkPassTicketCount) null, (Map) null, (Boolean) null, (Boolean) null, (String) null, (Double) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (ItineraryItem.ParkPassSlot) null, (List) null, -2097228, 2047, (DefaultConstructorMarker) null), new ItineraryItem(MOCK_ITINERARY_ID_ITEM_2, false, (String) null, MOCK_EXPERIENCE_ID_ENTERTAINMENT, (String) null, (Boolean) null, ItineraryItem.ItemType.STANDBY, (ItineraryItem.ItemSubType) null, (Boolean) null, (Boolean) null, new DateTimeRange((String) null, (String) null, TIME_3_00_PM, (String) null, 11, (DefaultConstructorMarker) null), (DateTimeRange) null, (DateTimeRange) null, (String[]) null, (Resort) null, (V3ItineraryItemConflict) null, (ItineraryQueuePosition) null, Boxing.boxInt(40), (String) null, (EAExperience) null, (NextAvailEAExperience) null, (Queue) null, (Boolean) null, (Boolean) null, (Note) null, (DineWalkUp) null, (MobileOrder) null, (Boolean) null, (Boolean) null, (V3WhyThis) null, (String) null, (ParkPassTicketCount) null, (Map) null, (Boolean) null, (Boolean) null, (String) null, (Double) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (ItineraryItem.ParkPassSlot) null, (List) null, -132172, 2047, (DefaultConstructorMarker) null), new ItineraryItem(MOCK_ITINERARY_ID_ITEM_3, false, (String) null, MOCK_EXPERIENCE_ID_RESTAURANT_2, (String) null, (Boolean) null, ItineraryItem.ItemType.MO, (ItineraryItem.ItemSubType) null, (Boolean) null, (Boolean) null, dateTimeRange3, (DateTimeRange) null, (DateTimeRange) null, (String[]) null, (Resort) null, (V3ItineraryItemConflict) null, (ItineraryQueuePosition) null, (Integer) null, (String) null, (EAExperience) null, (NextAvailEAExperience) null, (Queue) null, (Boolean) null, (Boolean) null, (Note) null, (DineWalkUp) null, (MobileOrder) null, (Boolean) null, (Boolean) null, (V3WhyThis) null, (String) null, (ParkPassTicketCount) null, (Map) null, (Boolean) null, (Boolean) null, (String) null, (Double) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (ItineraryItem.ParkPassSlot) null, (List) null, -1100, 2047, (DefaultConstructorMarker) null)}), DATE_2020_12_24, MOCK_ITINERARY_ID_00001, (List) null, (List) null, (Boolean) null, (Boolean) null, (Boolean) null, 248, (DefaultConstructorMarker) null), (LinkedGuest[]) null, Boxing.boxBoolean(false));
                tVar6.setResult(new RecommenderGenieNextPlanDataRefreshResult(true, new RecommenderGenieNextPlanDataModelImpl(getItineraryResponse5.getItinerary().getItems(), dashboardTypeDataRetrieveDashboardType5, true, getItineraryResponse5.getHasOnboarded(), drawableFolder6, this.context, this.time, this.dateTimeUtils, this.recommenderThemer, this.facilityManager, this.viewModel, this.picassoUtils, this.appVersionUtils, list, this.crashHelper)));
                tVar6.setResult(true);
                recommenderGenieNextPlanDashboardListener2.onChange(tVar6);
                break;
            case 7:
                String drawableFolder7 = getDrawableFolder(this.context.getResources().getDisplayMetrics().density);
                t<RecommenderGenieNextPlanDataRefreshResult> tVar7 = new t<RecommenderGenieNextPlanDataRefreshResult>() { // from class: com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieNextPlanDashboardProviderImpl$provideMockResponse$response$7
                };
                DashboardTypeData dashboardTypeDataRetrieveDashboardType6 = retrieveDashboardType(RecommenderConstants.DASHBOARD_NEXT_PLANS_HAS_ONBOARDED);
                DateTimeRange dateTimeRange4 = new DateTimeRange((String) null, (String) null, TIME_9_15_AM, TIME_9_45_AM, 3, (DefaultConstructorMarker) null);
                EAExperience eAExperience = new EAExperience(MOCK_EXPERIENCE_ID_ATTRACTION_2, (Conflict[]) null, MOCK_PRODUCT_ID, new DateTimeRange((String) null, (String) null, TIME_12_00_PM, (String) null, 11, (DefaultConstructorMarker) null), Boxing.boxFloat(MOCK_PRICE_PERSON_5F), (Boolean) null, 34, (DefaultConstructorMarker) null);
                GetItineraryResponse getItineraryResponse6 = new GetItineraryResponse(true, new Itinerary(CollectionsKt.mutableListOf(new ItineraryItem[]{new ItineraryItem(MOCK_ITINERARY_ID_ITEM_1, false, (String) null, MOCK_EXPERIENCE_ID_ATTRACTION_3, (String) null, (Boolean) null, ItineraryItem.ItemType.STANDBY, (ItineraryItem.ItemSubType) null, (Boolean) null, (Boolean) null, (DateTimeRange) null, (DateTimeRange) null, (DateTimeRange) null, (String[]) null, (Resort) null, new V3ItineraryItemConflict(V3ItineraryItemConflictType.PROMPT_GUEST.getValue(), (ConflictBehavior) null, (ItineraryItem) null, 6, (DefaultConstructorMarker) null), (ItineraryQueuePosition) null, (Integer) null, (String) null, (EAExperience) null, (NextAvailEAExperience) null, (Queue) null, (Boolean) null, (Boolean) null, (Note) null, (DineWalkUp) null, (MobileOrder) null, (Boolean) null, (Boolean) null, (V3WhyThis) null, (String) null, (ParkPassTicketCount) null, (Map) null, (Boolean) null, (Boolean) null, (String) null, (Double) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (ItineraryItem.ParkPassSlot) null, (List) null, -32844, 2047, (DefaultConstructorMarker) null), new ItineraryItem(MOCK_ITINERARY_ID_ITEM_2, true, (String) null, MOCK_EXPERIENCE_ID_ATTRACTION_2, (String) null, (Boolean) null, ItineraryItem.ItemType.EA, (ItineraryItem.ItemSubType) null, (Boolean) null, (Boolean) null, dateTimeRange4, (DateTimeRange) null, (DateTimeRange) null, (String[]) null, (Resort) null, (V3ItineraryItemConflict) null, (ItineraryQueuePosition) null, (Integer) null, (String) null, eAExperience, (NextAvailEAExperience) null, (Queue) null, (Boolean) null, (Boolean) null, (Note) null, (DineWalkUp) null, (MobileOrder) null, (Boolean) null, (Boolean) null, (V3WhyThis) null, (String) null, (ParkPassTicketCount) null, (Map) null, (Boolean) null, (Boolean) null, (String) null, (Double) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (ItineraryItem.ParkPassSlot) null, (List) null, -525388, 2047, (DefaultConstructorMarker) null), new ItineraryItem(MOCK_ITINERARY_ID_ITEM_3, true, (String) null, MOCK_EXPERIENCE_ID_ATTRACTION_2, (String) null, (Boolean) null, ItineraryItem.ItemType.VQ, (ItineraryItem.ItemSubType) null, (Boolean) null, (Boolean) null, (DateTimeRange) null, (DateTimeRange) null, (DateTimeRange) null, (String[]) null, (Resort) null, (V3ItineraryItemConflict) null, new ItineraryQueuePosition(new Queue(MOCK_QUEUE_ID, MOCK_QUEUE_NAME, Boxing.boxInt(MOCK_QUEUE_CURRENT_ARRIVING_GROUP_START), Boxing.boxInt(MOCK_QUEUE_CURRENT_ARRIVING_GROUP_END), (Boolean) null, MOCK_EXPERIENCE_ID_ATTRACTION_2, (String) null, (String) null, (Integer) null, (Integer) null, (QueueDayPhase) null, (String) null, (Boolean) null, (Boolean) null, (String) null, (Boolean) null, (Boolean) null, 130560, (DefaultConstructorMarker) null), MOCK_QUEUE_POSITION_ID_HASH, Boxing.boxBoolean(false), TIME_4_25_PM, (Integer) null, MOCK_QUEUE_ID, Boxing.boxInt(MOCK_QUEUE_POSITION_PROGRESS), (String) null, Boxing.boxInt(MOCK_QUEUE_POSITION_990), (Boolean) null, (String) null, QueueBoardingGroupType.BACKUP, Boxing.boxInt(60), (Boolean) null, (String) null, (ItineraryQueuePosition.VQPositionDisplayFields) null, 57488, (DefaultConstructorMarker) null), (Integer) null, (String) null, (EAExperience) null, (NextAvailEAExperience) null, (Queue) null, (Boolean) null, (Boolean) null, (Note) null, (DineWalkUp) null, (MobileOrder) null, (Boolean) null, (Boolean) null, (V3WhyThis) null, (String) null, (ParkPassTicketCount) null, (Map) null, (Boolean) null, (Boolean) null, (String) null, (Double) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (ItineraryItem.ParkPassSlot) null, (List) null, -65612, 2047, (DefaultConstructorMarker) null)}), DATE_2020_12_24, MOCK_ITINERARY_ID_00001, (List) null, (List) null, (Boolean) null, (Boolean) null, (Boolean) null, 248, (DefaultConstructorMarker) null), (LinkedGuest[]) null, Boxing.boxBoolean(false));
                tVar7.setResult(new RecommenderGenieNextPlanDataRefreshResult(true, new RecommenderGenieNextPlanDataModelImpl(getItineraryResponse6.getItinerary().getItems(), dashboardTypeDataRetrieveDashboardType6, true, getItineraryResponse6.getHasOnboarded(), drawableFolder7, this.context, this.time, this.dateTimeUtils, this.recommenderThemer, this.facilityManager, this.viewModel, this.picassoUtils, this.appVersionUtils, list, this.crashHelper)));
                tVar7.setResult(true);
                recommenderGenieNextPlanDashboardListener2.onChange(tVar7);
                break;
            case 8:
                String drawableFolder8 = getDrawableFolder(this.context.getResources().getDisplayMetrics().density);
                t<RecommenderGenieNextPlanDataRefreshResult> tVar8 = new t<RecommenderGenieNextPlanDataRefreshResult>() { // from class: com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieNextPlanDashboardProviderImpl$provideMockResponse$response$8
                };
                ItineraryItem itineraryItem = new ItineraryItem(MOCK_ITINERARY_ID_ITEM_1, true, (String) null, "80007944;entityType=theme-park", (String) null, (Boolean) null, ItineraryItem.ItemType.PP, (ItineraryItem.ItemSubType) null, (Boolean) null, (Boolean) null, (DateTimeRange) null, (DateTimeRange) null, new DateTimeRange(DATE_2021_05_24, DATE_2021_05_29, (String) null, (String) null, MOCK_QUEUE_CURRENT_ARRIVING_GROUP_START, (DefaultConstructorMarker) null), (String[]) null, (Resort) null, (V3ItineraryItemConflict) null, (ItineraryQueuePosition) null, (Integer) null, (String) null, (EAExperience) null, (NextAvailEAExperience) null, (Queue) null, (Boolean) null, (Boolean) null, (Note) null, (DineWalkUp) null, (MobileOrder) null, (Boolean) null, (Boolean) null, (V3WhyThis) null, (String) null, (ParkPassTicketCount) null, (Map) null, (Boolean) null, (Boolean) null, (String) null, (Double) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (ItineraryItem.ParkPassSlot) null, (List) null, -4172, 2047, (DefaultConstructorMarker) null);
                DashboardTypeData dashboardTypeDataRetrieveDashboardType7 = retrieveDashboardType(RecommenderConstants.DASHBOARD_NEXT_PLANS_FUTURE_PLANS);
                GetItineraryResponse getItineraryResponse7 = new GetItineraryResponse(false, new Itinerary(CollectionsKt.mutableListOf(new ItineraryItem[]{itineraryItem}), DATE_2020_12_24, MOCK_ITINERARY_ID_00003, CollectionsKt.emptyList(), (List) null, (Boolean) null, (Boolean) null, (Boolean) null, PriorityOrderConstantsGenieCards.EXISTING_PLAN_NOTES_ORDER_LEVEL, (DefaultConstructorMarker) null), (LinkedGuest[]) null, Boxing.boxBoolean(false));
                tVar8.setResult(new RecommenderGenieNextPlanDataRefreshResult(true, new RecommenderGenieNextPlanDataModelImpl(getItineraryResponse7.getItinerary().getItems(), dashboardTypeDataRetrieveDashboardType7, true, getItineraryResponse7.getHasOnboarded(), drawableFolder8, this.context, this.time, this.dateTimeUtils, this.recommenderThemer, this.facilityManager, this.viewModel, this.picassoUtils, this.appVersionUtils, list, this.crashHelper)));
                tVar8.setResult(true);
                recommenderGenieNextPlanDashboardListener2.onChange(tVar8);
                break;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final DashboardTypeData retrieveDashboardType(String dashboardType) {
        DashboardTypeData dashboardTypeData = new DashboardTypeData();
        if (!this._useMockData) {
            return this.recommenderThemer.getDashboardType(dashboardType);
        }
        dashboardTypeData.setId(dashboardType);
        switch (dashboardType) {
            case "nextPlansHasOnboarded":
                dashboardTypeData.setTitle(DB_TODAY_PLAN_TITLE);
                dashboardTypeData.setBackgroundGradientEnd("#D4E8FF");
                dashboardTypeData.setBackgroundGradientStart("#F0F0FF");
                dashboardTypeData.setBottomBackgroundImageType(DB_ONBOARDING_BACKGROUND_IMAGE_TYPE);
                dashboardTypeData.setMiddleBackgroundImageType(DB_ONBOARDING_BACKGROUND_IMAGE_TYPE);
                dashboardTypeData.setTopBackgroundImageType(DB_ONBOARDING_BACKGROUND_IMAGE_TYPE);
                dashboardTypeData.setSecondaryCTATitle(DB_MY_GENIE_DAY_SECONDARY_CTA_TITLE);
                return dashboardTypeData;
            case "nextPlansNotOnboardedFuturePlans":
                dashboardTypeData.setTitle(DB_MY_FUTURE_PLAN_TITLE);
                dashboardTypeData.setSecondaryCTATitle(DB_VIEW_ALL_CTA_TITLE);
                dashboardTypeData.setSecondaryCTADeeplink(DB_SECONDARY_CTA_DEEP_LINK);
                dashboardTypeData.setBackgroundGradientEnd(DB_BACKGROUND_GRADIENT_END);
                dashboardTypeData.setBackgroundGradientStart(DB_BACKGROUND_GRADIENTE_START);
                dashboardTypeData.setBottomBackgroundImageType(DB_ONBOARDING_BACKGROUND_IMAGE_TYPE);
                dashboardTypeData.setMiddleBackgroundImageType(DB_ONBOARDING_BACKGROUND_IMAGE_TYPE);
                dashboardTypeData.setTopBackgroundImageType(DB_ONBOARDING_BACKGROUND_IMAGE_TYPE);
                dashboardTypeData.setOnboardingBackgroundGradientEnd(DB_ONBOARDING_BACKGROUND_GRADIENT_END);
                dashboardTypeData.setOnboardingBackgroundGradientStart(DB_ONBOARDING_BACKGROUND_GRADIENT_START);
                dashboardTypeData.setOnboardingBackgroundImageType(DB_ONBOARDING_BACKGROUND_IMAGE_TYPE);
                dashboardTypeData.setOnboardingBackgroundImageUrl(DB_ONBOARDING_BACKGROUND_URL);
                dashboardTypeData.setOnboardingDarkMode(Boolean.TRUE);
                dashboardTypeData.setOnboardingPrimaryCTATitle(DB_ONBOARDING_PRIMARY_CTA_TITLE);
                dashboardTypeData.setOnboardingPrimaryCTADeeplink(DB_ONBOARDING_PRIMARY_CTA_DEEP_LINK);
                dashboardTypeData.setOnboardingSecondaryCTATitle(DB_ONBOARDING_SECONDARY_CTA_TITLE);
                dashboardTypeData.setOnboardingSecondaryCTADeeplink(DB_ONBOARDING_SECONDARY_CTA_DEEP_LINK);
                dashboardTypeData.setOnboardingTitle(DB_ONBOARDING_TITLE_FUTURE_PLANS);
                dashboardTypeData.setOnboardingSubtitle(DB_ONBOARDING_SUB_TITLE_FUTURE_PLANS);
                return dashboardTypeData;
            case "nextPlansNotOnboarded":
                dashboardTypeData.setTitle(DB_TODAY_PLAN_TITLE);
                dashboardTypeData.setBackgroundGradientEnd(DB_BACKGROUND_GRADIENT_END);
                dashboardTypeData.setBackgroundGradientStart(DB_BACKGROUND_GRADIENTE_START);
                dashboardTypeData.setBottomBackgroundImageType(DB_ONBOARDING_BACKGROUND_IMAGE_TYPE);
                dashboardTypeData.setMiddleBackgroundImageType(DB_ONBOARDING_BACKGROUND_IMAGE_TYPE);
                dashboardTypeData.setTopBackgroundImageType(DB_ONBOARDING_BACKGROUND_IMAGE_TYPE);
                dashboardTypeData.setOnboardingBackgroundGradientEnd(DB_ONBOARDING_BACKGROUND_GRADIENT_END);
                dashboardTypeData.setOnboardingBackgroundGradientStart(DB_ONBOARDING_BACKGROUND_GRADIENT_START);
                dashboardTypeData.setOnboardingBackgroundImageType(DB_ONBOARDING_BACKGROUND_IMAGE_TYPE);
                dashboardTypeData.setOnboardingBackgroundImageUrl(DB_ONBOARDING_BACKGROUND_URL);
                dashboardTypeData.setOnboardingDarkMode(Boolean.TRUE);
                dashboardTypeData.setOnboardingPrimaryCTATitle(DB_ONBOARDING_PRIMARY_CTA_TITLE);
                dashboardTypeData.setOnboardingPrimaryCTADeeplink(DB_ONBOARDING_PRIMARY_CTA_DEEP_LINK);
                dashboardTypeData.setOnboardingSecondaryCTATitle(DB_ONBOARDING_SECONDARY_CTA_TITLE);
                dashboardTypeData.setOnboardingSecondaryCTADeeplink(DB_ONBOARDING_SECONDARY_CTA_DEEP_LINK);
                dashboardTypeData.setOnboardingTitle(DB_ONBOARDING_TITLE_NOT_ONBOARDING);
                dashboardTypeData.setOnboardingSubtitle(DB_ONBOARDING_SUB_TITLE_NOT_ONBOARDING);
                return dashboardTypeData;
            case "nextPlansNotLoggedIn":
                dashboardTypeData.setBackgroundGradientEnd(DB_BACKGROUND_GRADIENT_END);
                dashboardTypeData.setBackgroundGradientStart(DB_BACKGROUND_GRADIENTE_START);
                dashboardTypeData.setDarkMode(false);
                dashboardTypeData.setOnboardingBackgroundGradientEnd(DB_ONBOARDING_BACKGROUND_GRADIENT_END);
                dashboardTypeData.setOnboardingBackgroundGradientStart(DB_ONBOARDING_BACKGROUND_GRADIENT_START);
                dashboardTypeData.setOnboardingBackgroundImageType(DB_ONBOARDING_BACKGROUND_IMAGE_TYPE);
                dashboardTypeData.setOnboardingBackgroundImageUrl(DB_ONBOARDING_BACKGROUND_URL);
                dashboardTypeData.setOnboardingDarkMode(Boolean.TRUE);
                dashboardTypeData.setOnboardingPrimaryCTATitle(DB_ONBOARDING_PRIMARY_CTA_TITLE);
                dashboardTypeData.setOnboardingPrimaryCTADeeplink(DB_ONBOARDING_PRIMARY_CTA_DEEP_LINK);
                dashboardTypeData.setOnboardingSecondaryCTATitle(DB_ONBOARDING_SECONDARY_CTA_TITLE);
                dashboardTypeData.setOnboardingSecondaryCTADeeplink(DB_ONBOARDING_SECONDARY_CTA_DEEP_LINK);
                dashboardTypeData.setOnboardingTitle(DB_ONBOARDING_TITLE_NOT_LOGGED_IN);
                dashboardTypeData.setOnboardingSubtitle(DB_ONBOARDING_SUB_TITLE_NOT_LOGGED_IN);
                return dashboardTypeData;
            default:
                if (dashboardType.equals(RecommenderConstants.DASHBOARD_NEXT_PLANS_HAS_ONBOARDED)) {
                    dashboardTypeData.setTitle(DB_TODAY_PLAN_TITLE);
                    dashboardTypeData.setBackgroundGradientEnd("#D4E8FF");
                    dashboardTypeData.setBackgroundGradientStart("#F0F0FF");
                    dashboardTypeData.setBottomBackgroundImageType(DB_ONBOARDING_BACKGROUND_IMAGE_TYPE);
                    dashboardTypeData.setMiddleBackgroundImageType(DB_ONBOARDING_BACKGROUND_IMAGE_TYPE);
                    dashboardTypeData.setTopBackgroundImageType(DB_ONBOARDING_BACKGROUND_IMAGE_TYPE);
                    dashboardTypeData.setSecondaryCTATitle(DB_MY_GENIE_DAY_SECONDARY_CTA_TITLE);
                    return dashboardTypeData;
                }
                return dashboardTypeData;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean shouldAddIDCParkPass(ItineraryItem parkPassItineraryItem, Date existingItineraryItemDate) {
        String startDate;
        DateTimeRange arrivalTimeRange = parkPassItineraryItem.getArrivalTimeRange();
        Date serverDate$default = null;
        Date serverDate$default2 = (arrivalTimeRange == null || (startDate = arrivalTimeRange.getStartDate()) == null) ? null : IDateTimeUtils.parseServerDate$default(this.dateTimeUtils, startDate, (String) null, 2, (Object) null);
        if (existingItineraryItemDate != null) {
            IDateTimeUtils iDateTimeUtils = this.dateTimeUtils;
            long time = existingItineraryItemDate.getTime();
            TimeZone timeZoneF = this.time.F();
            Intrinsics.checkNotNullExpressionValue(timeZoneF, "getTimeZone(...)");
            serverDate$default = IDateTimeUtils.parseServerDate$default(this.dateTimeUtils, iDateTimeUtils.formatServerDate(time, "yyyy-MM-dd", timeZoneF), (String) null, 2, (Object) null);
        }
        if (serverDate$default == null) {
            return true;
        }
        if (serverDate$default2 != null) {
            return this.time.J(serverDate$default2.getTime(), serverDate$default.getTime());
        }
        return false;
    }

    static /* synthetic */ boolean shouldAddIDCParkPass$default(RecommenderGenieNextPlanDashboardProviderImpl recommenderGenieNextPlanDashboardProviderImpl, ItineraryItem itineraryItem, Date date, int i, Object obj) {
        if ((i & 2) != 0) {
            date = null;
        }
        return recommenderGenieNextPlanDashboardProviderImpl.shouldAddIDCParkPass(itineraryItem, date);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void userNotAuthenticatedResponse(RecommenderGenieNextPlanDashboardListener callback) {
        String drawableFolder = getDrawableFolder(this.context.getResources().getDisplayMetrics().density);
        DashboardTypeData dashboardTypeDataRetrieveDashboardType = retrieveDashboardType(RecommenderConstants.DASHBOARD_NEXT_PLANS_NOT_LOGGED_IN);
        t<RecommenderGenieNextPlanDataRefreshResult> tVar = new t<RecommenderGenieNextPlanDataRefreshResult>() { // from class: com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieNextPlanDashboardProviderImpl$userNotAuthenticatedResponse$response$1
        };
        tVar.setResult(new RecommenderGenieNextPlanDataRefreshResult(true, new RecommenderGenieNextPlanDataModelImpl(CollectionsKt.emptyList(), dashboardTypeDataRetrieveDashboardType, false, false, drawableFolder, this.context, this.time, this.dateTimeUtils, this.recommenderThemer, this.facilityManager, this.viewModel, this.picassoUtils, this.appVersionUtils, CollectionsKt.emptyList(), this.crashHelper)));
        tVar.setResult(true);
        callback.onChange(tVar);
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieNextPlanDashboardProvider
    public void getRecommenderGenieNextPlanDataModel(@NotNull RecommenderGenieNextPlanDashboardListener callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.dataModelCallback = callback;
        com.disney.wdpro.dash.g<DashboardData> gVar = this.dashboardDataResult;
        if (gVar != null) {
            gVar.H1();
        }
        com.disney.wdpro.dash.g<DashboardData> dashboardDocumentResult = this.recommenderThemer.getDashboardDocumentResult();
        dashboardDocumentResult.l1(new com.disney.wdpro.dash.a() { // from class: com.disney.wdpro.recommender.core.manager.dashboard.a
            public final void a(Object obj) {
                RecommenderGenieNextPlanDashboardProviderImpl.getRecommenderGenieNextPlanDataModel$lambda$0$0(this.a, (com.disney.wdpro.dash.g) obj);
            }
        });
        this.dashboardDataResult = dashboardDocumentResult;
        com.disney.wdpro.dash.g<ItineraryData> gVar2 = this.itineraryDataResult;
        if (gVar2 != null) {
            gVar2.H1();
        }
        com.disney.wdpro.dash.g<ItineraryData> itineraryDocumentResult = this.recommenderThemer.getItineraryDocumentResult();
        itineraryDocumentResult.l1(new com.disney.wdpro.dash.a() { // from class: com.disney.wdpro.recommender.core.manager.dashboard.b
            public final void a(Object obj) {
                RecommenderGenieNextPlanDashboardProviderImpl.getRecommenderGenieNextPlanDataModel$lambda$1$0(this.a, (com.disney.wdpro.dash.g) obj);
            }
        });
        this.itineraryDataResult = itineraryDocumentResult;
    }

    @NotNull
    public final SharedPreferences getSharedPreferencesV2() {
        SharedPreferences sharedPreferences = this.sharedPreferencesV2;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sharedPreferencesV2");
        return null;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieNextPlanDashboardProvider
    /* JADX INFO: renamed from: getUseMockData, reason: from getter */
    public boolean get_useMockData() {
        return this._useMockData;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieNextPlanDashboardProvider
    /* JADX INFO: renamed from: getUseMockOnboardingMaxCount, reason: from getter */
    public boolean get_useMockOnboardingMaxCount() {
        return this._useMockOnboardingMaxCount;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieNextPlanDashboardProvider
    /* JADX INFO: renamed from: getUseMockTimer, reason: from getter */
    public boolean get_useMockTimer() {
        return this._useMockTimer;
    }

    public final void setSharedPreferencesV2(@NotNull SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "<set-?>");
        this.sharedPreferencesV2 = sharedPreferences;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieNextPlanDashboardProvider
    public void setUseMockData(boolean z) {
        this._useMockData = z;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieNextPlanDashboardProvider
    public void setUseMockOnboardingMaxCount(boolean z) {
        this._useMockOnboardingMaxCount = z;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieNextPlanDashboardProvider
    public void setUseMockTimer(boolean z) {
        this._useMockTimer = z;
    }
}
