package com.disney.wdpro.recommender.ui.itinerary;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.j0;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.recommender.cms.database.dto.model.RecommenderGeniePlusPurchaseReminderSection;
import com.disney.wdpro.recommender.cms.database.dto.model.RecommenderGpPurchaseReminderCard;
import com.disney.wdpro.recommender.cms.database.dto.model.RecommenderGpPurchaseReminderHeader;
import com.disney.wdpro.recommender.cms.myday_banners.ll_bundle_banner.RecommenderLLBundleBannerContentRepository;
import com.disney.wdpro.recommender.cms.myday_banners.premier_banner.RecommenderPremierBannerContentRepository;
import com.disney.wdpro.recommender.cms.passes.plan_data.RecommenderPlanDataContent;
import com.disney.wdpro.recommender.cms.passes.plan_data.RecommenderPlanDataRepository;
import com.disney.wdpro.recommender.cms.recommended_activities.RecommenderRAActivityContent;
import com.disney.wdpro.recommender.cms.recommended_activities.RecommenderRAContentRepository;
import com.disney.wdpro.recommender.cms.reminder_cards.RecommenderReminderCardContent;
import com.disney.wdpro.recommender.cms.reminder_cards.RecommenderReminderCardContentRepository;
import com.disney.wdpro.recommender.core.RecommenderOnboardingPassthroughParamsCacheImpl;
import com.disney.wdpro.recommender.core.analytics.GlobalAnalytics;
import com.disney.wdpro.recommender.core.analytics.itinerary.RecommenderAnalyticsCardClickTypeInfo;
import com.disney.wdpro.recommender.core.analytics.itinerary.RecommenderDayOfArrivalReminderCardAnalyticsHelper;
import com.disney.wdpro.recommender.core.analytics.itinerary.RecommenderLLBundleBannerAnalyticsHelper;
import com.disney.wdpro.recommender.core.analytics.itinerary.RecommenderPreArrivalReminderCardAnalyticsHelper;
import com.disney.wdpro.recommender.core.analytics.itinerary.RecommenderPremierPassBannerAnalyticsHelper;
import com.disney.wdpro.recommender.core.analytics.itinerary.RecommenderRACardAnalyticsHelper;
import com.disney.wdpro.recommender.core.extensions.ThrowableExtensionsKt;
import com.disney.wdpro.recommender.core.utils.DateTimeUtils;
import com.disney.wdpro.recommender.domain.genie_day.RecommenderGenieDay;
import com.disney.wdpro.recommender.domain.genie_day.RecommenderItinerary;
import com.disney.wdpro.recommender.domain.genie_day.RecommenderMultivariateData;
import com.disney.wdpro.recommender.domain.genie_day.model.RecommenderReminderType;
import com.disney.wdpro.recommender.domain.genie_day.reminder.RecommenderReminderRepository;
import com.disney.wdpro.recommender.domain.genie_day.usecase.RecommenderFormatReminderDeeplinkUseCase;
import com.disney.wdpro.recommender.domain.genie_day.usecase.RecommenderGetGenieDayDataUseCase;
import com.disney.wdpro.recommender.domain.lightning_lane_banners.RecommenderClearLLBundleBannerInteractionsUseCase;
import com.disney.wdpro.recommender.domain.lightning_lane_banners.RecommenderHideLLBundleBannerUseCase;
import com.disney.wdpro.recommender.domain.lightning_lane_banners.RecommenderIsLLBundleBannerVisibleUseCase;
import com.disney.wdpro.recommender.domain.recommended_activities.RecommenderClearRAInteractionsUseCase;
import com.disney.wdpro.recommender.domain.recommended_activities.RecommenderHideRAUseCase;
import com.disney.wdpro.recommender.domain.recommended_activities.RecommenderIsRAVisibleUseCase;
import com.disney.wdpro.recommender.domain.recommended_activities.RecommenderRecommendedActivities;
import com.disney.wdpro.recommender.services.RecommenderServiceConstants;
import com.disney.wdpro.recommender.services.utils.IDateTimeUtils;
import com.disney.wdpro.recommender.ui.common.factory.RecommenderUIStateFactory;
import com.disney.wdpro.recommender.ui.itinerary.factory.RecommenderMyDayStateFactory;
import com.disney.wdpro.recommender.ui.itinerary.model.RecommenderMyDayState;
import com.disney.wdpro.recommender.ui.itinerary.model.RecommenderMyDayViewModelEvents;
import com.disney.wdpro.recommender.ui.itinerary.reporting.RecommenderItineraryNewRelicReporter;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.support.dashboard.Action;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.TimeZone;
import javax.inject.Inject;
import javax.inject.Named;
import javax.inject.Provider;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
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
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000È\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b+\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001Bý\u0001\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010#\u001a\u00020\"\u0012\u0006\u0010%\u001a\u00020$\u0012\u0006\u0010'\u001a\u00020&\u0012\u0006\u0010)\u001a\u00020(\u0012\u0006\u0010+\u001a\u00020*\u0012\u0006\u0010-\u001a\u00020,\u0012\u0006\u0010/\u001a\u00020.\u0012\u0006\u00101\u001a\u000200\u0012\u0006\u00103\u001a\u000202\u0012\u0006\u00105\u001a\u000204\u0012\u0006\u00107\u001a\u000206\u0012\u0006\u00109\u001a\u000208\u0012\u000e\b\u0001\u0010<\u001a\b\u0012\u0004\u0012\u00020;0:¢\u0006\u0004\b=\u0010>J\u0012\u0010@\u001a\u0004\u0018\u00010?H\u0082@¢\u0006\u0004\b@\u0010AJ \u0010F\u001a\n\u0012\u0004\u0012\u00020E\u0018\u00010D2\u0006\u0010C\u001a\u00020BH\u0082@¢\u0006\u0004\bF\u0010GJ\u0017\u0010K\u001a\u00020J2\u0006\u0010I\u001a\u00020HH\u0002¢\u0006\u0004\bK\u0010LJ\"\u0010N\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010M\u0018\u00010D2\u0006\u0010C\u001a\u00020BH\u0082@¢\u0006\u0004\bN\u0010GJ\u0017\u0010O\u001a\u00020J2\u0006\u0010I\u001a\u00020HH\u0002¢\u0006\u0004\bO\u0010LJ(\u0010Q\u001a\b\u0012\u0004\u0012\u00020M0D2\u0010\u0010P\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010M\u0018\u00010DH\u0082@¢\u0006\u0004\bQ\u0010RJ\u001c\u0010U\u001a\u0004\u0018\u00010S2\b\u0010T\u001a\u0004\u0018\u00010SH\u0082@¢\u0006\u0004\bU\u0010VJ\u0017\u0010X\u001a\u00020W2\u0006\u0010T\u001a\u00020SH\u0002¢\u0006\u0004\bX\u0010YJ\u0019\u0010[\u001a\u0004\u0018\u00010Z2\u0006\u0010C\u001a\u00020BH\u0002¢\u0006\u0004\b[\u0010\\J\u001f\u0010`\u001a\u00020J2\u0006\u0010^\u001a\u00020]2\u0006\u0010_\u001a\u00020;H\u0002¢\u0006\u0004\b`\u0010aJ!\u0010f\u001a\u00020J2\b\u0010c\u001a\u0004\u0018\u00010b2\u0006\u0010e\u001a\u00020dH\u0002¢\u0006\u0004\bf\u0010gJ!\u0010i\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010h\u0018\u00010D2\u0006\u0010C\u001a\u00020BH\u0002¢\u0006\u0004\bi\u0010jJ&\u0010l\u001a\b\u0012\u0004\u0012\u00020h0D2\u000e\u0010k\u001a\n\u0012\u0004\u0012\u00020h\u0018\u00010DH\u0082@¢\u0006\u0004\bl\u0010RJ\u0017\u0010m\u001a\u00020J2\u0006\u0010I\u001a\u00020HH\u0002¢\u0006\u0004\bm\u0010LJ\u000f\u0010o\u001a\u00020nH\u0002¢\u0006\u0004\bo\u0010pJ#\u0010s\u001a\u00020J2\b\b\u0002\u0010q\u001a\u00020n2\n\b\u0002\u0010r\u001a\u0004\u0018\u00010S¢\u0006\u0004\bs\u0010tJ\u0017\u0010v\u001a\u00020J2\b\u0010u\u001a\u0004\u0018\u00010;¢\u0006\u0004\bv\u0010wJ\r\u0010x\u001a\u00020J¢\u0006\u0004\bx\u0010yJ\r\u0010z\u001a\u00020J¢\u0006\u0004\bz\u0010yJ\u0017\u0010|\u001a\u00020J2\b\u0010{\u001a\u0004\u0018\u00010;¢\u0006\u0004\b|\u0010wJ\r\u0010}\u001a\u00020J¢\u0006\u0004\b}\u0010yR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010~R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u007fR\u0015\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0007\u0010\u0080\u0001R\u0015\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\t\u0010\u0081\u0001R\u0015\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000b\u0010\u0082\u0001R\u0015\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\r\u0010\u0083\u0001R!\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0011\u0010\u0084\u0001R\u0015\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0013\u0010\u0085\u0001R\u0015\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0015\u0010\u0086\u0001R\u0015\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0017\u0010\u0087\u0001R\u0015\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0019\u0010\u0088\u0001R\u0015\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001b\u0010\u0089\u0001R\u0015\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001d\u0010\u008a\u0001R\u0015\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001f\u0010\u008b\u0001R\u0015\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b!\u0010\u008c\u0001R\u0015\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b#\u0010\u008d\u0001R\u0015\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b%\u0010\u008e\u0001R\u0015\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b'\u0010\u008f\u0001R\u0015\u0010)\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b)\u0010\u0090\u0001R\u0015\u0010+\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b+\u0010\u0091\u0001R\u0015\u0010-\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b-\u0010\u0092\u0001R\u0015\u0010/\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b/\u0010\u0093\u0001R\u0015\u00101\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b1\u0010\u0094\u0001R\u0015\u00103\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b3\u0010\u0095\u0001R\u0015\u00105\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b5\u0010\u0096\u0001R\u0015\u00107\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b7\u0010\u0097\u0001R\u0015\u00109\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b9\u0010\u0098\u0001R\u001b\u0010<\u001a\b\u0012\u0004\u0012\u00020;0:8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b<\u0010\u0099\u0001R\u001e\u0010\u009b\u0001\u001a\t\u0012\u0004\u0012\u00020\u00100\u009a\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u009c\u0001R\u001f\u0010\u009f\u0001\u001a\n\u0012\u0005\u0012\u00030\u009e\u00010\u009d\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009f\u0001\u0010 \u0001R\u0019\u0010¡\u0001\u001a\u00020B8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¡\u0001\u0010¢\u0001R+\u0010£\u0001\u001a\u0004\u0018\u00010W8\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b£\u0001\u0010¤\u0001\u001a\u0006\b¥\u0001\u0010¦\u0001\"\u0006\b§\u0001\u0010¨\u0001R\u001b\u0010¬\u0001\u001a\t\u0012\u0004\u0012\u00020\u00100©\u00018F¢\u0006\b\u001a\u0006\bª\u0001\u0010«\u0001R\u001c\u0010¯\u0001\u001a\n\u0012\u0005\u0012\u00030\u009e\u00010\u009d\u00018F¢\u0006\b\u001a\u0006\b\u00ad\u0001\u0010®\u0001¨\u0006°\u0001"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderMyDayViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/recommender/domain/genie_day/usecase/RecommenderGetGenieDayDataUseCase;", "getGenieDayDataUseCase", "Lcom/disney/wdpro/recommender/cms/reminder_cards/RecommenderReminderCardContentRepository;", "recommenderReminderCardContentRepository", "Lcom/disney/wdpro/recommender/domain/recommended_activities/RecommenderHideRAUseCase;", "saveHideRAUseCase", "Lcom/disney/wdpro/recommender/domain/recommended_activities/RecommenderClearRAInteractionsUseCase;", "clearRAInteractionsUseCase", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/recommender/core/RecommenderOnboardingPassthroughParamsCacheImpl;", "sharedPassthroughParams", "Lcom/disney/wdpro/recommender/ui/common/factory/RecommenderUIStateFactory;", "Lcom/disney/wdpro/recommender/ui/itinerary/factory/RecommenderMyDayStateFactory$RecommenderMyDayStateConfig;", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderMyDayState;", "stateFactory", "Lcom/disney/wdpro/recommender/domain/genie_day/usecase/RecommenderFormatReminderDeeplinkUseCase;", "formatReminderDeeplink", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderDayOfArrivalReminderCardAnalyticsHelper;", "dayOfArrivalReminderCardAnalyticsHelper", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderPreArrivalReminderCardAnalyticsHelper;", "preArrivalReminderCardAnalyticsHelper", "Lcom/disney/wdpro/recommender/ui/itinerary/reporting/RecommenderItineraryNewRelicReporter;", "newRelicReporter", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderRACardAnalyticsHelper;", "recommenderRACardAnalyticsHelper", "Lcom/disney/wdpro/recommender/domain/recommended_activities/RecommenderIsRAVisibleUseCase;", "isRAVisibleUseCase", "Lcom/disney/wdpro/recommender/cms/recommended_activities/RecommenderRAContentRepository;", "recommenderRAContentRepository", "Lcom/disney/wdpro/recommender/domain/genie_day/reminder/RecommenderReminderRepository;", "recommenderReminderRepository", "Lcom/disney/wdpro/recommender/cms/myday_banners/ll_bundle_banner/RecommenderLLBundleBannerContentRepository;", "recommenderBundleBannerContentRepository", "Lcom/disney/wdpro/recommender/core/analytics/GlobalAnalytics;", "globalAnalytics", "Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;", "dateTimeUtils", "Lcom/disney/wdpro/commons/x;", "time", "Lyn/m;", "facilityStatusRepository", "Lcom/disney/wdpro/recommender/domain/lightning_lane_banners/RecommenderHideLLBundleBannerUseCase;", "saveHideLLBundleBannerUseCase", "Lcom/disney/wdpro/recommender/domain/lightning_lane_banners/RecommenderIsLLBundleBannerVisibleUseCase;", "isLLBundleBannerVisibleUseCase", "Lcom/disney/wdpro/recommender/domain/lightning_lane_banners/RecommenderClearLLBundleBannerInteractionsUseCase;", "clearLLBundleBannerInteractionsUseCase", "Lcom/disney/wdpro/recommender/cms/myday_banners/premier_banner/RecommenderPremierBannerContentRepository;", "recommenderPremierBannerContentRepository", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderPremierPassBannerAnalyticsHelper;", "recommenderPremierPassBannerAnalyticsHelper", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderLLBundleBannerAnalyticsHelper;", "recommenderBundleBannerAnalyticsHelper", "Lcom/disney/wdpro/recommender/cms/passes/plan_data/RecommenderPlanDataRepository;", "planDataRepository", "Ljavax/inject/Provider;", "", "localizedTodayLabelProvider", "<init>", "(Lcom/disney/wdpro/recommender/domain/genie_day/usecase/RecommenderGetGenieDayDataUseCase;Lcom/disney/wdpro/recommender/cms/reminder_cards/RecommenderReminderCardContentRepository;Lcom/disney/wdpro/recommender/domain/recommended_activities/RecommenderHideRAUseCase;Lcom/disney/wdpro/recommender/domain/recommended_activities/RecommenderClearRAInteractionsUseCase;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/recommender/core/RecommenderOnboardingPassthroughParamsCacheImpl;Lcom/disney/wdpro/recommender/ui/common/factory/RecommenderUIStateFactory;Lcom/disney/wdpro/recommender/domain/genie_day/usecase/RecommenderFormatReminderDeeplinkUseCase;Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderDayOfArrivalReminderCardAnalyticsHelper;Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderPreArrivalReminderCardAnalyticsHelper;Lcom/disney/wdpro/recommender/ui/itinerary/reporting/RecommenderItineraryNewRelicReporter;Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderRACardAnalyticsHelper;Lcom/disney/wdpro/recommender/domain/recommended_activities/RecommenderIsRAVisibleUseCase;Lcom/disney/wdpro/recommender/cms/recommended_activities/RecommenderRAContentRepository;Lcom/disney/wdpro/recommender/domain/genie_day/reminder/RecommenderReminderRepository;Lcom/disney/wdpro/recommender/cms/myday_banners/ll_bundle_banner/RecommenderLLBundleBannerContentRepository;Lcom/disney/wdpro/recommender/core/analytics/GlobalAnalytics;Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;Lcom/disney/wdpro/commons/x;Lyn/m;Lcom/disney/wdpro/recommender/domain/lightning_lane_banners/RecommenderHideLLBundleBannerUseCase;Lcom/disney/wdpro/recommender/domain/lightning_lane_banners/RecommenderIsLLBundleBannerVisibleUseCase;Lcom/disney/wdpro/recommender/domain/lightning_lane_banners/RecommenderClearLLBundleBannerInteractionsUseCase;Lcom/disney/wdpro/recommender/cms/myday_banners/premier_banner/RecommenderPremierBannerContentRepository;Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderPremierPassBannerAnalyticsHelper;Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderLLBundleBannerAnalyticsHelper;Lcom/disney/wdpro/recommender/cms/passes/plan_data/RecommenderPlanDataRepository;Ljavax/inject/Provider;)V", "Lcom/disney/wdpro/recommender/cms/passes/plan_data/RecommenderPlanDataContent;", "getPlanData", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderGenieDay;", "myDayModel", "", "Lcom/disney/wdpro/recommender/cms/myday_banners/premier_banner/RecommenderPremierBannerSectionContent;", "getPremierBannerContentOrNull", "(Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderGenieDay;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/support/dashboard/Action$DeepLink;", "destination", "", "onPremierBannerTap", "(Lcom/disney/wdpro/support/dashboard/Action$DeepLink;)V", "Lcom/disney/wdpro/recommender/cms/myday_banners/ll_bundle_banner/RecommenderLLBundleBannerSectionContent;", "getBundleBannersContentOrNull", "bundleBannerTap", "bundleBanners", "filterLLBundleBanner", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/util/Date;", RecommenderServiceConstants.DATE, "useOnBoardedDate", "(Ljava/util/Date;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "validateSelectedDate", "(Ljava/util/Date;)J", "Lcom/disney/wdpro/recommender/cms/reminder_cards/RecommenderReminderCardContent;", "getReminderCmsContentIfRemindersWhereReturned", "(Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderGenieDay;)Lcom/disney/wdpro/recommender/cms/reminder_cards/RecommenderReminderCardContent;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommenderGeniePlusPurchaseReminderSection$ReminderType;", "reminderType", "deeplink", "onGpReminderCardTapped", "(Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommenderGeniePlusPurchaseReminderSection$ReminderType;Ljava/lang/String;)V", "Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent;", "trackingContent", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderAnalyticsCardClickTypeInfo;", "clickTypeInfo", "trackAnalyticsCardClick", "(Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent;Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderAnalyticsCardClickTypeInfo;)V", "Lcom/disney/wdpro/recommender/cms/recommended_activities/RecommenderRAActivityContent;", "getRACmsContentIfRACardsWhereReturned", "(Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderGenieDay;)Ljava/util/List;", "rACards", "filterRecommendedActivities", "rATap", "", "isDayOf", "()Z", "useCache", "selectedDate", "getItinerary", "(ZLjava/util/Date;)V", "displayState", "onBundleRemoved", "(Ljava/lang/String;)V", "removeGpReminder", "()V", "onNewUser", "recommendedActivityType", "onRACardRemoveTapped", "listenWaitTimesForDestination", "Lcom/disney/wdpro/recommender/domain/genie_day/usecase/RecommenderGetGenieDayDataUseCase;", "Lcom/disney/wdpro/recommender/cms/reminder_cards/RecommenderReminderCardContentRepository;", "Lcom/disney/wdpro/recommender/domain/recommended_activities/RecommenderHideRAUseCase;", "Lcom/disney/wdpro/recommender/domain/recommended_activities/RecommenderClearRAInteractionsUseCase;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/recommender/core/RecommenderOnboardingPassthroughParamsCacheImpl;", "Lcom/disney/wdpro/recommender/ui/common/factory/RecommenderUIStateFactory;", "Lcom/disney/wdpro/recommender/domain/genie_day/usecase/RecommenderFormatReminderDeeplinkUseCase;", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderDayOfArrivalReminderCardAnalyticsHelper;", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderPreArrivalReminderCardAnalyticsHelper;", "Lcom/disney/wdpro/recommender/ui/itinerary/reporting/RecommenderItineraryNewRelicReporter;", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderRACardAnalyticsHelper;", "Lcom/disney/wdpro/recommender/domain/recommended_activities/RecommenderIsRAVisibleUseCase;", "Lcom/disney/wdpro/recommender/cms/recommended_activities/RecommenderRAContentRepository;", "Lcom/disney/wdpro/recommender/domain/genie_day/reminder/RecommenderReminderRepository;", "Lcom/disney/wdpro/recommender/cms/myday_banners/ll_bundle_banner/RecommenderLLBundleBannerContentRepository;", "Lcom/disney/wdpro/recommender/core/analytics/GlobalAnalytics;", "Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;", "Lcom/disney/wdpro/commons/x;", "Lyn/m;", "Lcom/disney/wdpro/recommender/domain/lightning_lane_banners/RecommenderHideLLBundleBannerUseCase;", "Lcom/disney/wdpro/recommender/domain/lightning_lane_banners/RecommenderIsLLBundleBannerVisibleUseCase;", "Lcom/disney/wdpro/recommender/domain/lightning_lane_banners/RecommenderClearLLBundleBannerInteractionsUseCase;", "Lcom/disney/wdpro/recommender/cms/myday_banners/premier_banner/RecommenderPremierBannerContentRepository;", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderPremierPassBannerAnalyticsHelper;", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderLLBundleBannerAnalyticsHelper;", "Lcom/disney/wdpro/recommender/cms/passes/plan_data/RecommenderPlanDataRepository;", "Ljavax/inject/Provider;", "Landroidx/lifecycle/r0;", "_myDayStateLiveData", "Landroidx/lifecycle/r0;", "Lym0/g;", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderMyDayViewModelEvents;", "_events", "Lym0/g;", "genieDay", "Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderGenieDay;", "itinerarySelectedDate", "Ljava/lang/Long;", "getItinerarySelectedDate$recommender_lib_release", "()Ljava/lang/Long;", "setItinerarySelectedDate$recommender_lib_release", "(Ljava/lang/Long;)V", "Landroidx/lifecycle/m0;", "getMyDayStateLiveData", "()Landroidx/lifecycle/m0;", "myDayStateLiveData", "getEvents", "()Lym0/g;", "events", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommenderMyDayViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderMyDayViewModel.kt\ncom/disney/wdpro/recommender/ui/itinerary/RecommenderMyDayViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,425:1\n1617#2,9:426\n1869#2:435\n1870#2:437\n1626#2:438\n1617#2,9:439\n1869#2:448\n1374#2:449\n1460#2,5:450\n1870#2:456\n1626#2:457\n774#2:458\n865#2,2:459\n1563#2:461\n1634#2,3:462\n1563#2:465\n1634#2,3:466\n774#2:469\n865#2,2:470\n1#3:436\n1#3:455\n*S KotlinDebug\n*F\n+ 1 RecommenderMyDayViewModel.kt\ncom/disney/wdpro/recommender/ui/itinerary/RecommenderMyDayViewModel\n*L\n178#1:426,9\n178#1:435\n178#1:437\n178#1:438\n197#1:439,9\n197#1:448\n198#1:449\n198#1:450,5\n197#1:456\n197#1:457\n222#1:458\n222#1:459,2\n258#1:461\n258#1:462,3\n346#1:465\n346#1:466,3\n366#1:469\n366#1:470,2\n178#1:436\n197#1:455\n*E\n"})
public final class RecommenderMyDayViewModel extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final ym0.g<RecommenderMyDayViewModelEvents> _events;

    @NotNull
    private final r0<RecommenderMyDayState> _myDayStateLiveData;

    @NotNull
    private final RecommenderClearLLBundleBannerInteractionsUseCase clearLLBundleBannerInteractionsUseCase;

    @NotNull
    private final RecommenderClearRAInteractionsUseCase clearRAInteractionsUseCase;

    @NotNull
    private final com.disney.wdpro.analytics.o crashHelper;

    @NotNull
    private final DateTimeUtils dateTimeUtils;

    @NotNull
    private final RecommenderDayOfArrivalReminderCardAnalyticsHelper dayOfArrivalReminderCardAnalyticsHelper;

    @NotNull
    private final yn.m facilityStatusRepository;

    @NotNull
    private final RecommenderFormatReminderDeeplinkUseCase formatReminderDeeplink;
    private RecommenderGenieDay genieDay;

    @NotNull
    private final RecommenderGetGenieDayDataUseCase getGenieDayDataUseCase;

    @NotNull
    private final GlobalAnalytics globalAnalytics;

    @NotNull
    private final RecommenderIsLLBundleBannerVisibleUseCase isLLBundleBannerVisibleUseCase;

    @NotNull
    private final RecommenderIsRAVisibleUseCase isRAVisibleUseCase;

    @Nullable
    private Long itinerarySelectedDate;

    @NotNull
    private final Provider<String> localizedTodayLabelProvider;

    @NotNull
    private final RecommenderItineraryNewRelicReporter newRelicReporter;

    @NotNull
    private final RecommenderPlanDataRepository planDataRepository;

    @NotNull
    private final RecommenderPreArrivalReminderCardAnalyticsHelper preArrivalReminderCardAnalyticsHelper;

    @NotNull
    private final RecommenderLLBundleBannerAnalyticsHelper recommenderBundleBannerAnalyticsHelper;

    @NotNull
    private final RecommenderLLBundleBannerContentRepository recommenderBundleBannerContentRepository;

    @NotNull
    private final RecommenderPremierBannerContentRepository recommenderPremierBannerContentRepository;

    @NotNull
    private final RecommenderPremierPassBannerAnalyticsHelper recommenderPremierPassBannerAnalyticsHelper;

    @NotNull
    private final RecommenderRACardAnalyticsHelper recommenderRACardAnalyticsHelper;

    @NotNull
    private final RecommenderRAContentRepository recommenderRAContentRepository;

    @NotNull
    private final RecommenderReminderCardContentRepository recommenderReminderCardContentRepository;

    @NotNull
    private final RecommenderReminderRepository recommenderReminderRepository;

    @NotNull
    private final RecommenderHideLLBundleBannerUseCase saveHideLLBundleBannerUseCase;

    @NotNull
    private final RecommenderHideRAUseCase saveHideRAUseCase;

    @NotNull
    private final RecommenderOnboardingPassthroughParamsCacheImpl sharedPassthroughParams;

    @NotNull
    private final RecommenderUIStateFactory<RecommenderMyDayStateFactory.RecommenderMyDayStateConfig, RecommenderMyDayState> stateFactory;

    @NotNull
    private final x time;

    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RecommenderGeniePlusPurchaseReminderSection.ReminderType.values().length];
            try {
                iArr[RecommenderGeniePlusPurchaseReminderSection.ReminderType.DAY_OF.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RecommenderGeniePlusPurchaseReminderSection.ReminderType.PRE_ARRIVAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.recommender.ui.itinerary.RecommenderMyDayViewModel$bundleBannerTap$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.recommender.ui.itinerary.RecommenderMyDayViewModel$bundleBannerTap$1", f = "RecommenderMyDayViewModel.kt", i = {}, l = {213}, m = "invokeSuspend", n = {}, s = {}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Action.DeepLink $destination;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Action.DeepLink deepLink, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$destination = deepLink;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RecommenderMyDayViewModel.this.new AnonymousClass1(this.$destination, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ym0.g gVar = RecommenderMyDayViewModel.this._events;
                RecommenderMyDayViewModelEvents.NavigateToDeeplink navigateToDeeplink = new RecommenderMyDayViewModelEvents.NavigateToDeeplink(this.$destination.getUrl());
                this.label = 1;
                if (gVar.p(navigateToDeeplink, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.recommender.ui.itinerary.RecommenderMyDayViewModel$filterLLBundleBanner$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.recommender.ui.itinerary.RecommenderMyDayViewModel", f = "RecommenderMyDayViewModel.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {224}, m = "filterLLBundleBanner", n = {"bundleBanners", "genieDayDate", "$this$filter$iv", "$this$filterTo$iv$iv", "destination$iv$iv", "element$iv$iv", "banner", "it", "$i$a$-let-RecommenderMyDayViewModel$filterLLBundleBanner$2", "$i$f$filter", "$i$f$filterTo", "$i$a$-filter-RecommenderMyDayViewModel$filterLLBundleBanner$2$1", "$i$a$-let-RecommenderMyDayViewModel$filterLLBundleBanner$2$1$1"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$6", "L$7", "L$8", "I$0", "I$1", "I$2", "I$3", "I$4"}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class C00101 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        int label;
        /* synthetic */ Object result;

        C00101(Continuation<? super C00101> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RecommenderMyDayViewModel.this.filterLLBundleBanner(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.recommender.ui.itinerary.RecommenderMyDayViewModel$filterRecommendedActivities$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.recommender.ui.itinerary.RecommenderMyDayViewModel", f = "RecommenderMyDayViewModel.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {367}, m = "filterRecommendedActivities", n = {"rACards", "genieDayDate", "$this$filter$iv", "$this$filterTo$iv$iv", "destination$iv$iv", "element$iv$iv", "recActivity", "$i$a$-let-RecommenderMyDayViewModel$filterRecommendedActivities$2", "$i$f$filter", "$i$f$filterTo", "$i$a$-filter-RecommenderMyDayViewModel$filterRecommendedActivities$2$1"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$6", "L$7", "I$0", "I$1", "I$2", "I$3"}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class C00111 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;
        /* synthetic */ Object result;

        C00111(Continuation<? super C00111> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RecommenderMyDayViewModel.this.filterRecommendedActivities(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.recommender.ui.itinerary.RecommenderMyDayViewModel$getBundleBannersContentOrNull$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.recommender.ui.itinerary.RecommenderMyDayViewModel", f = "RecommenderMyDayViewModel.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {RecommenderServiceConstants.STATUS_CODE_200}, m = "getBundleBannersContentOrNull", n = {"myDayModel", "$this$mapNotNull$iv", "$this$mapNotNullTo$iv$iv", "destination$iv$iv", "$this$forEach$iv$iv$iv", "element$iv$iv$iv", "element$iv$iv", "bundleBanner", "productContentId", RecommenderServiceConstants.FACILITY_IDS, "$i$f$mapNotNull", "$i$f$mapNotNullTo", "$i$f$forEach", "$i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv", "$i$a$-mapNotNull-RecommenderMyDayViewModel$getBundleBannersContentOrNull$2"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$6", "L$7", "L$8", "L$9", "L$10", "I$0", "I$1", "I$2", "I$3", "I$4"}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class C00121 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        C00121(Continuation<? super C00121> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RecommenderMyDayViewModel.this.getBundleBannersContentOrNull(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.recommender.ui.itinerary.RecommenderMyDayViewModel$getItinerary$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.recommender.ui.itinerary.RecommenderMyDayViewModel$getItinerary$1", f = "RecommenderMyDayViewModel.kt", i = {MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, ScanAndGoConstantsKt.TOTAL_COLONS_IN_PAYMENT_METHODS_ANALYTICS, ScanAndGoConstantsKt.TOTAL_COLONS_IN_PAYMENT_METHODS_ANALYTICS, ScanAndGoConstantsKt.TOTAL_COLONS_IN_PAYMENT_METHODS_ANALYTICS, ScanAndGoConstantsKt.TOTAL_COLONS_IN_PAYMENT_METHODS_ANALYTICS, ScanAndGoConstantsKt.TOTAL_COLONS_IN_PAYMENT_METHODS_ANALYTICS, ScanAndGoConstantsKt.TOTAL_COLONS_IN_PAYMENT_METHODS_ANALYTICS, ScanAndGoConstantsKt.TOTAL_COLONS_IN_PAYMENT_METHODS_ANALYTICS, ScanAndGoConstantsKt.TOTAL_COLONS_IN_PAYMENT_METHODS_ANALYTICS, ScanAndGoConstantsKt.TOTAL_COLONS_IN_PAYMENT_METHODS_ANALYTICS, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6}, l = {115, 128, 136, 137, 138, 139, 140}, m = "invokeSuspend", n = {"lastSelectedDate", "selectedFormattedDate", "lastSelectedDate", "selectedFormattedDate", "myDayModel", "rACmsContent", "reminderCmsContent", "$i$a$-onSuccess-RecommenderMyDayViewModel$getItinerary$1$1", "lastSelectedDate", "selectedFormattedDate", "myDayModel", "rACmsContent", "reminderCmsContent", "bundleBannersContent", "$i$a$-onSuccess-RecommenderMyDayViewModel$getItinerary$1$1", "lastSelectedDate", "selectedFormattedDate", "myDayModel", "rACmsContent", "reminderCmsContent", "bundleBannersContent", "filteredBundleBanners", "$i$a$-onSuccess-RecommenderMyDayViewModel$getItinerary$1$1", "lastSelectedDate", "selectedFormattedDate", "myDayModel", "rACmsContent", "reminderCmsContent", "bundleBannersContent", "filteredBundleBanners", "filteredRACards", "$i$a$-onSuccess-RecommenderMyDayViewModel$getItinerary$1$1", "lastSelectedDate", "selectedFormattedDate", "myDayModel", "rACmsContent", "reminderCmsContent", "bundleBannersContent", "filteredBundleBanners", "filteredRACards", "premierBannersContent", "$i$a$-onSuccess-RecommenderMyDayViewModel$getItinerary$1$1"}, s = {"L$0", "L$1", "L$0", "L$1", "L$4", "L$5", "L$6", "I$0", "L$0", "L$1", "L$4", "L$5", "L$6", "L$7", "I$0", "L$0", "L$1", "L$4", "L$5", "L$6", "L$7", "L$8", "I$0", "L$0", "L$1", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "I$0", "L$0", "L$1", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "I$0"}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class C00131 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Date $selectedDate;
        final /* synthetic */ boolean $useCache;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00131(Date date, boolean z, Continuation<? super C00131> continuation) {
            super(2, continuation);
            this.$selectedDate = date;
            this.$useCache = z;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RecommenderMyDayViewModel.this.new C00131(this.$selectedDate, this.$useCache, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0115 A[PHI: r2 r5 r6
  0x0115: PHI (r2v12 java.lang.String) = (r2v8 java.lang.String), (r2v22 java.lang.String) binds: [B:32:0x01a0, B:12:0x0102] A[DONT_GENERATE, DONT_INLINE]
  0x0115: PHI (r5v3 java.util.Date) = (r5v2 java.util.Date), (r5v6 java.util.Date) binds: [B:32:0x01a0, B:12:0x0102] A[DONT_GENERATE, DONT_INLINE]
  0x0115: PHI (r6v18 java.lang.Object) = (r6v6 java.lang.Object), (r6v27 java.lang.Object) binds: [B:32:0x01a0, B:12:0x0102] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:20:0x0138  */
        /* JADX WARN: Code duplicated, block: B:22:0x013e  */
        /* JADX WARN: Code duplicated, block: B:23:0x0143  */
        /* JADX WARN: Code duplicated, block: B:25:0x0156  */
        /* JADX WARN: Code duplicated, block: B:28:0x0169  */
        /* JADX WARN: Code duplicated, block: B:30:0x0188  */
        /* JADX WARN: Code duplicated, block: B:36:0x01ac  */
        /* JADX WARN: Code duplicated, block: B:38:0x01b8  */
        /* JADX WARN: Code duplicated, block: B:41:0x01c4  */
        /* JADX WARN: Code duplicated, block: B:44:0x01d5  */
        /* JADX WARN: Code duplicated, block: B:45:0x01dc  */
        /* JADX WARN: Code duplicated, block: B:49:0x01fd  */
        /* JADX WARN: Code duplicated, block: B:53:0x022a  */
        /* JADX WARN: Code duplicated, block: B:57:0x0265  */
        /* JADX WARN: Code duplicated, block: B:61:0x029c  */
        /* JADX WARN: Code duplicated, block: B:65:0x02d6  */
        /* JADX WARN: Code duplicated, block: B:69:0x0355  */
        /* JADX WARN: Code duplicated, block: B:71:0x0364  */
        /* JADX WARN: Code duplicated, block: B:74:0x0378  */
        public final Object invokeSuspend(Object obj) {
            Object objUseOnBoardedDate;
            Date date;
            RecommenderMyDayViewModel recommenderMyDayViewModel;
            Long lBoxLong;
            Long itinerarySelectedDate;
            String serverDate;
            Object obj2;
            Long itinerarySelectedDate2;
            long time;
            String str;
            Object obj3;
            RecommenderMyDayViewModel recommenderMyDayViewModel2;
            RecommenderGenieDay recommenderGenieDay;
            RecommenderGenieDay recommenderGenieDay2;
            RecommenderMultivariateData multivariateData;
            RecommenderReminderCardContent reminderCmsContentIfRemindersWhereReturned;
            List rACmsContentIfRACardsWhereReturned;
            List listFilterNotNull;
            Object bundleBannersContentOrNull;
            RecommenderReminderCardContent recommenderReminderCardContent;
            int i;
            Date date2;
            List list;
            Object objFilterLLBundleBanner;
            RecommenderReminderCardContent recommenderReminderCardContent2;
            List list2;
            Date date3;
            Object obj4;
            RecommenderGenieDay recommenderGenieDay3;
            List list3;
            RecommenderMyDayViewModel recommenderMyDayViewModel3;
            String str2;
            List list4;
            Object objFilterRecommendedActivities;
            List list5;
            List list6;
            Date date4;
            String str3;
            List list7;
            RecommenderReminderCardContent recommenderReminderCardContent3;
            List list8;
            Object premierBannerContentOrNull;
            int i2;
            List list9;
            Date date5;
            String str4;
            List list10;
            List list11;
            List list12;
            List list13;
            Object planData;
            List list14;
            RecommenderReminderCardContent recommenderReminderCardContent4;
            RecommenderGenieDay recommenderGenieDay4;
            Object obj5;
            List list15;
            String str5;
            RecommenderMyDayViewModel recommenderMyDayViewModel4;
            j0 j0Var;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    RecommenderMyDayViewModel recommenderMyDayViewModel5 = RecommenderMyDayViewModel.this;
                    Date date6 = this.$selectedDate;
                    this.label = 1;
                    objUseOnBoardedDate = recommenderMyDayViewModel5.useOnBoardedDate(date6, this);
                    if (objUseOnBoardedDate != coroutine_suspended) {
                        date = (Date) objUseOnBoardedDate;
                        recommenderMyDayViewModel = RecommenderMyDayViewModel.this;
                        if (date == null) {
                            itinerarySelectedDate2 = recommenderMyDayViewModel.getItinerarySelectedDate();
                            if (itinerarySelectedDate2 != null) {
                                time = itinerarySelectedDate2.longValue();
                            } else {
                                time = RecommenderMyDayViewModel.this.dateTimeUtils.serverTodayStart().getTime();
                            }
                            lBoxLong = Boxing.boxLong(time);
                        } else {
                            lBoxLong = Boxing.boxLong(recommenderMyDayViewModel.validateSelectedDate(date));
                        }
                        recommenderMyDayViewModel.setItinerarySelectedDate$recommender_lib_release(lBoxLong);
                        itinerarySelectedDate = RecommenderMyDayViewModel.this.getItinerarySelectedDate();
                        if (itinerarySelectedDate != null) {
                            RecommenderMyDayViewModel recommenderMyDayViewModel6 = RecommenderMyDayViewModel.this;
                            long jLongValue = itinerarySelectedDate.longValue();
                            DateTimeUtils dateTimeUtils = recommenderMyDayViewModel6.dateTimeUtils;
                            TimeZone timeZoneF = recommenderMyDayViewModel6.time.F();
                            Intrinsics.checkNotNullExpressionValue(timeZoneF, "getTimeZone(...)");
                            serverDate = dateTimeUtils.formatServerDate(jLongValue, RecommenderServiceConstants.ITINERARY_DATE_FORMAT, timeZoneF);
                            if (serverDate == null) {
                                serverDate = "";
                            }
                        } else {
                            serverDate = "";
                        }
                        RecommenderGetGenieDayDataUseCase recommenderGetGenieDayDataUseCase = RecommenderMyDayViewModel.this.getGenieDayDataUseCase;
                        boolean z = this.$useCache;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(date);
                        this.L$1 = serverDate;
                        this.label = 2;
                        obj2 = recommenderGetGenieDayDataUseCase.invoke-0E7RQCE(z, serverDate, this);
                        if (obj2 != coroutine_suspended) {
                            str = serverDate;
                            obj3 = obj2;
                            recommenderMyDayViewModel2 = RecommenderMyDayViewModel.this;
                            if (Result.isSuccess-impl(obj3)) {
                                recommenderGenieDay = (RecommenderGenieDay) obj3;
                                recommenderMyDayViewModel2.genieDay = recommenderGenieDay;
                                recommenderGenieDay2 = recommenderMyDayViewModel2.genieDay;
                                if (recommenderGenieDay2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("genieDay");
                                    recommenderGenieDay2 = null;
                                }
                                multivariateData = recommenderGenieDay2.getMultivariateData();
                                if (multivariateData != null) {
                                    recommenderMyDayViewModel2.globalAnalytics.trackABTest(multivariateData);
                                }
                                reminderCmsContentIfRemindersWhereReturned = recommenderMyDayViewModel2.getReminderCmsContentIfRemindersWhereReturned(recommenderGenieDay);
                                rACmsContentIfRACardsWhereReturned = recommenderMyDayViewModel2.getRACmsContentIfRACardsWhereReturned(recommenderGenieDay);
                                if (rACmsContentIfRACardsWhereReturned != null) {
                                    listFilterNotNull = CollectionsKt.filterNotNull(rACmsContentIfRACardsWhereReturned);
                                } else {
                                    listFilterNotNull = null;
                                }
                                this.L$0 = SpillingKt.nullOutSpilledVariable(date);
                                this.L$1 = str;
                                this.L$2 = obj3;
                                this.L$3 = recommenderMyDayViewModel2;
                                this.L$4 = recommenderGenieDay;
                                this.L$5 = listFilterNotNull;
                                this.L$6 = reminderCmsContentIfRemindersWhereReturned;
                                this.I$0 = 0;
                                this.label = 3;
                                bundleBannersContentOrNull = recommenderMyDayViewModel2.getBundleBannersContentOrNull(recommenderGenieDay, this);
                                if (bundleBannersContentOrNull != coroutine_suspended) {
                                    Date date7 = date;
                                    recommenderReminderCardContent = reminderCmsContentIfRemindersWhereReturned;
                                    i = 0;
                                    date2 = date7;
                                    list = (List) bundleBannersContentOrNull;
                                    this.L$0 = SpillingKt.nullOutSpilledVariable(date2);
                                    this.L$1 = str;
                                    this.L$2 = obj3;
                                    this.L$3 = recommenderMyDayViewModel2;
                                    this.L$4 = recommenderGenieDay;
                                    this.L$5 = listFilterNotNull;
                                    this.L$6 = recommenderReminderCardContent;
                                    this.L$7 = SpillingKt.nullOutSpilledVariable(list);
                                    this.I$0 = i;
                                    this.label = 4;
                                    objFilterLLBundleBanner = recommenderMyDayViewModel2.filterLLBundleBanner(list, this);
                                    if (objFilterLLBundleBanner != coroutine_suspended) {
                                        List list16 = listFilterNotNull;
                                        recommenderReminderCardContent2 = recommenderReminderCardContent;
                                        list2 = list;
                                        date3 = date2;
                                        obj4 = obj3;
                                        recommenderGenieDay3 = recommenderGenieDay;
                                        list3 = list16;
                                        String str6 = str;
                                        recommenderMyDayViewModel3 = recommenderMyDayViewModel2;
                                        str2 = str6;
                                        list4 = (List) objFilterLLBundleBanner;
                                        this.L$0 = SpillingKt.nullOutSpilledVariable(date3);
                                        this.L$1 = str2;
                                        this.L$2 = obj4;
                                        this.L$3 = recommenderMyDayViewModel3;
                                        this.L$4 = recommenderGenieDay3;
                                        this.L$5 = SpillingKt.nullOutSpilledVariable(list3);
                                        this.L$6 = recommenderReminderCardContent2;
                                        this.L$7 = SpillingKt.nullOutSpilledVariable(list2);
                                        this.L$8 = list4;
                                        this.I$0 = i;
                                        this.label = 5;
                                        objFilterRecommendedActivities = recommenderMyDayViewModel3.filterRecommendedActivities(list3, this);
                                        if (objFilterRecommendedActivities != coroutine_suspended) {
                                            RecommenderReminderCardContent recommenderReminderCardContent5 = recommenderReminderCardContent2;
                                            list5 = list2;
                                            list6 = list4;
                                            date4 = date3;
                                            str3 = str2;
                                            list7 = list3;
                                            recommenderReminderCardContent3 = recommenderReminderCardContent5;
                                            list8 = (List) objFilterRecommendedActivities;
                                            this.L$0 = SpillingKt.nullOutSpilledVariable(date4);
                                            this.L$1 = str3;
                                            this.L$2 = obj4;
                                            this.L$3 = recommenderMyDayViewModel3;
                                            this.L$4 = recommenderGenieDay3;
                                            this.L$5 = SpillingKt.nullOutSpilledVariable(list7);
                                            this.L$6 = recommenderReminderCardContent3;
                                            this.L$7 = SpillingKt.nullOutSpilledVariable(list5);
                                            this.L$8 = list6;
                                            this.L$9 = list8;
                                            this.I$0 = i;
                                            this.label = 6;
                                            premierBannerContentOrNull = recommenderMyDayViewModel3.getPremierBannerContentOrNull(recommenderGenieDay3, this);
                                            if (premierBannerContentOrNull != coroutine_suspended) {
                                                List list17 = list6;
                                                i2 = i;
                                                list9 = list8;
                                                date5 = date4;
                                                str4 = str3;
                                                list10 = list7;
                                                list11 = list5;
                                                list12 = list17;
                                                list13 = (List) premierBannerContentOrNull;
                                                this.L$0 = SpillingKt.nullOutSpilledVariable(date5);
                                                this.L$1 = str4;
                                                this.L$2 = obj4;
                                                this.L$3 = recommenderMyDayViewModel3;
                                                this.L$4 = recommenderGenieDay3;
                                                this.L$5 = SpillingKt.nullOutSpilledVariable(list10);
                                                this.L$6 = recommenderReminderCardContent3;
                                                this.L$7 = SpillingKt.nullOutSpilledVariable(list11);
                                                this.L$8 = list12;
                                                this.L$9 = list9;
                                                this.L$10 = list13;
                                                this.I$0 = i2;
                                                this.label = 7;
                                                planData = recommenderMyDayViewModel3.getPlanData(this);
                                                if (planData != coroutine_suspended) {
                                                    list14 = list12;
                                                    recommenderReminderCardContent4 = recommenderReminderCardContent3;
                                                    recommenderGenieDay4 = recommenderGenieDay3;
                                                    obj5 = obj4;
                                                    list15 = list13;
                                                    str5 = str4;
                                                    List list18 = list9;
                                                    RecommenderPlanDataContent recommenderPlanDataContent = (RecommenderPlanDataContent) planData;
                                                    r0 r0Var = recommenderMyDayViewModel3._myDayStateLiveData;
                                                    RecommenderUIStateFactory recommenderUIStateFactory = recommenderMyDayViewModel3.stateFactory;
                                                    RecommenderMyDayViewModel$getItinerary$1$1$2 recommenderMyDayViewModel$getItinerary$1$1$2 = new RecommenderMyDayViewModel$getItinerary$1$1$2(recommenderMyDayViewModel3);
                                                    RecommenderMyDayViewModel$getItinerary$1$1$3 recommenderMyDayViewModel$getItinerary$1$1$3 = new RecommenderMyDayViewModel$getItinerary$1$1$3(recommenderMyDayViewModel3);
                                                    RecommenderMyDayViewModel$getItinerary$1$1$4 recommenderMyDayViewModel$getItinerary$1$1$4 = new RecommenderMyDayViewModel$getItinerary$1$1$4(recommenderMyDayViewModel3);
                                                    RecommenderMyDayViewModel$getItinerary$1$1$5 recommenderMyDayViewModel$getItinerary$1$1$5 = new RecommenderMyDayViewModel$getItinerary$1$1$5(recommenderMyDayViewModel3);
                                                    RecommenderMyDayViewModel$getItinerary$1$1$6 recommenderMyDayViewModel$getItinerary$1$1$6 = new RecommenderMyDayViewModel$getItinerary$1$1$6(recommenderMyDayViewModel3);
                                                    RecommenderMyDayViewModel$getItinerary$1$1$7 recommenderMyDayViewModel$getItinerary$1$1$7 = new RecommenderMyDayViewModel$getItinerary$1$1$7(recommenderMyDayViewModel3);
                                                    RecommenderMyDayViewModel$getItinerary$1$1$8 recommenderMyDayViewModel$getItinerary$1$1$8 = new RecommenderMyDayViewModel$getItinerary$1$1$8(recommenderMyDayViewModel3);
                                                    Object obj6 = obj5;
                                                    RecommenderMyDayViewModel$getItinerary$1$1$9 recommenderMyDayViewModel$getItinerary$1$1$9 = new RecommenderMyDayViewModel$getItinerary$1$1$9(recommenderMyDayViewModel3);
                                                    Object obj7 = recommenderMyDayViewModel3.localizedTodayLabelProvider.get();
                                                    Intrinsics.checkNotNullExpressionValue(obj7, "get(...)");
                                                    r0Var.setValue(recommenderUIStateFactory.getUIStateFor(new RecommenderMyDayStateFactory.RecommenderMyDayStateConfig.DataLoaded(recommenderGenieDay4, recommenderReminderCardContent4, recommenderMyDayViewModel$getItinerary$1$1$2, recommenderMyDayViewModel$getItinerary$1$1$3, recommenderMyDayViewModel$getItinerary$1$1$4, recommenderMyDayViewModel$getItinerary$1$1$5, recommenderMyDayViewModel$getItinerary$1$1$6, list18, str5, list14, recommenderMyDayViewModel$getItinerary$1$1$7, recommenderMyDayViewModel$getItinerary$1$1$8, list15, recommenderMyDayViewModel$getItinerary$1$1$9, recommenderPlanDataContent, new TextWithAccessibility((String) obj7, (String) null, 2, (DefaultConstructorMarker) null))));
                                                    obj3 = obj6;
                                                    str = str5;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            recommenderMyDayViewModel4 = RecommenderMyDayViewModel.this;
                            j0Var = Result.exceptionOrNull-impl(obj3);
                            if (j0Var != null) {
                                recommenderMyDayViewModel4.crashHelper.recordHandledException(ThrowableExtensionsKt.asException(j0Var));
                                if ((j0Var instanceof j0) || j0Var.getStatusCode() != 401) {
                                    recommenderMyDayViewModel4._myDayStateLiveData.setValue(recommenderMyDayViewModel4.stateFactory.getUIStateFor(new RecommenderMyDayStateFactory.RecommenderMyDayStateConfig.ItineraryError(str)));
                                } else {
                                    recommenderMyDayViewModel4._myDayStateLiveData.setValue(RecommenderMyDayState.UserExpiredError.INSTANCE);
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    }
                    return coroutine_suspended;
                case MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX /* 1 */:
                    ResultKt.throwOnFailure(obj);
                    objUseOnBoardedDate = obj;
                    date = (Date) objUseOnBoardedDate;
                    recommenderMyDayViewModel = RecommenderMyDayViewModel.this;
                    if (date == null) {
                        itinerarySelectedDate2 = recommenderMyDayViewModel.getItinerarySelectedDate();
                        if (itinerarySelectedDate2 != null) {
                            time = itinerarySelectedDate2.longValue();
                        } else {
                            time = RecommenderMyDayViewModel.this.dateTimeUtils.serverTodayStart().getTime();
                        }
                        lBoxLong = Boxing.boxLong(time);
                    } else {
                        lBoxLong = Boxing.boxLong(recommenderMyDayViewModel.validateSelectedDate(date));
                    }
                    recommenderMyDayViewModel.setItinerarySelectedDate$recommender_lib_release(lBoxLong);
                    itinerarySelectedDate = RecommenderMyDayViewModel.this.getItinerarySelectedDate();
                    if (itinerarySelectedDate != null) {
                        RecommenderMyDayViewModel recommenderMyDayViewModel7 = RecommenderMyDayViewModel.this;
                        long jLongValue2 = itinerarySelectedDate.longValue();
                        DateTimeUtils dateTimeUtils2 = recommenderMyDayViewModel7.dateTimeUtils;
                        TimeZone timeZoneF2 = recommenderMyDayViewModel7.time.F();
                        Intrinsics.checkNotNullExpressionValue(timeZoneF2, "getTimeZone(...)");
                        serverDate = dateTimeUtils2.formatServerDate(jLongValue2, RecommenderServiceConstants.ITINERARY_DATE_FORMAT, timeZoneF2);
                        if (serverDate == null) {
                            serverDate = "";
                        }
                    } else {
                        serverDate = "";
                    }
                    RecommenderGetGenieDayDataUseCase recommenderGetGenieDayDataUseCase2 = RecommenderMyDayViewModel.this.getGenieDayDataUseCase;
                    boolean z2 = this.$useCache;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(date);
                    this.L$1 = serverDate;
                    this.label = 2;
                    obj2 = recommenderGetGenieDayDataUseCase2.invoke-0E7RQCE(z2, serverDate, this);
                    if (obj2 != coroutine_suspended) {
                        str = serverDate;
                        obj3 = obj2;
                        recommenderMyDayViewModel2 = RecommenderMyDayViewModel.this;
                        if (Result.isSuccess-impl(obj3)) {
                            recommenderGenieDay = (RecommenderGenieDay) obj3;
                            recommenderMyDayViewModel2.genieDay = recommenderGenieDay;
                            recommenderGenieDay2 = recommenderMyDayViewModel2.genieDay;
                            if (recommenderGenieDay2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("genieDay");
                                recommenderGenieDay2 = null;
                            }
                            multivariateData = recommenderGenieDay2.getMultivariateData();
                            if (multivariateData != null) {
                                recommenderMyDayViewModel2.globalAnalytics.trackABTest(multivariateData);
                            }
                            reminderCmsContentIfRemindersWhereReturned = recommenderMyDayViewModel2.getReminderCmsContentIfRemindersWhereReturned(recommenderGenieDay);
                            rACmsContentIfRACardsWhereReturned = recommenderMyDayViewModel2.getRACmsContentIfRACardsWhereReturned(recommenderGenieDay);
                            if (rACmsContentIfRACardsWhereReturned != null) {
                                listFilterNotNull = CollectionsKt.filterNotNull(rACmsContentIfRACardsWhereReturned);
                            } else {
                                listFilterNotNull = null;
                            }
                            this.L$0 = SpillingKt.nullOutSpilledVariable(date);
                            this.L$1 = str;
                            this.L$2 = obj3;
                            this.L$3 = recommenderMyDayViewModel2;
                            this.L$4 = recommenderGenieDay;
                            this.L$5 = listFilterNotNull;
                            this.L$6 = reminderCmsContentIfRemindersWhereReturned;
                            this.I$0 = 0;
                            this.label = 3;
                            bundleBannersContentOrNull = recommenderMyDayViewModel2.getBundleBannersContentOrNull(recommenderGenieDay, this);
                            if (bundleBannersContentOrNull != coroutine_suspended) {
                                Date date8 = date;
                                recommenderReminderCardContent = reminderCmsContentIfRemindersWhereReturned;
                                i = 0;
                                date2 = date8;
                                list = (List) bundleBannersContentOrNull;
                                this.L$0 = SpillingKt.nullOutSpilledVariable(date2);
                                this.L$1 = str;
                                this.L$2 = obj3;
                                this.L$3 = recommenderMyDayViewModel2;
                                this.L$4 = recommenderGenieDay;
                                this.L$5 = listFilterNotNull;
                                this.L$6 = recommenderReminderCardContent;
                                this.L$7 = SpillingKt.nullOutSpilledVariable(list);
                                this.I$0 = i;
                                this.label = 4;
                                objFilterLLBundleBanner = recommenderMyDayViewModel2.filterLLBundleBanner(list, this);
                                if (objFilterLLBundleBanner != coroutine_suspended) {
                                    List list19 = listFilterNotNull;
                                    recommenderReminderCardContent2 = recommenderReminderCardContent;
                                    list2 = list;
                                    date3 = date2;
                                    obj4 = obj3;
                                    recommenderGenieDay3 = recommenderGenieDay;
                                    list3 = list19;
                                    String str7 = str;
                                    recommenderMyDayViewModel3 = recommenderMyDayViewModel2;
                                    str2 = str7;
                                    list4 = (List) objFilterLLBundleBanner;
                                    this.L$0 = SpillingKt.nullOutSpilledVariable(date3);
                                    this.L$1 = str2;
                                    this.L$2 = obj4;
                                    this.L$3 = recommenderMyDayViewModel3;
                                    this.L$4 = recommenderGenieDay3;
                                    this.L$5 = SpillingKt.nullOutSpilledVariable(list3);
                                    this.L$6 = recommenderReminderCardContent2;
                                    this.L$7 = SpillingKt.nullOutSpilledVariable(list2);
                                    this.L$8 = list4;
                                    this.I$0 = i;
                                    this.label = 5;
                                    objFilterRecommendedActivities = recommenderMyDayViewModel3.filterRecommendedActivities(list3, this);
                                    if (objFilterRecommendedActivities != coroutine_suspended) {
                                        RecommenderReminderCardContent recommenderReminderCardContent6 = recommenderReminderCardContent2;
                                        list5 = list2;
                                        list6 = list4;
                                        date4 = date3;
                                        str3 = str2;
                                        list7 = list3;
                                        recommenderReminderCardContent3 = recommenderReminderCardContent6;
                                        list8 = (List) objFilterRecommendedActivities;
                                        this.L$0 = SpillingKt.nullOutSpilledVariable(date4);
                                        this.L$1 = str3;
                                        this.L$2 = obj4;
                                        this.L$3 = recommenderMyDayViewModel3;
                                        this.L$4 = recommenderGenieDay3;
                                        this.L$5 = SpillingKt.nullOutSpilledVariable(list7);
                                        this.L$6 = recommenderReminderCardContent3;
                                        this.L$7 = SpillingKt.nullOutSpilledVariable(list5);
                                        this.L$8 = list6;
                                        this.L$9 = list8;
                                        this.I$0 = i;
                                        this.label = 6;
                                        premierBannerContentOrNull = recommenderMyDayViewModel3.getPremierBannerContentOrNull(recommenderGenieDay3, this);
                                        if (premierBannerContentOrNull != coroutine_suspended) {
                                            List list110 = list6;
                                            i2 = i;
                                            list9 = list8;
                                            date5 = date4;
                                            str4 = str3;
                                            list10 = list7;
                                            list11 = list5;
                                            list12 = list110;
                                            list13 = (List) premierBannerContentOrNull;
                                            this.L$0 = SpillingKt.nullOutSpilledVariable(date5);
                                            this.L$1 = str4;
                                            this.L$2 = obj4;
                                            this.L$3 = recommenderMyDayViewModel3;
                                            this.L$4 = recommenderGenieDay3;
                                            this.L$5 = SpillingKt.nullOutSpilledVariable(list10);
                                            this.L$6 = recommenderReminderCardContent3;
                                            this.L$7 = SpillingKt.nullOutSpilledVariable(list11);
                                            this.L$8 = list12;
                                            this.L$9 = list9;
                                            this.L$10 = list13;
                                            this.I$0 = i2;
                                            this.label = 7;
                                            planData = recommenderMyDayViewModel3.getPlanData(this);
                                            if (planData != coroutine_suspended) {
                                                list14 = list12;
                                                recommenderReminderCardContent4 = recommenderReminderCardContent3;
                                                recommenderGenieDay4 = recommenderGenieDay3;
                                                obj5 = obj4;
                                                list15 = list13;
                                                str5 = str4;
                                                List list111 = list9;
                                                RecommenderPlanDataContent recommenderPlanDataContent2 = (RecommenderPlanDataContent) planData;
                                                r0 r0Var2 = recommenderMyDayViewModel3._myDayStateLiveData;
                                                RecommenderUIStateFactory recommenderUIStateFactory2 = recommenderMyDayViewModel3.stateFactory;
                                                RecommenderMyDayViewModel$getItinerary$1$1$2 recommenderMyDayViewModel$getItinerary$1$1$10 = new RecommenderMyDayViewModel$getItinerary$1$1$2(recommenderMyDayViewModel3);
                                                RecommenderMyDayViewModel$getItinerary$1$1$3 recommenderMyDayViewModel$getItinerary$1$1$11 = new RecommenderMyDayViewModel$getItinerary$1$1$3(recommenderMyDayViewModel3);
                                                RecommenderMyDayViewModel$getItinerary$1$1$4 recommenderMyDayViewModel$getItinerary$1$1$12 = new RecommenderMyDayViewModel$getItinerary$1$1$4(recommenderMyDayViewModel3);
                                                RecommenderMyDayViewModel$getItinerary$1$1$5 recommenderMyDayViewModel$getItinerary$1$1$13 = new RecommenderMyDayViewModel$getItinerary$1$1$5(recommenderMyDayViewModel3);
                                                RecommenderMyDayViewModel$getItinerary$1$1$6 recommenderMyDayViewModel$getItinerary$1$1$14 = new RecommenderMyDayViewModel$getItinerary$1$1$6(recommenderMyDayViewModel3);
                                                RecommenderMyDayViewModel$getItinerary$1$1$7 recommenderMyDayViewModel$getItinerary$1$1$15 = new RecommenderMyDayViewModel$getItinerary$1$1$7(recommenderMyDayViewModel3);
                                                RecommenderMyDayViewModel$getItinerary$1$1$8 recommenderMyDayViewModel$getItinerary$1$1$16 = new RecommenderMyDayViewModel$getItinerary$1$1$8(recommenderMyDayViewModel3);
                                                Object obj8 = obj5;
                                                RecommenderMyDayViewModel$getItinerary$1$1$9 recommenderMyDayViewModel$getItinerary$1$1$17 = new RecommenderMyDayViewModel$getItinerary$1$1$9(recommenderMyDayViewModel3);
                                                Object obj9 = recommenderMyDayViewModel3.localizedTodayLabelProvider.get();
                                                Intrinsics.checkNotNullExpressionValue(obj9, "get(...)");
                                                r0Var2.setValue(recommenderUIStateFactory2.getUIStateFor(new RecommenderMyDayStateFactory.RecommenderMyDayStateConfig.DataLoaded(recommenderGenieDay4, recommenderReminderCardContent4, recommenderMyDayViewModel$getItinerary$1$1$10, recommenderMyDayViewModel$getItinerary$1$1$11, recommenderMyDayViewModel$getItinerary$1$1$12, recommenderMyDayViewModel$getItinerary$1$1$13, recommenderMyDayViewModel$getItinerary$1$1$14, list111, str5, list14, recommenderMyDayViewModel$getItinerary$1$1$15, recommenderMyDayViewModel$getItinerary$1$1$16, list15, recommenderMyDayViewModel$getItinerary$1$1$17, recommenderPlanDataContent2, new TextWithAccessibility((String) obj9, (String) null, 2, (DefaultConstructorMarker) null))));
                                                obj3 = obj8;
                                                str = str5;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        recommenderMyDayViewModel4 = RecommenderMyDayViewModel.this;
                        j0Var = Result.exceptionOrNull-impl(obj3);
                        if (j0Var != null) {
                            recommenderMyDayViewModel4.crashHelper.recordHandledException(ThrowableExtensionsKt.asException(j0Var));
                            if (j0Var instanceof j0) {
                                recommenderMyDayViewModel4._myDayStateLiveData.setValue(recommenderMyDayViewModel4.stateFactory.getUIStateFor(new RecommenderMyDayStateFactory.RecommenderMyDayStateConfig.ItineraryError(str)));
                            } else {
                                recommenderMyDayViewModel4._myDayStateLiveData.setValue(recommenderMyDayViewModel4.stateFactory.getUIStateFor(new RecommenderMyDayStateFactory.RecommenderMyDayStateConfig.ItineraryError(str)));
                            }
                        }
                        return Unit.INSTANCE;
                    }
                    return coroutine_suspended;
                case ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS /* 2 */:
                    serverDate = (String) this.L$1;
                    date = (Date) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    obj2 = ((Result) obj).unbox-impl();
                    str = serverDate;
                    obj3 = obj2;
                    recommenderMyDayViewModel2 = RecommenderMyDayViewModel.this;
                    if (Result.isSuccess-impl(obj3)) {
                        recommenderGenieDay = (RecommenderGenieDay) obj3;
                        recommenderMyDayViewModel2.genieDay = recommenderGenieDay;
                        recommenderGenieDay2 = recommenderMyDayViewModel2.genieDay;
                        if (recommenderGenieDay2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("genieDay");
                            recommenderGenieDay2 = null;
                        }
                        multivariateData = recommenderGenieDay2.getMultivariateData();
                        if (multivariateData != null) {
                            recommenderMyDayViewModel2.globalAnalytics.trackABTest(multivariateData);
                        }
                        reminderCmsContentIfRemindersWhereReturned = recommenderMyDayViewModel2.getReminderCmsContentIfRemindersWhereReturned(recommenderGenieDay);
                        rACmsContentIfRACardsWhereReturned = recommenderMyDayViewModel2.getRACmsContentIfRACardsWhereReturned(recommenderGenieDay);
                        if (rACmsContentIfRACardsWhereReturned != null) {
                            listFilterNotNull = CollectionsKt.filterNotNull(rACmsContentIfRACardsWhereReturned);
                        } else {
                            listFilterNotNull = null;
                        }
                        this.L$0 = SpillingKt.nullOutSpilledVariable(date);
                        this.L$1 = str;
                        this.L$2 = obj3;
                        this.L$3 = recommenderMyDayViewModel2;
                        this.L$4 = recommenderGenieDay;
                        this.L$5 = listFilterNotNull;
                        this.L$6 = reminderCmsContentIfRemindersWhereReturned;
                        this.I$0 = 0;
                        this.label = 3;
                        bundleBannersContentOrNull = recommenderMyDayViewModel2.getBundleBannersContentOrNull(recommenderGenieDay, this);
                        if (bundleBannersContentOrNull != coroutine_suspended) {
                            Date date9 = date;
                            recommenderReminderCardContent = reminderCmsContentIfRemindersWhereReturned;
                            i = 0;
                            date2 = date9;
                            list = (List) bundleBannersContentOrNull;
                            this.L$0 = SpillingKt.nullOutSpilledVariable(date2);
                            this.L$1 = str;
                            this.L$2 = obj3;
                            this.L$3 = recommenderMyDayViewModel2;
                            this.L$4 = recommenderGenieDay;
                            this.L$5 = listFilterNotNull;
                            this.L$6 = recommenderReminderCardContent;
                            this.L$7 = SpillingKt.nullOutSpilledVariable(list);
                            this.I$0 = i;
                            this.label = 4;
                            objFilterLLBundleBanner = recommenderMyDayViewModel2.filterLLBundleBanner(list, this);
                            if (objFilterLLBundleBanner != coroutine_suspended) {
                                List list112 = listFilterNotNull;
                                recommenderReminderCardContent2 = recommenderReminderCardContent;
                                list2 = list;
                                date3 = date2;
                                obj4 = obj3;
                                recommenderGenieDay3 = recommenderGenieDay;
                                list3 = list112;
                                String str8 = str;
                                recommenderMyDayViewModel3 = recommenderMyDayViewModel2;
                                str2 = str8;
                                list4 = (List) objFilterLLBundleBanner;
                                this.L$0 = SpillingKt.nullOutSpilledVariable(date3);
                                this.L$1 = str2;
                                this.L$2 = obj4;
                                this.L$3 = recommenderMyDayViewModel3;
                                this.L$4 = recommenderGenieDay3;
                                this.L$5 = SpillingKt.nullOutSpilledVariable(list3);
                                this.L$6 = recommenderReminderCardContent2;
                                this.L$7 = SpillingKt.nullOutSpilledVariable(list2);
                                this.L$8 = list4;
                                this.I$0 = i;
                                this.label = 5;
                                objFilterRecommendedActivities = recommenderMyDayViewModel3.filterRecommendedActivities(list3, this);
                                if (objFilterRecommendedActivities != coroutine_suspended) {
                                    RecommenderReminderCardContent recommenderReminderCardContent7 = recommenderReminderCardContent2;
                                    list5 = list2;
                                    list6 = list4;
                                    date4 = date3;
                                    str3 = str2;
                                    list7 = list3;
                                    recommenderReminderCardContent3 = recommenderReminderCardContent7;
                                    list8 = (List) objFilterRecommendedActivities;
                                    this.L$0 = SpillingKt.nullOutSpilledVariable(date4);
                                    this.L$1 = str3;
                                    this.L$2 = obj4;
                                    this.L$3 = recommenderMyDayViewModel3;
                                    this.L$4 = recommenderGenieDay3;
                                    this.L$5 = SpillingKt.nullOutSpilledVariable(list7);
                                    this.L$6 = recommenderReminderCardContent3;
                                    this.L$7 = SpillingKt.nullOutSpilledVariable(list5);
                                    this.L$8 = list6;
                                    this.L$9 = list8;
                                    this.I$0 = i;
                                    this.label = 6;
                                    premierBannerContentOrNull = recommenderMyDayViewModel3.getPremierBannerContentOrNull(recommenderGenieDay3, this);
                                    if (premierBannerContentOrNull != coroutine_suspended) {
                                        List list113 = list6;
                                        i2 = i;
                                        list9 = list8;
                                        date5 = date4;
                                        str4 = str3;
                                        list10 = list7;
                                        list11 = list5;
                                        list12 = list113;
                                        list13 = (List) premierBannerContentOrNull;
                                        this.L$0 = SpillingKt.nullOutSpilledVariable(date5);
                                        this.L$1 = str4;
                                        this.L$2 = obj4;
                                        this.L$3 = recommenderMyDayViewModel3;
                                        this.L$4 = recommenderGenieDay3;
                                        this.L$5 = SpillingKt.nullOutSpilledVariable(list10);
                                        this.L$6 = recommenderReminderCardContent3;
                                        this.L$7 = SpillingKt.nullOutSpilledVariable(list11);
                                        this.L$8 = list12;
                                        this.L$9 = list9;
                                        this.L$10 = list13;
                                        this.I$0 = i2;
                                        this.label = 7;
                                        planData = recommenderMyDayViewModel3.getPlanData(this);
                                        if (planData != coroutine_suspended) {
                                            list14 = list12;
                                            recommenderReminderCardContent4 = recommenderReminderCardContent3;
                                            recommenderGenieDay4 = recommenderGenieDay3;
                                            obj5 = obj4;
                                            list15 = list13;
                                            str5 = str4;
                                            List list114 = list9;
                                            RecommenderPlanDataContent recommenderPlanDataContent3 = (RecommenderPlanDataContent) planData;
                                            r0 r0Var3 = recommenderMyDayViewModel3._myDayStateLiveData;
                                            RecommenderUIStateFactory recommenderUIStateFactory3 = recommenderMyDayViewModel3.stateFactory;
                                            RecommenderMyDayViewModel$getItinerary$1$1$2 recommenderMyDayViewModel$getItinerary$1$1$18 = new RecommenderMyDayViewModel$getItinerary$1$1$2(recommenderMyDayViewModel3);
                                            RecommenderMyDayViewModel$getItinerary$1$1$3 recommenderMyDayViewModel$getItinerary$1$1$19 = new RecommenderMyDayViewModel$getItinerary$1$1$3(recommenderMyDayViewModel3);
                                            RecommenderMyDayViewModel$getItinerary$1$1$4 recommenderMyDayViewModel$getItinerary$1$1$110 = new RecommenderMyDayViewModel$getItinerary$1$1$4(recommenderMyDayViewModel3);
                                            RecommenderMyDayViewModel$getItinerary$1$1$5 recommenderMyDayViewModel$getItinerary$1$1$111 = new RecommenderMyDayViewModel$getItinerary$1$1$5(recommenderMyDayViewModel3);
                                            RecommenderMyDayViewModel$getItinerary$1$1$6 recommenderMyDayViewModel$getItinerary$1$1$112 = new RecommenderMyDayViewModel$getItinerary$1$1$6(recommenderMyDayViewModel3);
                                            RecommenderMyDayViewModel$getItinerary$1$1$7 recommenderMyDayViewModel$getItinerary$1$1$113 = new RecommenderMyDayViewModel$getItinerary$1$1$7(recommenderMyDayViewModel3);
                                            RecommenderMyDayViewModel$getItinerary$1$1$8 recommenderMyDayViewModel$getItinerary$1$1$114 = new RecommenderMyDayViewModel$getItinerary$1$1$8(recommenderMyDayViewModel3);
                                            Object obj10 = obj5;
                                            RecommenderMyDayViewModel$getItinerary$1$1$9 recommenderMyDayViewModel$getItinerary$1$1$115 = new RecommenderMyDayViewModel$getItinerary$1$1$9(recommenderMyDayViewModel3);
                                            Object obj11 = recommenderMyDayViewModel3.localizedTodayLabelProvider.get();
                                            Intrinsics.checkNotNullExpressionValue(obj11, "get(...)");
                                            r0Var3.setValue(recommenderUIStateFactory3.getUIStateFor(new RecommenderMyDayStateFactory.RecommenderMyDayStateConfig.DataLoaded(recommenderGenieDay4, recommenderReminderCardContent4, recommenderMyDayViewModel$getItinerary$1$1$18, recommenderMyDayViewModel$getItinerary$1$1$19, recommenderMyDayViewModel$getItinerary$1$1$110, recommenderMyDayViewModel$getItinerary$1$1$111, recommenderMyDayViewModel$getItinerary$1$1$112, list114, str5, list14, recommenderMyDayViewModel$getItinerary$1$1$113, recommenderMyDayViewModel$getItinerary$1$1$114, list15, recommenderMyDayViewModel$getItinerary$1$1$115, recommenderPlanDataContent3, new TextWithAccessibility((String) obj11, (String) null, 2, (DefaultConstructorMarker) null))));
                                            obj3 = obj10;
                                            str = str5;
                                        }
                                    }
                                }
                            }
                        }
                        return coroutine_suspended;
                    }
                    recommenderMyDayViewModel4 = RecommenderMyDayViewModel.this;
                    j0Var = Result.exceptionOrNull-impl(obj3);
                    if (j0Var != null) {
                        recommenderMyDayViewModel4.crashHelper.recordHandledException(ThrowableExtensionsKt.asException(j0Var));
                        if (j0Var instanceof j0) {
                            recommenderMyDayViewModel4._myDayStateLiveData.setValue(recommenderMyDayViewModel4.stateFactory.getUIStateFor(new RecommenderMyDayStateFactory.RecommenderMyDayStateConfig.ItineraryError(str)));
                        } else {
                            recommenderMyDayViewModel4._myDayStateLiveData.setValue(recommenderMyDayViewModel4.stateFactory.getUIStateFor(new RecommenderMyDayStateFactory.RecommenderMyDayStateConfig.ItineraryError(str)));
                        }
                    }
                    return Unit.INSTANCE;
                case 3:
                    i = this.I$0;
                    recommenderReminderCardContent = (RecommenderReminderCardContent) this.L$6;
                    listFilterNotNull = (List) this.L$5;
                    recommenderGenieDay = (RecommenderGenieDay) this.L$4;
                    recommenderMyDayViewModel2 = (RecommenderMyDayViewModel) this.L$3;
                    obj3 = this.L$2;
                    str = (String) this.L$1;
                    date2 = (Date) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    bundleBannersContentOrNull = obj;
                    list = (List) bundleBannersContentOrNull;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(date2);
                    this.L$1 = str;
                    this.L$2 = obj3;
                    this.L$3 = recommenderMyDayViewModel2;
                    this.L$4 = recommenderGenieDay;
                    this.L$5 = listFilterNotNull;
                    this.L$6 = recommenderReminderCardContent;
                    this.L$7 = SpillingKt.nullOutSpilledVariable(list);
                    this.I$0 = i;
                    this.label = 4;
                    objFilterLLBundleBanner = recommenderMyDayViewModel2.filterLLBundleBanner(list, this);
                    if (objFilterLLBundleBanner != coroutine_suspended) {
                        List list115 = listFilterNotNull;
                        recommenderReminderCardContent2 = recommenderReminderCardContent;
                        list2 = list;
                        date3 = date2;
                        obj4 = obj3;
                        recommenderGenieDay3 = recommenderGenieDay;
                        list3 = list115;
                        String str9 = str;
                        recommenderMyDayViewModel3 = recommenderMyDayViewModel2;
                        str2 = str9;
                        list4 = (List) objFilterLLBundleBanner;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(date3);
                        this.L$1 = str2;
                        this.L$2 = obj4;
                        this.L$3 = recommenderMyDayViewModel3;
                        this.L$4 = recommenderGenieDay3;
                        this.L$5 = SpillingKt.nullOutSpilledVariable(list3);
                        this.L$6 = recommenderReminderCardContent2;
                        this.L$7 = SpillingKt.nullOutSpilledVariable(list2);
                        this.L$8 = list4;
                        this.I$0 = i;
                        this.label = 5;
                        objFilterRecommendedActivities = recommenderMyDayViewModel3.filterRecommendedActivities(list3, this);
                        if (objFilterRecommendedActivities != coroutine_suspended) {
                            RecommenderReminderCardContent recommenderReminderCardContent8 = recommenderReminderCardContent2;
                            list5 = list2;
                            list6 = list4;
                            date4 = date3;
                            str3 = str2;
                            list7 = list3;
                            recommenderReminderCardContent3 = recommenderReminderCardContent8;
                            list8 = (List) objFilterRecommendedActivities;
                            this.L$0 = SpillingKt.nullOutSpilledVariable(date4);
                            this.L$1 = str3;
                            this.L$2 = obj4;
                            this.L$3 = recommenderMyDayViewModel3;
                            this.L$4 = recommenderGenieDay3;
                            this.L$5 = SpillingKt.nullOutSpilledVariable(list7);
                            this.L$6 = recommenderReminderCardContent3;
                            this.L$7 = SpillingKt.nullOutSpilledVariable(list5);
                            this.L$8 = list6;
                            this.L$9 = list8;
                            this.I$0 = i;
                            this.label = 6;
                            premierBannerContentOrNull = recommenderMyDayViewModel3.getPremierBannerContentOrNull(recommenderGenieDay3, this);
                            if (premierBannerContentOrNull != coroutine_suspended) {
                                List list116 = list6;
                                i2 = i;
                                list9 = list8;
                                date5 = date4;
                                str4 = str3;
                                list10 = list7;
                                list11 = list5;
                                list12 = list116;
                                list13 = (List) premierBannerContentOrNull;
                                this.L$0 = SpillingKt.nullOutSpilledVariable(date5);
                                this.L$1 = str4;
                                this.L$2 = obj4;
                                this.L$3 = recommenderMyDayViewModel3;
                                this.L$4 = recommenderGenieDay3;
                                this.L$5 = SpillingKt.nullOutSpilledVariable(list10);
                                this.L$6 = recommenderReminderCardContent3;
                                this.L$7 = SpillingKt.nullOutSpilledVariable(list11);
                                this.L$8 = list12;
                                this.L$9 = list9;
                                this.L$10 = list13;
                                this.I$0 = i2;
                                this.label = 7;
                                planData = recommenderMyDayViewModel3.getPlanData(this);
                                if (planData != coroutine_suspended) {
                                    list14 = list12;
                                    recommenderReminderCardContent4 = recommenderReminderCardContent3;
                                    recommenderGenieDay4 = recommenderGenieDay3;
                                    obj5 = obj4;
                                    list15 = list13;
                                    str5 = str4;
                                    List list117 = list9;
                                    RecommenderPlanDataContent recommenderPlanDataContent4 = (RecommenderPlanDataContent) planData;
                                    r0 r0Var4 = recommenderMyDayViewModel3._myDayStateLiveData;
                                    RecommenderUIStateFactory recommenderUIStateFactory4 = recommenderMyDayViewModel3.stateFactory;
                                    RecommenderMyDayViewModel$getItinerary$1$1$2 recommenderMyDayViewModel$getItinerary$1$1$116 = new RecommenderMyDayViewModel$getItinerary$1$1$2(recommenderMyDayViewModel3);
                                    RecommenderMyDayViewModel$getItinerary$1$1$3 recommenderMyDayViewModel$getItinerary$1$1$117 = new RecommenderMyDayViewModel$getItinerary$1$1$3(recommenderMyDayViewModel3);
                                    RecommenderMyDayViewModel$getItinerary$1$1$4 recommenderMyDayViewModel$getItinerary$1$1$118 = new RecommenderMyDayViewModel$getItinerary$1$1$4(recommenderMyDayViewModel3);
                                    RecommenderMyDayViewModel$getItinerary$1$1$5 recommenderMyDayViewModel$getItinerary$1$1$119 = new RecommenderMyDayViewModel$getItinerary$1$1$5(recommenderMyDayViewModel3);
                                    RecommenderMyDayViewModel$getItinerary$1$1$6 recommenderMyDayViewModel$getItinerary$1$1$1110 = new RecommenderMyDayViewModel$getItinerary$1$1$6(recommenderMyDayViewModel3);
                                    RecommenderMyDayViewModel$getItinerary$1$1$7 recommenderMyDayViewModel$getItinerary$1$1$1111 = new RecommenderMyDayViewModel$getItinerary$1$1$7(recommenderMyDayViewModel3);
                                    RecommenderMyDayViewModel$getItinerary$1$1$8 recommenderMyDayViewModel$getItinerary$1$1$1112 = new RecommenderMyDayViewModel$getItinerary$1$1$8(recommenderMyDayViewModel3);
                                    Object obj12 = obj5;
                                    RecommenderMyDayViewModel$getItinerary$1$1$9 recommenderMyDayViewModel$getItinerary$1$1$1113 = new RecommenderMyDayViewModel$getItinerary$1$1$9(recommenderMyDayViewModel3);
                                    Object obj13 = recommenderMyDayViewModel3.localizedTodayLabelProvider.get();
                                    Intrinsics.checkNotNullExpressionValue(obj13, "get(...)");
                                    r0Var4.setValue(recommenderUIStateFactory4.getUIStateFor(new RecommenderMyDayStateFactory.RecommenderMyDayStateConfig.DataLoaded(recommenderGenieDay4, recommenderReminderCardContent4, recommenderMyDayViewModel$getItinerary$1$1$116, recommenderMyDayViewModel$getItinerary$1$1$117, recommenderMyDayViewModel$getItinerary$1$1$118, recommenderMyDayViewModel$getItinerary$1$1$119, recommenderMyDayViewModel$getItinerary$1$1$1110, list117, str5, list14, recommenderMyDayViewModel$getItinerary$1$1$1111, recommenderMyDayViewModel$getItinerary$1$1$1112, list15, recommenderMyDayViewModel$getItinerary$1$1$1113, recommenderPlanDataContent4, new TextWithAccessibility((String) obj13, (String) null, 2, (DefaultConstructorMarker) null))));
                                    obj3 = obj12;
                                    str = str5;
                                    recommenderMyDayViewModel4 = RecommenderMyDayViewModel.this;
                                    j0Var = Result.exceptionOrNull-impl(obj3);
                                    if (j0Var != null) {
                                        recommenderMyDayViewModel4.crashHelper.recordHandledException(ThrowableExtensionsKt.asException(j0Var));
                                        if (j0Var instanceof j0) {
                                            recommenderMyDayViewModel4._myDayStateLiveData.setValue(recommenderMyDayViewModel4.stateFactory.getUIStateFor(new RecommenderMyDayStateFactory.RecommenderMyDayStateConfig.ItineraryError(str)));
                                        } else {
                                            recommenderMyDayViewModel4._myDayStateLiveData.setValue(recommenderMyDayViewModel4.stateFactory.getUIStateFor(new RecommenderMyDayStateFactory.RecommenderMyDayStateConfig.ItineraryError(str)));
                                        }
                                    }
                                    return Unit.INSTANCE;
                                }
                            }
                        }
                    }
                    return coroutine_suspended;
                case 4:
                    i = this.I$0;
                    list2 = (List) this.L$7;
                    recommenderReminderCardContent2 = (RecommenderReminderCardContent) this.L$6;
                    list3 = (List) this.L$5;
                    RecommenderGenieDay recommenderGenieDay5 = (RecommenderGenieDay) this.L$4;
                    RecommenderMyDayViewModel recommenderMyDayViewModel8 = (RecommenderMyDayViewModel) this.L$3;
                    Object obj14 = this.L$2;
                    String str10 = (String) this.L$1;
                    date3 = (Date) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    recommenderGenieDay3 = recommenderGenieDay5;
                    str2 = str10;
                    obj4 = obj14;
                    recommenderMyDayViewModel3 = recommenderMyDayViewModel8;
                    objFilterLLBundleBanner = obj;
                    list4 = (List) objFilterLLBundleBanner;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(date3);
                    this.L$1 = str2;
                    this.L$2 = obj4;
                    this.L$3 = recommenderMyDayViewModel3;
                    this.L$4 = recommenderGenieDay3;
                    this.L$5 = SpillingKt.nullOutSpilledVariable(list3);
                    this.L$6 = recommenderReminderCardContent2;
                    this.L$7 = SpillingKt.nullOutSpilledVariable(list2);
                    this.L$8 = list4;
                    this.I$0 = i;
                    this.label = 5;
                    objFilterRecommendedActivities = recommenderMyDayViewModel3.filterRecommendedActivities(list3, this);
                    if (objFilterRecommendedActivities != coroutine_suspended) {
                        RecommenderReminderCardContent recommenderReminderCardContent9 = recommenderReminderCardContent2;
                        list5 = list2;
                        list6 = list4;
                        date4 = date3;
                        str3 = str2;
                        list7 = list3;
                        recommenderReminderCardContent3 = recommenderReminderCardContent9;
                        list8 = (List) objFilterRecommendedActivities;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(date4);
                        this.L$1 = str3;
                        this.L$2 = obj4;
                        this.L$3 = recommenderMyDayViewModel3;
                        this.L$4 = recommenderGenieDay3;
                        this.L$5 = SpillingKt.nullOutSpilledVariable(list7);
                        this.L$6 = recommenderReminderCardContent3;
                        this.L$7 = SpillingKt.nullOutSpilledVariable(list5);
                        this.L$8 = list6;
                        this.L$9 = list8;
                        this.I$0 = i;
                        this.label = 6;
                        premierBannerContentOrNull = recommenderMyDayViewModel3.getPremierBannerContentOrNull(recommenderGenieDay3, this);
                        if (premierBannerContentOrNull != coroutine_suspended) {
                            List list118 = list6;
                            i2 = i;
                            list9 = list8;
                            date5 = date4;
                            str4 = str3;
                            list10 = list7;
                            list11 = list5;
                            list12 = list118;
                            list13 = (List) premierBannerContentOrNull;
                            this.L$0 = SpillingKt.nullOutSpilledVariable(date5);
                            this.L$1 = str4;
                            this.L$2 = obj4;
                            this.L$3 = recommenderMyDayViewModel3;
                            this.L$4 = recommenderGenieDay3;
                            this.L$5 = SpillingKt.nullOutSpilledVariable(list10);
                            this.L$6 = recommenderReminderCardContent3;
                            this.L$7 = SpillingKt.nullOutSpilledVariable(list11);
                            this.L$8 = list12;
                            this.L$9 = list9;
                            this.L$10 = list13;
                            this.I$0 = i2;
                            this.label = 7;
                            planData = recommenderMyDayViewModel3.getPlanData(this);
                            if (planData != coroutine_suspended) {
                                list14 = list12;
                                recommenderReminderCardContent4 = recommenderReminderCardContent3;
                                recommenderGenieDay4 = recommenderGenieDay3;
                                obj5 = obj4;
                                list15 = list13;
                                str5 = str4;
                                List list119 = list9;
                                RecommenderPlanDataContent recommenderPlanDataContent5 = (RecommenderPlanDataContent) planData;
                                r0 r0Var5 = recommenderMyDayViewModel3._myDayStateLiveData;
                                RecommenderUIStateFactory recommenderUIStateFactory5 = recommenderMyDayViewModel3.stateFactory;
                                RecommenderMyDayViewModel$getItinerary$1$1$2 recommenderMyDayViewModel$getItinerary$1$1$1114 = new RecommenderMyDayViewModel$getItinerary$1$1$2(recommenderMyDayViewModel3);
                                RecommenderMyDayViewModel$getItinerary$1$1$3 recommenderMyDayViewModel$getItinerary$1$1$1115 = new RecommenderMyDayViewModel$getItinerary$1$1$3(recommenderMyDayViewModel3);
                                RecommenderMyDayViewModel$getItinerary$1$1$4 recommenderMyDayViewModel$getItinerary$1$1$1116 = new RecommenderMyDayViewModel$getItinerary$1$1$4(recommenderMyDayViewModel3);
                                RecommenderMyDayViewModel$getItinerary$1$1$5 recommenderMyDayViewModel$getItinerary$1$1$1117 = new RecommenderMyDayViewModel$getItinerary$1$1$5(recommenderMyDayViewModel3);
                                RecommenderMyDayViewModel$getItinerary$1$1$6 recommenderMyDayViewModel$getItinerary$1$1$1118 = new RecommenderMyDayViewModel$getItinerary$1$1$6(recommenderMyDayViewModel3);
                                RecommenderMyDayViewModel$getItinerary$1$1$7 recommenderMyDayViewModel$getItinerary$1$1$1119 = new RecommenderMyDayViewModel$getItinerary$1$1$7(recommenderMyDayViewModel3);
                                RecommenderMyDayViewModel$getItinerary$1$1$8 recommenderMyDayViewModel$getItinerary$1$1$11110 = new RecommenderMyDayViewModel$getItinerary$1$1$8(recommenderMyDayViewModel3);
                                Object obj15 = obj5;
                                RecommenderMyDayViewModel$getItinerary$1$1$9 recommenderMyDayViewModel$getItinerary$1$1$11111 = new RecommenderMyDayViewModel$getItinerary$1$1$9(recommenderMyDayViewModel3);
                                Object obj16 = recommenderMyDayViewModel3.localizedTodayLabelProvider.get();
                                Intrinsics.checkNotNullExpressionValue(obj16, "get(...)");
                                r0Var5.setValue(recommenderUIStateFactory5.getUIStateFor(new RecommenderMyDayStateFactory.RecommenderMyDayStateConfig.DataLoaded(recommenderGenieDay4, recommenderReminderCardContent4, recommenderMyDayViewModel$getItinerary$1$1$1114, recommenderMyDayViewModel$getItinerary$1$1$1115, recommenderMyDayViewModel$getItinerary$1$1$1116, recommenderMyDayViewModel$getItinerary$1$1$1117, recommenderMyDayViewModel$getItinerary$1$1$1118, list119, str5, list14, recommenderMyDayViewModel$getItinerary$1$1$1119, recommenderMyDayViewModel$getItinerary$1$1$11110, list15, recommenderMyDayViewModel$getItinerary$1$1$11111, recommenderPlanDataContent5, new TextWithAccessibility((String) obj16, (String) null, 2, (DefaultConstructorMarker) null))));
                                obj3 = obj15;
                                str = str5;
                                recommenderMyDayViewModel4 = RecommenderMyDayViewModel.this;
                                j0Var = Result.exceptionOrNull-impl(obj3);
                                if (j0Var != null) {
                                    recommenderMyDayViewModel4.crashHelper.recordHandledException(ThrowableExtensionsKt.asException(j0Var));
                                    if (j0Var instanceof j0) {
                                        recommenderMyDayViewModel4._myDayStateLiveData.setValue(recommenderMyDayViewModel4.stateFactory.getUIStateFor(new RecommenderMyDayStateFactory.RecommenderMyDayStateConfig.ItineraryError(str)));
                                    } else {
                                        recommenderMyDayViewModel4._myDayStateLiveData.setValue(recommenderMyDayViewModel4.stateFactory.getUIStateFor(new RecommenderMyDayStateFactory.RecommenderMyDayStateConfig.ItineraryError(str)));
                                    }
                                }
                                return Unit.INSTANCE;
                            }
                        }
                    }
                    return coroutine_suspended;
                case ScanAndGoConstantsKt.TOTAL_COLONS_IN_PAYMENT_METHODS_ANALYTICS /* 5 */:
                    i = this.I$0;
                    list6 = (List) this.L$8;
                    list5 = (List) this.L$7;
                    recommenderReminderCardContent3 = (RecommenderReminderCardContent) this.L$6;
                    list7 = (List) this.L$5;
                    recommenderGenieDay3 = (RecommenderGenieDay) this.L$4;
                    recommenderMyDayViewModel3 = (RecommenderMyDayViewModel) this.L$3;
                    obj4 = this.L$2;
                    str3 = (String) this.L$1;
                    date4 = (Date) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objFilterRecommendedActivities = obj;
                    list8 = (List) objFilterRecommendedActivities;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(date4);
                    this.L$1 = str3;
                    this.L$2 = obj4;
                    this.L$3 = recommenderMyDayViewModel3;
                    this.L$4 = recommenderGenieDay3;
                    this.L$5 = SpillingKt.nullOutSpilledVariable(list7);
                    this.L$6 = recommenderReminderCardContent3;
                    this.L$7 = SpillingKt.nullOutSpilledVariable(list5);
                    this.L$8 = list6;
                    this.L$9 = list8;
                    this.I$0 = i;
                    this.label = 6;
                    premierBannerContentOrNull = recommenderMyDayViewModel3.getPremierBannerContentOrNull(recommenderGenieDay3, this);
                    if (premierBannerContentOrNull != coroutine_suspended) {
                        List list1110 = list6;
                        i2 = i;
                        list9 = list8;
                        date5 = date4;
                        str4 = str3;
                        list10 = list7;
                        list11 = list5;
                        list12 = list1110;
                        list13 = (List) premierBannerContentOrNull;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(date5);
                        this.L$1 = str4;
                        this.L$2 = obj4;
                        this.L$3 = recommenderMyDayViewModel3;
                        this.L$4 = recommenderGenieDay3;
                        this.L$5 = SpillingKt.nullOutSpilledVariable(list10);
                        this.L$6 = recommenderReminderCardContent3;
                        this.L$7 = SpillingKt.nullOutSpilledVariable(list11);
                        this.L$8 = list12;
                        this.L$9 = list9;
                        this.L$10 = list13;
                        this.I$0 = i2;
                        this.label = 7;
                        planData = recommenderMyDayViewModel3.getPlanData(this);
                        if (planData != coroutine_suspended) {
                            list14 = list12;
                            recommenderReminderCardContent4 = recommenderReminderCardContent3;
                            recommenderGenieDay4 = recommenderGenieDay3;
                            obj5 = obj4;
                            list15 = list13;
                            str5 = str4;
                            List list1111 = list9;
                            RecommenderPlanDataContent recommenderPlanDataContent6 = (RecommenderPlanDataContent) planData;
                            r0 r0Var6 = recommenderMyDayViewModel3._myDayStateLiveData;
                            RecommenderUIStateFactory recommenderUIStateFactory6 = recommenderMyDayViewModel3.stateFactory;
                            RecommenderMyDayViewModel$getItinerary$1$1$2 recommenderMyDayViewModel$getItinerary$1$1$11112 = new RecommenderMyDayViewModel$getItinerary$1$1$2(recommenderMyDayViewModel3);
                            RecommenderMyDayViewModel$getItinerary$1$1$3 recommenderMyDayViewModel$getItinerary$1$1$11113 = new RecommenderMyDayViewModel$getItinerary$1$1$3(recommenderMyDayViewModel3);
                            RecommenderMyDayViewModel$getItinerary$1$1$4 recommenderMyDayViewModel$getItinerary$1$1$11114 = new RecommenderMyDayViewModel$getItinerary$1$1$4(recommenderMyDayViewModel3);
                            RecommenderMyDayViewModel$getItinerary$1$1$5 recommenderMyDayViewModel$getItinerary$1$1$11115 = new RecommenderMyDayViewModel$getItinerary$1$1$5(recommenderMyDayViewModel3);
                            RecommenderMyDayViewModel$getItinerary$1$1$6 recommenderMyDayViewModel$getItinerary$1$1$11116 = new RecommenderMyDayViewModel$getItinerary$1$1$6(recommenderMyDayViewModel3);
                            RecommenderMyDayViewModel$getItinerary$1$1$7 recommenderMyDayViewModel$getItinerary$1$1$11117 = new RecommenderMyDayViewModel$getItinerary$1$1$7(recommenderMyDayViewModel3);
                            RecommenderMyDayViewModel$getItinerary$1$1$8 recommenderMyDayViewModel$getItinerary$1$1$11118 = new RecommenderMyDayViewModel$getItinerary$1$1$8(recommenderMyDayViewModel3);
                            Object obj17 = obj5;
                            RecommenderMyDayViewModel$getItinerary$1$1$9 recommenderMyDayViewModel$getItinerary$1$1$11119 = new RecommenderMyDayViewModel$getItinerary$1$1$9(recommenderMyDayViewModel3);
                            Object obj18 = recommenderMyDayViewModel3.localizedTodayLabelProvider.get();
                            Intrinsics.checkNotNullExpressionValue(obj18, "get(...)");
                            r0Var6.setValue(recommenderUIStateFactory6.getUIStateFor(new RecommenderMyDayStateFactory.RecommenderMyDayStateConfig.DataLoaded(recommenderGenieDay4, recommenderReminderCardContent4, recommenderMyDayViewModel$getItinerary$1$1$11112, recommenderMyDayViewModel$getItinerary$1$1$11113, recommenderMyDayViewModel$getItinerary$1$1$11114, recommenderMyDayViewModel$getItinerary$1$1$11115, recommenderMyDayViewModel$getItinerary$1$1$11116, list1111, str5, list14, recommenderMyDayViewModel$getItinerary$1$1$11117, recommenderMyDayViewModel$getItinerary$1$1$11118, list15, recommenderMyDayViewModel$getItinerary$1$1$11119, recommenderPlanDataContent6, new TextWithAccessibility((String) obj18, (String) null, 2, (DefaultConstructorMarker) null))));
                            obj3 = obj17;
                            str = str5;
                            recommenderMyDayViewModel4 = RecommenderMyDayViewModel.this;
                            j0Var = Result.exceptionOrNull-impl(obj3);
                            if (j0Var != null) {
                                recommenderMyDayViewModel4.crashHelper.recordHandledException(ThrowableExtensionsKt.asException(j0Var));
                                if (j0Var instanceof j0) {
                                    recommenderMyDayViewModel4._myDayStateLiveData.setValue(recommenderMyDayViewModel4.stateFactory.getUIStateFor(new RecommenderMyDayStateFactory.RecommenderMyDayStateConfig.ItineraryError(str)));
                                } else {
                                    recommenderMyDayViewModel4._myDayStateLiveData.setValue(recommenderMyDayViewModel4.stateFactory.getUIStateFor(new RecommenderMyDayStateFactory.RecommenderMyDayStateConfig.ItineraryError(str)));
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    }
                    return coroutine_suspended;
                case 6:
                    int i3 = this.I$0;
                    List list20 = (List) this.L$9;
                    list12 = (List) this.L$8;
                    List list21 = (List) this.L$7;
                    RecommenderReminderCardContent recommenderReminderCardContent10 = (RecommenderReminderCardContent) this.L$6;
                    List list22 = (List) this.L$5;
                    RecommenderGenieDay recommenderGenieDay6 = (RecommenderGenieDay) this.L$4;
                    RecommenderMyDayViewModel recommenderMyDayViewModel9 = (RecommenderMyDayViewModel) this.L$3;
                    Object obj19 = this.L$2;
                    str4 = (String) this.L$1;
                    date5 = (Date) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    i2 = i3;
                    list9 = list20;
                    list11 = list21;
                    recommenderReminderCardContent3 = recommenderReminderCardContent10;
                    list10 = list22;
                    recommenderGenieDay3 = recommenderGenieDay6;
                    recommenderMyDayViewModel3 = recommenderMyDayViewModel9;
                    obj4 = obj19;
                    premierBannerContentOrNull = obj;
                    list13 = (List) premierBannerContentOrNull;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(date5);
                    this.L$1 = str4;
                    this.L$2 = obj4;
                    this.L$3 = recommenderMyDayViewModel3;
                    this.L$4 = recommenderGenieDay3;
                    this.L$5 = SpillingKt.nullOutSpilledVariable(list10);
                    this.L$6 = recommenderReminderCardContent3;
                    this.L$7 = SpillingKt.nullOutSpilledVariable(list11);
                    this.L$8 = list12;
                    this.L$9 = list9;
                    this.L$10 = list13;
                    this.I$0 = i2;
                    this.label = 7;
                    planData = recommenderMyDayViewModel3.getPlanData(this);
                    if (planData != coroutine_suspended) {
                        list14 = list12;
                        recommenderReminderCardContent4 = recommenderReminderCardContent3;
                        recommenderGenieDay4 = recommenderGenieDay3;
                        obj5 = obj4;
                        list15 = list13;
                        str5 = str4;
                        List list1112 = list9;
                        RecommenderPlanDataContent recommenderPlanDataContent7 = (RecommenderPlanDataContent) planData;
                        r0 r0Var7 = recommenderMyDayViewModel3._myDayStateLiveData;
                        RecommenderUIStateFactory recommenderUIStateFactory7 = recommenderMyDayViewModel3.stateFactory;
                        RecommenderMyDayViewModel$getItinerary$1$1$2 recommenderMyDayViewModel$getItinerary$1$1$111110 = new RecommenderMyDayViewModel$getItinerary$1$1$2(recommenderMyDayViewModel3);
                        RecommenderMyDayViewModel$getItinerary$1$1$3 recommenderMyDayViewModel$getItinerary$1$1$111111 = new RecommenderMyDayViewModel$getItinerary$1$1$3(recommenderMyDayViewModel3);
                        RecommenderMyDayViewModel$getItinerary$1$1$4 recommenderMyDayViewModel$getItinerary$1$1$111112 = new RecommenderMyDayViewModel$getItinerary$1$1$4(recommenderMyDayViewModel3);
                        RecommenderMyDayViewModel$getItinerary$1$1$5 recommenderMyDayViewModel$getItinerary$1$1$111113 = new RecommenderMyDayViewModel$getItinerary$1$1$5(recommenderMyDayViewModel3);
                        RecommenderMyDayViewModel$getItinerary$1$1$6 recommenderMyDayViewModel$getItinerary$1$1$111114 = new RecommenderMyDayViewModel$getItinerary$1$1$6(recommenderMyDayViewModel3);
                        RecommenderMyDayViewModel$getItinerary$1$1$7 recommenderMyDayViewModel$getItinerary$1$1$111115 = new RecommenderMyDayViewModel$getItinerary$1$1$7(recommenderMyDayViewModel3);
                        RecommenderMyDayViewModel$getItinerary$1$1$8 recommenderMyDayViewModel$getItinerary$1$1$111116 = new RecommenderMyDayViewModel$getItinerary$1$1$8(recommenderMyDayViewModel3);
                        Object obj110 = obj5;
                        RecommenderMyDayViewModel$getItinerary$1$1$9 recommenderMyDayViewModel$getItinerary$1$1$111117 = new RecommenderMyDayViewModel$getItinerary$1$1$9(recommenderMyDayViewModel3);
                        Object obj111 = recommenderMyDayViewModel3.localizedTodayLabelProvider.get();
                        Intrinsics.checkNotNullExpressionValue(obj111, "get(...)");
                        r0Var7.setValue(recommenderUIStateFactory7.getUIStateFor(new RecommenderMyDayStateFactory.RecommenderMyDayStateConfig.DataLoaded(recommenderGenieDay4, recommenderReminderCardContent4, recommenderMyDayViewModel$getItinerary$1$1$111110, recommenderMyDayViewModel$getItinerary$1$1$111111, recommenderMyDayViewModel$getItinerary$1$1$111112, recommenderMyDayViewModel$getItinerary$1$1$111113, recommenderMyDayViewModel$getItinerary$1$1$111114, list1112, str5, list14, recommenderMyDayViewModel$getItinerary$1$1$111115, recommenderMyDayViewModel$getItinerary$1$1$111116, list15, recommenderMyDayViewModel$getItinerary$1$1$111117, recommenderPlanDataContent7, new TextWithAccessibility((String) obj111, (String) null, 2, (DefaultConstructorMarker) null))));
                        obj3 = obj110;
                        str = str5;
                        recommenderMyDayViewModel4 = RecommenderMyDayViewModel.this;
                        j0Var = Result.exceptionOrNull-impl(obj3);
                        if (j0Var != null) {
                            recommenderMyDayViewModel4.crashHelper.recordHandledException(ThrowableExtensionsKt.asException(j0Var));
                            if (j0Var instanceof j0) {
                                recommenderMyDayViewModel4._myDayStateLiveData.setValue(recommenderMyDayViewModel4.stateFactory.getUIStateFor(new RecommenderMyDayStateFactory.RecommenderMyDayStateConfig.ItineraryError(str)));
                            } else {
                                recommenderMyDayViewModel4._myDayStateLiveData.setValue(recommenderMyDayViewModel4.stateFactory.getUIStateFor(new RecommenderMyDayStateFactory.RecommenderMyDayStateConfig.ItineraryError(str)));
                            }
                        }
                        return Unit.INSTANCE;
                    }
                    return coroutine_suspended;
                case 7:
                    List list23 = (List) this.L$10;
                    list9 = (List) this.L$9;
                    List list24 = (List) this.L$8;
                    RecommenderReminderCardContent recommenderReminderCardContent11 = (RecommenderReminderCardContent) this.L$6;
                    recommenderGenieDay4 = (RecommenderGenieDay) this.L$4;
                    RecommenderMyDayViewModel recommenderMyDayViewModel10 = (RecommenderMyDayViewModel) this.L$3;
                    Object obj20 = this.L$2;
                    String str11 = (String) this.L$1;
                    ResultKt.throwOnFailure(obj);
                    list15 = list23;
                    list14 = list24;
                    obj5 = obj20;
                    str5 = str11;
                    planData = obj;
                    recommenderMyDayViewModel3 = recommenderMyDayViewModel10;
                    recommenderReminderCardContent4 = recommenderReminderCardContent11;
                    List list1113 = list9;
                    RecommenderPlanDataContent recommenderPlanDataContent8 = (RecommenderPlanDataContent) planData;
                    r0 r0Var8 = recommenderMyDayViewModel3._myDayStateLiveData;
                    RecommenderUIStateFactory recommenderUIStateFactory8 = recommenderMyDayViewModel3.stateFactory;
                    RecommenderMyDayViewModel$getItinerary$1$1$2 recommenderMyDayViewModel$getItinerary$1$1$111118 = new RecommenderMyDayViewModel$getItinerary$1$1$2(recommenderMyDayViewModel3);
                    RecommenderMyDayViewModel$getItinerary$1$1$3 recommenderMyDayViewModel$getItinerary$1$1$111119 = new RecommenderMyDayViewModel$getItinerary$1$1$3(recommenderMyDayViewModel3);
                    RecommenderMyDayViewModel$getItinerary$1$1$4 recommenderMyDayViewModel$getItinerary$1$1$1111110 = new RecommenderMyDayViewModel$getItinerary$1$1$4(recommenderMyDayViewModel3);
                    RecommenderMyDayViewModel$getItinerary$1$1$5 recommenderMyDayViewModel$getItinerary$1$1$1111111 = new RecommenderMyDayViewModel$getItinerary$1$1$5(recommenderMyDayViewModel3);
                    RecommenderMyDayViewModel$getItinerary$1$1$6 recommenderMyDayViewModel$getItinerary$1$1$1111112 = new RecommenderMyDayViewModel$getItinerary$1$1$6(recommenderMyDayViewModel3);
                    RecommenderMyDayViewModel$getItinerary$1$1$7 recommenderMyDayViewModel$getItinerary$1$1$1111113 = new RecommenderMyDayViewModel$getItinerary$1$1$7(recommenderMyDayViewModel3);
                    RecommenderMyDayViewModel$getItinerary$1$1$8 recommenderMyDayViewModel$getItinerary$1$1$1111114 = new RecommenderMyDayViewModel$getItinerary$1$1$8(recommenderMyDayViewModel3);
                    Object obj112 = obj5;
                    RecommenderMyDayViewModel$getItinerary$1$1$9 recommenderMyDayViewModel$getItinerary$1$1$1111115 = new RecommenderMyDayViewModel$getItinerary$1$1$9(recommenderMyDayViewModel3);
                    Object obj113 = recommenderMyDayViewModel3.localizedTodayLabelProvider.get();
                    Intrinsics.checkNotNullExpressionValue(obj113, "get(...)");
                    r0Var8.setValue(recommenderUIStateFactory8.getUIStateFor(new RecommenderMyDayStateFactory.RecommenderMyDayStateConfig.DataLoaded(recommenderGenieDay4, recommenderReminderCardContent4, recommenderMyDayViewModel$getItinerary$1$1$111118, recommenderMyDayViewModel$getItinerary$1$1$111119, recommenderMyDayViewModel$getItinerary$1$1$1111110, recommenderMyDayViewModel$getItinerary$1$1$1111111, recommenderMyDayViewModel$getItinerary$1$1$1111112, list1113, str5, list14, recommenderMyDayViewModel$getItinerary$1$1$1111113, recommenderMyDayViewModel$getItinerary$1$1$1111114, list15, recommenderMyDayViewModel$getItinerary$1$1$1111115, recommenderPlanDataContent8, new TextWithAccessibility((String) obj113, (String) null, 2, (DefaultConstructorMarker) null))));
                    obj3 = obj112;
                    str = str5;
                    recommenderMyDayViewModel4 = RecommenderMyDayViewModel.this;
                    j0Var = Result.exceptionOrNull-impl(obj3);
                    if (j0Var != null) {
                        recommenderMyDayViewModel4.crashHelper.recordHandledException(ThrowableExtensionsKt.asException(j0Var));
                        if (j0Var instanceof j0) {
                            recommenderMyDayViewModel4._myDayStateLiveData.setValue(recommenderMyDayViewModel4.stateFactory.getUIStateFor(new RecommenderMyDayStateFactory.RecommenderMyDayStateConfig.ItineraryError(str)));
                        } else {
                            recommenderMyDayViewModel4._myDayStateLiveData.setValue(recommenderMyDayViewModel4.stateFactory.getUIStateFor(new RecommenderMyDayStateFactory.RecommenderMyDayStateConfig.ItineraryError(str)));
                        }
                    }
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.recommender.ui.itinerary.RecommenderMyDayViewModel$getPlanData$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.recommender.ui.itinerary.RecommenderMyDayViewModel", f = "RecommenderMyDayViewModel.kt", i = {}, l = {173}, m = "getPlanData", n = {}, s = {}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class C00141 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C00141(Continuation<? super C00141> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RecommenderMyDayViewModel.this.getPlanData(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.recommender.ui.itinerary.RecommenderMyDayViewModel$getPremierBannerContentOrNull$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.recommender.ui.itinerary.RecommenderMyDayViewModel", f = "RecommenderMyDayViewModel.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {179}, m = "getPremierBannerContentOrNull", n = {"myDayModel", "$this$mapNotNull$iv", "$this$mapNotNullTo$iv$iv", "destination$iv$iv", "$this$forEach$iv$iv$iv", "element$iv$iv$iv", "element$iv$iv", "premierPassBanner", "$i$f$mapNotNull", "$i$f$mapNotNullTo", "$i$f$forEach", "$i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv", "$i$a$-mapNotNull-RecommenderMyDayViewModel$getPremierBannerContentOrNull$2"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$6", "L$7", "L$8", "I$0", "I$1", "I$2", "I$3", "I$4"}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class C00151 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        int label;
        /* synthetic */ Object result;

        C00151(Continuation<? super C00151> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RecommenderMyDayViewModel.this.getPremierBannerContentOrNull(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.recommender.ui.itinerary.RecommenderMyDayViewModel$onBundleRemoved$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.recommender.ui.itinerary.RecommenderMyDayViewModel$onBundleRemoved$1", f = "RecommenderMyDayViewModel.kt", i = {0, 0, 0, 0}, l = {235}, m = "invokeSuspend", n = {RecommenderServiceConstants.DATE, "type", "$i$a$-let-RecommenderMyDayViewModel$onBundleRemoved$1$1", "$i$a$-let-RecommenderMyDayViewModel$onBundleRemoved$1$1$1"}, s = {"L$0", "L$1", "I$0", "I$1"}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class C00161 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $displayState;
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00161(String str, Continuation<? super C00161> continuation) {
            super(2, continuation);
            this.$displayState = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RecommenderMyDayViewModel.this.new C00161(this.$displayState, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            LocalDate genieDayDate;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                RecommenderGenieDay recommenderGenieDay = RecommenderMyDayViewModel.this.genieDay;
                if (recommenderGenieDay == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("genieDay");
                    recommenderGenieDay = null;
                }
                RecommenderItinerary itinerary = recommenderGenieDay.getItinerary();
                if (itinerary != null && (genieDayDate = itinerary.getGenieDayDate()) != null) {
                    String str = this.$displayState;
                    RecommenderMyDayViewModel recommenderMyDayViewModel = RecommenderMyDayViewModel.this;
                    if (str != null) {
                        RecommenderHideLLBundleBannerUseCase recommenderHideLLBundleBannerUseCase = recommenderMyDayViewModel.saveHideLLBundleBannerUseCase;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(genieDayDate);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(str);
                        this.I$0 = 0;
                        this.I$1 = 0;
                        this.label = 1;
                        if (recommenderHideLLBundleBannerUseCase.invoke(genieDayDate, str, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.recommender.ui.itinerary.RecommenderMyDayViewModel$onGpReminderCardTapped$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.recommender.ui.itinerary.RecommenderMyDayViewModel$onGpReminderCardTapped$1", f = "RecommenderMyDayViewModel.kt", i = {}, l = {296}, m = "invokeSuspend", n = {}, s = {}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class C00171 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $deeplink;
        final /* synthetic */ String $formattedDeeplink;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00171(String str, String str2, Continuation<? super C00171> continuation) {
            super(2, continuation);
            this.$formattedDeeplink = str;
            this.$deeplink = str2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RecommenderMyDayViewModel.this.new C00171(this.$formattedDeeplink, this.$deeplink, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ym0.g gVar = RecommenderMyDayViewModel.this._events;
                RecommenderMyDayViewModelEvents.NavigateToDeeplink navigateToDeeplink = new RecommenderMyDayViewModelEvents.NavigateToDeeplink(this.$formattedDeeplink);
                this.label = 1;
                if (gVar.p(navigateToDeeplink, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            RecommenderMyDayViewModel.this.newRelicReporter.reportGpPurchaseReminderTap(this.$deeplink);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.recommender.ui.itinerary.RecommenderMyDayViewModel$onNewUser$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.recommender.ui.itinerary.RecommenderMyDayViewModel$onNewUser$1", f = "RecommenderMyDayViewModel.kt", i = {}, l = {375, 376}, m = "invokeSuspend", n = {}, s = {}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class C00181 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C00181(Continuation<? super C00181> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RecommenderMyDayViewModel.this.new C00181(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x003c, code lost:
        
            if (r5.invoke(r4) == r0) goto L15;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                RecommenderClearRAInteractionsUseCase recommenderClearRAInteractionsUseCase = RecommenderMyDayViewModel.this.clearRAInteractionsUseCase;
                this.label = 1;
                if (recommenderClearRAInteractionsUseCase.invoke(this) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            RecommenderClearLLBundleBannerInteractionsUseCase recommenderClearLLBundleBannerInteractionsUseCase = RecommenderMyDayViewModel.this.clearLLBundleBannerInteractionsUseCase;
            this.label = 2;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.recommender.ui.itinerary.RecommenderMyDayViewModel$onPremierBannerTap$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.recommender.ui.itinerary.RecommenderMyDayViewModel$onPremierBannerTap$1", f = "RecommenderMyDayViewModel.kt", i = {}, l = {190}, m = "invokeSuspend", n = {}, s = {}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class C00191 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Action.DeepLink $destination;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00191(Action.DeepLink deepLink, Continuation<? super C00191> continuation) {
            super(2, continuation);
            this.$destination = deepLink;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RecommenderMyDayViewModel.this.new C00191(this.$destination, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ym0.g gVar = RecommenderMyDayViewModel.this._events;
                RecommenderMyDayViewModelEvents.NavigateToDeeplink navigateToDeeplink = new RecommenderMyDayViewModelEvents.NavigateToDeeplink(this.$destination.getUrl());
                this.label = 1;
                if (gVar.p(navigateToDeeplink, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.recommender.ui.itinerary.RecommenderMyDayViewModel$onRACardRemoveTapped$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.recommender.ui.itinerary.RecommenderMyDayViewModel$onRACardRemoveTapped$1", f = "RecommenderMyDayViewModel.kt", i = {0, 0, 0, 0}, l = {384}, m = "invokeSuspend", n = {RecommenderServiceConstants.DATE, "type", "$i$a$-let-RecommenderMyDayViewModel$onRACardRemoveTapped$1$1", "$i$a$-let-RecommenderMyDayViewModel$onRACardRemoveTapped$1$1$1"}, s = {"L$0", "L$1", "I$0", "I$1"}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class C00201 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $recommendedActivityType;
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00201(String str, Continuation<? super C00201> continuation) {
            super(2, continuation);
            this.$recommendedActivityType = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RecommenderMyDayViewModel.this.new C00201(this.$recommendedActivityType, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            LocalDate genieDayDate;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                RecommenderGenieDay recommenderGenieDay = RecommenderMyDayViewModel.this.genieDay;
                if (recommenderGenieDay == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("genieDay");
                    recommenderGenieDay = null;
                }
                RecommenderItinerary itinerary = recommenderGenieDay.getItinerary();
                if (itinerary != null && (genieDayDate = itinerary.getGenieDayDate()) != null) {
                    String str = this.$recommendedActivityType;
                    RecommenderMyDayViewModel recommenderMyDayViewModel = RecommenderMyDayViewModel.this;
                    if (str != null) {
                        RecommenderHideRAUseCase recommenderHideRAUseCase = recommenderMyDayViewModel.saveHideRAUseCase;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(genieDayDate);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(str);
                        this.I$0 = 0;
                        this.I$1 = 0;
                        this.label = 1;
                        if (recommenderHideRAUseCase.invoke(genieDayDate, str, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.recommender.ui.itinerary.RecommenderMyDayViewModel$rATap$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.recommender.ui.itinerary.RecommenderMyDayViewModel$rATap$1", f = "RecommenderMyDayViewModel.kt", i = {}, l = {392}, m = "invokeSuspend", n = {}, s = {}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class C00211 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Action.DeepLink $destination;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00211(Action.DeepLink deepLink, Continuation<? super C00211> continuation) {
            super(2, continuation);
            this.$destination = deepLink;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RecommenderMyDayViewModel.this.new C00211(this.$destination, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ym0.g gVar = RecommenderMyDayViewModel.this._events;
                RecommenderMyDayViewModelEvents.NavigateToDeeplink navigateToDeeplink = new RecommenderMyDayViewModelEvents.NavigateToDeeplink(this.$destination.getUrl());
                this.label = 1;
                if (gVar.p(navigateToDeeplink, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            RecommenderMyDayViewModel.this.newRelicReporter.reportRecommendedActivityTap(this.$destination.getUrl());
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.recommender.ui.itinerary.RecommenderMyDayViewModel$removeGpReminder$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.recommender.ui.itinerary.RecommenderMyDayViewModel$removeGpReminder$1", f = "RecommenderMyDayViewModel.kt", i = {}, l = {272}, m = "invokeSuspend", n = {}, s = {}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class C00221 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ LocalDate $genieDate;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00221(LocalDate localDate, Continuation<? super C00221> continuation) {
            super(2, continuation);
            this.$genieDate = localDate;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RecommenderMyDayViewModel.this.new C00221(this.$genieDate, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object obj2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                RecommenderReminderRepository recommenderReminderRepository = RecommenderMyDayViewModel.this.recommenderReminderRepository;
                RecommenderReminderType recommenderReminderType = RecommenderReminderType.GENIE_PLUS;
                LocalDate localDate = this.$genieDate;
                this.label = 1;
                obj2 = recommenderReminderRepository.removeReminder-0E7RQCE(recommenderReminderType, localDate, this);
                if (obj2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                obj2 = ((Result) obj).unbox-impl();
            }
            RecommenderMyDayViewModel recommenderMyDayViewModel = RecommenderMyDayViewModel.this;
            Throwable th = Result.exceptionOrNull-impl(obj2);
            if (th != null) {
                recommenderMyDayViewModel.crashHelper.recordHandledException(th instanceof Exception ? (Exception) th : new Exception(th));
            }
            RecommenderMyDayViewModel.getItinerary$default(RecommenderMyDayViewModel.this, false, null, 3, null);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.recommender.ui.itinerary.RecommenderMyDayViewModel$useOnBoardedDate$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.recommender.ui.itinerary.RecommenderMyDayViewModel", f = "RecommenderMyDayViewModel.kt", i = {0, 0}, l = {244}, m = "useOnBoardedDate", n = {RecommenderServiceConstants.DATE, "onboardedDate"}, s = {"L$0", "L$1"}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class C00231 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C00231(Continuation<? super C00231> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RecommenderMyDayViewModel.this.useOnBoardedDate(null, this);
        }
    }

    @Inject
    public RecommenderMyDayViewModel(@NotNull RecommenderGetGenieDayDataUseCase recommenderGetGenieDayDataUseCase, @NotNull RecommenderReminderCardContentRepository recommenderReminderCardContentRepository, @NotNull RecommenderHideRAUseCase recommenderHideRAUseCase, @NotNull RecommenderClearRAInteractionsUseCase recommenderClearRAInteractionsUseCase, @NotNull com.disney.wdpro.analytics.o oVar, @NotNull RecommenderOnboardingPassthroughParamsCacheImpl recommenderOnboardingPassthroughParamsCacheImpl, @NotNull RecommenderUIStateFactory<RecommenderMyDayStateFactory.RecommenderMyDayStateConfig, RecommenderMyDayState> recommenderUIStateFactory, @NotNull RecommenderFormatReminderDeeplinkUseCase recommenderFormatReminderDeeplinkUseCase, @NotNull RecommenderDayOfArrivalReminderCardAnalyticsHelper recommenderDayOfArrivalReminderCardAnalyticsHelper, @NotNull RecommenderPreArrivalReminderCardAnalyticsHelper recommenderPreArrivalReminderCardAnalyticsHelper, @NotNull RecommenderItineraryNewRelicReporter recommenderItineraryNewRelicReporter, @NotNull RecommenderRACardAnalyticsHelper recommenderRACardAnalyticsHelper, @NotNull RecommenderIsRAVisibleUseCase recommenderIsRAVisibleUseCase, @NotNull RecommenderRAContentRepository recommenderRAContentRepository, @NotNull RecommenderReminderRepository recommenderReminderRepository, @NotNull RecommenderLLBundleBannerContentRepository recommenderLLBundleBannerContentRepository, @NotNull GlobalAnalytics globalAnalytics, @NotNull DateTimeUtils dateTimeUtils, @NotNull x xVar, @NotNull yn.m mVar, @NotNull RecommenderHideLLBundleBannerUseCase recommenderHideLLBundleBannerUseCase, @NotNull RecommenderIsLLBundleBannerVisibleUseCase recommenderIsLLBundleBannerVisibleUseCase, @NotNull RecommenderClearLLBundleBannerInteractionsUseCase recommenderClearLLBundleBannerInteractionsUseCase, @NotNull RecommenderPremierBannerContentRepository recommenderPremierBannerContentRepository, @NotNull RecommenderPremierPassBannerAnalyticsHelper recommenderPremierPassBannerAnalyticsHelper, @NotNull RecommenderLLBundleBannerAnalyticsHelper recommenderLLBundleBannerAnalyticsHelper, @NotNull RecommenderPlanDataRepository recommenderPlanDataRepository, @Named("LocalizedTodayLabel") @NotNull Provider<String> provider) {
        Intrinsics.checkNotNullParameter(recommenderGetGenieDayDataUseCase, "getGenieDayDataUseCase");
        Intrinsics.checkNotNullParameter(recommenderReminderCardContentRepository, "recommenderReminderCardContentRepository");
        Intrinsics.checkNotNullParameter(recommenderHideRAUseCase, "saveHideRAUseCase");
        Intrinsics.checkNotNullParameter(recommenderClearRAInteractionsUseCase, "clearRAInteractionsUseCase");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(recommenderOnboardingPassthroughParamsCacheImpl, "sharedPassthroughParams");
        Intrinsics.checkNotNullParameter(recommenderUIStateFactory, "stateFactory");
        Intrinsics.checkNotNullParameter(recommenderFormatReminderDeeplinkUseCase, "formatReminderDeeplink");
        Intrinsics.checkNotNullParameter(recommenderDayOfArrivalReminderCardAnalyticsHelper, "dayOfArrivalReminderCardAnalyticsHelper");
        Intrinsics.checkNotNullParameter(recommenderPreArrivalReminderCardAnalyticsHelper, "preArrivalReminderCardAnalyticsHelper");
        Intrinsics.checkNotNullParameter(recommenderItineraryNewRelicReporter, "newRelicReporter");
        Intrinsics.checkNotNullParameter(recommenderRACardAnalyticsHelper, "recommenderRACardAnalyticsHelper");
        Intrinsics.checkNotNullParameter(recommenderIsRAVisibleUseCase, "isRAVisibleUseCase");
        Intrinsics.checkNotNullParameter(recommenderRAContentRepository, "recommenderRAContentRepository");
        Intrinsics.checkNotNullParameter(recommenderReminderRepository, "recommenderReminderRepository");
        Intrinsics.checkNotNullParameter(recommenderLLBundleBannerContentRepository, "recommenderBundleBannerContentRepository");
        Intrinsics.checkNotNullParameter(globalAnalytics, "globalAnalytics");
        Intrinsics.checkNotNullParameter(dateTimeUtils, "dateTimeUtils");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(mVar, "facilityStatusRepository");
        Intrinsics.checkNotNullParameter(recommenderHideLLBundleBannerUseCase, "saveHideLLBundleBannerUseCase");
        Intrinsics.checkNotNullParameter(recommenderIsLLBundleBannerVisibleUseCase, "isLLBundleBannerVisibleUseCase");
        Intrinsics.checkNotNullParameter(recommenderClearLLBundleBannerInteractionsUseCase, "clearLLBundleBannerInteractionsUseCase");
        Intrinsics.checkNotNullParameter(recommenderPremierBannerContentRepository, "recommenderPremierBannerContentRepository");
        Intrinsics.checkNotNullParameter(recommenderPremierPassBannerAnalyticsHelper, "recommenderPremierPassBannerAnalyticsHelper");
        Intrinsics.checkNotNullParameter(recommenderLLBundleBannerAnalyticsHelper, "recommenderBundleBannerAnalyticsHelper");
        Intrinsics.checkNotNullParameter(recommenderPlanDataRepository, "planDataRepository");
        Intrinsics.checkNotNullParameter(provider, "localizedTodayLabelProvider");
        this.getGenieDayDataUseCase = recommenderGetGenieDayDataUseCase;
        this.recommenderReminderCardContentRepository = recommenderReminderCardContentRepository;
        this.saveHideRAUseCase = recommenderHideRAUseCase;
        this.clearRAInteractionsUseCase = recommenderClearRAInteractionsUseCase;
        this.crashHelper = oVar;
        this.sharedPassthroughParams = recommenderOnboardingPassthroughParamsCacheImpl;
        this.stateFactory = recommenderUIStateFactory;
        this.formatReminderDeeplink = recommenderFormatReminderDeeplinkUseCase;
        this.dayOfArrivalReminderCardAnalyticsHelper = recommenderDayOfArrivalReminderCardAnalyticsHelper;
        this.preArrivalReminderCardAnalyticsHelper = recommenderPreArrivalReminderCardAnalyticsHelper;
        this.newRelicReporter = recommenderItineraryNewRelicReporter;
        this.recommenderRACardAnalyticsHelper = recommenderRACardAnalyticsHelper;
        this.isRAVisibleUseCase = recommenderIsRAVisibleUseCase;
        this.recommenderRAContentRepository = recommenderRAContentRepository;
        this.recommenderReminderRepository = recommenderReminderRepository;
        this.recommenderBundleBannerContentRepository = recommenderLLBundleBannerContentRepository;
        this.globalAnalytics = globalAnalytics;
        this.dateTimeUtils = dateTimeUtils;
        this.time = xVar;
        this.facilityStatusRepository = mVar;
        this.saveHideLLBundleBannerUseCase = recommenderHideLLBundleBannerUseCase;
        this.isLLBundleBannerVisibleUseCase = recommenderIsLLBundleBannerVisibleUseCase;
        this.clearLLBundleBannerInteractionsUseCase = recommenderClearLLBundleBannerInteractionsUseCase;
        this.recommenderPremierBannerContentRepository = recommenderPremierBannerContentRepository;
        this.recommenderPremierPassBannerAnalyticsHelper = recommenderPremierPassBannerAnalyticsHelper;
        this.recommenderBundleBannerAnalyticsHelper = recommenderLLBundleBannerAnalyticsHelper;
        this.planDataRepository = recommenderPlanDataRepository;
        this.localizedTodayLabelProvider = provider;
        this._myDayStateLiveData = new r0<>();
        this._events = ym0.j.b(0, (ym0.a) null, (Function1) null, 7, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void bundleBannerTap(Action.DeepLink destination) {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(destination, null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:25:0x009a  */
    /* JADX WARN: Code duplicated, block: B:27:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:29:0x00e7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:32:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:34:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00e8 -> B:31:0x00ed). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00f4 -> B:33:0x00f8). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object filterLLBundleBanner(java.util.List<com.disney.wdpro.recommender.cms.myday_banners.ll_bundle_banner.RecommenderLLBundleBannerSectionContent> r19, kotlin.coroutines.Continuation<? super java.util.List<com.disney.wdpro.recommender.cms.myday_banners.ll_bundle_banner.RecommenderLLBundleBannerSectionContent>> r20) {
        /*
            Method dump skipped, instruction units count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.recommender.ui.itinerary.RecommenderMyDayViewModel.filterLLBundleBanner(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:25:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:27:0x00ec A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:31:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00ed -> B:29:0x00f4). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object filterRecommendedActivities(java.util.List<com.disney.wdpro.recommender.cms.recommended_activities.RecommenderRAActivityContent> r21, kotlin.coroutines.Continuation<? super java.util.List<com.disney.wdpro.recommender.cms.recommended_activities.RecommenderRAActivityContent>> r22) {
        /*
            Method dump skipped, instruction units count: 279
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.recommender.ui.itinerary.RecommenderMyDayViewModel.filterRecommendedActivities(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:19:0x009b  */
    /* JADX WARN: Code duplicated, block: B:21:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:24:0x00b9 A[LOOP:0: B:22:0x00b3->B:24:0x00b9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:29:0x0139 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x013a  */
    /* JADX WARN: Code duplicated, block: B:33:0x0144  */
    /* JADX WARN: Code duplicated, block: B:36:0x0153  */
    /* JADX WARN: Code duplicated, block: B:39:0x0159  */
    /* JADX WARN: Code duplicated, block: B:41:0x0160  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x013a -> B:31:0x013e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object getBundleBannersContentOrNull(com.disney.wdpro.recommender.domain.genie_day.RecommenderGenieDay r23, kotlin.coroutines.Continuation<? super java.util.List<com.disney.wdpro.recommender.cms.myday_banners.ll_bundle_banner.RecommenderLLBundleBannerSectionContent>> r24) {
        /*
            Method dump skipped, instruction units count: 360
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.recommender.ui.itinerary.RecommenderMyDayViewModel.getBundleBannersContentOrNull(com.disney.wdpro.recommender.domain.genie_day.RecommenderGenieDay, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ void getItinerary$default(RecommenderMyDayViewModel recommenderMyDayViewModel, boolean z, Date date, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            date = null;
        }
        recommenderMyDayViewModel.getItinerary(z, date);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getPlanData(Continuation<? super RecommenderPlanDataContent> continuation) {
        C00141 c00141;
        Object obj;
        if (continuation instanceof C00141) {
            c00141 = (C00141) continuation;
            int i = c00141.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00141.label = i - Integer.MIN_VALUE;
            } else {
                c00141 = new C00141(continuation);
            }
        } else {
            c00141 = new C00141(continuation);
        }
        Object obj2 = c00141.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00141.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            RecommenderPlanDataRepository recommenderPlanDataRepository = this.planDataRepository;
            c00141.label = 1;
            obj = recommenderPlanDataRepository.getPlanData-IoAF18A(c00141);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj2);
            obj = ((Result) obj2).unbox-impl();
        }
        if (Result.isFailure-impl(obj)) {
            return null;
        }
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:19:0x008d  */
    /* JADX WARN: Code duplicated, block: B:21:0x00e5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:25:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:28:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:31:0x0105  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x00e6 -> B:23:0x00ea). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object getPremierBannerContentOrNull(com.disney.wdpro.recommender.domain.genie_day.RecommenderGenieDay r18, kotlin.coroutines.Continuation<? super java.util.List<com.disney.wdpro.recommender.cms.myday_banners.premier_banner.RecommenderPremierBannerSectionContent>> r19) {
        /*
            Method dump skipped, instruction units count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.recommender.ui.itinerary.RecommenderMyDayViewModel.getPremierBannerContentOrNull(com.disney.wdpro.recommender.domain.genie_day.RecommenderGenieDay, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<RecommenderRAActivityContent> getRACmsContentIfRACardsWhereReturned(RecommenderGenieDay myDayModel) {
        List recommendedActivities = myDayModel.getRecommendedActivities();
        if (recommendedActivities == null) {
            return null;
        }
        List<RecommenderRecommendedActivities> list = recommendedActivities;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (RecommenderRecommendedActivities recommenderRecommendedActivities : list) {
            String type = recommenderRecommendedActivities.getOnboardingActivityType() != null ? recommenderRecommendedActivities.getType() + ScanAndGoConstantsKt.PERIOD_CHARACTER + recommenderRecommendedActivities.getOnboardingActivityType() : recommenderRecommendedActivities.getType();
            RecommenderRAContentRepository recommenderRAContentRepository = this.recommenderRAContentRepository;
            RecommenderRecommendedActivities.RecommendedActivityActions recommendedActivityActions = recommenderRecommendedActivities.getRecommendedActivityActions();
            Object obj = recommenderRAContentRepository.getRecommendedActivityData-gIAlu-s(type, recommendedActivityActions != null ? recommendedActivityActions.getActivities() : null);
            Throwable th = Result.exceptionOrNull-impl(obj);
            if (th != null) {
                this.crashHelper.recordHandledException(ThrowableExtensionsKt.asException(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            arrayList.add((RecommenderRAActivityContent) obj);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RecommenderReminderCardContent getReminderCmsContentIfRemindersWhereReturned(RecommenderGenieDay myDayModel) {
        List cards;
        RecommenderGpPurchaseReminderHeader headerState;
        RecommenderGeniePlusPurchaseReminderSection geniePlusReminder = myDayModel.getGeniePlusReminder();
        if (geniePlusReminder == null || (cards = geniePlusReminder.getCards()) == null) {
            return null;
        }
        List list = cards;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((RecommenderGpPurchaseReminderCard) it.next()).getDisplayState());
        }
        RecommenderReminderCardContentRepository recommenderReminderCardContentRepository = this.recommenderReminderCardContentRepository;
        RecommenderGenieDay recommenderGenieDay = this.genieDay;
        if (recommenderGenieDay == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genieDay");
            recommenderGenieDay = null;
        }
        RecommenderGeniePlusPurchaseReminderSection geniePlusReminder2 = recommenderGenieDay.getGeniePlusReminder();
        String strValueOf = String.valueOf(geniePlusReminder2 != null ? geniePlusReminder2.getReminderType() : null);
        RecommenderGenieDay recommenderGenieDay2 = this.genieDay;
        if (recommenderGenieDay2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genieDay");
            recommenderGenieDay2 = null;
        }
        RecommenderGeniePlusPurchaseReminderSection geniePlusReminder3 = recommenderGenieDay2.getGeniePlusReminder();
        Object obj = recommenderReminderCardContentRepository.getReminderCardData-0E7RQCE(strValueOf, (geniePlusReminder3 == null || (headerState = geniePlusReminder3.getHeaderState()) == null) ? null : headerState.getDisplayState(), arrayList);
        Throwable th = Result.exceptionOrNull-impl(obj);
        if (th != null) {
            this.crashHelper.recordHandledException(ThrowableExtensionsKt.asException(th));
        }
        return (RecommenderReminderCardContent) (Result.isFailure-impl(obj) ? null : obj);
    }

    private final boolean isDayOf() {
        x xVar = this.time;
        Long l = this.itinerarySelectedDate;
        return xVar.L(l != null ? l.longValue() : this.dateTimeUtils.serverTodayStart().getTime());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void listenWaitTimesForDestination$lambda$0(RecommenderMyDayViewModel recommenderMyDayViewModel, com.disney.wdpro.dash.g gVar) {
        if (recommenderMyDayViewModel.genieDay != null) {
            kotlinx.coroutines.i.d(s1.a(recommenderMyDayViewModel), g1.b(), (kotlinx.coroutines.r0) null, new RecommenderMyDayViewModel$listenWaitTimesForDestination$1$1(gVar, recommenderMyDayViewModel, null), 2, (Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onGpReminderCardTapped(RecommenderGeniePlusPurchaseReminderSection.ReminderType reminderType, String deeplink) {
        try {
            RecommenderFormatReminderDeeplinkUseCase recommenderFormatReminderDeeplinkUseCase = this.formatReminderDeeplink;
            RecommenderGenieDay recommenderGenieDay = this.genieDay;
            if (recommenderGenieDay == null) {
                Intrinsics.throwUninitializedPropertyAccessException("genieDay");
                recommenderGenieDay = null;
            }
            String strInvoke = recommenderFormatReminderDeeplinkUseCase.invoke(deeplink, recommenderGenieDay, reminderType);
            if (strInvoke == null) {
                strInvoke = deeplink;
            }
            kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00171(strInvoke, deeplink, null), 3, (Object) null);
        } catch (Exception e) {
            this.crashHelper.recordHandledException(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onPremierBannerTap(Action.DeepLink destination) {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00191(destination, null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void rATap(Action.DeepLink destination) {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00211(destination, null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void trackAnalyticsCardClick(RecommenderTrackingContent trackingContent, RecommenderAnalyticsCardClickTypeInfo clickTypeInfo) throws NoWhenBranchMatchedException {
        if (trackingContent != null) {
            if (trackingContent instanceof RecommenderTrackingContent.RACardTrackingContent) {
                this.recommenderRACardAnalyticsHelper.trackRACardClick((RecommenderTrackingContent.RACardTrackingContent) trackingContent, clickTypeInfo);
                return;
            }
            if (!(trackingContent instanceof RecommenderTrackingContent.ReminderCardTrackingContent)) {
                if (trackingContent instanceof RecommenderTrackingContent.PremierBannerTrackingContent) {
                    this.recommenderPremierPassBannerAnalyticsHelper.trackBannerClick((RecommenderTrackingContent.PremierBannerTrackingContent) trackingContent, clickTypeInfo);
                    return;
                } else {
                    if (!(trackingContent instanceof RecommenderTrackingContent.BundleBannerTrackingContent)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    this.recommenderBundleBannerAnalyticsHelper.trackBannerClick((RecommenderTrackingContent.BundleBannerTrackingContent) trackingContent, clickTypeInfo);
                    return;
                }
            }
            RecommenderGenieDay recommenderGenieDay = this.genieDay;
            if (recommenderGenieDay == null) {
                Intrinsics.throwUninitializedPropertyAccessException("genieDay");
                recommenderGenieDay = null;
            }
            RecommenderGeniePlusPurchaseReminderSection geniePlusReminder = recommenderGenieDay.getGeniePlusReminder();
            RecommenderGeniePlusPurchaseReminderSection.ReminderType reminderType = geniePlusReminder != null ? geniePlusReminder.getReminderType() : null;
            int i = reminderType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[reminderType.ordinal()];
            if (i != -1) {
                if (i == 1) {
                    this.dayOfArrivalReminderCardAnalyticsHelper.trackDayOfArrivalReminderCardClick((RecommenderTrackingContent.ReminderCardTrackingContent) trackingContent, clickTypeInfo);
                } else {
                    if (i != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    this.preArrivalReminderCardAnalyticsHelper.trackDayOfArrivalReminderCardClick(trackingContent, clickTypeInfo);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object useOnBoardedDate(Date date, Continuation<? super Date> continuation) {
        C00231 c00231;
        String str;
        if (continuation instanceof C00231) {
            c00231 = (C00231) continuation;
            int i = c00231.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00231.label = i - Integer.MIN_VALUE;
            } else {
                c00231 = new C00231(continuation);
            }
        } else {
            c00231 = new C00231(continuation);
        }
        Object obj = c00231.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00231.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            String onboardingSelectedDate = this.sharedPassthroughParams.getOnboardingSelectedDate();
            if (onboardingSelectedDate == null) {
                return date;
            }
            RecommenderOnboardingPassthroughParamsCacheImpl recommenderOnboardingPassthroughParamsCacheImpl = this.sharedPassthroughParams;
            c00231.L$0 = SpillingKt.nullOutSpilledVariable(date);
            c00231.L$1 = onboardingSelectedDate;
            c00231.label = 1;
            if (recommenderOnboardingPassthroughParamsCacheImpl.removeSelectedDate(c00231) == coroutine_suspended) {
                return coroutine_suspended;
            }
            str = onboardingSelectedDate;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) c00231.L$1;
            ResultKt.throwOnFailure(obj);
        }
        return IDateTimeUtils.parseServerDate$default(this.dateTimeUtils, str, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long validateSelectedDate(Date date) {
        return this.dateTimeUtils.serverDayStart(date).before(this.dateTimeUtils.serverTodayStart()) ? this.dateTimeUtils.serverTodayStart().getTime() : date.getTime();
    }

    @NotNull
    public final ym0.g<RecommenderMyDayViewModelEvents> getEvents() {
        return this._events;
    }

    public final void getItinerary(boolean useCache, @Nullable Date selectedDate) {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00131(selectedDate, useCache, null), 3, (Object) null);
    }

    @Nullable
    /* JADX INFO: renamed from: getItinerarySelectedDate$recommender_lib_release, reason: from getter */
    public final Long getItinerarySelectedDate() {
        return this.itinerarySelectedDate;
    }

    @NotNull
    public final m0<RecommenderMyDayState> getMyDayStateLiveData() {
        return this._myDayStateLiveData;
    }

    public final void listenWaitTimesForDestination() {
        try {
            this.facilityStatusRepository.a().q1(new com.disney.wdpro.dash.a() { // from class: com.disney.wdpro.recommender.ui.itinerary.t
                public final void a(Object obj) {
                    RecommenderMyDayViewModel.listenWaitTimesForDestination$lambda$0(this.a, (com.disney.wdpro.dash.g) obj);
                }
            });
        } catch (Exception e) {
            this.crashHelper.recordHandledException(e);
        }
    }

    public final void onBundleRemoved(@Nullable String displayState) {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00161(displayState, null), 3, (Object) null);
    }

    public final void onNewUser() {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00181(null), 3, (Object) null);
    }

    public final void onRACardRemoveTapped(@Nullable String recommendedActivityType) {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00201(recommendedActivityType, null), 3, (Object) null);
    }

    public final void removeGpReminder() {
        LocalDate genieDayDate;
        RecommenderGenieDay recommenderGenieDay = this.genieDay;
        if (recommenderGenieDay == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genieDay");
            recommenderGenieDay = null;
        }
        RecommenderItinerary itinerary = recommenderGenieDay.getItinerary();
        if (itinerary == null || (genieDayDate = itinerary.getGenieDayDate()) == null) {
            return;
        }
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00221(genieDayDate, null), 3, (Object) null);
    }

    public final void setItinerarySelectedDate$recommender_lib_release(@Nullable Long l) {
        this.itinerarySelectedDate = l;
    }
}
