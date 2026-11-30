package com.disney.wdpro.recommender.ui.itinerary;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import androidx.lifecycle.r0;
import androidx.lifecycle.x;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.dinecheckin.service.manager.DineWalkUpListDataStorageManager;
import com.disney.wdpro.dinecheckin.services.walkup.model.Reservation;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facility.model.WaitTimeInfo;
import com.disney.wdpro.ma.services.commons.ListExtensionsKt;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.list_ui.adapter.MABaseDiffUtilAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.opp.dine.service.manager.OppDataStorageManager;
import com.disney.wdpro.opp.dine.service.model.OppOrderWrapper;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.recommender.cms.database.dto.model.AnalyticBannerData;
import com.disney.wdpro.recommender.cms.database.dto.model.ItineraryBannerData;
import com.disney.wdpro.recommender.cms.database.dto.model.ItineraryIndicatorData;
import com.disney.wdpro.recommender.cms.database.dto.model.ItineraryParkHeaderData;
import com.disney.wdpro.recommender.cms.database.dto.model.ItineraryPlanTypeData;
import com.disney.wdpro.recommender.cms.database.dto.model.MustDosGroupTypeData;
import com.disney.wdpro.recommender.core.analytics.AnalyticsUtils;
import com.disney.wdpro.recommender.core.analytics.RecommenderAnalyticsConstants;
import com.disney.wdpro.recommender.core.analytics.itinerary.ItineraryAnalytics;
import com.disney.wdpro.recommender.core.analytics.itinerary.RecommenderCardAnalyticsUtils;
import com.disney.wdpro.recommender.core.analytics.itinerary.RecommenderDayOfArrivalReminderCardAnalyticsHelper;
import com.disney.wdpro.recommender.core.analytics.itinerary.RecommenderLLBundleBannerAnalyticsHelper;
import com.disney.wdpro.recommender.core.analytics.itinerary.RecommenderPreArrivalReminderCardAnalyticsHelper;
import com.disney.wdpro.recommender.core.analytics.itinerary.RecommenderPremierPassBannerAnalyticsHelper;
import com.disney.wdpro.recommender.core.analytics.itinerary.RecommenderRACardAnalyticsHelper;
import com.disney.wdpro.recommender.core.di.RecommenderComponentProvider;
import com.disney.wdpro.recommender.core.di.RecommenderEntryPoint;
import com.disney.wdpro.recommender.core.di.RecommenderMapDetailsProvider;
import com.disney.wdpro.recommender.core.di.RecommenderMapDetailsProviderImpl;
import com.disney.wdpro.recommender.core.fragments.ItineraryFragment;
import com.disney.wdpro.recommender.core.interfaces.ItineraryActions;
import com.disney.wdpro.recommender.core.manager.FacilityManager;
import com.disney.wdpro.recommender.core.model.SList1;
import com.disney.wdpro.recommender.core.model.UIRecommenderItem;
import com.disney.wdpro.recommender.core.themer.MerlinBooleanType;
import com.disney.wdpro.recommender.core.themer.MerlinIconType;
import com.disney.wdpro.recommender.core.themer.MerlinIntType;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.core.utils.DateTimeUtils;
import com.disney.wdpro.recommender.core.utils.RecommenderIndicatorType;
import com.disney.wdpro.recommender.core.utils.RecommenderItineraryUtils;
import com.disney.wdpro.recommender.core.utils.RecommenderItineraryUtilsKt;
import com.disney.wdpro.recommender.core.utils.StringUtils;
import com.disney.wdpro.recommender.core.utils.VQTypeEnum;
import com.disney.wdpro.recommender.core.utils.ViewUtils;
import com.disney.wdpro.recommender.core.viewmodels.OldOnboardingViewModel;
import com.disney.wdpro.recommender.domain.genie_day.RecommenderItinerary;
import com.disney.wdpro.recommender.domain.genie_day.model.RecommenderItineraryAlertIndicator;
import com.disney.wdpro.recommender.services.RecommenderServiceConstants;
import com.disney.wdpro.recommender.services.model.DateTimeRange;
import com.disney.wdpro.recommender.services.model.IItinerary;
import com.disney.wdpro.recommender.services.model.ILinkedGuest;
import com.disney.wdpro.recommender.services.model.ItineraryItem;
import com.disney.wdpro.recommender.services.model.ItineraryQueuePosition;
import com.disney.wdpro.recommender.services.model.Resort;
import com.disney.wdpro.recommender.services.model.SelectedInterestOption;
import com.disney.wdpro.recommender.services.utils.IDateTimeUtils;
import com.disney.wdpro.recommender.ui.common.DisclaimerFooterAdapter;
import com.disney.wdpro.recommender.ui.common.GetGeniePlusItemAdapter;
import com.disney.wdpro.recommender.ui.common.RecommenderBannersAdapter;
import com.disney.wdpro.recommender.ui.common.reporting.GenieDayLoggingKt;
import com.disney.wdpro.recommender.ui.itinerary.genie_plus.RecommenderGeniePlusReminderDayOfAdapter;
import com.disney.wdpro.recommender.ui.itinerary.genie_plus.RecommenderGeniePlusReminderPreArrivalAdapter;
import com.disney.wdpro.recommender.ui.itinerary.genie_plus.factory.RecommenderGpReminderUiItemFactoryProvider;
import com.disney.wdpro.recommender.ui.itinerary.ll_bundle_banner.RecommenderLLBundleBannerAdapter;
import com.disney.wdpro.recommender.ui.itinerary.ll_bundle_banner.factory.RecommenderLLBundleBannerUIItemFactoryProvider;
import com.disney.wdpro.recommender.ui.itinerary.model.RecommenderGeniePlus;
import com.disney.wdpro.recommender.ui.itinerary.model.RecommenderGpPurchaseReminderSectionContent;
import com.disney.wdpro.recommender.ui.itinerary.model.RecommenderItinerarySummaryPark;
import com.disney.wdpro.recommender.ui.itinerary.model.RecommenderLLBundleContent;
import com.disney.wdpro.recommender.ui.itinerary.model.RecommenderMyDayState;
import com.disney.wdpro.recommender.ui.itinerary.model.RecommenderPremierPassBannerContent;
import com.disney.wdpro.recommender.ui.itinerary.model.RecommenderRAContent;
import com.disney.wdpro.recommender.ui.itinerary.model.RecommenderUnableToRemoveItemException;
import com.disney.wdpro.recommender.ui.itinerary.premier_pass_banner.RecommenderPremierPassBannerAdapter;
import com.disney.wdpro.recommender.ui.itinerary.premier_pass_banner.factory.RecommenderPremierBannerUIItemFactoryProvider;
import com.disney.wdpro.recommender.ui.itinerary.recommended_activities.RecommenderRAUIItemFactory;
import com.disney.wdpro.recommender.ui.itinerary.usecase.RecommenderItineraryAppliesForHeaderUseCase;
import com.disney.wdpro.recommender.ui.model.UserAlertAnalyticsDataModel;
import com.disney.wdpro.recommender.ui.model.transformer.ItineraryItemAdapterTransformer;
import com.disney.wdpro.recommender.ui.model.transformer.ItineraryItemTransformer;
import com.disney.wdpro.recommender.ui.utils.LinkedGuestUtils;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.service.business.DestinationCode;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.dashboard.TextStyle;
import com.disney.wdpro.support.flex.ColorUI;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.function.Predicate;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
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
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000æ\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001Bc\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u001a\u0010\u0015\u001a\u0016\u0012\u0004\u0012\u00020\u0013\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00140\u0012¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0013H\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0013H\u0002¢\u0006\u0004\b#\u0010\"J\u0017\u0010&\u001a\u00020\u001e2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'J\u0019\u0010+\u001a\u00020*2\b\u0010)\u001a\u0004\u0018\u00010(H\u0002¢\u0006\u0004\b+\u0010,J\u0019\u0010-\u001a\u00020*2\b\u0010)\u001a\u0004\u0018\u00010(H\u0002¢\u0006\u0004\b-\u0010,J\u001d\u00102\u001a\u0002012\f\u00100\u001a\b\u0012\u0004\u0012\u00020/0.H\u0002¢\u0006\u0004\b2\u00103JG\u00109\u001a\b\u0012\u0004\u0012\u0002080.2\f\u00100\u001a\b\u0012\u0004\u0012\u00020/0.2\n\b\u0002\u00104\u001a\u0004\u0018\u0001012\n\b\u0002\u00105\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u00107\u001a\u0004\u0018\u000106H\u0002¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u000201H\u0002¢\u0006\u0004\b;\u0010<J\u001d\u0010?\u001a\u00020\u001e2\f\u0010>\u001a\b\u0012\u0004\u0012\u00020=0.H\u0002¢\u0006\u0004\b?\u0010@J(\u0010C\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020=0.\u0012\n\u0012\b\u0012\u0004\u0012\u0002010B0AH\u0082@¢\u0006\u0004\bC\u0010DJ\u0017\u0010F\u001a\u00020\u001e2\u0006\u0010E\u001a\u00020=H\u0002¢\u0006\u0004\bF\u0010GJ+\u0010K\u001a\u00020*2\b\u0010H\u001a\u0004\u0018\u0001012\u0006\u0010I\u001a\u0002012\b\u0010J\u001a\u0004\u0018\u000101H\u0002¢\u0006\u0004\bK\u0010LJ\u0019\u0010O\u001a\u0004\u0018\u00010N2\u0006\u0010M\u001a\u00020\u0013H\u0002¢\u0006\u0004\bO\u0010PJ!\u0010T\u001a\u00020*2\b\u0010R\u001a\u0004\u0018\u00010Q2\u0006\u0010S\u001a\u00020\bH\u0002¢\u0006\u0004\bT\u0010UJ\u0017\u0010Z\u001a\u00020\u001e2\u0006\u0010W\u001a\u00020VH\u0000¢\u0006\u0004\bX\u0010YJ\u000f\u0010\\\u001a\u00020\u001eH\u0000¢\u0006\u0004\b[\u0010 J\u000f\u0010^\u001a\u00020\u001eH\u0000¢\u0006\u0004\b]\u0010 J\u0016\u0010`\u001a\b\u0012\u0004\u0012\u00020=0.H\u0080@¢\u0006\u0004\b_\u0010DJ\u000f\u0010b\u001a\u00020\u001eH\u0000¢\u0006\u0004\ba\u0010 J\u0015\u0010e\u001a\b\u0012\u0004\u0012\u00020=0.H\u0000¢\u0006\u0004\bc\u0010dJ\u001d\u0010i\u001a\u00020\u001e2\f\u0010g\u001a\b\u0012\u0004\u0012\u00020f0.H\u0000¢\u0006\u0004\bh\u0010@J\r\u0010k\u001a\u00020j¢\u0006\u0004\bk\u0010lJ\u001b\u0010m\u001a\u00020\u00132\f\u00100\u001a\b\u0012\u0004\u0012\u00020/0.¢\u0006\u0004\bm\u0010nJ\u000f\u0010p\u001a\u00020\u001eH\u0000¢\u0006\u0004\bo\u0010 J\u000f\u0010r\u001a\u000201H\u0000¢\u0006\u0004\bq\u0010<JE\u0010y\u001a\u00020\u001e2\f\u0010>\u001a\b\u0012\u0004\u0012\u00020=0.2\b\u0010t\u001a\u0004\u0018\u00010s2\n\b\u0002\u0010u\u001a\u0004\u0018\u0001012\u0010\b\u0002\u0010v\u001a\n\u0012\u0004\u0012\u000201\u0018\u00010.H\u0000¢\u0006\u0004\bw\u0010xJ\u0016\u0010{\u001a\b\u0012\u0004\u0012\u00020=0.H\u0080@¢\u0006\u0004\bz\u0010DJ\u001b\u0010~\u001a\u0004\u0018\u0001012\b\u0010R\u001a\u0004\u0018\u00010QH\u0000¢\u0006\u0004\b|\u0010}J\u0018\u0010\u0080\u0001\u001a\u00020\u00132\u0006\u0010\u007f\u001a\u00020\u0013¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\"\u0010\u0084\u0001\u001a\u00020\u001e2\u0007\u0010\u0082\u0001\u001a\u0002012\u0007\u0010\u0083\u0001\u001a\u00020*¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J\"\u0010\u0088\u0001\u001a\u00020\u001e2\u0007\u0010\u0086\u0001\u001a\u0002012\u0007\u0010\u0087\u0001\u001a\u00020Q¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J\u0019\u0010\u008b\u0001\u001a\u00020\u001e2\u0007\u0010\u008a\u0001\u001a\u000201¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J\u001f\u0010\u008e\u0001\u001a\u00030\u008d\u00012\f\u00100\u001a\b\u0012\u0004\u0012\u00020=0.¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J\u001c\u0010\u0090\u0001\u001a\u00020\u001e2\u0007\u0010\u008a\u0001\u001a\u000201H\u0086@¢\u0006\u0006\b\u0090\u0001\u0010\u0091\u0001J\u0011\u0010\u0093\u0001\u001a\u00020\u001eH\u0000¢\u0006\u0005\b\u0092\u0001\u0010 J\u001b\u0010\u0094\u0001\u001a\u0004\u0018\u00010Q2\u0007\u0010\u0082\u0001\u001a\u000201¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001J\u001b\u0010\u0096\u0001\u001a\u0004\u0018\u00010=2\u0007\u0010\u008a\u0001\u001a\u000201¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001J\u000f\u0010\u0098\u0001\u001a\u00020\u001e¢\u0006\u0005\b\u0098\u0001\u0010 J\u001a\u0010\u0099\u0001\u001a\u00020\u001e2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\u000f\n\u0005\b\u0003\u0010\u009b\u0001\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001R\u001a\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\u000f\n\u0005\b\u0005\u0010\u009e\u0001\u001a\u0006\b\u009f\u0001\u0010 \u0001R\u001a\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\u000f\n\u0005\b\u0007\u0010¡\u0001\u001a\u0006\b¢\u0001\u0010£\u0001R\u001a\u0010\t\u001a\u00020\b8\u0006¢\u0006\u000f\n\u0005\b\t\u0010¤\u0001\u001a\u0006\b¥\u0001\u0010¦\u0001R\u001a\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\u000f\n\u0005\b\u000b\u0010§\u0001\u001a\u0006\b¨\u0001\u0010©\u0001R\u0015\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\r\u0010ª\u0001R\u0015\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000f\u0010«\u0001R\u0015\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0011\u0010¬\u0001R*\u0010®\u0001\u001a\u00030\u00ad\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b®\u0001\u0010¯\u0001\u001a\u0006\b°\u0001\u0010±\u0001\"\u0006\b²\u0001\u0010³\u0001R1\u0010µ\u0001\u001a\u00030´\u00018\u0006@\u0006X\u0087.¢\u0006\u001f\n\u0006\bµ\u0001\u0010¶\u0001\u0012\u0005\b»\u0001\u0010 \u001a\u0006\b·\u0001\u0010¸\u0001\"\u0006\b¹\u0001\u0010º\u0001R*\u0010½\u0001\u001a\u00030¼\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b½\u0001\u0010¾\u0001\u001a\u0006\b¿\u0001\u0010À\u0001\"\u0006\bÁ\u0001\u0010Â\u0001R*\u0010Ä\u0001\u001a\u00030Ã\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÄ\u0001\u0010Å\u0001\u001a\u0006\bÆ\u0001\u0010Ç\u0001\"\u0006\bÈ\u0001\u0010É\u0001R*\u0010Ë\u0001\u001a\u00030Ê\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bË\u0001\u0010Ì\u0001\u001a\u0006\bÍ\u0001\u0010Î\u0001\"\u0006\bÏ\u0001\u0010Ð\u0001R*\u0010Ò\u0001\u001a\u00030Ñ\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÒ\u0001\u0010Ó\u0001\u001a\u0006\bÔ\u0001\u0010Õ\u0001\"\u0006\bÖ\u0001\u0010×\u0001R*\u0010Ù\u0001\u001a\u00030Ø\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÙ\u0001\u0010Ú\u0001\u001a\u0006\bÛ\u0001\u0010Ü\u0001\"\u0006\bÝ\u0001\u0010Þ\u0001R*\u0010à\u0001\u001a\u00030ß\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bà\u0001\u0010á\u0001\u001a\u0006\bâ\u0001\u0010ã\u0001\"\u0006\bä\u0001\u0010å\u0001R*\u0010ç\u0001\u001a\u00030æ\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bç\u0001\u0010è\u0001\u001a\u0006\bé\u0001\u0010ê\u0001\"\u0006\bë\u0001\u0010ì\u0001R*\u0010î\u0001\u001a\u00030í\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bî\u0001\u0010ï\u0001\u001a\u0006\bð\u0001\u0010ñ\u0001\"\u0006\bò\u0001\u0010ó\u0001R*\u0010õ\u0001\u001a\u00030ô\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bõ\u0001\u0010ö\u0001\u001a\u0006\b÷\u0001\u0010ø\u0001\"\u0006\bù\u0001\u0010ú\u0001R*\u0010ü\u0001\u001a\u00030û\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bü\u0001\u0010ý\u0001\u001a\u0006\bþ\u0001\u0010ÿ\u0001\"\u0006\b\u0080\u0002\u0010\u0081\u0002R*\u0010\u0083\u0002\u001a\u00030\u0082\u00028\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0083\u0002\u0010\u0084\u0002\u001a\u0006\b\u0085\u0002\u0010\u0086\u0002\"\u0006\b\u0087\u0002\u0010\u0088\u0002R*\u0010\u008a\u0002\u001a\u00030\u0089\u00028\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u008a\u0002\u0010\u008b\u0002\u001a\u0006\b\u008c\u0002\u0010\u008d\u0002\"\u0006\b\u008e\u0002\u0010\u008f\u0002R*\u0010\u0091\u0002\u001a\u00030\u0090\u00028\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0091\u0002\u0010\u0092\u0002\u001a\u0006\b\u0093\u0002\u0010\u0094\u0002\"\u0006\b\u0095\u0002\u0010\u0096\u0002R*\u0010\u0098\u0002\u001a\u00030\u0097\u00028\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0098\u0002\u0010\u0099\u0002\u001a\u0006\b\u009a\u0002\u0010\u009b\u0002\"\u0006\b\u009c\u0002\u0010\u009d\u0002R*\u0010\u009f\u0002\u001a\u00030\u009e\u00028\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u009f\u0002\u0010 \u0002\u001a\u0006\b¡\u0002\u0010¢\u0002\"\u0006\b£\u0002\u0010¤\u0002R*\u0010¦\u0002\u001a\u00030¥\u00028\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¦\u0002\u0010§\u0002\u001a\u0006\b¨\u0002\u0010©\u0002\"\u0006\bª\u0002\u0010«\u0002R*\u0010\u00ad\u0002\u001a\u00030¬\u00028\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u00ad\u0002\u0010®\u0002\u001a\u0006\b¯\u0002\u0010°\u0002\"\u0006\b±\u0002\u0010²\u0002R*\u0010´\u0002\u001a\u00030³\u00028\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b´\u0002\u0010µ\u0002\u001a\u0006\b¶\u0002\u0010·\u0002\"\u0006\b¸\u0002\u0010¹\u0002R*\u0010»\u0002\u001a\u00030º\u00028\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b»\u0002\u0010¼\u0002\u001a\u0006\b½\u0002\u0010¾\u0002\"\u0006\b¿\u0002\u0010À\u0002R*\u0010Â\u0002\u001a\u00030Á\u00028\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÂ\u0002\u0010Ã\u0002\u001a\u0006\bÄ\u0002\u0010Å\u0002\"\u0006\bÆ\u0002\u0010Ç\u0002R*\u0010É\u0002\u001a\u00030È\u00028\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÉ\u0002\u0010Ê\u0002\u001a\u0006\bË\u0002\u0010Ì\u0002\"\u0006\bÍ\u0002\u0010Î\u0002R*\u0010Ð\u0002\u001a\u00030Ï\u00028\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\bÐ\u0002\u0010Ñ\u0002\u001a\u0006\bÒ\u0002\u0010Ó\u0002\"\u0006\bÔ\u0002\u0010Õ\u0002R,\u00100\u001a\t\u0012\u0005\u0012\u00030Ö\u00020B8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b0\u0010×\u0002\u001a\u0005\bØ\u0002\u0010d\"\u0005\bÙ\u0002\u0010@R \u0010Ú\u0002\u001a\t\u0012\u0005\u0012\u00030Ö\u00020B8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÚ\u0002\u0010×\u0002R\u001b\u0010Û\u0002\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÛ\u0002\u0010¡\u0001R+\u0010Ü\u0002\u001a\u0004\u0018\u00010s8\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\bÜ\u0002\u0010Ý\u0002\u001a\u0006\bÞ\u0002\u0010ß\u0002\"\u0006\bà\u0002\u0010á\u0002R\u001d\u0010ã\u0002\u001a\u00030â\u00028\u0006¢\u0006\u0010\n\u0006\bã\u0002\u0010ä\u0002\u001a\u0006\bå\u0002\u0010æ\u0002R\u001d\u0010>\u001a\b\u0012\u0004\u0012\u00020=0.8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b>\u0010×\u0002R \u0010è\u0002\u001a\t\u0012\u0005\u0012\u00030ç\u00020B8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bè\u0002\u0010×\u0002R(\u0010%\u001a\u0004\u0018\u00010$8\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\b%\u0010é\u0002\u001a\u0006\bê\u0002\u0010ë\u0002\"\u0005\bì\u0002\u0010'R \u0010î\u0002\u001a\t\u0012\u0005\u0012\u00030í\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bî\u0002\u0010×\u0002R.\u0010ð\u0002\u001a\t\u0012\u0005\u0012\u00030ï\u00020.8\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0006\bð\u0002\u0010×\u0002\u001a\u0005\bñ\u0002\u0010d\"\u0005\bò\u0002\u0010@R-\u0010ó\u0002\u001a\b\u0012\u0004\u0012\u00020f0.8\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0006\bó\u0002\u0010×\u0002\u001a\u0005\bô\u0002\u0010d\"\u0005\bõ\u0002\u0010@R\"\u0010÷\u0002\u001a\u000b\u0012\u0005\u0012\u00030ö\u0002\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b÷\u0002\u0010×\u0002R*\u0010ù\u0002\u001a\u00030ø\u00028\u0000@\u0000X\u0080.¢\u0006\u0018\n\u0006\bù\u0002\u0010ú\u0002\u001a\u0006\bû\u0002\u0010ü\u0002\"\u0006\bý\u0002\u0010þ\u0002R\u001c\u0010\u0080\u0003\u001a\u0005\u0018\u00010ÿ\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0080\u0003\u0010\u0081\u0003R(\u0010H\u001a\u0004\u0018\u0001018\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\bH\u0010\u0082\u0003\u001a\u0005\b\u0083\u0003\u0010<\"\u0006\b\u0084\u0003\u0010\u008c\u0001R+\u0010\u0085\u0003\u001a\u0004\u0018\u00010*8\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u0085\u0003\u0010\u0086\u0003\u001a\u0006\b\u0087\u0003\u0010\u0088\u0003\"\u0006\b\u0089\u0003\u0010\u008a\u0003R\u001b\u0010\u008b\u0003\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0003\u0010\u0086\u0003R\u001b\u0010\u008c\u0003\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008c\u0003\u0010\u0086\u0003R!\u0010\u008d\u0003\u001a\n\u0012\u0004\u0012\u00020Q\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008d\u0003\u0010×\u0002R\u0019\u0010\u008e\u0003\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0003\u0010\u008f\u0003R\u0019\u0010\u0090\u0003\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0090\u0003\u0010\u0082\u0003R\u0019\u0010\u0091\u0003\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0091\u0003\u0010\u0082\u0003R\u0018\u0010\u0093\u0003\u001a\u00030\u0092\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0093\u0003\u0010\u0094\u0003¨\u0006\u0095\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryAdapter;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/MABaseDiffUtilAdapter;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/recommender/core/fragments/ItineraryFragment;", "itineraryFragment", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "onboardingViewModel", "Lcom/disney/wdpro/recommender/core/interfaces/ItineraryActions;", "itineraryActions", "Lcom/disney/wdpro/recommender/ui/itinerary/genie_plus/factory/RecommenderGpReminderUiItemFactoryProvider;", "gpReminderUiItemFactory", "Landroidx/lifecycle/x;", "lifecycleBoundCoroutineScope", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "", "", "Lcom/disney/wdpro/commons/adapter/c;", "delegateAdapters", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/recommender/core/fragments/ItineraryFragment;Landroidx/recyclerview/widget/RecyclerView;Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;Lcom/disney/wdpro/recommender/core/interfaces/ItineraryActions;Lcom/disney/wdpro/recommender/ui/itinerary/genie_plus/factory/RecommenderGpReminderUiItemFactoryProvider;Landroidx/lifecycle/x;Lcom/disney/wdpro/analytics/o;Ljava/util/Map;)V", "Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryAdapterState;", "setAdapterState", "()Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryAdapterState;", "Lkotlinx/coroutines/f2;", "refreshItinerary", "()Lkotlinx/coroutines/f2;", "", "showItineraryErrorHeader", "()V", "calculateBundleBannerPositionRelativeToRecommendations", "()I", "calculateBundleBannerPositionRelativeToPremierPassBanner", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderGpPurchaseReminderSectionContent;", "reminderCardContent", "addGeniePlusReminderCard", "(Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderGpPurchaseReminderSectionContent;)V", "Lcom/disney/wdpro/recommender/cms/database/dto/model/ItineraryBannerData;", "bannerStateData", "", "isBannerSalesAvailableEnabled", "(Lcom/disney/wdpro/recommender/cms/database/dto/model/ItineraryBannerData;)Z", "isBannerNotSalesAvailableEnabled", "", "Lcom/disney/wdpro/commons/adapter/g;", "items", "", "getReminderProducts", "(Ljava/util/List;)Ljava/lang/String;", "sectionText", "currentOrder", "Lcom/disney/wdpro/recommender/cms/database/dto/model/MustDosGroupTypeData$GroupTypeID;", "mustDosGroupTypeId", "Lcom/disney/wdpro/recommender/core/model/SList1;", "generateSListItems", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;Lcom/disney/wdpro/recommender/cms/database/dto/model/MustDosGroupTypeData$GroupTypeID;)Ljava/util/List;", "getPartyMakeupForRACards", "()Ljava/lang/String;", "Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;", "uiRecommenderItems", "writeToDataStorage", "(Ljava/util/List;)V", "Lkotlin/Pair;", "", "convertItineraryItemsToUIItems", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "uIBundleBanner", "addBundleBanner", "(Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;)V", "selectedParkHeaderId", "locationId", "currentParkId", "addParkHeaderDivider", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z", "itemIndex", "Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryRecommendationsContainerAdapter$ItineraryRecommendationsContainerAdapterViewHolder;", "getItineraryRecommendationsContainerAdapterViewHolder", "(I)Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryRecommendationsContainerAdapter$ItineraryRecommendationsContainerAdapterViewHolder;", "Lcom/disney/wdpro/recommender/services/model/ItineraryItem;", "itineraryItem", "viewModel", "shouldShowCurrentTime", "(Lcom/disney/wdpro/recommender/services/model/ItineraryItem;Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;)Z", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderMyDayState;", "myDayState", "makeItin$recommender_lib_release", "(Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderMyDayState;)V", "makeItin", "addAlertHeaders$recommender_lib_release", "addAlertHeaders", "sendUserAlertAnalytics$recommender_lib_release", "sendUserAlertAnalytics", "getRecommendedActivities$recommender_lib_release", "getRecommendedActivities", "orderBundleBanners$recommender_lib_release", "orderBundleBanners", "mapBundleBanners$recommender_lib_release", "()Ljava/util/List;", "mapBundleBanners", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderPremierPassBannerContent;", "premierBannerContent", "getPremierBanner$recommender_lib_release", "getPremierBanner", "Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent$ReminderCardTrackingContent;", "getReminderCardTrackingContent", "()Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent$ReminderCardTrackingContent;", "determineOrderForCurrentItem", "(Ljava/util/List;)I", "addFooters$recommender_lib_release", "addFooters", "collectUserAlertsForAnalytics$recommender_lib_release", "collectUserAlertsForAnalytics", "Lcom/disney/wdpro/recommender/services/model/IItinerary;", "itinerary", "userAlerts", ScanAndGoApiPathConstants.PATH_LOCATIONS, "trackItineraryLoad$recommender_lib_release", "(Ljava/util/List;Lcom/disney/wdpro/recommender/services/model/IItinerary;Ljava/lang/String;Ljava/util/List;)V", "trackItineraryLoad", "transformItineraryToItems$recommender_lib_release", "transformItineraryToItems", "getLocationId$recommender_lib_release", "(Lcom/disney/wdpro/recommender/services/model/ItineraryItem;)Ljava/lang/String;", "getLocationId", "viewType", "getIndexForViewType", "(I)I", "itineraryId", "notify", "toggleLoadingMessage", "(Ljava/lang/String;Z)V", RecommenderServiceConstants.OLD_ITINERARY_ITEM_ID, "newItineraryItem", "replaceItineraryItem", "(Ljava/lang/String;Lcom/disney/wdpro/recommender/services/model/ItineraryItem;)V", RecommenderServiceConstants.ITINERARY_ITEM_ID, "moveRecommendedToMustDo", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/recommender/ui/common/DisclaimerFooterAdapter$ViewType;", "buildDisclaimerFooterItem", "(Ljava/util/List;)Lcom/disney/wdpro/recommender/ui/common/DisclaimerFooterAdapter$ViewType;", "removeItineraryItem", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "notifyAllChanged$recommender_lib_release", "notifyAllChanged", "getItineraryItem", "(Ljava/lang/String;)Lcom/disney/wdpro/recommender/services/model/ItineraryItem;", "getUIRecommenderItem", "(Ljava/lang/String;)Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;", "updateUIRecommenderWaitTimes", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lcom/disney/wdpro/recommender/core/fragments/ItineraryFragment;", "getItineraryFragment", "()Lcom/disney/wdpro/recommender/core/fragments/ItineraryFragment;", "Landroidx/recyclerview/widget/RecyclerView;", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "getOnboardingViewModel", "()Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "Lcom/disney/wdpro/recommender/core/interfaces/ItineraryActions;", "getItineraryActions", "()Lcom/disney/wdpro/recommender/core/interfaces/ItineraryActions;", "Lcom/disney/wdpro/recommender/ui/itinerary/genie_plus/factory/RecommenderGpReminderUiItemFactoryProvider;", "Landroidx/lifecycle/x;", "Lcom/disney/wdpro/analytics/o;", "Lyn/l;", "facilityRepository", "Lyn/l;", "getFacilityRepository", "()Lyn/l;", "setFacilityRepository", "(Lyn/l;)V", "Landroid/content/SharedPreferences;", "sharedPreferences", "Landroid/content/SharedPreferences;", "getSharedPreferences", "()Landroid/content/SharedPreferences;", "setSharedPreferences", "(Landroid/content/SharedPreferences;)V", "getSharedPreferences$annotations", "Lcom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils;", "linkedGuestUtils", "Lcom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils;", "getLinkedGuestUtils", "()Lcom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils;", "setLinkedGuestUtils", "(Lcom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils;)V", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "recommenderThemer", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "getRecommenderThemer", "()Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "setRecommenderThemer", "(Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;)V", "Lcom/disney/wdpro/recommender/ui/itinerary/recommended_activities/RecommenderRAUIItemFactory;", "recommenderRAUIRecommenderItemFactory", "Lcom/disney/wdpro/recommender/ui/itinerary/recommended_activities/RecommenderRAUIItemFactory;", "getRecommenderRAUIRecommenderItemFactory", "()Lcom/disney/wdpro/recommender/ui/itinerary/recommended_activities/RecommenderRAUIItemFactory;", "setRecommenderRAUIRecommenderItemFactory", "(Lcom/disney/wdpro/recommender/ui/itinerary/recommended_activities/RecommenderRAUIItemFactory;)V", "Lcom/disney/wdpro/recommender/ui/itinerary/ll_bundle_banner/factory/RecommenderLLBundleBannerUIItemFactoryProvider;", "recommenderLLBundleBannerUIItemFactory", "Lcom/disney/wdpro/recommender/ui/itinerary/ll_bundle_banner/factory/RecommenderLLBundleBannerUIItemFactoryProvider;", "getRecommenderLLBundleBannerUIItemFactory", "()Lcom/disney/wdpro/recommender/ui/itinerary/ll_bundle_banner/factory/RecommenderLLBundleBannerUIItemFactoryProvider;", "setRecommenderLLBundleBannerUIItemFactory", "(Lcom/disney/wdpro/recommender/ui/itinerary/ll_bundle_banner/factory/RecommenderLLBundleBannerUIItemFactoryProvider;)V", "Lcom/disney/wdpro/recommender/ui/itinerary/premier_pass_banner/factory/RecommenderPremierBannerUIItemFactoryProvider;", "recommenderLLPremierBannerUIItemFactory", "Lcom/disney/wdpro/recommender/ui/itinerary/premier_pass_banner/factory/RecommenderPremierBannerUIItemFactoryProvider;", "getRecommenderLLPremierBannerUIItemFactory", "()Lcom/disney/wdpro/recommender/ui/itinerary/premier_pass_banner/factory/RecommenderPremierBannerUIItemFactoryProvider;", "setRecommenderLLPremierBannerUIItemFactory", "(Lcom/disney/wdpro/recommender/ui/itinerary/premier_pass_banner/factory/RecommenderPremierBannerUIItemFactoryProvider;)V", "Lcom/disney/wdpro/opp/dine/service/manager/OppDataStorageManager;", "oppDataStorageManager", "Lcom/disney/wdpro/opp/dine/service/manager/OppDataStorageManager;", "getOppDataStorageManager", "()Lcom/disney/wdpro/opp/dine/service/manager/OppDataStorageManager;", "setOppDataStorageManager", "(Lcom/disney/wdpro/opp/dine/service/manager/OppDataStorageManager;)V", "Lcom/disney/wdpro/dinecheckin/service/manager/DineWalkUpListDataStorageManager;", "walkupListDataStorageManager", "Lcom/disney/wdpro/dinecheckin/service/manager/DineWalkUpListDataStorageManager;", "getWalkupListDataStorageManager", "()Lcom/disney/wdpro/dinecheckin/service/manager/DineWalkUpListDataStorageManager;", "setWalkupListDataStorageManager", "(Lcom/disney/wdpro/dinecheckin/service/manager/DineWalkUpListDataStorageManager;)V", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/f;", "getAuthenticationManager", "()Lcom/disney/wdpro/httpclient/authentication/f;", "setAuthenticationManager", "(Lcom/disney/wdpro/httpclient/authentication/f;)V", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "setTime", "(Lcom/disney/wdpro/commons/x;)V", "Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;", "analyticsUtils", "Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;", "getAnalyticsUtils", "()Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;", "setAnalyticsUtils", "(Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;)V", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/ItineraryAnalytics;", "itineraryAnalytics", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/ItineraryAnalytics;", "getItineraryAnalytics", "()Lcom/disney/wdpro/recommender/core/analytics/itinerary/ItineraryAnalytics;", "setItineraryAnalytics", "(Lcom/disney/wdpro/recommender/core/analytics/itinerary/ItineraryAnalytics;)V", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Lcom/disney/wdpro/commons/utils/a;", "getAppVersionUtils", "()Lcom/disney/wdpro/commons/utils/a;", "setAppVersionUtils", "(Lcom/disney/wdpro/commons/utils/a;)V", "Lcom/disney/wdpro/recommender/core/di/RecommenderMapDetailsProvider;", "genieMapDetailsProvider", "Lcom/disney/wdpro/recommender/core/di/RecommenderMapDetailsProvider;", "getGenieMapDetailsProvider", "()Lcom/disney/wdpro/recommender/core/di/RecommenderMapDetailsProvider;", "setGenieMapDetailsProvider", "(Lcom/disney/wdpro/recommender/core/di/RecommenderMapDetailsProvider;)V", "Lcom/disney/wdpro/service/business/DestinationCode;", "destinationCode", "Lcom/disney/wdpro/service/business/DestinationCode;", "getDestinationCode", "()Lcom/disney/wdpro/service/business/DestinationCode;", "setDestinationCode", "(Lcom/disney/wdpro/service/business/DestinationCode;)V", "Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "facilityManager", "Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "getFacilityManager", "()Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "setFacilityManager", "(Lcom/disney/wdpro/recommender/core/manager/FacilityManager;)V", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderDayOfArrivalReminderCardAnalyticsHelper;", "recommenderDayOfArrivalReminderCardAnalyticsHelper", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderDayOfArrivalReminderCardAnalyticsHelper;", "getRecommenderDayOfArrivalReminderCardAnalyticsHelper", "()Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderDayOfArrivalReminderCardAnalyticsHelper;", "setRecommenderDayOfArrivalReminderCardAnalyticsHelper", "(Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderDayOfArrivalReminderCardAnalyticsHelper;)V", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderPreArrivalReminderCardAnalyticsHelper;", "recommenderPreArrivalReminderCardAnalyticsHelper", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderPreArrivalReminderCardAnalyticsHelper;", "getRecommenderPreArrivalReminderCardAnalyticsHelper", "()Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderPreArrivalReminderCardAnalyticsHelper;", "setRecommenderPreArrivalReminderCardAnalyticsHelper", "(Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderPreArrivalReminderCardAnalyticsHelper;)V", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderRACardAnalyticsHelper;", "recommenderRACardAnalyticsHelper", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderRACardAnalyticsHelper;", "getRecommenderRACardAnalyticsHelper", "()Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderRACardAnalyticsHelper;", "setRecommenderRACardAnalyticsHelper", "(Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderRACardAnalyticsHelper;)V", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderPremierPassBannerAnalyticsHelper;", "recommenderPremierPassBannerAnalyticsHelper", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderPremierPassBannerAnalyticsHelper;", "getRecommenderPremierPassBannerAnalyticsHelper", "()Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderPremierPassBannerAnalyticsHelper;", "setRecommenderPremierPassBannerAnalyticsHelper", "(Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderPremierPassBannerAnalyticsHelper;)V", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderLLBundleBannerAnalyticsHelper;", "recommenderLLBundleBannerAnalyticsHelper", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderLLBundleBannerAnalyticsHelper;", "getRecommenderLLBundleBannerAnalyticsHelper", "()Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderLLBundleBannerAnalyticsHelper;", "setRecommenderLLBundleBannerAnalyticsHelper", "(Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderLLBundleBannerAnalyticsHelper;)V", "Lcom/disney/wdpro/recommender/ui/itinerary/usecase/RecommenderItineraryAppliesForHeaderUseCase;", "appliesForHeaderUseCase", "Lcom/disney/wdpro/recommender/ui/itinerary/usecase/RecommenderItineraryAppliesForHeaderUseCase;", "getAppliesForHeaderUseCase", "()Lcom/disney/wdpro/recommender/ui/itinerary/usecase/RecommenderItineraryAppliesForHeaderUseCase;", "setAppliesForHeaderUseCase", "(Lcom/disney/wdpro/recommender/ui/itinerary/usecase/RecommenderItineraryAppliesForHeaderUseCase;)V", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "rendererFactory", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "getRendererFactory$recommender_lib_release", "()Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "setRendererFactory$recommender_lib_release", "(Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;)V", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "Ljava/util/List;", "getItems", "setItems", "uiItineraryItems", "recyclerParent", "currentItinerary", "Lcom/disney/wdpro/recommender/services/model/IItinerary;", "getCurrentItinerary$recommender_lib_release", "()Lcom/disney/wdpro/recommender/services/model/IItinerary;", "setCurrentItinerary$recommender_lib_release", "(Lcom/disney/wdpro/recommender/services/model/IItinerary;)V", "Lcom/disney/wdpro/recommender/core/di/RecommenderEntryPoint;", "entryPoint", "Lcom/disney/wdpro/recommender/core/di/RecommenderEntryPoint;", "getEntryPoint", "()Lcom/disney/wdpro/recommender/core/di/RecommenderEntryPoint;", "Lcom/disney/wdpro/recommender/ui/model/UserAlertAnalyticsDataModel;", "userAlertAnalytics", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderGpPurchaseReminderSectionContent;", "getReminderCardContent$recommender_lib_release", "()Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderGpPurchaseReminderSectionContent;", "setReminderCardContent$recommender_lib_release", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderRAContent;", "recommendedActivitiesContent", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderLLBundleContent;", "bundleBanners", "getBundleBanners$recommender_lib_release", "setBundleBanners$recommender_lib_release", "premierPassBanners", "getPremierPassBanners$recommender_lib_release", "setPremierPassBanners$recommender_lib_release", "Lcom/disney/wdpro/recommender/domain/genie_day/model/RecommenderItineraryAlertIndicator;", "itineraryAlerts", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderItinerarySummaryPark;", "itinerarySummaryPark", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderItinerarySummaryPark;", "getItinerarySummaryPark$recommender_lib_release", "()Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderItinerarySummaryPark;", "setItinerarySummaryPark$recommender_lib_release", "(Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderItinerarySummaryPark;)V", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderGeniePlus;", "geniePlusData", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderGeniePlus;", "Ljava/lang/String;", "getSelectedParkHeaderId$recommender_lib_release", "setSelectedParkHeaderId$recommender_lib_release", "hasOnboarded", "Ljava/lang/Boolean;", "getHasOnboarded$recommender_lib_release", "()Ljava/lang/Boolean;", "setHasOnboarded$recommender_lib_release", "(Ljava/lang/Boolean;)V", "itineraryConflicted", "vasCallFailed", "itineraryCacheItems", "itineraryAdapterState", "Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryAdapterState;", "fulfillmentValue", "fulfillment", "Lgn0/a;", "itineraryRefreshMutex", "Lgn0/a;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nItineraryAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ItineraryAdapter.kt\ncom/disney/wdpro/recommender/ui/itinerary/ItineraryAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 5 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,1981:1\n1563#2:1982\n1634#2,3:1983\n1869#2,2:1987\n774#2:1989\n865#2,2:1990\n1573#2:1992\n1604#2,4:1993\n774#2:1997\n865#2,2:1998\n1878#2,3:2000\n360#2,7:2003\n388#2,7:2010\n1573#2:2017\n1604#2,4:2018\n1573#2:2022\n1604#2,4:2023\n1869#2,2:2027\n1869#2,2:2029\n1491#2:2031\n1516#2,3:2032\n1519#2,3:2042\n1878#2,3:2046\n774#2:2050\n865#2,2:2051\n1563#2:2053\n1634#2,3:2054\n1563#2:2057\n1634#2,3:2058\n1617#2,9:2061\n1869#2:2070\n1870#2:2072\n1626#2:2073\n1563#2:2074\n1634#2,3:2075\n1563#2:2078\n1634#2,3:2079\n1869#2,2:2082\n1869#2,2:2084\n1869#2,2:2086\n1869#2,2:2088\n774#2:2090\n865#2,2:2091\n1617#2,9:2093\n1869#2:2102\n1870#2:2104\n1626#2:2105\n1617#2,9:2106\n1869#2:2115\n1870#2:2117\n1626#2:2118\n1869#2,2:2119\n774#2:2121\n865#2,2:2122\n295#2,2:2124\n295#2,2:2126\n774#2:2128\n865#2,2:2129\n1878#2,2:2131\n1878#2,3:2133\n1563#2:2136\n1634#2,3:2137\n1880#2:2140\n1878#2,3:2141\n1878#2,3:2144\n1878#2,3:2147\n1878#2,3:2150\n774#2:2153\n865#2,2:2154\n774#2:2156\n865#2,2:2157\n774#2:2159\n865#2,2:2160\n295#2,2:2162\n295#2,2:2164\n1878#2,3:2166\n1869#2,2:2169\n1#3:1986\n1#3:2071\n1#3:2103\n1#3:2116\n382#4,7:2035\n216#5:2045\n217#5:2049\n*S KotlinDebug\n*F\n+ 1 ItineraryAdapter.kt\ncom/disney/wdpro/recommender/ui/itinerary/ItineraryAdapter\n*L\n379#1:1982\n379#1:1983,3\n491#1:1987,2\n520#1:1989\n520#1:1990,2\n525#1:1992\n525#1:1993,4\n526#1:1997\n526#1:1998,2\n527#1:2000,3\n571#1:2003,7\n584#1:2010,7\n592#1:2017\n592#1:2018,4\n619#1:2022\n619#1:2023,4\n649#1:2027,2\n675#1:2029,2\n734#1:2031\n734#1:2032,3\n734#1:2042,3\n738#1:2046,3\n864#1:2050\n864#1:2051,2\n866#1:2053\n866#1:2054,3\n873#1:2057\n873#1:2058,3\n893#1:2061,9\n893#1:2070\n893#1:2072\n893#1:2073\n903#1:2074\n903#1:2075,3\n904#1:2078\n904#1:2079,3\n938#1:2082,2\n969#1:2084,2\n1176#1:2086,2\n1186#1:2088,2\n1230#1:2090\n1230#1:2091,2\n1233#1:2093,9\n1233#1:2102\n1233#1:2104\n1233#1:2105\n1235#1:2106,9\n1235#1:2115\n1235#1:2117\n1235#1:2118\n1281#1:2119,2\n1328#1:2121\n1328#1:2122,2\n1357#1:2124,2\n1374#1:2126,2\n1385#1:2128\n1385#1:2129,2\n1390#1:2131,2\n1415#1:2133,3\n1470#1:2136\n1470#1:2137,3\n1390#1:2140\n1681#1:2141,3\n1690#1:2144,3\n1701#1:2147,3\n1717#1:2150,3\n1824#1:2153\n1824#1:2154,2\n1845#1:2156\n1845#1:2157,2\n1893#1:2159\n1893#1:2160,2\n1907#1:2162,2\n1911#1:2164,2\n1920#1:2166,3\n1198#1:2169,2\n893#1:2071\n1233#1:2103\n1235#1:2116\n734#1:2035,7\n736#1:2045\n736#1:2049\n*E\n"})
public final class ItineraryAdapter extends MABaseDiffUtilAdapter {
    public static final int $stable = 8;

    @Inject
    public AnalyticsUtils analyticsUtils;

    @Inject
    public com.disney.wdpro.commons.utils.a appVersionUtils;

    @Inject
    public RecommenderItineraryAppliesForHeaderUseCase appliesForHeaderUseCase;

    @Inject
    public com.disney.wdpro.httpclient.authentication.f authenticationManager;

    @NotNull
    private List<RecommenderLLBundleContent> bundleBanners;

    @NotNull
    private final Context context;

    @NotNull
    private final com.disney.wdpro.analytics.o crashHelper;

    @Nullable
    private IItinerary currentItinerary;

    @Inject
    public DestinationCode destinationCode;

    @NotNull
    private final RecommenderEntryPoint entryPoint;

    @Inject
    public FacilityManager facilityManager;

    @Inject
    public yn.l facilityRepository;
    private String fulfillment;
    private String fulfillmentValue;

    @Inject
    public RecommenderMapDetailsProvider genieMapDetailsProvider;

    @Nullable
    private RecommenderGeniePlus geniePlusData;

    @NotNull
    private final RecommenderGpReminderUiItemFactoryProvider gpReminderUiItemFactory;

    @Nullable
    private Boolean hasOnboarded;

    @NotNull
    private List<MADiffUtilAdapterItem> items;

    @NotNull
    private final ItineraryActions itineraryActions;

    @NotNull
    private ItineraryAdapterState itineraryAdapterState;

    @Nullable
    private List<RecommenderItineraryAlertIndicator> itineraryAlerts;

    @Inject
    public ItineraryAnalytics itineraryAnalytics;

    @Nullable
    private List<ItineraryItem> itineraryCacheItems;

    @Nullable
    private Boolean itineraryConflicted;

    @NotNull
    private final ItineraryFragment itineraryFragment;

    @NotNull
    private final gn0.a itineraryRefreshMutex;
    public RecommenderItinerarySummaryPark itinerarySummaryPark;

    @NotNull
    private final x lifecycleBoundCoroutineScope;

    @Inject
    public LinkedGuestUtils linkedGuestUtils;

    @NotNull
    private final OldOnboardingViewModel onboardingViewModel;

    @Inject
    public OppDataStorageManager oppDataStorageManager;

    @NotNull
    private List<RecommenderPremierPassBannerContent> premierPassBanners;

    @NotNull
    private List<RecommenderRAContent> recommendedActivitiesContent;

    @Inject
    public RecommenderDayOfArrivalReminderCardAnalyticsHelper recommenderDayOfArrivalReminderCardAnalyticsHelper;

    @Inject
    public RecommenderLLBundleBannerAnalyticsHelper recommenderLLBundleBannerAnalyticsHelper;

    @Inject
    public RecommenderLLBundleBannerUIItemFactoryProvider recommenderLLBundleBannerUIItemFactory;

    @Inject
    public RecommenderPremierBannerUIItemFactoryProvider recommenderLLPremierBannerUIItemFactory;

    @Inject
    public RecommenderPreArrivalReminderCardAnalyticsHelper recommenderPreArrivalReminderCardAnalyticsHelper;

    @Inject
    public RecommenderPremierPassBannerAnalyticsHelper recommenderPremierPassBannerAnalyticsHelper;

    @Inject
    public RecommenderRACardAnalyticsHelper recommenderRACardAnalyticsHelper;

    @Inject
    public RecommenderRAUIItemFactory recommenderRAUIRecommenderItemFactory;

    @Inject
    public RecommenderThemer recommenderThemer;

    @Nullable
    private RecyclerView recyclerParent;

    @NotNull
    private final RecyclerView recyclerView;

    @Nullable
    private RecommenderGpPurchaseReminderSectionContent reminderCardContent;

    @Inject
    public MAAssetTypeRendererFactory rendererFactory;

    @Nullable
    private String selectedParkHeaderId;

    @Inject
    public SharedPreferences sharedPreferences;

    @Inject
    public com.disney.wdpro.commons.x time;

    @NotNull
    private List<MADiffUtilAdapterItem> uiItineraryItems;

    @NotNull
    private List<? extends UIRecommenderItem> uiRecommenderItems;

    @NotNull
    private List<UserAlertAnalyticsDataModel> userAlertAnalytics;

    @Nullable
    private Boolean vasCallFailed;

    @Inject
    public DineWalkUpListDataStorageManager walkupListDataStorageManager;

    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RecommenderLLBundleContent.BundleBannerStates.values().length];
            try {
                iArr[RecommenderLLBundleContent.BundleBannerStates.PURCHASE_LL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RecommenderLLBundleContent.BundleBannerStates.BOOK_LL_NOW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RecommenderLLBundleContent.BundleBannerStates.BOOK_LL_AFTER_REDEEMING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[RecommenderLLBundleContent.BundleBannerStates.FINISH_BOOKING_LL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[RecommenderLLBundleContent.BundleBannerStates.SELECTIONS_SECURED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[RecommenderLLBundleContent.BundleBannerStates.LEARN_MORE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.recommender.ui.itinerary.ItineraryAdapter$convertItineraryItemsToUIItems$1, reason: invalid class name */
    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.recommender.ui.itinerary.ItineraryAdapter", f = "ItineraryAdapter.kt", i = {0, 0, 0, 0, 0}, l = {1316}, m = "convertItineraryItemsToUIItems", n = {"currentParkId", "planIndex", "planCount", ScanAndGoApiPathConstants.PATH_LOCATIONS, "selectParkName"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ItineraryAdapter.this.convertItineraryItemsToUIItems(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.recommender.ui.itinerary.ItineraryAdapter$refreshItinerary$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.recommender.ui.itinerary.ItineraryAdapter$refreshItinerary$1", f = "ItineraryAdapter.kt", i = {0, 0, MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS}, l = {1987, 311, 323}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$i$f$withLock", "$this$withLock_u24default$iv", "selectedParkId", "$i$f$withLock", "$i$a$-withLock$default-ItineraryAdapter$refreshItinerary$1$1", "$this$withLock_u24default$iv", "itinerary", "uiRecommenderItems", ScanAndGoApiPathConstants.PATH_LOCATIONS, "$i$f$withLock", "$i$a$-withLock$default-ItineraryAdapter$refreshItinerary$1$1"}, s = {"L$0", "I$0", "L$0", "L$1", "I$0", "I$1", "L$0", "L$2", "L$3", "L$4", "I$0", "I$1"}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    @SourceDebugExtension({"SMAP\nItineraryAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ItineraryAdapter.kt\ncom/disney/wdpro/recommender/ui/itinerary/ItineraryAdapter$refreshItinerary$1\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1981:1\n116#2,10:1982\n126#2:1998\n1#3:1992\n295#4,2:1993\n1761#4,3:1995\n*S KotlinDebug\n*F\n+ 1 ItineraryAdapter.kt\ncom/disney/wdpro/recommender/ui/itinerary/ItineraryAdapter$refreshItinerary$1\n*L\n298#1:1982,10\n298#1:1998\n339#1:1993,2\n347#1:1995,3\n*E\n"})
    static final class C00091 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        C00091(Continuation<? super C00091> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ItineraryAdapter.this.new C00091(continuation);
        }

        /* JADX WARN: Code duplicated, block: B:104:0x0223  */
        /* JADX WARN: Code duplicated, block: B:105:0x0224  */
        /* JADX WARN: Code duplicated, block: B:114:0x0190 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:123:0x01e6 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:124:0x0215 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:125:0x01f6 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:126:0x0206 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:127:0x0214 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:129:0x01ca A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:130:0x01ca A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:131:0x01ca A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:132:0x01ca A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:43:0x0140 A[Catch: all -> 0x00d0, TryCatch #0 {all -> 0x00d0, blocks: (B:41:0x0127, B:43:0x0140, B:44:0x0143, B:45:0x014e, B:47:0x0154, B:49:0x0161, B:52:0x0169, B:54:0x0175, B:56:0x0181, B:60:0x0191, B:62:0x0195, B:64:0x019b, B:66:0x01a1, B:68:0x01ab, B:70:0x01b1, B:72:0x01bc, B:102:0x0215, B:106:0x0225, B:75:0x01c6, B:76:0x01ca, B:78:0x01d0, B:80:0x01dc, B:82:0x01e2, B:84:0x01e6, B:86:0x01ec, B:88:0x01f2, B:90:0x01f6, B:92:0x01fc, B:94:0x0202, B:96:0x0206, B:98:0x020c, B:22:0x0075, B:24:0x0096, B:33:0x00d4, B:35:0x00f8), top: B:111:0x0075 }] */
        /* JADX WARN: Code duplicated, block: B:47:0x0154 A[Catch: all -> 0x00d0, TryCatch #0 {all -> 0x00d0, blocks: (B:41:0x0127, B:43:0x0140, B:44:0x0143, B:45:0x014e, B:47:0x0154, B:49:0x0161, B:52:0x0169, B:54:0x0175, B:56:0x0181, B:60:0x0191, B:62:0x0195, B:64:0x019b, B:66:0x01a1, B:68:0x01ab, B:70:0x01b1, B:72:0x01bc, B:102:0x0215, B:106:0x0225, B:75:0x01c6, B:76:0x01ca, B:78:0x01d0, B:80:0x01dc, B:82:0x01e2, B:84:0x01e6, B:86:0x01ec, B:88:0x01f2, B:90:0x01f6, B:92:0x01fc, B:94:0x0202, B:96:0x0206, B:98:0x020c, B:22:0x0075, B:24:0x0096, B:33:0x00d4, B:35:0x00f8), top: B:111:0x0075 }] */
        /* JADX WARN: Code duplicated, block: B:49:0x0161 A[Catch: all -> 0x00d0, TryCatch #0 {all -> 0x00d0, blocks: (B:41:0x0127, B:43:0x0140, B:44:0x0143, B:45:0x014e, B:47:0x0154, B:49:0x0161, B:52:0x0169, B:54:0x0175, B:56:0x0181, B:60:0x0191, B:62:0x0195, B:64:0x019b, B:66:0x01a1, B:68:0x01ab, B:70:0x01b1, B:72:0x01bc, B:102:0x0215, B:106:0x0225, B:75:0x01c6, B:76:0x01ca, B:78:0x01d0, B:80:0x01dc, B:82:0x01e2, B:84:0x01e6, B:86:0x01ec, B:88:0x01f2, B:90:0x01f6, B:92:0x01fc, B:94:0x0202, B:96:0x0206, B:98:0x020c, B:22:0x0075, B:24:0x0096, B:33:0x00d4, B:35:0x00f8), top: B:111:0x0075 }] */
        /* JADX WARN: Code duplicated, block: B:50:0x0166  */
        /* JADX WARN: Code duplicated, block: B:69:0x01b0  */
        /* JADX WARN: Code duplicated, block: B:75:0x01c6 A[Catch: all -> 0x00d0, TryCatch #0 {all -> 0x00d0, blocks: (B:41:0x0127, B:43:0x0140, B:44:0x0143, B:45:0x014e, B:47:0x0154, B:49:0x0161, B:52:0x0169, B:54:0x0175, B:56:0x0181, B:60:0x0191, B:62:0x0195, B:64:0x019b, B:66:0x01a1, B:68:0x01ab, B:70:0x01b1, B:72:0x01bc, B:102:0x0215, B:106:0x0225, B:75:0x01c6, B:76:0x01ca, B:78:0x01d0, B:80:0x01dc, B:82:0x01e2, B:84:0x01e6, B:86:0x01ec, B:88:0x01f2, B:90:0x01f6, B:92:0x01fc, B:94:0x0202, B:96:0x0206, B:98:0x020c, B:22:0x0075, B:24:0x0096, B:33:0x00d4, B:35:0x00f8), top: B:111:0x0075 }] */
        /* JADX WARN: Code duplicated, block: B:78:0x01d0 A[Catch: all -> 0x00d0, TryCatch #0 {all -> 0x00d0, blocks: (B:41:0x0127, B:43:0x0140, B:44:0x0143, B:45:0x014e, B:47:0x0154, B:49:0x0161, B:52:0x0169, B:54:0x0175, B:56:0x0181, B:60:0x0191, B:62:0x0195, B:64:0x019b, B:66:0x01a1, B:68:0x01ab, B:70:0x01b1, B:72:0x01bc, B:102:0x0215, B:106:0x0225, B:75:0x01c6, B:76:0x01ca, B:78:0x01d0, B:80:0x01dc, B:82:0x01e2, B:84:0x01e6, B:86:0x01ec, B:88:0x01f2, B:90:0x01f6, B:92:0x01fc, B:94:0x0202, B:96:0x0206, B:98:0x020c, B:22:0x0075, B:24:0x0096, B:33:0x00d4, B:35:0x00f8), top: B:111:0x0075 }] */
        /* JADX WARN: Code duplicated, block: B:80:0x01dc A[Catch: all -> 0x00d0, TryCatch #0 {all -> 0x00d0, blocks: (B:41:0x0127, B:43:0x0140, B:44:0x0143, B:45:0x014e, B:47:0x0154, B:49:0x0161, B:52:0x0169, B:54:0x0175, B:56:0x0181, B:60:0x0191, B:62:0x0195, B:64:0x019b, B:66:0x01a1, B:68:0x01ab, B:70:0x01b1, B:72:0x01bc, B:102:0x0215, B:106:0x0225, B:75:0x01c6, B:76:0x01ca, B:78:0x01d0, B:80:0x01dc, B:82:0x01e2, B:84:0x01e6, B:86:0x01ec, B:88:0x01f2, B:90:0x01f6, B:92:0x01fc, B:94:0x0202, B:96:0x0206, B:98:0x020c, B:22:0x0075, B:24:0x0096, B:33:0x00d4, B:35:0x00f8), top: B:111:0x0075 }] */
        /* JADX WARN: Code duplicated, block: B:81:0x01e1  */
        /* JADX WARN: Code duplicated, block: B:86:0x01ec A[Catch: all -> 0x00d0, TryCatch #0 {all -> 0x00d0, blocks: (B:41:0x0127, B:43:0x0140, B:44:0x0143, B:45:0x014e, B:47:0x0154, B:49:0x0161, B:52:0x0169, B:54:0x0175, B:56:0x0181, B:60:0x0191, B:62:0x0195, B:64:0x019b, B:66:0x01a1, B:68:0x01ab, B:70:0x01b1, B:72:0x01bc, B:102:0x0215, B:106:0x0225, B:75:0x01c6, B:76:0x01ca, B:78:0x01d0, B:80:0x01dc, B:82:0x01e2, B:84:0x01e6, B:86:0x01ec, B:88:0x01f2, B:90:0x01f6, B:92:0x01fc, B:94:0x0202, B:96:0x0206, B:98:0x020c, B:22:0x0075, B:24:0x0096, B:33:0x00d4, B:35:0x00f8), top: B:111:0x0075 }] */
        /* JADX WARN: Code duplicated, block: B:87:0x01f1  */
        /* JADX WARN: Code duplicated, block: B:92:0x01fc A[Catch: all -> 0x00d0, TryCatch #0 {all -> 0x00d0, blocks: (B:41:0x0127, B:43:0x0140, B:44:0x0143, B:45:0x014e, B:47:0x0154, B:49:0x0161, B:52:0x0169, B:54:0x0175, B:56:0x0181, B:60:0x0191, B:62:0x0195, B:64:0x019b, B:66:0x01a1, B:68:0x01ab, B:70:0x01b1, B:72:0x01bc, B:102:0x0215, B:106:0x0225, B:75:0x01c6, B:76:0x01ca, B:78:0x01d0, B:80:0x01dc, B:82:0x01e2, B:84:0x01e6, B:86:0x01ec, B:88:0x01f2, B:90:0x01f6, B:92:0x01fc, B:94:0x0202, B:96:0x0206, B:98:0x020c, B:22:0x0075, B:24:0x0096, B:33:0x00d4, B:35:0x00f8), top: B:111:0x0075 }] */
        /* JADX WARN: Code duplicated, block: B:93:0x0201  */
        /* JADX WARN: Code duplicated, block: B:98:0x020c A[Catch: all -> 0x00d0, TryCatch #0 {all -> 0x00d0, blocks: (B:41:0x0127, B:43:0x0140, B:44:0x0143, B:45:0x014e, B:47:0x0154, B:49:0x0161, B:52:0x0169, B:54:0x0175, B:56:0x0181, B:60:0x0191, B:62:0x0195, B:64:0x019b, B:66:0x01a1, B:68:0x01ab, B:70:0x01b1, B:72:0x01bc, B:102:0x0215, B:106:0x0225, B:75:0x01c6, B:76:0x01ca, B:78:0x01d0, B:80:0x01dc, B:82:0x01e2, B:84:0x01e6, B:86:0x01ec, B:88:0x01f2, B:90:0x01f6, B:92:0x01fc, B:94:0x0202, B:96:0x0206, B:98:0x020c, B:22:0x0075, B:24:0x0096, B:33:0x00d4, B:35:0x00f8), top: B:111:0x0075 }] */
        /* JADX WARN: Code duplicated, block: B:99:0x0211  */
        public final Object invokeSuspend(Object obj) throws Throwable {
            ItineraryAdapter itineraryAdapter;
            gn0.a aVar;
            int i;
            IItinerary currentItinerary;
            Ref.ObjectRef objectRef;
            Ref.ObjectRef objectRef2;
            Object objConvertItineraryItemsToUIItems;
            IItinerary iItinerary;
            ItineraryAdapter itineraryAdapter2;
            gn0.a aVar2;
            Ref.ObjectRef objectRef3;
            Ref.ObjectRef objectRef4;
            gn0.a aVar3;
            RecommenderGpPurchaseReminderSectionContent reminderCardContent;
            Iterator it;
            Object next;
            UIRecommenderItem uIRecommenderItem;
            String ancestorThemeParkId;
            Iterable iterable;
            Iterator it2;
            UIRecommenderItem uIRecommenderItem2;
            ItineraryItem itineraryItem;
            ItineraryItem.ItemType itemType;
            ItineraryItem itineraryItem2;
            ItineraryItem.ItemType itemType2;
            ItineraryItem itineraryItem3;
            ItineraryItem.ItemType itemType3;
            ItineraryItem itineraryItem4;
            ItineraryItem.ItemType itemType4;
            ItineraryItem itineraryItem5;
            String experienceId;
            Facility facility;
            ItineraryItem itineraryItem6;
            String experienceId2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            boolean z = true;
            try {
                try {
                    if (i2 == 0) {
                        ResultKt.throwOnFailure(obj);
                        gn0.a aVar4 = ItineraryAdapter.this.itineraryRefreshMutex;
                        itineraryAdapter = ItineraryAdapter.this;
                        this.L$0 = aVar4;
                        this.L$1 = itineraryAdapter;
                        this.I$0 = 0;
                        this.label = 1;
                        if (aVar4.q((Object) null, this) != coroutine_suspended) {
                            aVar = aVar4;
                            i = 0;
                        }
                        return coroutine_suspended;
                    }
                    if (i2 != 1) {
                        if (i2 == 2) {
                            aVar3 = (gn0.a) this.L$0;
                            ResultKt.throwOnFailure(obj);
                            Unit unit = Unit.INSTANCE;
                            aVar3.u((Object) null);
                            return unit;
                        }
                        if (i2 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        objectRef4 = (Ref.ObjectRef) this.L$4;
                        objectRef3 = (Ref.ObjectRef) this.L$3;
                        iItinerary = (IItinerary) this.L$2;
                        itineraryAdapter2 = (ItineraryAdapter) this.L$1;
                        aVar2 = (gn0.a) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        objConvertItineraryItemsToUIItems = obj;
                        Pair pair = (Pair) objConvertItineraryItemsToUIItems;
                        objectRef3.element = pair.getFirst();
                        objectRef4.element = pair.getSecond();
                        objectRef2 = objectRef4;
                        objectRef = objectRef3;
                        aVar = aVar2;
                        itineraryAdapter = itineraryAdapter2;
                        currentItinerary = iItinerary;
                        itineraryAdapter.addAlertHeaders$recommender_lib_release();
                        itineraryAdapter.getItems().addAll(itineraryAdapter.uiItineraryItems);
                        itineraryAdapter.orderBundleBanners$recommender_lib_release();
                        reminderCardContent = itineraryAdapter.getReminderCardContent();
                        if (reminderCardContent != null) {
                            itineraryAdapter.addGeniePlusReminderCard(reminderCardContent);
                        }
                        itineraryAdapter.addFooters$recommender_lib_release();
                        it = ((Iterable) objectRef.element).iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                            UIRecommenderItem uIRecommenderItem3 = (UIRecommenderItem) next;
                            itineraryItem6 = uIRecommenderItem3.getItineraryItem();
                            if (itineraryItem6 != null) {
                                experienceId2 = itineraryItem6.getExperienceId();
                            } else {
                                experienceId2 = null;
                            }
                            if (experienceId2 == null && uIRecommenderItem3.getItineraryItem().getItemType() != ItineraryItem.ItemType.PP && uIRecommenderItem3.getItineraryItem().getItemType() != ItineraryItem.ItemType.RESORT && itineraryAdapter.getAppliesForHeaderUseCase().invoke(uIRecommenderItem3.getItineraryItem())) {
                                break;
                            }
                        }
                        uIRecommenderItem = (UIRecommenderItem) next;
                        if (uIRecommenderItem != null || (itineraryItem5 = uIRecommenderItem.getItineraryItem()) == null || (experienceId = itineraryItem5.getExperienceId()) == null || (facility = itineraryAdapter.getFacilityManager().getFacility(experienceId)) == null) {
                            ancestorThemeParkId = null;
                        } else {
                            ancestorThemeParkId = facility.getAncestorThemeParkId();
                        }
                        itineraryAdapter.setSelectedParkHeaderId$recommender_lib_release(ancestorThemeParkId);
                        iterable = (Iterable) objectRef.element;
                        if ((iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                            it2 = iterable.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    uIRecommenderItem2 = (UIRecommenderItem) it2.next();
                                    itineraryItem = uIRecommenderItem2.getItineraryItem();
                                    if (itineraryItem != null) {
                                        itemType = itineraryItem.getItemType();
                                    } else {
                                        itemType = null;
                                    }
                                    if (itemType != ItineraryItem.ItemType.PP) {
                                        itineraryItem2 = uIRecommenderItem2.getItineraryItem();
                                        if (itineraryItem2 != null) {
                                            itemType2 = itineraryItem2.getItemType();
                                        } else {
                                            itemType2 = null;
                                        }
                                        if (itemType2 != ItineraryItem.ItemType.RESORT) {
                                            continue;
                                        } else {
                                            itineraryItem3 = uIRecommenderItem2.getItineraryItem();
                                            if (itineraryItem3 != null) {
                                                itemType3 = itineraryItem3.getItemType();
                                            } else {
                                                itemType3 = null;
                                            }
                                            if (itemType3 != ItineraryItem.ItemType.RA) {
                                                continue;
                                            } else {
                                                itineraryItem4 = uIRecommenderItem2.getItineraryItem();
                                                if (itineraryItem4 != null) {
                                                    itemType4 = itineraryItem4.getItemType();
                                                } else {
                                                    itemType4 = null;
                                                }
                                                if (itemType4 != null) {
                                                }
                                            }
                                        }
                                    }
                                }
                                itineraryAdapter.getItems().add(0, new ItinerarySummaryParkAdapter.ItinerarySummaryParkAdapterViewType(itineraryAdapter.getHasOnboarded(), itineraryAdapter.getSelectedParkHeaderId(), itineraryAdapter.getItinerarySummaryPark$recommender_lib_release().getItineraryDate(), Boxing.boxBoolean(itineraryAdapter.getItinerarySummaryPark$recommender_lib_release().getItineraryErrored()), itineraryAdapter.getItinerarySummaryPark$recommender_lib_release().getHideParkSummaryImage(), itineraryAdapter.getItinerarySummaryPark$recommender_lib_release().getEditSelectionsParkId(), Boxing.boxBoolean(z)));
                                itineraryAdapter.trackItineraryLoad$recommender_lib_release((List) objectRef.element, currentItinerary, itineraryAdapter.collectUserAlertsForAnalytics$recommender_lib_release(), (List) objectRef2.element);
                                itineraryAdapter.sendUserAlertAnalytics$recommender_lib_release();
                                itineraryAdapter.notifyAllChanged$recommender_lib_release();
                                Unit unit2 = Unit.INSTANCE;
                                aVar.u((Object) null);
                                return Unit.INSTANCE;
                            }
                        }
                        if (!Intrinsics.areEqual(itineraryAdapter.getHasOnboarded(), Boxing.boxBoolean(true))) {
                            z = false;
                        }
                        itineraryAdapter.getItems().add(0, new ItinerarySummaryParkAdapter.ItinerarySummaryParkAdapterViewType(itineraryAdapter.getHasOnboarded(), itineraryAdapter.getSelectedParkHeaderId(), itineraryAdapter.getItinerarySummaryPark$recommender_lib_release().getItineraryDate(), Boxing.boxBoolean(itineraryAdapter.getItinerarySummaryPark$recommender_lib_release().getItineraryErrored()), itineraryAdapter.getItinerarySummaryPark$recommender_lib_release().getHideParkSummaryImage(), itineraryAdapter.getItinerarySummaryPark$recommender_lib_release().getEditSelectionsParkId(), Boxing.boxBoolean(z)));
                        itineraryAdapter.trackItineraryLoad$recommender_lib_release((List) objectRef.element, currentItinerary, itineraryAdapter.collectUserAlertsForAnalytics$recommender_lib_release(), (List) objectRef2.element);
                        itineraryAdapter.sendUserAlertAnalytics$recommender_lib_release();
                        itineraryAdapter.notifyAllChanged$recommender_lib_release();
                        Unit unit3 = Unit.INSTANCE;
                        aVar.u((Object) null);
                        return Unit.INSTANCE;
                    }
                    i = this.I$0;
                    itineraryAdapter = (ItineraryAdapter) this.L$1;
                    aVar = (gn0.a) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    itineraryAdapter.setItems(new ArrayList());
                    itineraryAdapter.uiItineraryItems = new ArrayList();
                    itineraryAdapter.getRecommenderThemer().refreshGlobalDocuments();
                    if (!itineraryAdapter.getOnboardingViewModel().isPreArrival$recommender_lib_release()) {
                        itineraryAdapter.getPremierBanner$recommender_lib_release(itineraryAdapter.getPremierPassBanners$recommender_lib_release());
                        currentItinerary = itineraryAdapter.getCurrentItinerary();
                        objectRef = new Ref.ObjectRef();
                        objectRef.element = CollectionsKt.emptyList();
                        objectRef2 = new Ref.ObjectRef();
                        objectRef2.element = new ArrayList();
                        if (currentItinerary != null) {
                            this.L$0 = aVar;
                            this.L$1 = itineraryAdapter;
                            this.L$2 = currentItinerary;
                            this.L$3 = objectRef;
                            this.L$4 = objectRef2;
                            this.I$0 = i;
                            this.I$1 = 0;
                            this.label = 3;
                            objConvertItineraryItemsToUIItems = itineraryAdapter.convertItineraryItemsToUIItems(this);
                            if (objConvertItineraryItemsToUIItems != coroutine_suspended) {
                                iItinerary = currentItinerary;
                                itineraryAdapter2 = itineraryAdapter;
                                aVar2 = aVar;
                                objectRef3 = objectRef;
                                objectRef4 = objectRef2;
                                Pair pair2 = (Pair) objConvertItineraryItemsToUIItems;
                                objectRef3.element = pair2.getFirst();
                                objectRef4.element = pair2.getSecond();
                                objectRef2 = objectRef4;
                                objectRef = objectRef3;
                                aVar = aVar2;
                                itineraryAdapter = itineraryAdapter2;
                                currentItinerary = iItinerary;
                            }
                        }
                        itineraryAdapter.addAlertHeaders$recommender_lib_release();
                        itineraryAdapter.getItems().addAll(itineraryAdapter.uiItineraryItems);
                        itineraryAdapter.orderBundleBanners$recommender_lib_release();
                        reminderCardContent = itineraryAdapter.getReminderCardContent();
                        if (reminderCardContent != null) {
                            itineraryAdapter.addGeniePlusReminderCard(reminderCardContent);
                        }
                        itineraryAdapter.addFooters$recommender_lib_release();
                        it = ((Iterable) objectRef.element).iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                            UIRecommenderItem uIRecommenderItem4 = (UIRecommenderItem) next;
                            itineraryItem6 = uIRecommenderItem4.getItineraryItem();
                            if (itineraryItem6 != null) {
                                experienceId2 = itineraryItem6.getExperienceId();
                            } else {
                                experienceId2 = null;
                            }
                            if (experienceId2 == null) {
                            }
                        }
                        uIRecommenderItem = (UIRecommenderItem) next;
                        if (uIRecommenderItem != null) {
                            ancestorThemeParkId = null;
                        } else {
                            ancestorThemeParkId = null;
                        }
                        itineraryAdapter.setSelectedParkHeaderId$recommender_lib_release(ancestorThemeParkId);
                        iterable = (Iterable) objectRef.element;
                        if (iterable instanceof Collection) {
                            it2 = iterable.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    uIRecommenderItem2 = (UIRecommenderItem) it2.next();
                                    itineraryItem = uIRecommenderItem2.getItineraryItem();
                                    if (itineraryItem != null) {
                                        itemType = itineraryItem.getItemType();
                                    } else {
                                        itemType = null;
                                    }
                                    if (itemType != ItineraryItem.ItemType.PP) {
                                        itineraryItem2 = uIRecommenderItem2.getItineraryItem();
                                        if (itineraryItem2 != null) {
                                            itemType2 = itineraryItem2.getItemType();
                                        } else {
                                            itemType2 = null;
                                        }
                                        if (itemType2 != ItineraryItem.ItemType.RESORT) {
                                            itineraryItem3 = uIRecommenderItem2.getItineraryItem();
                                            if (itineraryItem3 != null) {
                                                itemType3 = itineraryItem3.getItemType();
                                            } else {
                                                itemType3 = null;
                                            }
                                            if (itemType3 != ItineraryItem.ItemType.RA) {
                                                itineraryItem4 = uIRecommenderItem2.getItineraryItem();
                                                if (itineraryItem4 != null) {
                                                    itemType4 = itineraryItem4.getItemType();
                                                } else {
                                                    itemType4 = null;
                                                }
                                                if (itemType4 != null) {
                                                }
                                            } else {
                                                continue;
                                            }
                                        } else {
                                            continue;
                                        }
                                    }
                                } else if (!Intrinsics.areEqual(itineraryAdapter.getHasOnboarded(), Boxing.boxBoolean(true))) {
                                    z = false;
                                }
                            }
                        } else {
                            it2 = iterable.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    uIRecommenderItem2 = (UIRecommenderItem) it2.next();
                                    itineraryItem = uIRecommenderItem2.getItineraryItem();
                                    if (itineraryItem != null) {
                                        itemType = itineraryItem.getItemType();
                                    } else {
                                        itemType = null;
                                    }
                                    if (itemType != ItineraryItem.ItemType.PP) {
                                        itineraryItem2 = uIRecommenderItem2.getItineraryItem();
                                        if (itineraryItem2 != null) {
                                            itemType2 = itineraryItem2.getItemType();
                                        } else {
                                            itemType2 = null;
                                        }
                                        if (itemType2 != ItineraryItem.ItemType.RESORT) {
                                            itineraryItem3 = uIRecommenderItem2.getItineraryItem();
                                            if (itineraryItem3 != null) {
                                                itemType3 = itineraryItem3.getItemType();
                                            } else {
                                                itemType3 = null;
                                            }
                                            if (itemType3 != ItineraryItem.ItemType.RA) {
                                                itineraryItem4 = uIRecommenderItem2.getItineraryItem();
                                                if (itineraryItem4 != null) {
                                                    itemType4 = itineraryItem4.getItemType();
                                                } else {
                                                    itemType4 = null;
                                                }
                                                if (itemType4 != null) {
                                                }
                                            } else {
                                                continue;
                                            }
                                        } else {
                                            continue;
                                        }
                                    }
                                } else if (!Intrinsics.areEqual(itineraryAdapter.getHasOnboarded(), Boxing.boxBoolean(true))) {
                                    z = false;
                                }
                            }
                        }
                        itineraryAdapter.getItems().add(0, new ItinerarySummaryParkAdapter.ItinerarySummaryParkAdapterViewType(itineraryAdapter.getHasOnboarded(), itineraryAdapter.getSelectedParkHeaderId(), itineraryAdapter.getItinerarySummaryPark$recommender_lib_release().getItineraryDate(), Boxing.boxBoolean(itineraryAdapter.getItinerarySummaryPark$recommender_lib_release().getItineraryErrored()), itineraryAdapter.getItinerarySummaryPark$recommender_lib_release().getHideParkSummaryImage(), itineraryAdapter.getItinerarySummaryPark$recommender_lib_release().getEditSelectionsParkId(), Boxing.boxBoolean(z)));
                        itineraryAdapter.trackItineraryLoad$recommender_lib_release((List) objectRef.element, currentItinerary, itineraryAdapter.collectUserAlertsForAnalytics$recommender_lib_release(), (List) objectRef2.element);
                        itineraryAdapter.sendUserAlertAnalytics$recommender_lib_release();
                        itineraryAdapter.notifyAllChanged$recommender_lib_release();
                        Unit unit4 = Unit.INSTANCE;
                        aVar.u((Object) null);
                        return Unit.INSTANCE;
                    }
                    String str = (String) itineraryAdapter.getOnboardingViewModel().selectedParkId$recommender_lib_release().getValue();
                    itineraryAdapter.itineraryAdapterState = new ItineraryAdapterState.OnboardedPreArrival(str, itineraryAdapter, itineraryAdapter.gpReminderUiItemFactory);
                    ItineraryAdapterState itineraryAdapterState = itineraryAdapter.itineraryAdapterState;
                    this.L$0 = aVar;
                    this.L$1 = SpillingKt.nullOutSpilledVariable(str);
                    this.I$0 = i;
                    this.I$1 = 0;
                    this.label = 2;
                    if (itineraryAdapterState.buildAdapterItemsList(itineraryAdapter, this) != coroutine_suspended) {
                        aVar3 = aVar;
                        Unit unit5 = Unit.INSTANCE;
                        aVar3.u((Object) null);
                        return unit5;
                    }
                    return coroutine_suspended;
                } catch (Throwable th) {
                    th = th;
                    gn0.a aVar5 = aVar;
                    aVar5.u((Object) null);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.recommender.ui.itinerary.ItineraryAdapter$writeToDataStorage$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/lang/Object;"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.recommender.ui.itinerary.ItineraryAdapter$writeToDataStorage$2", f = "ItineraryAdapter.kt", i = {0, 0, 0}, l = {1297}, m = "invokeSuspend", n = {"$this$runBlocking", com.disney.wdpro.ref_unify_messaging.model.b.EXTRA_SWID, "$i$a$-let-ItineraryAdapter$writeToDataStorage$2$1"}, s = {"L$0", "L$1", "I$0"}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Object>, Object> {
        final /* synthetic */ ArrayList<Reservation> $reservations;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(ArrayList<Reservation> arrayList, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$reservations = arrayList;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = ItineraryAdapter.this.new AnonymousClass2(this.$reservations, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        public final Object invokeSuspend(Object obj) {
            p0 p0Var = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    String userSwid = ItineraryAdapter.this.getAuthenticationManager().getUserSwid();
                    if (userSwid == null) {
                        return Boxing.boxInt(gn.e.l("Saving walk-ups failed: userSwid is null", new Object[0]));
                    }
                    ItineraryAdapter itineraryAdapter = ItineraryAdapter.this;
                    ArrayList<Reservation> arrayList = this.$reservations;
                    DineWalkUpListDataStorageManager walkupListDataStorageManager = itineraryAdapter.getWalkupListDataStorageManager();
                    this.L$0 = p0Var;
                    this.L$1 = SpillingKt.nullOutSpilledVariable(userSwid);
                    this.I$0 = 0;
                    this.label = 1;
                    if (walkupListDataStorageManager.writeList(arrayList, userSwid, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            } catch (Exception e) {
                return Boxing.boxInt(gn.e.l("Saving walk-ups failed: " + e, new Object[0]));
            }
        }

        public final Object invoke(p0 p0Var, Continuation<Object> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ItineraryAdapter(@NotNull Context context, @NotNull ItineraryFragment itineraryFragment, @NotNull RecyclerView recyclerView, @NotNull OldOnboardingViewModel oldOnboardingViewModel, @NotNull ItineraryActions itineraryActions, @NotNull RecommenderGpReminderUiItemFactoryProvider recommenderGpReminderUiItemFactoryProvider, @NotNull x xVar, @NotNull com.disney.wdpro.analytics.o oVar, @NotNull Map<Integer, com.disney.wdpro.commons.adapter.c<?, ?>> map) {
        super(map, (androidx.recyclerview.widget.h.f) null, 2, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itineraryFragment, "itineraryFragment");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(oldOnboardingViewModel, "onboardingViewModel");
        Intrinsics.checkNotNullParameter(itineraryActions, "itineraryActions");
        Intrinsics.checkNotNullParameter(recommenderGpReminderUiItemFactoryProvider, "gpReminderUiItemFactory");
        Intrinsics.checkNotNullParameter(xVar, "lifecycleBoundCoroutineScope");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(map, "delegateAdapters");
        this.context = context;
        this.itineraryFragment = itineraryFragment;
        this.recyclerView = recyclerView;
        this.onboardingViewModel = oldOnboardingViewModel;
        this.itineraryActions = itineraryActions;
        this.gpReminderUiItemFactory = recommenderGpReminderUiItemFactoryProvider;
        this.lifecycleBoundCoroutineScope = xVar;
        this.crashHelper = oVar;
        this.items = new ArrayList();
        this.uiItineraryItems = new ArrayList();
        this.entryPoint = itineraryFragment.getEntryPoint(oldOnboardingViewModel);
        this.uiRecommenderItems = CollectionsKt.emptyList();
        this.userAlertAnalytics = new ArrayList();
        this.recommendedActivitiesContent = CollectionsKt.emptyList();
        this.bundleBanners = CollectionsKt.emptyList();
        this.premierPassBanners = CollectionsKt.emptyList();
        this.itineraryAdapterState = setAdapterState();
        RecommenderComponentProvider applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.di.RecommenderComponentProvider");
        applicationContext.getRecommenderComponent().inject(this);
        this.itineraryRefreshMutex = gn0.g.b(false, 1, (Object) null);
    }

    private final void addBundleBanner(UIRecommenderItem uIBundleBanner) {
        this.uiItineraryItems.add(new RecommenderLLBundleBannerAdapter.ViewType(uIBundleBanner));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addGeniePlusReminderCard(RecommenderGpPurchaseReminderSectionContent reminderCardContent) {
        Iterator<T> it = this.gpReminderUiItemFactory.provide(reminderCardContent, new RecommenderGpReminderUiItemFactoryProvider.ReminderCardTrackingInfo(getReminderCardTrackingContent(), determineOrderForCurrentItem(this.items))).create().iterator();
        while (it.hasNext()) {
            this.items.add((MADiffUtilAdapterItem) it.next());
        }
    }

    private final boolean addParkHeaderDivider(String selectedParkHeaderId, String locationId, String currentParkId) {
        if (currentParkId == null) {
            return false;
        }
        return (Intrinsics.areEqual(selectedParkHeaderId, locationId) && Intrinsics.areEqual(currentParkId, locationId)) ? false : true;
    }

    private final int calculateBundleBannerPositionRelativeToPremierPassBanner() {
        int iNextIndex;
        UIRecommenderItem lLPremierBannerItem$recommender_lib_release;
        List<MADiffUtilAdapterItem> list = this.items;
        ListIterator<MADiffUtilAdapterItem> listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            MADiffUtilAdapterItem mADiffUtilAdapterItemPrevious = listIterator.previous();
            String itemType = null;
            RecommenderPremierPassBannerAdapter.ViewType viewType = mADiffUtilAdapterItemPrevious instanceof RecommenderPremierPassBannerAdapter.ViewType ? (RecommenderPremierPassBannerAdapter.ViewType) mADiffUtilAdapterItemPrevious : null;
            if (viewType != null && (lLPremierBannerItem$recommender_lib_release = viewType.getLLPremierBannerItem$recommender_lib_release()) != null) {
                itemType = lLPremierBannerItem$recommender_lib_release.getItemType();
            }
            if (Intrinsics.areEqual(itemType, ItineraryItem.ItemType.PREMIER_PASS_BANNER.getValue())) {
                iNextIndex = listIterator.nextIndex();
                return Math.max(iNextIndex + 1, 0);
            }
        }
        iNextIndex = -1;
        return Math.max(iNextIndex + 1, 0);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0023  */
    /* JADX WARN: Code duplicated, block: B:13:0x0026 A[RETURN] */
    private final int calculateBundleBannerPositionRelativeToRecommendations() {
        Iterator<MADiffUtilAdapterItem> it = this.items.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (it.next().getViewType() == 1034) {
                if (i != -1) {
                    return i + 1;
                }
                return -1;
            }
            i++;
        }
        i = -1;
        if (i != -1) {
            return i + 1;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:128:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:218:0x04d0  */
    /* JADX WARN: Code duplicated, block: B:286:0x0614  */
    /* JADX WARN: Code duplicated, block: B:298:0x0659  */
    /* JADX WARN: Code duplicated, block: B:300:0x065f A[Catch: Exception -> 0x0651, TRY_LEAVE, TryCatch #2 {Exception -> 0x0651, blocks: (B:293:0x0649, B:300:0x065f), top: B:416:0x0649 }] */
    /* JADX WARN: Code duplicated, block: B:302:0x068d  */
    /* JADX WARN: Code duplicated, block: B:303:0x0690  */
    /* JADX WARN: Code duplicated, block: B:334:0x074a  */
    /* JADX WARN: Code duplicated, block: B:336:0x0754  */
    /* JADX WARN: Code duplicated, block: B:337:0x0757  */
    /* JADX WARN: Code duplicated, block: B:339:0x075a  */
    /* JADX WARN: Code duplicated, block: B:366:0x07e9  */
    /* JADX WARN: Code duplicated, block: B:444:0x04d5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object convertItineraryItemsToUIItems(Continuation<? super Pair<? extends List<? extends UIRecommenderItem>, ? extends List<String>>> continuation) {
        AnonymousClass1 anonymousClass1;
        Ref.IntRef intRef;
        Ref.IntRef intRef2;
        List arrayList;
        Ref.ObjectRef objectRef;
        Ref.ObjectRef objectRef2;
        ItineraryAdapter itineraryAdapter;
        Object next;
        int i;
        Ref.IntRef intRef3;
        ItineraryRecommendationsContainerAdapter.ItineraryRecommendationsContainerAdapterViewType itineraryRecommendationsContainerAdapterViewType;
        int i2;
        int i3;
        int i4;
        int i5;
        ItineraryRecommendationsContainerAdapter.ItineraryRecommendationsContainerAdapterViewType itineraryRecommendationsContainerAdapterViewType2;
        boolean z;
        ItineraryRecommendationsContainerAdapter.ItineraryRecommendationsContainerAdapterViewType itineraryRecommendationsContainerAdapterViewType3;
        ItineraryRecommendationsContainerAdapter.ItineraryRecommendationsContainerAdapterViewType itineraryRecommendationsContainerAdapterViewType4;
        boolean z2;
        ItineraryRecommendationsContainerAdapter.ItineraryRecommendationsContainerAdapterViewType itineraryRecommendationsContainerAdapterViewType5;
        int i6;
        Object objLastOrNull;
        ItineraryParkHeaderAdapter.ItineraryParkHeaderAdapterViewType itineraryParkHeaderAdapterViewType;
        String str;
        String str2;
        boolean z3;
        String str3;
        String str4;
        String str5;
        Facility facility;
        boolean z4;
        int i7;
        boolean z5;
        List footers;
        Boolean boolIsFamilyAndFriendsPlan;
        Object next2;
        String ancestorThemeParkId;
        UIRecommenderItem uIRecommenderItem;
        ItineraryItem itineraryItem;
        boolean z6;
        String lowerCase;
        String itemType;
        String experienceId;
        String experienceId2;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i8 = anonymousClass1.label;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i8 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i9 = anonymousClass1.label;
        if (i9 == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
            intRef = new Ref.IntRef();
            intRef.element = 1;
            intRef2 = new Ref.IntRef();
            intRef2.element = 1;
            arrayList = new ArrayList();
            objectRef = new Ref.ObjectRef();
            objectRef.element = "";
            anonymousClass1.L$0 = objectRef3;
            anonymousClass1.L$1 = intRef;
            anonymousClass1.L$2 = intRef2;
            anonymousClass1.L$3 = arrayList;
            anonymousClass1.L$4 = objectRef;
            anonymousClass1.L$5 = this;
            anonymousClass1.label = 1;
            Object objTransformItineraryToItems$recommender_lib_release = transformItineraryToItems$recommender_lib_release(anonymousClass1);
            if (objTransformItineraryToItems$recommender_lib_release == coroutine_suspended) {
                return coroutine_suspended;
            }
            objectRef2 = objectRef3;
            obj = objTransformItineraryToItems$recommender_lib_release;
            itineraryAdapter = this;
        } else {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            itineraryAdapter = (ItineraryAdapter) anonymousClass1.L$5;
            objectRef = (Ref.ObjectRef) anonymousClass1.L$4;
            arrayList = (List) anonymousClass1.L$3;
            intRef2 = (Ref.IntRef) anonymousClass1.L$2;
            intRef = (Ref.IntRef) anonymousClass1.L$1;
            objectRef2 = (Ref.ObjectRef) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        itineraryAdapter.uiRecommenderItems = (List) obj;
        writeToDataStorage(this.uiRecommenderItems);
        List<? extends UIRecommenderItem> list = this.uiRecommenderItems;
        RecommenderItineraryUtils.Companion companion = RecommenderItineraryUtils.Companion;
        Collections.sort(list, companion.sortUIRecommenderItems());
        this.uiRecommenderItems = companion.postSortVQWorkaround(this.uiRecommenderItems, getRecommenderThemer());
        if (!Intrinsics.areEqual(this.hasOnboarded, Boxing.boxBoolean(true))) {
            this.uiRecommenderItems = companion.moveBoardingGroupOVQsAfterPPandRA(this.uiRecommenderItems);
        }
        List<? extends UIRecommenderItem> list2 = this.uiRecommenderItems;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list2) {
            UIRecommenderItem uIRecommenderItem2 = (UIRecommenderItem) obj2;
            String itemType2 = uIRecommenderItem2.getItemType();
            if (itemType2 != null) {
                lowerCase = itemType2.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
            String value = ItineraryItem.ItemType.STANDBY.getValue();
            Locale locale = Locale.ROOT;
            String lowerCase2 = value.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            if (Intrinsics.areEqual(lowerCase, lowerCase2)) {
                ItineraryItem itineraryItem2 = uIRecommenderItem2.getItineraryItem();
                if (itineraryItem2 == null || (experienceId2 = itineraryItem2.getExperienceId()) == null || !StringsKt.contains(experienceId2, "entertainment", true)) {
                    ItineraryItem itineraryItem3 = uIRecommenderItem2.getItineraryItem();
                    if (itineraryItem3 == null || (experienceId = itineraryItem3.getExperienceId()) == null || !StringsKt.contains(experienceId, "attraction", true)) {
                        itemType = uIRecommenderItem2.getItemType();
                    } else {
                        itemType = "attraction".toUpperCase(locale);
                        Intrinsics.checkNotNullExpressionValue(itemType, "toUpperCase(...)");
                    }
                } else {
                    itemType = "entertainment".toUpperCase(locale);
                    Intrinsics.checkNotNullExpressionValue(itemType, "toUpperCase(...)");
                }
            } else {
                itemType = uIRecommenderItem2.getItemType();
            }
            RecommenderThemer recommenderThemer = getRecommenderThemer();
            if (itemType == null) {
                itemType = "";
            }
            ItineraryPlanTypeData itineraryPlanType = recommenderThemer.getItineraryPlanType(itemType);
            if ((Intrinsics.areEqual(uIRecommenderItem2.getItemType(), ItineraryItem.ItemType.RECOMMENDED_ACTIVITIES.getValue()) || Intrinsics.areEqual(uIRecommenderItem2.getItemType(), ItineraryItem.ItemType.BUNDLE_BANNER.getValue())) ? true : getAppVersionUtils().b(itineraryPlanType != null ? itineraryPlanType.getMinAppVersion() : null, false)) {
                arrayList2.add(obj2);
            }
        }
        this.uiRecommenderItems = arrayList2;
        Iterator it = arrayList2.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            ItineraryItem itineraryItem4 = ((UIRecommenderItem) next).getItineraryItem();
            String experienceId3 = itineraryItem4 != null ? itineraryItem4.getExperienceId() : null;
            if (experienceId3 == null) {
                z6 = false;
            } else {
                Facility facility2 = getFacilityManager().getFacility(experienceId3);
                if ((facility2 != null ? facility2.getAncestorThemeParkId() : null) != null) {
                    z6 = true;
                } else {
                    z6 = false;
                }
            }
        } while (!z6);
        UIRecommenderItem uIRecommenderItem3 = (UIRecommenderItem) next;
        if (uIRecommenderItem3 != null) {
            r0 r0VarSelectedParkId$recommender_lib_release = this.onboardingViewModel.selectedParkId$recommender_lib_release();
            FacilityManager facilityManager = getFacilityManager();
            ItineraryItem itineraryItem5 = uIRecommenderItem3.getItineraryItem();
            String experienceId4 = itineraryItem5 != null ? itineraryItem5.getExperienceId() : null;
            Intrinsics.checkNotNull(experienceId4);
            Facility facility3 = facilityManager.getFacility(experienceId4);
            r0VarSelectedParkId$recommender_lib_release.setValue(facility3 != null ? facility3.getAncestorThemeParkId() : null);
            r0 r0VarSelectedPark$recommender_lib_release = this.onboardingViewModel.selectedPark$recommender_lib_release();
            FacilityManager facilityManager2 = getFacilityManager();
            Object value2 = this.onboardingViewModel.selectedParkId$recommender_lib_release().getValue();
            Intrinsics.checkNotNull(value2);
            r0VarSelectedPark$recommender_lib_release.setValue(facilityManager2.getFacility((String) value2));
            Unit unit = Unit.INSTANCE;
        }
        String str6 = (String) this.onboardingViewModel.selectedParkId$recommender_lib_release().getValue();
        if (str6 != null) {
            ItineraryParkHeaderData itineraryParkHeader = getRecommenderThemer().getItineraryParkHeader(StringsKt.substringBefore$default(str6, RecommenderServiceConstants.FACILITY_ID_SUFFIX, (String) null, 2, (Object) null));
            String str7 = objectRef.element + (itineraryParkHeader != null ? itineraryParkHeader.getParkName() : null);
            objectRef.element = str7;
            Boxing.boxBoolean(arrayList.add(str7));
        }
        if (this.selectedParkHeaderId == null) {
            Iterator<T> it2 = this.uiRecommenderItems.iterator();
            do {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
                uIRecommenderItem = (UIRecommenderItem) next2;
                itineraryItem = uIRecommenderItem.getItineraryItem();
            } while (!(((itineraryItem != null ? itineraryItem.getExperienceId() : null) == null || uIRecommenderItem.getItineraryItem().getItemType() == ItineraryItem.ItemType.PP || uIRecommenderItem.getItineraryItem().getItemType() == ItineraryItem.ItemType.RESORT || !getAppliesForHeaderUseCase().invoke(uIRecommenderItem.getItineraryItem())) ? false : true));
            UIRecommenderItem uIRecommenderItem4 = (UIRecommenderItem) next2;
            if (uIRecommenderItem4 != null) {
                FacilityManager facilityManager3 = getFacilityManager();
                ItineraryItem itineraryItem6 = uIRecommenderItem4.getItineraryItem();
                String experienceId5 = itineraryItem6 != null ? itineraryItem6.getExperienceId() : null;
                Intrinsics.checkNotNull(experienceId5);
                Facility facility4 = facilityManager3.getFacility(experienceId5);
                if (facility4 != null) {
                    ancestorThemeParkId = facility4.getAncestorThemeParkId();
                } else {
                    ancestorThemeParkId = null;
                }
            } else {
                ancestorThemeParkId = null;
            }
            this.selectedParkHeaderId = ancestorThemeParkId;
        }
        List<? extends UIRecommenderItem> list3 = this.uiRecommenderItems;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : list3) {
            UIRecommenderItem uIRecommenderItem5 = (UIRecommenderItem) obj3;
            if (uIRecommenderItem5.isExistingPlanItem() && !Intrinsics.areEqual(uIRecommenderItem5.getHideParkPass(), Boxing.boxBoolean(true))) {
                arrayList3.add(obj3);
            }
        }
        int size = arrayList3.size();
        Iterator it3 = this.uiRecommenderItems.iterator();
        int i10 = 1;
        ItineraryParkHeaderAdapter.ItineraryParkHeaderAdapterViewType itineraryParkHeaderAdapterViewType2 = null;
        ItineraryRecommendationsContainerAdapter.ItineraryRecommendationsContainerAdapterViewType itineraryRecommendationsContainerAdapterViewType6 = null;
        int i11 = 0;
        while (it3.hasNext()) {
            Object next3 = it3.next();
            int i12 = i11 + 1;
            if (i11 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            MADiffUtilAdapterItem mADiffUtilAdapterItem = (UIRecommenderItem) next3;
            ItineraryItem itineraryItem7 = mADiffUtilAdapterItem.getItineraryItem();
            String locationId$recommender_lib_release = itineraryItem7 != null ? getLocationId$recommender_lib_release(itineraryItem7) : null;
            if ((locationId$recommender_lib_release == null || StringsKt.isBlank(locationId$recommender_lib_release)) || Intrinsics.areEqual(locationId$recommender_lib_release, objectRef2.element)) {
                i = size;
                intRef3 = intRef;
                it3 = it3;
                itineraryRecommendationsContainerAdapterViewType = itineraryRecommendationsContainerAdapterViewType6;
                i2 = i11;
                i3 = i10;
                i4 = i12;
                i5 = 2;
                itineraryParkHeaderAdapterViewType2 = itineraryParkHeaderAdapterViewType2;
            } else {
                i = size;
                intRef2.element = 1;
                intRef.element = 1;
                int size2 = this.uiRecommenderItems.size();
                int i13 = i12;
                while (true) {
                    if (i13 >= size2) {
                        intRef3 = intRef;
                        it3 = it3;
                        itineraryParkHeaderAdapterViewType2 = itineraryParkHeaderAdapterViewType2;
                        itineraryRecommendationsContainerAdapterViewType = itineraryRecommendationsContainerAdapterViewType6;
                        i2 = i11;
                        i3 = i10;
                        i4 = i12;
                        break;
                    }
                    int i14 = size2;
                    ItineraryItem itineraryItem8 = this.uiRecommenderItems.get(i13).getItineraryItem();
                    boolean zBooleanValue = (itineraryItem8 == null || (boolIsFamilyAndFriendsPlan = itineraryItem8.isFamilyAndFriendsPlan()) == null) ? false : boolIsFamilyAndFriendsPlan.booleanValue();
                    intRef3 = intRef;
                    if (!zBooleanValue) {
                        itineraryRecommendationsContainerAdapterViewType = itineraryRecommendationsContainerAdapterViewType6;
                        i2 = i11;
                        i3 = i10;
                        i4 = i12;
                        z4 = true;
                    } else if (Intrinsics.areEqual(getLocationId$recommender_lib_release(itineraryItem8), locationId$recommender_lib_release)) {
                        itineraryRecommendationsContainerAdapterViewType = itineraryRecommendationsContainerAdapterViewType6;
                        i2 = i11;
                        i3 = i10;
                        i4 = i12;
                        z4 = true;
                        this.uiRecommenderItems.get(i13).setHideParkName(Boxing.boxBoolean(true));
                    } else {
                        ItineraryItemAdapterTransformer itineraryItemAdapterTransformer = new ItineraryItemAdapterTransformer(this.context, getRecommenderThemer(), (List) this.onboardingViewModel.linkedGuests$recommender_lib_release().getValue(), this.onboardingViewModel, this.crashHelper, this.entryPoint);
                        ItineraryIndicatorData itineraryIndicator = getRecommenderThemer().getItineraryIndicator(RecommenderIndicatorType.FNF);
                        List footers2 = this.uiRecommenderItems.get(i13).getFooters();
                        if (footers2 != null) {
                            Iterator it4 = footers2.iterator();
                            int i15 = 0;
                            while (it4.hasNext()) {
                                Object next4 = it4.next();
                                int i16 = i15 + 1;
                                if (i15 < 0) {
                                    CollectionsKt.throwIndexOverflow();
                                }
                                Iterator it5 = it4;
                                ItineraryRecommendationsContainerAdapter.ItineraryRecommendationsContainerAdapterViewType itineraryRecommendationsContainerAdapterViewType7 = itineraryRecommendationsContainerAdapterViewType6;
                                int i17 = i10;
                                int i18 = i12;
                                if (StringsKt.equals$default(((UIRecommenderItem.StatusInfo) next4).getDescription(), itineraryIndicator != null ? itineraryIndicator.getDescription() : null, false, 2, (Object) null) && (footers = this.uiRecommenderItems.get(i13).getFooters()) != null) {
                                }
                                i15 = i16;
                                it4 = it5;
                                i11 = i11;
                                i10 = i17;
                                itineraryRecommendationsContainerAdapterViewType6 = itineraryRecommendationsContainerAdapterViewType7;
                                i12 = i18;
                            }
                            itineraryRecommendationsContainerAdapterViewType = itineraryRecommendationsContainerAdapterViewType6;
                            i2 = i11;
                            i3 = i10;
                            i4 = i12;
                            Unit unit2 = Unit.INSTANCE;
                        } else {
                            itineraryRecommendationsContainerAdapterViewType = itineraryRecommendationsContainerAdapterViewType6;
                            i2 = i11;
                            i3 = i10;
                            i4 = i12;
                        }
                        z4 = true;
                        this.uiRecommenderItems.get(i13).setHideLocationHeader(Boxing.boxBoolean(true));
                    }
                    if (!(itineraryItem8 != null ? Intrinsics.areEqual(itineraryItem8.getMultipleParks(), Boxing.boxBoolean(z4)) : false) && !Intrinsics.areEqual(getLocationId$recommender_lib_release(itineraryItem8), locationId$recommender_lib_release)) {
                        String locationId$recommender_lib_release2 = getLocationId$recommender_lib_release(itineraryItem8);
                        if (!(locationId$recommender_lib_release2 == null || StringsKt.isBlank(locationId$recommender_lib_release2)) && !zBooleanValue) {
                            break;
                        }
                    }
                    if (itineraryItem8 != null) {
                        i7 = 1;
                        z5 = itineraryItem8.isExistingPlanItem();
                        if (z5) {
                            intRef2.element += i7;
                        }
                        i13++;
                        size2 = i14;
                        intRef = intRef3;
                        it3 = it3;
                        itineraryParkHeaderAdapterViewType2 = itineraryParkHeaderAdapterViewType2;
                        i11 = i2;
                        i10 = i3;
                        itineraryRecommendationsContainerAdapterViewType6 = itineraryRecommendationsContainerAdapterViewType;
                        i12 = i4;
                    } else {
                        i7 = 1;
                    }
                    if (z5) {
                        intRef2.element += i7;
                    }
                    i13++;
                    size2 = i14;
                    intRef = intRef3;
                    it3 = it3;
                    itineraryParkHeaderAdapterViewType2 = itineraryParkHeaderAdapterViewType2;
                    i11 = i2;
                    i10 = i3;
                    itineraryRecommendationsContainerAdapterViewType6 = itineraryRecommendationsContainerAdapterViewType;
                    i12 = i4;
                }
                CharSequence charSequence = (CharSequence) objectRef2.element;
                if (charSequence == null || charSequence.length() == 0) {
                    String str8 = (String) this.onboardingViewModel.selectedParkId$recommender_lib_release().getValue();
                    i5 = 2;
                    str = null;
                    if (!Intrinsics.areEqual(locationId$recommender_lib_release, str8 != null ? StringsKt.substringBefore$default(str8, RecommenderServiceConstants.FACILITY_ID_SUFFIX, (String) null, 2, (Object) null) : null)) {
                        objectRef2.element = locationId$recommender_lib_release;
                    }
                } else {
                    i5 = 2;
                    str = null;
                }
                String str9 = this.selectedParkHeaderId;
                String strSubstringBefore$default = str9 != null ? StringsKt.substringBefore$default(str9, RecommenderServiceConstants.FACILITY_ID_SUFFIX, str, i5, str) : null;
                if (addParkHeaderDivider(strSubstringBefore$default, locationId$recommender_lib_release, (String) objectRef2.element)) {
                    try {
                        ItineraryParkHeaderData itineraryParkHeader2 = getRecommenderThemer().getItineraryParkHeader(locationId$recommender_lib_release);
                        String parkName = itineraryParkHeader2 != null ? itineraryParkHeader2.getParkName() : null;
                        if ((parkName == null || StringsKt.isBlank(parkName)) && ((facility = mADiffUtilAdapterItem.getFacility()) == null || (parkName = facility.getAncestorEntertainmentVenue()) == null)) {
                            Facility facility5 = mADiffUtilAdapterItem.getFacility();
                            parkName = facility5 != null ? facility5.getAncestorResort() : null;
                        }
                        if (Intrinsics.areEqual(mADiffUtilAdapterItem.getHideParkPass(), Boxing.boxBoolean(true)) || Intrinsics.areEqual(mADiffUtilAdapterItem.getHideLocationHeader(), Boxing.boxBoolean(true))) {
                            str2 = locationId$recommender_lib_release;
                        } else {
                            if (!CollectionsKt.contains(arrayList, parkName) && parkName != null) {
                                Boxing.boxBoolean(arrayList.add(parkName));
                            }
                            List<MADiffUtilAdapterItem> list4 = this.uiItineraryItems;
                            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
                            Iterator<T> it6 = list4.iterator();
                            while (it6.hasNext()) {
                                arrayList4.add(Boxing.boxInt(((MADiffUtilAdapterItem) it6.next()).getViewType()));
                            }
                            boolean zContains = arrayList4.contains(Boxing.boxInt(ItineraryParkHeaderAdapter.ITINERARY_PARK_HEADER_VIEW_TYPE));
                            if (i2 > 0) {
                                String itemType3 = this.uiRecommenderItems.get(i2 - 1).getItemType();
                                if (Intrinsics.areEqual(itemType3, ItineraryItem.ItemType.RESORT.getValue()) || Intrinsics.areEqual(itemType3, ItineraryItem.ItemType.PP.getValue()) || Intrinsics.areEqual(itemType3, ItineraryItem.ItemType.RA.getValue())) {
                                    z3 = false;
                                } else {
                                    z3 = true;
                                }
                            } else {
                                z3 = false;
                            }
                            if (zContains) {
                                str4 = parkName;
                                str5 = locationId$recommender_lib_release;
                                if (zContains) {
                                    str2 = str5;
                                    itineraryParkHeaderAdapterViewType2 = new ItineraryParkHeaderAdapter.ItineraryParkHeaderAdapterViewType(str5, str4, intRef2.element, this.itineraryFragment.getDestinationCode(), mADiffUtilAdapterItem.getFacility(), this.onboardingViewModel.getItineraryDate$recommender_lib_release(), mADiffUtilAdapterItem.getAnalyticsContext(), getRecommenderThemer(), this.onboardingViewModel, getAnalyticsUtils());
                                } else {
                                    str2 = str5;
                                }
                            } else {
                                try {
                                    if (Intrinsics.areEqual(strSubstringBefore$default, locationId$recommender_lib_release) || !z3) {
                                        str4 = parkName;
                                        str5 = locationId$recommender_lib_release;
                                        if (zContains) {
                                            str2 = str5;
                                            itineraryParkHeaderAdapterViewType2 = new ItineraryParkHeaderAdapter.ItineraryParkHeaderAdapterViewType(str5, str4, intRef2.element, this.itineraryFragment.getDestinationCode(), mADiffUtilAdapterItem.getFacility(), this.onboardingViewModel.getItineraryDate$recommender_lib_release(), mADiffUtilAdapterItem.getAnalyticsContext(), getRecommenderThemer(), this.onboardingViewModel, getAnalyticsUtils());
                                        } else {
                                            str2 = str5;
                                        }
                                    } else {
                                        str3 = locationId$recommender_lib_release;
                                        try {
                                            itineraryParkHeaderAdapterViewType2 = new ItineraryParkHeaderAdapter.ItineraryParkHeaderAdapterViewType(str3, parkName, intRef2.element, this.itineraryFragment.getDestinationCode(), mADiffUtilAdapterItem.getFacility(), this.onboardingViewModel.getItineraryDate$recommender_lib_release(), mADiffUtilAdapterItem.getAnalyticsContext(), getRecommenderThemer(), this.onboardingViewModel, getAnalyticsUtils());
                                            str2 = str3;
                                        } catch (Exception e) {
                                            e = e;
                                            str2 = str3;
                                            e.getMessage();
                                            itineraryParkHeaderAdapterViewType2 = itineraryParkHeaderAdapterViewType2;
                                        }
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    str3 = locationId$recommender_lib_release;
                                }
                            }
                        }
                    } catch (Exception e3) {
                        e = e3;
                        str2 = locationId$recommender_lib_release;
                    }
                    itineraryParkHeaderAdapterViewType2 = itineraryParkHeaderAdapterViewType2;
                } else {
                    str2 = locationId$recommender_lib_release;
                    itineraryParkHeaderAdapterViewType2 = itineraryParkHeaderAdapterViewType2;
                }
                if (!Intrinsics.areEqual(mADiffUtilAdapterItem.getHideLocationHeader(), Boxing.boxBoolean(true))) {
                    objectRef2.element = str2;
                }
            }
            if (!mADiffUtilAdapterItem.isExistingPlanItem() || Intrinsics.areEqual(mADiffUtilAdapterItem.getHideParkPass(), Boxing.boxBoolean(true))) {
                if (mADiffUtilAdapterItem.isRecommendedActivityItem()) {
                    ItineraryRecommendationsContainerAdapter.ItineraryRecommendationsContainerAdapterViewType itineraryRecommendationsContainerAdapterViewType8 = itineraryRecommendationsContainerAdapterViewType == null ? new ItineraryRecommendationsContainerAdapter.ItineraryRecommendationsContainerAdapterViewType(null, this.itineraryFragment, 1, null) : itineraryRecommendationsContainerAdapterViewType;
                    List<UIRecommenderItem> recommendations = itineraryRecommendationsContainerAdapterViewType8.getRecommendations();
                    if (recommendations != null) {
                        Boxing.boxBoolean(recommendations.add(mADiffUtilAdapterItem));
                    }
                    i11 = i4;
                    if (i11 == this.uiRecommenderItems.size()) {
                        this.uiItineraryItems.add(itineraryRecommendationsContainerAdapterViewType8);
                        Unit unit3 = Unit.INSTANCE;
                        itineraryParkHeaderAdapterViewType2 = itineraryParkHeaderAdapterViewType2;
                        z = true;
                        itineraryRecommendationsContainerAdapterViewType4 = null;
                    } else {
                        ItineraryItem itineraryItem9 = this.uiRecommenderItems.get(i11).getItineraryItem();
                        if ((itineraryItem9 != null && itineraryItem9.isExistingPlanItem()) || Intrinsics.areEqual(this.uiRecommenderItems.get(i11).getItemType(), ItineraryItem.ItemType.BUNDLE_BANNER.getValue())) {
                            this.uiItineraryItems.add(itineraryRecommendationsContainerAdapterViewType8);
                            Unit unit4 = Unit.INSTANCE;
                            itineraryParkHeaderAdapterViewType2 = itineraryParkHeaderAdapterViewType2;
                            z = true;
                            itineraryRecommendationsContainerAdapterViewType4 = null;
                        } else {
                            ItineraryParkHeaderAdapter.ItineraryParkHeaderAdapterViewType itineraryParkHeaderAdapterViewType3 = itineraryParkHeaderAdapterViewType2;
                            itineraryRecommendationsContainerAdapterViewType4 = itineraryRecommendationsContainerAdapterViewType8;
                            itineraryParkHeaderAdapterViewType2 = itineraryParkHeaderAdapterViewType3;
                            z = true;
                        }
                    }
                } else {
                    i11 = i4;
                    if (Intrinsics.areEqual(mADiffUtilAdapterItem.getItemType(), ItineraryItem.ItemType.BUNDLE_BANNER.getValue())) {
                        addBundleBanner(mADiffUtilAdapterItem);
                        if (itineraryRecommendationsContainerAdapterViewType != null) {
                            this.uiItineraryItems.add(itineraryRecommendationsContainerAdapterViewType);
                            Unit unit5 = Unit.INSTANCE;
                            itineraryRecommendationsContainerAdapterViewType2 = null;
                        } else {
                            itineraryRecommendationsContainerAdapterViewType2 = itineraryRecommendationsContainerAdapterViewType;
                        }
                        z = true;
                    } else {
                        itineraryRecommendationsContainerAdapterViewType2 = itineraryRecommendationsContainerAdapterViewType;
                        if (Intrinsics.areEqual(mADiffUtilAdapterItem.getHideParkPass(), Boxing.boxBoolean(true))) {
                            z = true;
                        } else {
                            RecommenderItineraryUtils.Companion companion2 = RecommenderItineraryUtils.Companion;
                            ItineraryItem itineraryItem10 = mADiffUtilAdapterItem.getItineraryItem();
                            Intrinsics.checkNotNull(itineraryItem10);
                            if (companion2.passesJoinVirtualQueueEligibilityCheck(itineraryItem10, getRecommenderThemer())) {
                                if (itineraryRecommendationsContainerAdapterViewType2 == null || itineraryParkHeaderAdapterViewType2 != null) {
                                    if (itineraryRecommendationsContainerAdapterViewType2 != null) {
                                        Boxing.boxBoolean(this.uiItineraryItems.add(itineraryRecommendationsContainerAdapterViewType2));
                                    }
                                    if (itineraryParkHeaderAdapterViewType2 != null) {
                                        this.uiItineraryItems.add(itineraryParkHeaderAdapterViewType2);
                                        Unit unit6 = Unit.INSTANCE;
                                        itineraryParkHeaderAdapterViewType2 = null;
                                    }
                                    itineraryRecommendationsContainerAdapterViewType3 = null;
                                    itineraryRecommendationsContainerAdapterViewType5 = new ItineraryRecommendationsContainerAdapter.ItineraryRecommendationsContainerAdapterViewType(null, this.itineraryFragment, 1, null);
                                } else {
                                    itineraryRecommendationsContainerAdapterViewType5 = itineraryRecommendationsContainerAdapterViewType2;
                                    itineraryRecommendationsContainerAdapterViewType3 = null;
                                }
                                List<UIRecommenderItem> recommendations2 = itineraryRecommendationsContainerAdapterViewType5.getRecommendations();
                                if (recommendations2 != null) {
                                    Boxing.boxBoolean(recommendations2.add(mADiffUtilAdapterItem));
                                }
                                ItineraryParkHeaderAdapter.ItineraryParkHeaderAdapterViewType itineraryParkHeaderAdapterViewType4 = itineraryParkHeaderAdapterViewType2;
                                itineraryRecommendationsContainerAdapterViewType4 = itineraryRecommendationsContainerAdapterViewType5;
                                itineraryParkHeaderAdapterViewType2 = itineraryParkHeaderAdapterViewType4;
                            } else {
                                itineraryRecommendationsContainerAdapterViewType3 = null;
                                itineraryParkHeaderAdapterViewType2 = itineraryParkHeaderAdapterViewType2;
                                itineraryRecommendationsContainerAdapterViewType4 = itineraryRecommendationsContainerAdapterViewType2;
                            }
                            if (i11 != this.uiRecommenderItems.size()) {
                                ItineraryItem itineraryItem11 = this.uiRecommenderItems.get(i11).getItineraryItem();
                                if (itineraryItem11 != null) {
                                    z = true;
                                    z2 = itineraryItem11.isExistingPlanItem();
                                    if (z2) {
                                    }
                                } else {
                                    z = true;
                                }
                                if (z2) {
                                }
                            } else {
                                z = true;
                            }
                            if (itineraryRecommendationsContainerAdapterViewType4 != null) {
                                this.uiItineraryItems.add(itineraryRecommendationsContainerAdapterViewType4);
                                Unit unit7 = Unit.INSTANCE;
                                itineraryRecommendationsContainerAdapterViewType4 = itineraryRecommendationsContainerAdapterViewType3;
                            }
                        }
                    }
                    itineraryRecommendationsContainerAdapterViewType4 = itineraryRecommendationsContainerAdapterViewType2;
                }
                Unit unit8 = Unit.INSTANCE;
                itineraryRecommendationsContainerAdapterViewType = itineraryRecommendationsContainerAdapterViewType4;
                itineraryParkHeaderAdapterViewType2 = itineraryParkHeaderAdapterViewType2;
                i6 = i3;
            } else {
                mADiffUtilAdapterItem.setCardAccessibilityLabel(getRecommenderThemer().getString(MerlinStringType.ItineraryExistingPlanAccessibility, MapsKt.mapOf(new Pair[]{TuplesKt.to("index", Boxing.boxInt(i3)), TuplesKt.to("count", Boxing.boxInt(i))})));
                if (i2 != 0 || this.uiRecommenderItems.size() <= 1) {
                    Object objLastOrNull2 = CollectionsKt.lastOrNull(this.uiItineraryItems);
                    if ((objLastOrNull2 instanceof ItineraryParkHeaderAdapter.ItineraryParkHeaderAdapterViewType ? (ItineraryParkHeaderAdapter.ItineraryParkHeaderAdapterViewType) objLastOrNull2 : null) != null) {
                        objLastOrNull = CollectionsKt.lastOrNull(this.uiItineraryItems);
                        if (objLastOrNull instanceof ItineraryParkHeaderAdapter.ItineraryParkHeaderAdapterViewType) {
                            itineraryParkHeaderAdapterViewType = (ItineraryParkHeaderAdapter.ItineraryParkHeaderAdapterViewType) objLastOrNull;
                        } else {
                            itineraryParkHeaderAdapterViewType = null;
                        }
                        if (itineraryParkHeaderAdapterViewType == null) {
                            this.uiItineraryItems.add(new ItineraryExistingPlanHeaderAdapter.ItineraryExistingPlanHeaderAdapterViewType(0, 1, null));
                        }
                    } else if (i2 > 0) {
                        ItineraryItem itineraryItem12 = this.uiRecommenderItems.get(i2 - 1).getItineraryItem();
                        if (!(itineraryItem12 != null && itineraryItem12.isExistingPlanItem())) {
                            objLastOrNull = CollectionsKt.lastOrNull(this.uiItineraryItems);
                            if (objLastOrNull instanceof ItineraryParkHeaderAdapter.ItineraryParkHeaderAdapterViewType) {
                                itineraryParkHeaderAdapterViewType = (ItineraryParkHeaderAdapter.ItineraryParkHeaderAdapterViewType) objLastOrNull;
                            } else {
                                itineraryParkHeaderAdapterViewType = null;
                            }
                            if (itineraryParkHeaderAdapterViewType == null) {
                                this.uiItineraryItems.add(new ItineraryExistingPlanHeaderAdapter.ItineraryExistingPlanHeaderAdapterViewType(0, 1, null));
                            }
                        }
                    }
                    Unit unit9 = Unit.INSTANCE;
                } else {
                    Boxing.boxBoolean(this.uiItineraryItems.add(new ItineraryExistingPlanHeaderAdapter.ItineraryExistingPlanHeaderAdapterViewType(0, 1, null)));
                }
                if (itineraryParkHeaderAdapterViewType2 != null) {
                    this.uiItineraryItems.add(itineraryParkHeaderAdapterViewType2);
                    Unit unit10 = Unit.INSTANCE;
                    itineraryParkHeaderAdapterViewType2 = null;
                }
                this.uiItineraryItems.add(mADiffUtilAdapterItem);
                i6 = i3 + 1;
                Boxing.boxInt(i3);
                i11 = i4;
                z = true;
            }
            size = i;
            intRef = intRef3;
            it3 = it3;
            itineraryRecommendationsContainerAdapterViewType6 = itineraryRecommendationsContainerAdapterViewType;
            i10 = i6;
        }
        return new Pair(this.uiRecommenderItems, arrayList);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:49:0x00c6  */
    private final List<SList1> generateSListItems(List<? extends com.disney.wdpro.commons.adapter.g> items, String sectionText, Integer currentOrder, MustDosGroupTypeData.GroupTypeID mustDosGroupTypeId) {
        boolean z;
        SList1.Builder builder;
        List<UIRecommenderItem> recommendations;
        Integer order;
        List<UIRecommenderItem> recommendations2;
        Integer order2;
        String str;
        RecommenderTrackingContent.ReminderCardTrackingContent trackingContent;
        RecommenderTrackingContent.ReminderCardTrackingContent trackingContent2;
        String forPrice;
        String str2;
        AnalyticBannerData analytics;
        String slist1Template;
        AnalyticBannerData analytics2;
        AnalyticBannerData analytics3;
        AnalyticBannerData analytics4;
        String type;
        boolean z2 = true;
        ArrayList arrayList = new ArrayList();
        int iIntValue = currentOrder != null ? currentOrder.intValue() : 0;
        Iterator<T> it = items.iterator();
        int iIntValue2 = iIntValue;
        while (it.hasNext()) {
            UIRecommenderItem uIRecommenderItem = (com.disney.wdpro.commons.adapter.g) it.next();
            int viewType = uIRecommenderItem.getViewType();
            if (viewType == 1030) {
                z = z2;
                iIntValue2++;
                ItineraryParkHeaderAdapter.ItineraryParkHeaderAdapterViewType itineraryParkHeaderAdapterViewType = uIRecommenderItem instanceof ItineraryParkHeaderAdapter.ItineraryParkHeaderAdapterViewType ? (ItineraryParkHeaderAdapter.ItineraryParkHeaderAdapterViewType) uIRecommenderItem : null;
                if (itineraryParkHeaderAdapterViewType != null && (builder = itineraryParkHeaderAdapterViewType.get_analyticsSList1Builder()) != null) {
                    itineraryParkHeaderAdapterViewType.setSlist1Order(Integer.valueOf(iIntValue2));
                    SList1 sList1Build = builder.order(Integer.valueOf(iIntValue2)).build();
                    Objects.toString(sList1Build);
                    arrayList.add(sList1Build);
                }
            } else if (viewType == 1034) {
                z = z2;
                ItineraryRecommendationsContainerAdapter.ItineraryRecommendationsContainerAdapterViewType itineraryRecommendationsContainerAdapterViewType = uIRecommenderItem instanceof ItineraryRecommendationsContainerAdapter.ItineraryRecommendationsContainerAdapterViewType ? (ItineraryRecommendationsContainerAdapter.ItineraryRecommendationsContainerAdapterViewType) uIRecommenderItem : null;
                if (itineraryRecommendationsContainerAdapterViewType != null && (recommendations = itineraryRecommendationsContainerAdapterViewType.getRecommendations()) != null) {
                    List listGenerateSListItems$default = generateSListItems$default(this, recommendations, getRecommenderThemer().getString(MerlinStringType.ItineraryAnalyticsRecommendationSection), Integer.valueOf(iIntValue2), null, 8, null);
                    SList1 sList1 = (SList1) CollectionsKt.lastOrNull(listGenerateSListItems$default);
                    if (sList1 != null && (order = sList1.getOrder()) != null) {
                        iIntValue2 = order.intValue();
                    }
                    arrayList.addAll(listGenerateSListItems$default);
                }
            } else if (viewType == 1037) {
                z = z2;
                ItineraryMustDosContainerAdapter.ViewType viewType2 = uIRecommenderItem instanceof ItineraryMustDosContainerAdapter.ViewType ? (ItineraryMustDosContainerAdapter.ViewType) uIRecommenderItem : null;
                if (viewType2 != null && (recommendations2 = viewType2.getRecommendations()) != null) {
                    ItineraryMustDosContainerAdapter.ViewType viewType3 = (ItineraryMustDosContainerAdapter.ViewType) uIRecommenderItem;
                    String title = Intrinsics.areEqual(viewType3.getTitle(), getRecommenderThemer().getString(MerlinStringType.ItineraryAvailableNowHeaderText)) ? viewType3.getTitle() : getRecommenderThemer().getString(MerlinStringType.ItineraryAnalyticsCountdownSection);
                    int i = getRecommenderThemer().getInt(MerlinIntType.ItineraryMustDosCollapsedListMaxItems);
                    if (recommendations2.size() > i) {
                        recommendations2 = recommendations2.subList(0, i);
                    }
                    List<SList1> listGenerateSListItems = generateSListItems(recommendations2, title, Integer.valueOf(iIntValue2), viewType3.getGroupTypeId());
                    SList1 sList2 = (SList1) CollectionsKt.lastOrNull(listGenerateSListItems);
                    if (sList2 != null && (order2 = sList2.getOrder()) != null) {
                        iIntValue2 = order2.intValue();
                    }
                    arrayList.addAll(listGenerateSListItems);
                }
            } else if (viewType == 1049) {
                z = z2;
                iIntValue2++;
                RecommenderPremierPassBannerAdapter.ViewType viewType4 = uIRecommenderItem instanceof RecommenderPremierPassBannerAdapter.ViewType ? (RecommenderPremierPassBannerAdapter.ViewType) uIRecommenderItem : null;
                if (viewType4 != null) {
                    arrayList.add(RecommenderCardAnalyticsUtils.getAnalyticsSList$default(getRecommenderPremierPassBannerAnalyticsHelper(), viewType4.getLLPremierBannerItem$recommender_lib_release().getCardTrackingContent(), (Integer) null, 2, (Object) null));
                }
            } else if (viewType == 5009) {
                z = z2;
                int i2 = iIntValue2 + 1;
                UIRecommenderItem uIRecommenderItem2 = uIRecommenderItem instanceof UIRecommenderItem ? uIRecommenderItem : null;
                if (uIRecommenderItem2 != null) {
                    if (uIRecommenderItem2.isRecommendedActivityItem()) {
                        arrayList.add(new SList1.Builder().order(Integer.valueOf(i2)).subOrder(1).section(sectionText == null ? "" : sectionText).type(SList1.ItinerarySListType.RA.getValue() + ScanAndGoConstantsKt.BAR_CHARACTER + uIRecommenderItem2.getRecommendedActivityType()).build());
                    } else {
                        if (mustDosGroupTypeId != null) {
                            str = SList1.ItinerarySListType.CD.getValue() + ScanAndGoConstantsKt.BAR_CHARACTER + mustDosGroupTypeId;
                        } else {
                            str = null;
                        }
                        arrayList.addAll(new ItineraryItemAdapterTransformer(this.context, getRecommenderThemer(), (List) this.onboardingViewModel.linkedGuests$recommender_lib_release().getValue(), this.onboardingViewModel, this.crashHelper, this.entryPoint).generateSListItemsForItineraryItem(i2, sectionText, uIRecommenderItem2, str, mustDosGroupTypeId != null ? z : false, getPartyMakeupForRACards()));
                    }
                }
                iIntValue2 = i2;
            } else if (viewType == 1042) {
                z = z2;
                iIntValue2++;
                RecommenderGeniePlusReminderDayOfAdapter.ViewType viewType5 = uIRecommenderItem instanceof RecommenderGeniePlusReminderDayOfAdapter.ViewType ? (RecommenderGeniePlusReminderDayOfAdapter.ViewType) uIRecommenderItem : null;
                if (viewType5 != null && (trackingContent = viewType5.getTrackingContent()) != null) {
                    arrayList.add(RecommenderCardAnalyticsUtils.getAnalyticsSList$default(getRecommenderDayOfArrivalReminderCardAnalyticsHelper(), trackingContent, (Integer) null, 2, (Object) null));
                }
            } else if (viewType == 1043) {
                z = z2;
                iIntValue2++;
                RecommenderGeniePlusReminderPreArrivalAdapter.ViewType viewType6 = uIRecommenderItem instanceof RecommenderGeniePlusReminderPreArrivalAdapter.ViewType ? (RecommenderGeniePlusReminderPreArrivalAdapter.ViewType) uIRecommenderItem : null;
                if (viewType6 != null && (trackingContent2 = viewType6.getTrackingContent()) != null) {
                    arrayList.add(RecommenderCardAnalyticsUtils.getAnalyticsSList$default(getRecommenderPreArrivalReminderCardAnalyticsHelper(), trackingContent2, (Integer) null, 2, (Object) null));
                }
            } else if (viewType == 1045) {
                z = z2;
                UIRecommenderItem uIRecommenderItem3 = uIRecommenderItem instanceof UIRecommenderItem ? uIRecommenderItem : null;
                if (uIRecommenderItem3 != null) {
                    arrayList.add(RecommenderCardAnalyticsUtils.getAnalyticsSList$default(getRecommenderRACardAnalyticsHelper(), uIRecommenderItem3.getCardTrackingContent(), (Integer) null, 2, (Object) null));
                }
            } else if (viewType == 1046) {
                z = z2;
                iIntValue2++;
                RecommenderLLBundleBannerAdapter.ViewType viewType7 = uIRecommenderItem instanceof RecommenderLLBundleBannerAdapter.ViewType ? (RecommenderLLBundleBannerAdapter.ViewType) uIRecommenderItem : null;
                if (viewType7 != null) {
                    viewType7.getLLBundleBannerItem$recommender_lib_release().getCardTrackingContent();
                    arrayList.add(getRecommenderLLBundleBannerAnalyticsHelper().getAnalyticsSList(viewType7.getLLBundleBannerItem$recommender_lib_release().getCardTrackingContent(), Integer.valueOf(iIntValue2)));
                }
            } else if (viewType != 10084) {
                if (viewType == 10085) {
                    iIntValue2++;
                    Intrinsics.checkNotNull(uIRecommenderItem, "null cannot be cast to non-null type com.disney.wdpro.recommender.ui.common.RecommenderBannersAdapter.ViewType");
                    ItineraryBannerData itineraryBanner = ((RecommenderBannersAdapter.ViewType) uIRecommenderItem).getItineraryBanner();
                    SList1.Builder builderSection = new SList1.Builder().order(Integer.valueOf(iIntValue2)).subOrder(1).section(itineraryBanner.getTitle());
                    switch (itineraryBanner.getGroup()) {
                        case "PhotoPassStories":
                            builderSection.itinerarySListType(SList1.ItinerarySListType.DPI);
                            builderSection.moduleTitle("Disney Photopass Stories");
                            break;
                        case "Help":
                            builderSection.itinerarySListType(SList1.ItinerarySListType.HELP);
                            break;
                        case "LinkEntitlements":
                            builderSection.itinerarySListType(SList1.ItinerarySListType.LINK);
                            break;
                        case "ParkHopper":
                            builderSection.itinerarySListType(SList1.ItinerarySListType.PH);
                            break;
                        default:
                            builderSection.itinerarySListType(SList1.ItinerarySListType.UNKNOWN);
                            break;
                    }
                    arrayList.add(builderSection.build());
                }
                z = z2;
            } else {
                iIntValue2++;
                ItineraryBannerData geniePlusBannerStateData = getRecommenderThemer().getGeniePlusBannerStateData((String) this.onboardingViewModel.geniePlusBannerState$recommender_lib_release().getValue());
                SList1.ItinerarySListType itinerarySListTypeValueOf = (geniePlusBannerStateData == null || (analytics4 = geniePlusBannerStateData.getAnalytics()) == null || (type = analytics4.getType()) == null || StringsKt.isBlank(type)) ? null : SList1.ItinerarySListType.valueOf(type);
                String module = (geniePlusBannerStateData == null || (analytics3 = geniePlusBannerStateData.getAnalytics()) == null) ? null : analytics3.getModule();
                Float f = (Float) this.onboardingViewModel.geniePlusPrice$recommender_lib_release().getValue();
                if (f == null || (forPrice = RecommenderItineraryUtilsKt.formatForPrice(f.floatValue())) == null) {
                    forPrice = "";
                }
                String title2 = geniePlusBannerStateData != null ? geniePlusBannerStateData.getTitle() : null;
                RecommenderThemer recommenderThemer = getRecommenderThemer();
                if (title2 == null) {
                    title2 = "";
                }
                String str3 = (String) this.onboardingViewModel.geniePlusSalesStartTime$recommender_lib_release().getValue();
                if (str3 == null) {
                    str3 = "";
                }
                String strReplace$default = StringsKt.replace$default(recommenderThemer.getThemedString(title2, MapsKt.mapOf(new Pair[]{TuplesKt.to("time", str3), TuplesKt.to("price", forPrice)})), ScanAndGoConstantsKt.COLON_CHARACTER, "", false, 4, (Object) null);
                String conflict = (geniePlusBannerStateData == null || (analytics2 = geniePlusBannerStateData.getAnalytics()) == null) ? null : analytics2.getConflict();
                if (geniePlusBannerStateData == null || (analytics = geniePlusBannerStateData.getAnalytics()) == null || (slist1Template = analytics.getSlist1Template()) == null) {
                    z = true;
                } else {
                    z = true;
                    if (StringsKt.contains$default(slist1Template, "price", false, 2, (Object) null)) {
                        str2 = forPrice + ScanAndGoConstantsKt.COLON_CHARACTER + forPrice;
                    }
                    arrayList.add(new SList1.Builder().order(Integer.valueOf(iIntValue2)).itinerarySListType(itinerarySListTypeValueOf).moduleTitle(module).subOrder(1).section(strReplace$default).displayPrice(str2).conflict(conflict).build());
                }
                str2 = "";
                arrayList.add(new SList1.Builder().order(Integer.valueOf(iIntValue2)).itinerarySListType(itinerarySListTypeValueOf).moduleTitle(module).subOrder(1).section(strReplace$default).displayPrice(str2).conflict(conflict).build());
            }
            z2 = z;
        }
        return arrayList;
    }

    static /* synthetic */ List generateSListItems$default(ItineraryAdapter itineraryAdapter, List list, String str, Integer num, MustDosGroupTypeData.GroupTypeID groupTypeID, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            num = null;
        }
        if ((i & 8) != 0) {
            groupTypeID = null;
        }
        return itineraryAdapter.generateSListItems(list, str, num, groupTypeID);
    }

    private final ItineraryRecommendationsContainerAdapter.ItineraryRecommendationsContainerAdapterViewHolder getItineraryRecommendationsContainerAdapterViewHolder(int itemIndex) {
        RecyclerView.g0 g0VarFindViewHolderForAdapterPosition;
        RecyclerView recyclerView = this.recyclerParent;
        if (recyclerView == null || (g0VarFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(itemIndex)) == null || !(g0VarFindViewHolderForAdapterPosition instanceof ItineraryRecommendationsContainerAdapter.ItineraryRecommendationsContainerAdapterViewHolder)) {
            return null;
        }
        return (ItineraryRecommendationsContainerAdapter.ItineraryRecommendationsContainerAdapterViewHolder) g0VarFindViewHolderForAdapterPosition;
    }

    private final String getPartyMakeupForRACards() {
        return getAnalyticsUtils().formatSListPartyInfo(this.onboardingViewModel.getCurrentGuestsForAnalytics$recommender_lib_release(), OldOnboardingViewModel.getPrimaryGuestId$default(this.onboardingViewModel, (List) null, 1, (Object) null));
    }

    private final String getReminderProducts(List<? extends com.disney.wdpro.commons.adapter.g> items) {
        RecommenderTrackingContent.ReminderCardTrackingContent trackingContent;
        RecommenderTrackingContent.ReminderCardTrackingContent trackingContent2;
        ArrayList arrayList = new ArrayList();
        for (com.disney.wdpro.commons.adapter.g gVar : items) {
            int viewType = gVar.getViewType();
            if (viewType == 1042) {
                RecommenderGeniePlusReminderDayOfAdapter.ViewType viewType2 = gVar instanceof RecommenderGeniePlusReminderDayOfAdapter.ViewType ? (RecommenderGeniePlusReminderDayOfAdapter.ViewType) gVar : null;
                if (viewType2 != null && (trackingContent2 = viewType2.getTrackingContent()) != null) {
                    arrayList.add(getRecommenderDayOfArrivalReminderCardAnalyticsHelper().getProductString(getRecommenderDayOfArrivalReminderCardAnalyticsHelper().getEventString(trackingContent2)));
                }
            } else if (viewType == 1043) {
                RecommenderGeniePlusReminderPreArrivalAdapter.ViewType viewType3 = gVar instanceof RecommenderGeniePlusReminderPreArrivalAdapter.ViewType ? (RecommenderGeniePlusReminderPreArrivalAdapter.ViewType) gVar : null;
                if (viewType3 != null && (trackingContent = viewType3.getTrackingContent()) != null) {
                    arrayList.add(getRecommenderDayOfArrivalReminderCardAnalyticsHelper().getProductString(getRecommenderDayOfArrivalReminderCardAnalyticsHelper().getEventString(trackingContent)));
                }
            }
        }
        return CollectionsKt.joinToString$default(arrayList, ScanAndGoConstantsKt.COMMA_SEPARATOR_NO_SPACE, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    public static /* synthetic */ void getSharedPreferences$annotations() {
    }

    private final boolean isBannerNotSalesAvailableEnabled(ItineraryBannerData bannerStateData) {
        String state = bannerStateData != null ? bannerStateData.getState() : null;
        if (state == null) {
            state = "";
        }
        return (bannerStateData == null || bannerStateData.getHide() || bannerStateData.getTitle().length() <= 0 || state.length() <= 0 || Intrinsics.areEqual(state, "SalesAvailable")) ? false : true;
    }

    private final boolean isBannerSalesAvailableEnabled(ItineraryBannerData bannerStateData) {
        String state = bannerStateData != null ? bannerStateData.getState() : null;
        if (state == null) {
            state = "";
        }
        return bannerStateData != null && !bannerStateData.getHide() && bannerStateData.getTitle().length() > 0 && Intrinsics.areEqual(state, "SalesAvailable");
    }

    @SuppressLint({"NotifyDataSetChanged", "VisibleForTests"})
    private final f2 refreshItinerary() {
        return kotlinx.coroutines.i.d(this.lifecycleBoundCoroutineScope, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00091(null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean removeItineraryItem$lambda$1(String str, UIRecommenderItem uIRecommenderItem) {
        Intrinsics.checkNotNullParameter(uIRecommenderItem, "recommendation");
        return Intrinsics.areEqual(uIRecommenderItem.getId(), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean removeItineraryItem$lambda$2(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit replaceItineraryItem$lambda$1$1(ItineraryAdapter itineraryAdapter, Ref.IntRef intRef) {
        RecyclerView.g0 g0VarFindViewHolderForAdapterPosition = itineraryAdapter.recyclerView.findViewHolderForAdapterPosition(intRef.element);
        if (g0VarFindViewHolderForAdapterPosition != null) {
            g0VarFindViewHolderForAdapterPosition.itemView.requestFocus();
            g0VarFindViewHolderForAdapterPosition.itemView.sendAccessibilityEvent(8);
        }
        return Unit.INSTANCE;
    }

    private final ItineraryAdapterState setAdapterState() {
        return (Intrinsics.areEqual(this.onboardingViewModel.hasOnboarded$recommender_lib_release().getValue(), Boolean.TRUE) && this.onboardingViewModel.isPreArrival$recommender_lib_release()) ? new ItineraryAdapterState.OnboardedPreArrival((String) this.onboardingViewModel.selectedParkId$recommender_lib_release().getValue(), this, this.gpReminderUiItemFactory) : ItineraryAdapterState.Stub.INSTANCE;
    }

    private final boolean shouldShowCurrentTime(ItineraryItem itineraryItem, OldOnboardingViewModel viewModel) {
        DateTimeRange arrivalTimeRange;
        DateTimeRange arrivalTimeRange2;
        String startDate = null;
        String startTime = (itineraryItem == null || (arrivalTimeRange2 = itineraryItem.getArrivalTimeRange()) == null) ? null : arrivalTimeRange2.getStartTime();
        if (itineraryItem != null && (arrivalTimeRange = itineraryItem.getArrivalTimeRange()) != null) {
            startDate = arrivalTimeRange.getStartDate();
        }
        String str = startDate;
        if (str != null && (!StringsKt.isBlank(str)) && startTime != null && (!StringsKt.isBlank(startTime))) {
            long time = IDateTimeUtils.makeDateFromDateAndTime$default(new DateTimeUtils(getTime()), str, null, startTime, null, this.crashHelper, 10, null).getTime() - (((long) getRecommenderThemer().getInt(MerlinIntType.StandbyPlanCurrentWaitBufferMinutes)) * ((long) 60000));
            boolean zIsItineraryDayOf$recommender_lib_release = viewModel.isItineraryDayOf$recommender_lib_release();
            long timeInMillis = getTime().i().getTimeInMillis();
            if (zIsItineraryDayOf$recommender_lib_release && timeInMillis > time) {
                return true;
            }
        }
        return false;
    }

    private final void showItineraryErrorHeader() {
        Object next;
        String name;
        Iterator<T> it = this.items.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((MADiffUtilAdapterItem) next).getViewType() != 1035);
        if (((MADiffUtilAdapterItem) next) == null) {
            ItineraryAnalytics itineraryAnalytics = getItineraryAnalytics();
            Facility facility = (Facility) this.onboardingViewModel.selectedPark$recommender_lib_release().getValue();
            if (facility == null || (name = facility.getName()) == null) {
                name = "";
            }
            itineraryAnalytics.trackItineraryUserAlert(name, (Long) this.onboardingViewModel.selectedDate$recommender_lib_release().getValue(), getRecommenderThemer().getString(MerlinStringType.ItineraryErrorHeader), getRecommenderThemer().getString(MerlinStringType.ItineraryErrorDescription), RecommenderAnalyticsConstants.UserAlertType.ITINERARY_LOAD_FAILURE);
            this.items.add(new ItineraryErrorHeaderAdapter.ItineraryErrorHeaderAdapterViewType(this.itineraryFragment, (String) this.onboardingViewModel.selectedParkId$recommender_lib_release().getValue()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void trackItineraryLoad$recommender_lib_release$default(ItineraryAdapter itineraryAdapter, List list, IItinerary iItinerary, String str, List list2, int i, Object obj) {
        if ((i & 4) != 0) {
            str = null;
        }
        if ((i & 8) != 0) {
            list2 = null;
        }
        itineraryAdapter.trackItineraryLoad$recommender_lib_release(list, iItinerary, str, list2);
    }

    private static final ItineraryItem.ItemType transformItineraryToItems$lambda$1$checkFacets(ItineraryAdapter itineraryAdapter, String str) {
        List facets;
        Facility facilityFindWithId = itineraryAdapter.getFacilityRepository().findWithId(str);
        if (facilityFindWithId != null && (facets = facilityFindWithId.getFacets()) != null) {
            Iterator it = facets.iterator();
            while (it.hasNext()) {
                String value = ((FacilityFacet) it.next()).getValue();
                if (Intrinsics.areEqual(value, itineraryAdapter.getRecommenderThemer().getString(MerlinStringType.ItineraryItemTypeMobileOrder))) {
                    return ItineraryItem.ItemType.MO;
                }
                if (Intrinsics.areEqual(value, itineraryAdapter.getRecommenderThemer().getString(MerlinStringType.ItineraryItemTypeQuickService))) {
                    return ItineraryItem.ItemType.QSR;
                }
                if (Intrinsics.areEqual(value, itineraryAdapter.getRecommenderThemer().getString(MerlinStringType.ItineraryItemTypeTableService))) {
                    return ItineraryItem.ItemType.TSR;
                }
            }
        }
        return ItineraryItem.ItemType.TSR;
    }

    private final void writeToDataStorage(List<? extends UIRecommenderItem> uiRecommenderItems) {
        getOppDataStorageManager().deleteData();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = uiRecommenderItems.iterator();
        while (it.hasNext()) {
            ItineraryItem itineraryItem = ((UIRecommenderItem) it.next()).getItineraryItem();
            if (itineraryItem != null) {
                if (itineraryItem.getItemType() == ItineraryItem.ItemType.MO && itineraryItem.isExistingPlanItem()) {
                    OppOrderWrapper oppOrderWrapperTransformItineraryItemToOppOrderWrapper = RecommenderItineraryUtils.Companion.transformItineraryItemToOppOrderWrapper(itineraryItem, getTime());
                    if (oppOrderWrapperTransformItineraryItemToOppOrderWrapper != null) {
                        getOppDataStorageManager().writeLatestOrder(oppOrderWrapperTransformItineraryItemToOppOrderWrapper);
                    }
                } else if (itineraryItem.getItemType() == ItineraryItem.ItemType.WUDP && itineraryItem.isExistingPlanItem()) {
                    arrayList.add(RecommenderItineraryUtils.Companion.transformItineraryItemToReservation(itineraryItem));
                }
            }
        }
        kotlinx.coroutines.i.f((CoroutineContext) null, new AnonymousClass2(arrayList, null), 1, (Object) null);
    }

    public final void addAlertHeaders$recommender_lib_release() {
        String name;
        String name2;
        String name3;
        String itineraryDateString$recommender_lib_release = this.onboardingViewModel.getItineraryDateString$recommender_lib_release();
        List<RecommenderItineraryAlertIndicator> list = this.itineraryAlerts;
        if (list != null) {
            List<RecommenderItineraryAlertIndicator> list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                ItineraryIndicatorData itineraryIndicatorByKey = getRecommenderThemer().getItineraryIndicatorByKey(((RecommenderItineraryAlertIndicator) it.next()).getType());
                arrayList.add(itineraryIndicatorByKey != null ? Boolean.valueOf(this.items.add(new ItineraryIndicatorHeaderAdapter.ItineraryIndicatorHeaderAdapterViewType(itineraryIndicatorByKey.getHeader(), itineraryIndicatorByKey.getDescription(), getRecommenderThemer().getSpannedTextForHtmlChar(itineraryIndicatorByKey.getIcon()).toString(), itineraryIndicatorByKey.getIconColor(), itineraryIndicatorByKey.getIconBackgroundColor()))) : null);
            }
        }
        if (getRecommenderThemer().getBoolean(MerlinBooleanType.IsDownForMaintenance)) {
            ItineraryIndicatorData itineraryIndicator = getRecommenderThemer().getItineraryIndicator(RecommenderIndicatorType.DFM);
            if (itineraryIndicator != null) {
                List<UserAlertAnalyticsDataModel> list3 = this.userAlertAnalytics;
                Facility facility = (Facility) this.onboardingViewModel.selectedPark$recommender_lib_release().getValue();
                if (facility == null || (name3 = facility.getName()) == null) {
                    name3 = "";
                }
                list3.add(new UserAlertAnalyticsDataModel(name3, (Long) this.onboardingViewModel.selectedDate$recommender_lib_release().getValue(), itineraryIndicator.getHeader(), itineraryIndicator.getDescription(), RecommenderAnalyticsConstants.UserAlertType.GENIE_DFM));
                this.items.add(new ItineraryIndicatorHeaderAdapter.ItineraryIndicatorHeaderAdapterViewType(itineraryIndicator.getHeader(), itineraryIndicator.getDescription(), getRecommenderThemer().getSpannedTextForHtmlChar(itineraryIndicator.getIcon()).toString(), itineraryIndicator.getIconColor(), itineraryIndicator.getIconBackgroundColor()));
            }
        } else if (getItinerarySummaryPark$recommender_lib_release().getItineraryErrored() || Intrinsics.areEqual(this.vasCallFailed, Boolean.TRUE)) {
            showItineraryErrorHeader();
        }
        if (this.onboardingViewModel.isItineraryDayOf$recommender_lib_release() && Intrinsics.areEqual(this.onboardingViewModel.itineraryHasAllMustDos$recommender_lib_release().getValue(), Boolean.FALSE) && Intrinsics.areEqual(this.hasOnboarded, Boolean.TRUE) && itineraryDateString$recommender_lib_release != null && !getSharedPreferences().getBoolean("recommenderHasShownAllMustDos", false)) {
            getSharedPreferences().edit().putBoolean("recommenderHasShownAllMustDos", true).apply();
            ItineraryIndicatorData itineraryIndicator2 = getRecommenderThemer().getItineraryIndicator(RecommenderIndicatorType.NOT_ALL_EXPERIENCES);
            if (itineraryIndicator2 != null) {
                List<UserAlertAnalyticsDataModel> list4 = this.userAlertAnalytics;
                Facility facility2 = (Facility) this.onboardingViewModel.selectedPark$recommender_lib_release().getValue();
                if (facility2 == null || (name2 = facility2.getName()) == null) {
                    name2 = "";
                }
                list4.add(new UserAlertAnalyticsDataModel(name2, (Long) this.onboardingViewModel.selectedDate$recommender_lib_release().getValue(), itineraryIndicator2.getHeader(), itineraryIndicator2.getDescription(), RecommenderAnalyticsConstants.UserAlertType.MUST_DO_ALERT));
                this.items.add(new ItineraryIndicatorHeaderAdapter.ItineraryIndicatorHeaderAdapterViewType(itineraryIndicator2.getHeader(), itineraryIndicator2.getDescription(), getRecommenderThemer().getSpannedTextForHtmlChar(itineraryIndicator2.getIcon()).toString(), itineraryIndicator2.getIconColor(), itineraryIndicator2.getIconBackgroundColor()));
            }
        }
        if (this.onboardingViewModel.isItineraryDayOf$recommender_lib_release() && Intrinsics.areEqual(this.itineraryConflicted, Boolean.TRUE)) {
            List<UserAlertAnalyticsDataModel> list5 = this.userAlertAnalytics;
            Facility facility3 = (Facility) this.onboardingViewModel.selectedPark$recommender_lib_release().getValue();
            String str = (facility3 == null || (name = facility3.getName()) == null) ? "" : name;
            Long l = (Long) this.onboardingViewModel.selectedDate$recommender_lib_release().getValue();
            RecommenderThemer recommenderThemer = getRecommenderThemer();
            MerlinStringType merlinStringType = MerlinStringType.ItineraryConflictHeader;
            String string = recommenderThemer.getString(merlinStringType);
            RecommenderThemer recommenderThemer2 = getRecommenderThemer();
            MerlinStringType merlinStringType2 = MerlinStringType.ItineraryConflictDescription;
            list5.add(new UserAlertAnalyticsDataModel(str, l, string, recommenderThemer2.getString(merlinStringType2), RecommenderAnalyticsConstants.UserAlertType.ITINERARY_CONFLICT));
            this.items.add(new ItineraryIndicatorHeaderAdapter.ItineraryIndicatorHeaderAdapterViewType(getRecommenderThemer().getString(merlinStringType), getRecommenderThemer().getString(merlinStringType2), getRecommenderThemer().getPeptasiaIcon(MerlinIconType.ItineraryConflictIcon).toString(), getRecommenderThemer().getString(MerlinStringType.ItineraryConflictIconColor), getRecommenderThemer().getString(MerlinStringType.ItineraryConflictIconBackgroundColor)));
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:116:0x028b  */
    /* JADX WARN: Code duplicated, block: B:141:0x02ca A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:142:0x02ca A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x014f  */
    /* JADX WARN: Code duplicated, block: B:69:0x0159 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x015b  */
    /* JADX WARN: Code duplicated, block: B:72:0x016d  */
    /* JADX WARN: Code duplicated, block: B:76:0x0179  */
    /* JADX WARN: Code duplicated, block: B:78:0x018d  */
    /* JADX WARN: Code duplicated, block: B:79:0x0192  */
    /* JADX WARN: Code duplicated, block: B:82:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:84:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:88:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:90:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:91:0x0203  */
    /* JADX WARN: Code duplicated, block: B:94:0x022a  */
    /* JADX WARN: Code duplicated, block: B:96:0x0231  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void addFooters$recommender_lib_release() {
        Facility facility;
        String name;
        Long l;
        long timeInMillis;
        RecommenderGeniePlus recommenderGeniePlus;
        Boolean hasGeniePlus;
        boolean z;
        Facility facility2;
        String name2;
        Long l2;
        long timeInMillis2;
        Object value;
        Boolean bool;
        boolean z2 = getRecommenderThemer().getBoolean(MerlinBooleanType.IsDownForMaintenance);
        boolean z3 = getRecommenderThemer().getBoolean(MerlinBooleanType.DisableOnboarding) && getDestinationCode() == DestinationCode.DLR;
        RecommenderGeniePlus recommenderGeniePlus2 = this.geniePlusData;
        String str = null;
        String geniePlusBannerState = recommenderGeniePlus2 != null ? recommenderGeniePlus2.getGeniePlusBannerState() : null;
        ItineraryBannerData geniePlusBannerStateData = getRecommenderThemer().getGeniePlusBannerStateData(geniePlusBannerState);
        RecommenderGeniePlus recommenderGeniePlus3 = this.geniePlusData;
        boolean zIsBannerSalesAvailableEnabled = Intrinsics.areEqual(geniePlusBannerStateData != null ? geniePlusBannerStateData.getState() : null, "StopSales") ? isBannerSalesAvailableEnabled(geniePlusBannerStateData) : (recommenderGeniePlus3 != null ? recommenderGeniePlus3.getGeniePlusPrice() : null) != null && isBannerSalesAvailableEnabled(geniePlusBannerStateData);
        boolean zIsBannerNotSalesAvailableEnabled = isBannerNotSalesAvailableEnabled(geniePlusBannerStateData);
        String strSubstringBeforeLast$default = StringsKt.substringBeforeLast$default(getAnalyticsUtils().formatSListPartyInfo(this.onboardingViewModel.getCurrentGuestsForAnalytics$recommender_lib_release(), OldOnboardingViewModel.getPrimaryGuestId$default(this.onboardingViewModel, (List) null, 1, (Object) null)), ScanAndGoConstantsKt.BAR_CHARACTER, (String) null, 2, (Object) null);
        String str2 = Intrinsics.areEqual(this.hasOnboarded, Boolean.TRUE) ? "GEXP:Onboarded|" : "GEXP:NotOnboarded|";
        List itineraryBanner = getRecommenderThemer().getItineraryBanner();
        int size = this.uiRecommenderItems.size();
        if (itineraryBanner != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : itineraryBanner) {
                String group = ((ItineraryBannerData) obj).getGroup();
                Object arrayList = linkedHashMap.get(group);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(group, arrayList);
                }
                ((List) arrayList).add(obj);
            }
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                int i = 0;
                for (Object obj2 : (List) entry.getValue()) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    ItineraryBannerData itineraryBannerData = (ItineraryBannerData) obj2;
                    if (getAppVersionUtils().c(itineraryBannerData.getMinAppVersion(), str)) {
                        String group2 = itineraryBannerData.getGroup();
                        switch (group2.hashCode()) {
                            case -1902046202:
                                if (!group2.equals("GeniePlus")) {
                                    size++;
                                    List<MADiffUtilAdapterItem> list = this.items;
                                    facility = (Facility) this.onboardingViewModel.selectedPark$recommender_lib_release().getValue();
                                    if (facility != null) {
                                        name = facility.getName();
                                    } else {
                                        name = null;
                                    }
                                    String str3 = (String) this.onboardingViewModel.selectedParkId$recommender_lib_release().getValue();
                                    String itineraryDate = getItinerarySummaryPark$recommender_lib_release().getItineraryDate();
                                    List<? extends UIRecommenderItem> list2 = this.uiRecommenderItems;
                                    l = (Long) this.onboardingViewModel.selectedDate$recommender_lib_release().getValue();
                                    if (l != null) {
                                        timeInMillis = l.longValue();
                                    } else {
                                        timeInMillis = getTime().i().getTimeInMillis();
                                    }
                                    list.add(new RecommenderBannersAdapter.ViewType(itineraryBannerData, name, str3, itineraryDate, list2, timeInMillis, Integer.valueOf(size), strSubstringBeforeLast$default, str2, this.onboardingViewModel.getItineraryAnalyticsEntitlements$recommender_lib_release()));
                                } else if (Intrinsics.areEqual(itineraryBannerData.getState(), geniePlusBannerState) && !itineraryBannerData.getHide() && (recommenderGeniePlus = this.geniePlusData) != null && (hasGeniePlus = recommenderGeniePlus.getHasGeniePlus()) != null) {
                                    boolean zBooleanValue = hasGeniePlus.booleanValue();
                                    if (Intrinsics.areEqual(geniePlusBannerState, "Purchased") || Intrinsics.areEqual(geniePlusBannerState, "StopSales")) {
                                        z = true;
                                    } else {
                                        RecommenderGeniePlus recommenderGeniePlus4 = this.geniePlusData;
                                        if ((recommenderGeniePlus4 != null ? recommenderGeniePlus4.getGeniePlusPrice() : null) != null) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                    }
                                    if (itineraryBannerData.getTitle().length() > 0 && z && (zIsBannerSalesAvailableEnabled || zIsBannerNotSalesAvailableEnabled)) {
                                        size++;
                                        List<MADiffUtilAdapterItem> list3 = this.items;
                                        RecommenderGeniePlus recommenderGeniePlus5 = this.geniePlusData;
                                        String geniePlusSalesStartTime = recommenderGeniePlus5 != null ? recommenderGeniePlus5.getGeniePlusSalesStartTime() : null;
                                        RecommenderGeniePlus recommenderGeniePlus6 = this.geniePlusData;
                                        list3.add(new GetGeniePlusItemAdapter.GetGeniePlusItemViewType(zBooleanValue, itineraryBannerData, geniePlusSalesStartTime, recommenderGeniePlus6 != null ? recommenderGeniePlus6.getGeniePlusPrice() : null, itineraryBannerData.getDeeplink()));
                                    }
                                }
                                break;
                            case -1503508080:
                                if (!group2.equals("PhotoPassStories")) {
                                    size++;
                                    List<MADiffUtilAdapterItem> list4 = this.items;
                                    facility = (Facility) this.onboardingViewModel.selectedPark$recommender_lib_release().getValue();
                                    if (facility != null) {
                                        name = facility.getName();
                                    } else {
                                        name = null;
                                    }
                                    String str4 = (String) this.onboardingViewModel.selectedParkId$recommender_lib_release().getValue();
                                    String itineraryDate2 = getItinerarySummaryPark$recommender_lib_release().getItineraryDate();
                                    List<? extends UIRecommenderItem> list5 = this.uiRecommenderItems;
                                    l = (Long) this.onboardingViewModel.selectedDate$recommender_lib_release().getValue();
                                    if (l != null) {
                                        timeInMillis = l.longValue();
                                    } else {
                                        timeInMillis = getTime().i().getTimeInMillis();
                                    }
                                    list4.add(new RecommenderBannersAdapter.ViewType(itineraryBannerData, name, str4, itineraryDate2, list5, timeInMillis, Integer.valueOf(size), strSubstringBeforeLast$default, str2, this.onboardingViewModel.getItineraryAnalyticsEntitlements$recommender_lib_release()));
                                } else if (!Intrinsics.areEqual(itineraryBannerData.getGroup(), "ParkHopper")) {
                                    size++;
                                    List<MADiffUtilAdapterItem> list6 = this.items;
                                    facility2 = (Facility) this.onboardingViewModel.selectedPark$recommender_lib_release().getValue();
                                    if (facility2 != null) {
                                        name2 = facility2.getName();
                                    } else {
                                        name2 = str;
                                    }
                                    String str5 = (String) this.onboardingViewModel.selectedParkId$recommender_lib_release().getValue();
                                    String itineraryDate3 = getItinerarySummaryPark$recommender_lib_release().getItineraryDate();
                                    List<? extends UIRecommenderItem> list7 = this.uiRecommenderItems;
                                    l2 = (Long) this.onboardingViewModel.selectedDate$recommender_lib_release().getValue();
                                    if (l2 != null) {
                                        timeInMillis2 = l2.longValue();
                                    } else {
                                        timeInMillis2 = getTime().i().getTimeInMillis();
                                    }
                                    list6.add(new RecommenderBannersAdapter.ViewType(itineraryBannerData, name2, str5, itineraryDate3, list7, timeInMillis2, Integer.valueOf(size), strSubstringBeforeLast$default, str2, this.onboardingViewModel.getItineraryAnalyticsEntitlements$recommender_lib_release()));
                                } else if (!z3) {
                                    value = this.onboardingViewModel.isParkHopEligible$recommender_lib_release().getValue();
                                    bool = Boolean.TRUE;
                                    if (!Intrinsics.areEqual(value, bool) && Intrinsics.areEqual(this.hasOnboarded, bool) && !z2) {
                                        size++;
                                        List<MADiffUtilAdapterItem> list8 = this.items;
                                        facility2 = (Facility) this.onboardingViewModel.selectedPark$recommender_lib_release().getValue();
                                        if (facility2 != null) {
                                            name2 = facility2.getName();
                                        } else {
                                            name2 = str;
                                        }
                                        String str6 = (String) this.onboardingViewModel.selectedParkId$recommender_lib_release().getValue();
                                        String itineraryDate4 = getItinerarySummaryPark$recommender_lib_release().getItineraryDate();
                                        List<? extends UIRecommenderItem> list9 = this.uiRecommenderItems;
                                        l2 = (Long) this.onboardingViewModel.selectedDate$recommender_lib_release().getValue();
                                        if (l2 != null) {
                                            timeInMillis2 = l2.longValue();
                                        } else {
                                            timeInMillis2 = getTime().i().getTimeInMillis();
                                        }
                                        list8.add(new RecommenderBannersAdapter.ViewType(itineraryBannerData, name2, str6, itineraryDate4, list9, timeInMillis2, Integer.valueOf(size), strSubstringBeforeLast$default, str2, this.onboardingViewModel.getItineraryAnalyticsEntitlements$recommender_lib_release()));
                                    }
                                }
                                break;
                            case 2245473:
                                if (!group2.equals("Help")) {
                                    size++;
                                    List<MADiffUtilAdapterItem> list10 = this.items;
                                    facility = (Facility) this.onboardingViewModel.selectedPark$recommender_lib_release().getValue();
                                    if (facility != null) {
                                        name = facility.getName();
                                    } else {
                                        name = null;
                                    }
                                    String str7 = (String) this.onboardingViewModel.selectedParkId$recommender_lib_release().getValue();
                                    String itineraryDate5 = getItinerarySummaryPark$recommender_lib_release().getItineraryDate();
                                    List<? extends UIRecommenderItem> list11 = this.uiRecommenderItems;
                                    l = (Long) this.onboardingViewModel.selectedDate$recommender_lib_release().getValue();
                                    if (l != null) {
                                        timeInMillis = l.longValue();
                                    } else {
                                        timeInMillis = getTime().i().getTimeInMillis();
                                    }
                                    list10.add(new RecommenderBannersAdapter.ViewType(itineraryBannerData, name, str7, itineraryDate5, list11, timeInMillis, Integer.valueOf(size), strSubstringBeforeLast$default, str2, this.onboardingViewModel.getItineraryAnalyticsEntitlements$recommender_lib_release()));
                                } else if (!Intrinsics.areEqual(itineraryBannerData.getGroup(), "ParkHopper")) {
                                    size++;
                                    List<MADiffUtilAdapterItem> list12 = this.items;
                                    facility2 = (Facility) this.onboardingViewModel.selectedPark$recommender_lib_release().getValue();
                                    if (facility2 != null) {
                                        name2 = facility2.getName();
                                    } else {
                                        name2 = str;
                                    }
                                    String str8 = (String) this.onboardingViewModel.selectedParkId$recommender_lib_release().getValue();
                                    String itineraryDate6 = getItinerarySummaryPark$recommender_lib_release().getItineraryDate();
                                    List<? extends UIRecommenderItem> list13 = this.uiRecommenderItems;
                                    l2 = (Long) this.onboardingViewModel.selectedDate$recommender_lib_release().getValue();
                                    if (l2 != null) {
                                        timeInMillis2 = l2.longValue();
                                    } else {
                                        timeInMillis2 = getTime().i().getTimeInMillis();
                                    }
                                    list12.add(new RecommenderBannersAdapter.ViewType(itineraryBannerData, name2, str8, itineraryDate6, list13, timeInMillis2, Integer.valueOf(size), strSubstringBeforeLast$default, str2, this.onboardingViewModel.getItineraryAnalyticsEntitlements$recommender_lib_release()));
                                } else if (!z3) {
                                    value = this.onboardingViewModel.isParkHopEligible$recommender_lib_release().getValue();
                                    bool = Boolean.TRUE;
                                    if (!Intrinsics.areEqual(value, bool)) {
                                    }
                                }
                                break;
                            case 881744416:
                                if (!group2.equals("LinkEntitlements")) {
                                    size++;
                                    List<MADiffUtilAdapterItem> list14 = this.items;
                                    facility = (Facility) this.onboardingViewModel.selectedPark$recommender_lib_release().getValue();
                                    if (facility != null) {
                                        name = facility.getName();
                                    } else {
                                        name = null;
                                    }
                                    String str9 = (String) this.onboardingViewModel.selectedParkId$recommender_lib_release().getValue();
                                    String itineraryDate7 = getItinerarySummaryPark$recommender_lib_release().getItineraryDate();
                                    List<? extends UIRecommenderItem> list15 = this.uiRecommenderItems;
                                    l = (Long) this.onboardingViewModel.selectedDate$recommender_lib_release().getValue();
                                    if (l != null) {
                                        timeInMillis = l.longValue();
                                    } else {
                                        timeInMillis = getTime().i().getTimeInMillis();
                                    }
                                    list14.add(new RecommenderBannersAdapter.ViewType(itineraryBannerData, name, str9, itineraryDate7, list15, timeInMillis, Integer.valueOf(size), strSubstringBeforeLast$default, str2, this.onboardingViewModel.getItineraryAnalyticsEntitlements$recommender_lib_release()));
                                } else if (!Intrinsics.areEqual(itineraryBannerData.getGroup(), "ParkHopper")) {
                                    size++;
                                    List<MADiffUtilAdapterItem> list16 = this.items;
                                    facility2 = (Facility) this.onboardingViewModel.selectedPark$recommender_lib_release().getValue();
                                    if (facility2 != null) {
                                        name2 = facility2.getName();
                                    } else {
                                        name2 = str;
                                    }
                                    String str10 = (String) this.onboardingViewModel.selectedParkId$recommender_lib_release().getValue();
                                    String itineraryDate8 = getItinerarySummaryPark$recommender_lib_release().getItineraryDate();
                                    List<? extends UIRecommenderItem> list17 = this.uiRecommenderItems;
                                    l2 = (Long) this.onboardingViewModel.selectedDate$recommender_lib_release().getValue();
                                    if (l2 != null) {
                                        timeInMillis2 = l2.longValue();
                                    } else {
                                        timeInMillis2 = getTime().i().getTimeInMillis();
                                    }
                                    list16.add(new RecommenderBannersAdapter.ViewType(itineraryBannerData, name2, str10, itineraryDate8, list17, timeInMillis2, Integer.valueOf(size), strSubstringBeforeLast$default, str2, this.onboardingViewModel.getItineraryAnalyticsEntitlements$recommender_lib_release()));
                                } else if (!z3) {
                                    value = this.onboardingViewModel.isParkHopEligible$recommender_lib_release().getValue();
                                    bool = Boolean.TRUE;
                                    if (!Intrinsics.areEqual(value, bool)) {
                                    }
                                }
                                break;
                            case 1687150814:
                                if (!group2.equals("ParkHopper")) {
                                    size++;
                                    List<MADiffUtilAdapterItem> list18 = this.items;
                                    facility = (Facility) this.onboardingViewModel.selectedPark$recommender_lib_release().getValue();
                                    if (facility != null) {
                                        name = facility.getName();
                                    } else {
                                        name = null;
                                    }
                                    String str11 = (String) this.onboardingViewModel.selectedParkId$recommender_lib_release().getValue();
                                    String itineraryDate9 = getItinerarySummaryPark$recommender_lib_release().getItineraryDate();
                                    List<? extends UIRecommenderItem> list19 = this.uiRecommenderItems;
                                    l = (Long) this.onboardingViewModel.selectedDate$recommender_lib_release().getValue();
                                    if (l != null) {
                                        timeInMillis = l.longValue();
                                    } else {
                                        timeInMillis = getTime().i().getTimeInMillis();
                                    }
                                    list18.add(new RecommenderBannersAdapter.ViewType(itineraryBannerData, name, str11, itineraryDate9, list19, timeInMillis, Integer.valueOf(size), strSubstringBeforeLast$default, str2, this.onboardingViewModel.getItineraryAnalyticsEntitlements$recommender_lib_release()));
                                } else if (!Intrinsics.areEqual(itineraryBannerData.getGroup(), "ParkHopper")) {
                                    size++;
                                    List<MADiffUtilAdapterItem> list110 = this.items;
                                    facility2 = (Facility) this.onboardingViewModel.selectedPark$recommender_lib_release().getValue();
                                    if (facility2 != null) {
                                        name2 = facility2.getName();
                                    } else {
                                        name2 = str;
                                    }
                                    String str12 = (String) this.onboardingViewModel.selectedParkId$recommender_lib_release().getValue();
                                    String itineraryDate10 = getItinerarySummaryPark$recommender_lib_release().getItineraryDate();
                                    List<? extends UIRecommenderItem> list111 = this.uiRecommenderItems;
                                    l2 = (Long) this.onboardingViewModel.selectedDate$recommender_lib_release().getValue();
                                    if (l2 != null) {
                                        timeInMillis2 = l2.longValue();
                                    } else {
                                        timeInMillis2 = getTime().i().getTimeInMillis();
                                    }
                                    list110.add(new RecommenderBannersAdapter.ViewType(itineraryBannerData, name2, str12, itineraryDate10, list111, timeInMillis2, Integer.valueOf(size), strSubstringBeforeLast$default, str2, this.onboardingViewModel.getItineraryAnalyticsEntitlements$recommender_lib_release()));
                                } else if (!z3) {
                                    value = this.onboardingViewModel.isParkHopEligible$recommender_lib_release().getValue();
                                    bool = Boolean.TRUE;
                                    if (!Intrinsics.areEqual(value, bool)) {
                                    }
                                }
                                break;
                            default:
                                size++;
                                List<MADiffUtilAdapterItem> list112 = this.items;
                                facility = (Facility) this.onboardingViewModel.selectedPark$recommender_lib_release().getValue();
                                if (facility != null) {
                                    name = facility.getName();
                                } else {
                                    name = null;
                                }
                                String str13 = (String) this.onboardingViewModel.selectedParkId$recommender_lib_release().getValue();
                                String itineraryDate11 = getItinerarySummaryPark$recommender_lib_release().getItineraryDate();
                                List<? extends UIRecommenderItem> list113 = this.uiRecommenderItems;
                                l = (Long) this.onboardingViewModel.selectedDate$recommender_lib_release().getValue();
                                if (l != null) {
                                    timeInMillis = l.longValue();
                                } else {
                                    timeInMillis = getTime().i().getTimeInMillis();
                                }
                                list112.add(new RecommenderBannersAdapter.ViewType(itineraryBannerData, name, str13, itineraryDate11, list113, timeInMillis, Integer.valueOf(size), strSubstringBeforeLast$default, str2, this.onboardingViewModel.getItineraryAnalyticsEntitlements$recommender_lib_release()));
                                break;
                        }
                    }
                    i = i2;
                    str = null;
                }
            }
        }
    }

    @NotNull
    public final DisclaimerFooterAdapter.ViewType buildDisclaimerFooterItem(@NotNull List<? extends UIRecommenderItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        return new DisclaimerFooterAdapter.ViewType(items.size() > 1 ? getRecommenderThemer().getString(MerlinStringType.ItineraryRecommendationsDisclaimerFooterText) : getRecommenderThemer().getString(MerlinStringType.ItineraryRecommendationsDisclaimerFooterSingularText));
    }

    @NotNull
    public final String collectUserAlertsForAnalytics$recommender_lib_release() {
        String itineraryDateString$recommender_lib_release = this.onboardingViewModel.getItineraryDateString$recommender_lib_release();
        String strAppendWithSeparator$default = "";
        if (getRecommenderThemer().getBoolean(MerlinBooleanType.IsDownForMaintenance)) {
            strAppendWithSeparator$default = StringUtils.appendWithSeparator$default("", RecommenderAnalyticsConstants.UserAlertType.GENIE_DFM.getValue(), (String) null, 2, (Object) null);
        } else if (getItinerarySummaryPark$recommender_lib_release().getItineraryErrored()) {
            strAppendWithSeparator$default = StringUtils.appendWithSeparator$default("", RecommenderAnalyticsConstants.UserAlertType.ITINERARY_LOAD_FAILURE.getValue(), (String) null, 2, (Object) null);
        }
        if (Intrinsics.areEqual(this.onboardingViewModel.itineraryHasAllMustDos$recommender_lib_release().getValue(), Boolean.FALSE) && Intrinsics.areEqual(this.hasOnboarded, Boolean.TRUE) && itineraryDateString$recommender_lib_release != null && !getSharedPreferences().getBoolean("recommenderHasShownAllMustDos", false)) {
            strAppendWithSeparator$default = StringUtils.appendWithSeparator$default(strAppendWithSeparator$default, RecommenderAnalyticsConstants.UserAlertType.MUST_DO_ALERT.getValue(), (String) null, 2, (Object) null);
        }
        return Intrinsics.areEqual(this.itineraryConflicted, Boolean.TRUE) ? StringUtils.appendWithSeparator$default(strAppendWithSeparator$default, RecommenderAnalyticsConstants.UserAlertType.ITINERARY_CONFLICT.getValue(), (String) null, 2, (Object) null) : strAppendWithSeparator$default;
    }

    public final int determineOrderForCurrentItem(@NotNull List<? extends com.disney.wdpro.commons.adapter.g> items) {
        List<UIRecommenderItem> recommendations;
        int size;
        List<UIRecommenderItem> recommendations2;
        Intrinsics.checkNotNullParameter(items, "items");
        int i = 0;
        for (com.disney.wdpro.commons.adapter.g gVar : items) {
            int viewType = gVar.getViewType();
            if (viewType != 1030) {
                if (viewType == 1034) {
                    ItineraryRecommendationsContainerAdapter.ItineraryRecommendationsContainerAdapterViewType itineraryRecommendationsContainerAdapterViewType = gVar instanceof ItineraryRecommendationsContainerAdapter.ItineraryRecommendationsContainerAdapterViewType ? (ItineraryRecommendationsContainerAdapter.ItineraryRecommendationsContainerAdapterViewType) gVar : null;
                    if (itineraryRecommendationsContainerAdapterViewType != null && (recommendations2 = itineraryRecommendationsContainerAdapterViewType.getRecommendations()) != null) {
                        size = recommendations2.size();
                        i += size;
                    }
                } else if (viewType == 1037) {
                    ItineraryMustDosContainerAdapter.ViewType viewType2 = gVar instanceof ItineraryMustDosContainerAdapter.ViewType ? (ItineraryMustDosContainerAdapter.ViewType) gVar : null;
                    if (viewType2 != null && (recommendations = viewType2.getRecommendations()) != null) {
                        size = recommendations.size();
                        i += size;
                    }
                } else if (viewType == 1049 || viewType == 5009 || viewType == 10084 || viewType == 10085) {
                }
            }
            i++;
        }
        return i;
    }

    @NotNull
    public final AnalyticsUtils getAnalyticsUtils() {
        AnalyticsUtils analyticsUtils = this.analyticsUtils;
        if (analyticsUtils != null) {
            return analyticsUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analyticsUtils");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.commons.utils.a getAppVersionUtils() {
        com.disney.wdpro.commons.utils.a aVar = this.appVersionUtils;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("appVersionUtils");
        return null;
    }

    @NotNull
    public final RecommenderItineraryAppliesForHeaderUseCase getAppliesForHeaderUseCase() {
        RecommenderItineraryAppliesForHeaderUseCase recommenderItineraryAppliesForHeaderUseCase = this.appliesForHeaderUseCase;
        if (recommenderItineraryAppliesForHeaderUseCase != null) {
            return recommenderItineraryAppliesForHeaderUseCase;
        }
        Intrinsics.throwUninitializedPropertyAccessException("appliesForHeaderUseCase");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.httpclient.authentication.f getAuthenticationManager() {
        com.disney.wdpro.httpclient.authentication.f fVar = this.authenticationManager;
        if (fVar != null) {
            return fVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("authenticationManager");
        return null;
    }

    @NotNull
    public final List<RecommenderLLBundleContent> getBundleBanners$recommender_lib_release() {
        return this.bundleBanners;
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @Nullable
    /* JADX INFO: renamed from: getCurrentItinerary$recommender_lib_release, reason: from getter */
    public final IItinerary getCurrentItinerary() {
        return this.currentItinerary;
    }

    @NotNull
    public final DestinationCode getDestinationCode() {
        DestinationCode destinationCode = this.destinationCode;
        if (destinationCode != null) {
            return destinationCode;
        }
        Intrinsics.throwUninitializedPropertyAccessException("destinationCode");
        return null;
    }

    @NotNull
    public final RecommenderEntryPoint getEntryPoint() {
        return this.entryPoint;
    }

    @NotNull
    public final FacilityManager getFacilityManager() {
        FacilityManager facilityManager = this.facilityManager;
        if (facilityManager != null) {
            return facilityManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facilityManager");
        return null;
    }

    @NotNull
    public final yn.l getFacilityRepository() {
        yn.l lVar = this.facilityRepository;
        if (lVar != null) {
            return lVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facilityRepository");
        return null;
    }

    @NotNull
    public final RecommenderMapDetailsProvider getGenieMapDetailsProvider() {
        RecommenderMapDetailsProvider recommenderMapDetailsProvider = this.genieMapDetailsProvider;
        if (recommenderMapDetailsProvider != null) {
            return recommenderMapDetailsProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("genieMapDetailsProvider");
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: getHasOnboarded$recommender_lib_release, reason: from getter */
    public final Boolean getHasOnboarded() {
        return this.hasOnboarded;
    }

    public final int getIndexForViewType(int viewType) {
        List currentList = getCurrentList();
        Intrinsics.checkNotNullExpressionValue(currentList, "getCurrentList(...)");
        int i = 0;
        for (Object obj : currentList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            if (((MADiffUtilAdapterItem) obj).getViewType() == viewType) {
                return i;
            }
            i = i2;
        }
        return -1;
    }

    @NotNull
    public final List<MADiffUtilAdapterItem> getItems() {
        return this.items;
    }

    @NotNull
    public final ItineraryActions getItineraryActions() {
        return this.itineraryActions;
    }

    @NotNull
    public final ItineraryAnalytics getItineraryAnalytics() {
        ItineraryAnalytics itineraryAnalytics = this.itineraryAnalytics;
        if (itineraryAnalytics != null) {
            return itineraryAnalytics;
        }
        Intrinsics.throwUninitializedPropertyAccessException("itineraryAnalytics");
        return null;
    }

    @NotNull
    public final ItineraryFragment getItineraryFragment() {
        return this.itineraryFragment;
    }

    @Nullable
    public final ItineraryItem getItineraryItem(@NotNull String itineraryId) {
        List<ItineraryItem> items;
        Intrinsics.checkNotNullParameter(itineraryId, "itineraryId");
        IItinerary iItinerary = this.currentItinerary;
        Object obj = null;
        if (iItinerary == null || (items = iItinerary.getItems()) == null) {
            return null;
        }
        for (Object obj2 : items) {
            if (Intrinsics.areEqual(((ItineraryItem) obj2).getId(), itineraryId)) {
                obj = obj2;
                break;
            }
        }
        return (ItineraryItem) obj;
    }

    @NotNull
    public final RecommenderItinerarySummaryPark getItinerarySummaryPark$recommender_lib_release() {
        RecommenderItinerarySummaryPark recommenderItinerarySummaryPark = this.itinerarySummaryPark;
        if (recommenderItinerarySummaryPark != null) {
            return recommenderItinerarySummaryPark;
        }
        Intrinsics.throwUninitializedPropertyAccessException("itinerarySummaryPark");
        return null;
    }

    @NotNull
    public final LinkedGuestUtils getLinkedGuestUtils() {
        LinkedGuestUtils linkedGuestUtils = this.linkedGuestUtils;
        if (linkedGuestUtils != null) {
            return linkedGuestUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("linkedGuestUtils");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0085 A[PHI: r7
  0x0085: PHI (r7v5 java.lang.String) = (r7v3 java.lang.String), (r7v6 java.lang.String) binds: [B:36:0x008f, B:30:0x0082] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Nullable
    public final String getLocationId$recommender_lib_release(@Nullable ItineraryItem itineraryItem) {
        String ancestorEntertainmentVenueId;
        String ancestorResortId;
        String strSubstringBefore$default;
        if (itineraryItem == null) {
            return null;
        }
        String experienceId = itineraryItem.getExperienceId();
        Boolean multipleParks = itineraryItem.getMultipleParks();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(multipleParks, bool)) {
            ancestorResortId = null;
        } else {
            boolean zAreEqual = Intrinsics.areEqual(itineraryItem.getMultipleExperiences(), bool);
            String str = "";
            if (zAreEqual) {
                String experienceId2 = itineraryItem.getExperienceId();
                if (experienceId2 != null && (strSubstringBefore$default = StringsKt.substringBefore$default(experienceId2, ScanAndGoConstantsKt.SEMI_COLON_CHARACTER, (String) null, 2, (Object) null)) != null) {
                    str = strSubstringBefore$default;
                }
                ItineraryParkHeaderData itineraryParkHeader = getRecommenderThemer().getItineraryParkHeader(str);
                ancestorResortId = itineraryParkHeader != null ? itineraryParkHeader.getFacilityId() : getFacilityRepository().findWithId(itineraryItem.getExperienceId()).getId();
            } else if (experienceId == null || StringsKt.isBlank(experienceId)) {
                ancestorResortId = null;
            } else {
                ItineraryParkHeaderData itineraryParkHeader2 = getRecommenderThemer().getItineraryParkHeader(StringsKt.substringBefore(experienceId, ScanAndGoConstantsKt.SEMI_COLON_CHARACTER, ""));
                if (itineraryParkHeader2 != null) {
                    ancestorResortId = itineraryParkHeader2.getFacilityId();
                } else {
                    Facility facilityFindWithId = getFacilityRepository().findWithId(itineraryItem.getExperienceId());
                    if (facilityFindWithId == null || (ancestorEntertainmentVenueId = facilityFindWithId.getAncestorThemeParkId()) == null) {
                        ancestorEntertainmentVenueId = facilityFindWithId != null ? facilityFindWithId.getAncestorEntertainmentVenueId() : null;
                        if (ancestorEntertainmentVenueId != null) {
                            ancestorResortId = ancestorEntertainmentVenueId;
                        } else if (facilityFindWithId != null) {
                            ancestorResortId = facilityFindWithId.getAncestorResortId();
                        } else {
                            ancestorResortId = null;
                        }
                    } else {
                        ancestorResortId = ancestorEntertainmentVenueId;
                    }
                }
            }
        }
        if (ancestorResortId != null) {
            return StringsKt.substringBefore$default(ancestorResortId, ScanAndGoConstantsKt.SEMI_COLON_CHARACTER, (String) null, 2, (Object) null);
        }
        return null;
    }

    @NotNull
    public final OldOnboardingViewModel getOnboardingViewModel() {
        return this.onboardingViewModel;
    }

    @NotNull
    public final OppDataStorageManager getOppDataStorageManager() {
        OppDataStorageManager oppDataStorageManager = this.oppDataStorageManager;
        if (oppDataStorageManager != null) {
            return oppDataStorageManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("oppDataStorageManager");
        return null;
    }

    public final void getPremierBanner$recommender_lib_release(@NotNull List<RecommenderPremierPassBannerContent> premierBannerContent) {
        Intrinsics.checkNotNullParameter(premierBannerContent, "premierBannerContent");
        List<RecommenderPremierPassBannerContent> list = premierBannerContent;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            RecommenderPremierPassBannerContent recommenderPremierPassBannerContent = (RecommenderPremierPassBannerContent) obj;
            String text = recommenderPremierPassBannerContent.getHeaderText().getText();
            Date itineraryDateOrSelectedDate$recommender_lib_release = this.onboardingViewModel.getItineraryDateOrSelectedDate$recommender_lib_release();
            RecommenderPremierPassBannerContent.PremierPassDisplay premierPassDisplay = recommenderPremierPassBannerContent.getPremierPassDisplay();
            String productContentId = null;
            String parkName = premierPassDisplay != null ? premierPassDisplay.getParkName() : null;
            RecommenderPremierPassBannerContent.PremierPassDisplay premierPassDisplay2 = recommenderPremierPassBannerContent.getPremierPassDisplay();
            if (premierPassDisplay2 != null) {
                productContentId = premierPassDisplay2.getProductContentId();
            }
            arrayList.add(getRecommenderLLPremierBannerUIItemFactory().provide(recommenderPremierPassBannerContent, new RecommenderTrackingContent.PremierBannerTrackingContent(i2, "RA|LL_PPA", text, 1, "multiple", "Booked", "Y", itineraryDateOrSelectedDate$recommender_lib_release, parkName, productContentId)).createUIItem());
            i = i2;
        }
        this.items.addAll(0, arrayList);
    }

    @NotNull
    public final List<RecommenderPremierPassBannerContent> getPremierPassBanners$recommender_lib_release() {
        return this.premierPassBanners;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Nullable
    public final Object getRecommendedActivities$recommender_lib_release(@NotNull Continuation<? super List<? extends UIRecommenderItem>> continuation) {
        ItineraryAdapter$getRecommendedActivities$1 itineraryAdapter$getRecommendedActivities$1;
        if (continuation instanceof ItineraryAdapter$getRecommendedActivities$1) {
            itineraryAdapter$getRecommendedActivities$1 = (ItineraryAdapter$getRecommendedActivities$1) continuation;
            int i = itineraryAdapter$getRecommendedActivities$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                itineraryAdapter$getRecommendedActivities$1.label = i - Integer.MIN_VALUE;
            } else {
                itineraryAdapter$getRecommendedActivities$1 = new ItineraryAdapter$getRecommendedActivities$1(this, continuation);
            }
        } else {
            itineraryAdapter$getRecommendedActivities$1 = new ItineraryAdapter$getRecommendedActivities$1(this, continuation);
        }
        Object recommendedActivities = itineraryAdapter$getRecommendedActivities$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = itineraryAdapter$getRecommendedActivities$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(recommendedActivities);
            if (getRecommenderThemer().getBoolean(MerlinBooleanType.IsDownForMaintenance)) {
                return CollectionsKt.emptyList();
            }
            RecommenderTrackingContent.RACardTrackingContent rACardTrackingContent = new RecommenderTrackingContent.RACardTrackingContent(null, null, determineOrderForCurrentItem(this.items), 0, null, null, null, getPartyMakeupForRACards(), null, null, 891, null);
            RecommenderRAUIItemFactory recommenderRAUIRecommenderItemFactory = getRecommenderRAUIRecommenderItemFactory();
            List<RecommenderRAContent> list = this.recommendedActivitiesContent;
            itineraryAdapter$getRecommendedActivities$1.L$0 = SpillingKt.nullOutSpilledVariable(rACardTrackingContent);
            itineraryAdapter$getRecommendedActivities$1.label = 1;
            recommendedActivities = recommenderRAUIRecommenderItemFactory.getRecommendedActivities(list, rACardTrackingContent, itineraryAdapter$getRecommendedActivities$1);
            if (recommendedActivities == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(recommendedActivities);
        }
        List list2 = (List) recommendedActivities;
        return list2 == null ? CollectionsKt.emptyList() : list2;
    }

    @NotNull
    public final RecommenderDayOfArrivalReminderCardAnalyticsHelper getRecommenderDayOfArrivalReminderCardAnalyticsHelper() {
        RecommenderDayOfArrivalReminderCardAnalyticsHelper recommenderDayOfArrivalReminderCardAnalyticsHelper = this.recommenderDayOfArrivalReminderCardAnalyticsHelper;
        if (recommenderDayOfArrivalReminderCardAnalyticsHelper != null) {
            return recommenderDayOfArrivalReminderCardAnalyticsHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("recommenderDayOfArrivalReminderCardAnalyticsHelper");
        return null;
    }

    @NotNull
    public final RecommenderLLBundleBannerAnalyticsHelper getRecommenderLLBundleBannerAnalyticsHelper() {
        RecommenderLLBundleBannerAnalyticsHelper recommenderLLBundleBannerAnalyticsHelper = this.recommenderLLBundleBannerAnalyticsHelper;
        if (recommenderLLBundleBannerAnalyticsHelper != null) {
            return recommenderLLBundleBannerAnalyticsHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("recommenderLLBundleBannerAnalyticsHelper");
        return null;
    }

    @NotNull
    public final RecommenderLLBundleBannerUIItemFactoryProvider getRecommenderLLBundleBannerUIItemFactory() {
        RecommenderLLBundleBannerUIItemFactoryProvider recommenderLLBundleBannerUIItemFactoryProvider = this.recommenderLLBundleBannerUIItemFactory;
        if (recommenderLLBundleBannerUIItemFactoryProvider != null) {
            return recommenderLLBundleBannerUIItemFactoryProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("recommenderLLBundleBannerUIItemFactory");
        return null;
    }

    @NotNull
    public final RecommenderPremierBannerUIItemFactoryProvider getRecommenderLLPremierBannerUIItemFactory() {
        RecommenderPremierBannerUIItemFactoryProvider recommenderPremierBannerUIItemFactoryProvider = this.recommenderLLPremierBannerUIItemFactory;
        if (recommenderPremierBannerUIItemFactoryProvider != null) {
            return recommenderPremierBannerUIItemFactoryProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("recommenderLLPremierBannerUIItemFactory");
        return null;
    }

    @NotNull
    public final RecommenderPreArrivalReminderCardAnalyticsHelper getRecommenderPreArrivalReminderCardAnalyticsHelper() {
        RecommenderPreArrivalReminderCardAnalyticsHelper recommenderPreArrivalReminderCardAnalyticsHelper = this.recommenderPreArrivalReminderCardAnalyticsHelper;
        if (recommenderPreArrivalReminderCardAnalyticsHelper != null) {
            return recommenderPreArrivalReminderCardAnalyticsHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("recommenderPreArrivalReminderCardAnalyticsHelper");
        return null;
    }

    @NotNull
    public final RecommenderPremierPassBannerAnalyticsHelper getRecommenderPremierPassBannerAnalyticsHelper() {
        RecommenderPremierPassBannerAnalyticsHelper recommenderPremierPassBannerAnalyticsHelper = this.recommenderPremierPassBannerAnalyticsHelper;
        if (recommenderPremierPassBannerAnalyticsHelper != null) {
            return recommenderPremierPassBannerAnalyticsHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("recommenderPremierPassBannerAnalyticsHelper");
        return null;
    }

    @NotNull
    public final RecommenderRACardAnalyticsHelper getRecommenderRACardAnalyticsHelper() {
        RecommenderRACardAnalyticsHelper recommenderRACardAnalyticsHelper = this.recommenderRACardAnalyticsHelper;
        if (recommenderRACardAnalyticsHelper != null) {
            return recommenderRACardAnalyticsHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("recommenderRACardAnalyticsHelper");
        return null;
    }

    @NotNull
    public final RecommenderRAUIItemFactory getRecommenderRAUIRecommenderItemFactory() {
        RecommenderRAUIItemFactory recommenderRAUIItemFactory = this.recommenderRAUIRecommenderItemFactory;
        if (recommenderRAUIItemFactory != null) {
            return recommenderRAUIItemFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("recommenderRAUIRecommenderItemFactory");
        return null;
    }

    @NotNull
    public final RecommenderThemer getRecommenderThemer() {
        RecommenderThemer recommenderThemer = this.recommenderThemer;
        if (recommenderThemer != null) {
            return recommenderThemer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("recommenderThemer");
        return null;
    }

    @NotNull
    public final RecyclerView getRecyclerView() {
        return this.recyclerView;
    }

    @Nullable
    /* JADX INFO: renamed from: getReminderCardContent$recommender_lib_release, reason: from getter */
    public final RecommenderGpPurchaseReminderSectionContent getReminderCardContent() {
        return this.reminderCardContent;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002b  */
    @NotNull
    public final RecommenderTrackingContent.ReminderCardTrackingContent getReminderCardTrackingContent() {
        String parkName;
        List<ItineraryItem> items;
        Object next;
        String str = (String) this.onboardingViewModel.selectedParkId$recommender_lib_release().getValue();
        VQTypeEnum vQTypeEnumDetermineVQTypeEnum = null;
        if (str == null) {
            parkName = "";
        } else {
            ItineraryParkHeaderData itineraryParkHeader = getRecommenderThemer().getItineraryParkHeader(StringsKt.substringBefore$default(str, RecommenderServiceConstants.FACILITY_ID_SUFFIX, (String) null, 2, (Object) null));
            parkName = itineraryParkHeader != null ? itineraryParkHeader.getParkName() : null;
            if (parkName == null) {
                parkName = "";
            }
        }
        String str2 = parkName;
        IItinerary iItinerary = this.currentItinerary;
        if (iItinerary != null && (items = iItinerary.getItems()) != null) {
            Iterator<T> it = items.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((ItineraryItem) next).getItemType() != ItineraryItem.ItemType.VQ);
            ItineraryItem itineraryItem = (ItineraryItem) next;
            if (itineraryItem != null) {
                vQTypeEnumDetermineVQTypeEnum = RecommenderItineraryUtils.Companion.determineVQTypeEnum(itineraryItem);
            }
        }
        return new RecommenderTrackingContent.ReminderCardTrackingContent(str2, this.onboardingViewModel.getItineraryDateOrSelectedDate$recommender_lib_release(), !this.uiRecommenderItems.isEmpty() && Intrinsics.areEqual(this.hasOnboarded, Boolean.TRUE), vQTypeEnumDetermineVQTypeEnum, 0, 1, null, null, (String) this.onboardingViewModel.selectedParkId$recommender_lib_release().getValue(), 208, null);
    }

    @NotNull
    public final MAAssetTypeRendererFactory getRendererFactory$recommender_lib_release() {
        MAAssetTypeRendererFactory mAAssetTypeRendererFactory = this.rendererFactory;
        if (mAAssetTypeRendererFactory != null) {
            return mAAssetTypeRendererFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rendererFactory");
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: getSelectedParkHeaderId$recommender_lib_release, reason: from getter */
    public final String getSelectedParkHeaderId() {
        return this.selectedParkHeaderId;
    }

    @NotNull
    public final SharedPreferences getSharedPreferences() {
        SharedPreferences sharedPreferences = this.sharedPreferences;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sharedPreferences");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.commons.x getTime() {
        com.disney.wdpro.commons.x xVar = this.time;
        if (xVar != null) {
            return xVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("time");
        return null;
    }

    @Nullable
    public final UIRecommenderItem getUIRecommenderItem(@NotNull String itineraryItemId) {
        Object obj;
        Object next;
        ItineraryItem itineraryItem;
        Intrinsics.checkNotNullParameter(itineraryItemId, RecommenderServiceConstants.ITINERARY_ITEM_ID);
        Iterator<T> it = this.uiRecommenderItems.iterator();
        do {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                itineraryItem = ((UIRecommenderItem) next).getItineraryItem();
            }
            return (UIRecommenderItem) obj;
        } while (!Intrinsics.areEqual(itineraryItem != null ? itineraryItem.getId() : null, itineraryItemId));
        obj = next;
        return (UIRecommenderItem) obj;
    }

    @NotNull
    public final DineWalkUpListDataStorageManager getWalkupListDataStorageManager() {
        DineWalkUpListDataStorageManager dineWalkUpListDataStorageManager = this.walkupListDataStorageManager;
        if (dineWalkUpListDataStorageManager != null) {
            return dineWalkUpListDataStorageManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("walkupListDataStorageManager");
        return null;
    }

    public final void makeItin$recommender_lib_release(@NotNull RecommenderMyDayState myDayState) {
        Intrinsics.checkNotNullParameter(myDayState, "myDayState");
        if (myDayState instanceof RecommenderMyDayState.Loaded) {
            RecommenderMyDayState.Loaded loaded = (RecommenderMyDayState.Loaded) myDayState;
            this.currentItinerary = loaded.getItineraryItems();
            this.reminderCardContent = loaded.getReminderCardContent();
            this.recommendedActivitiesContent = loaded.getRecommendedActivitiesData();
            this.itineraryAlerts = loaded.getItineraryAlerts();
            setItinerarySummaryPark$recommender_lib_release(loaded.getItinerarySummaryPark());
            this.geniePlusData = loaded.getGeniePlusData();
            this.hasOnboarded = getItinerarySummaryPark$recommender_lib_release().getHasOnboarded();
            this.itineraryConflicted = loaded.getItineraryConflicted();
            this.itineraryCacheItems = loaded.getItineraryCacheItems();
            this.vasCallFailed = Boolean.valueOf(loaded.getVasCallFailed());
            this.bundleBanners = loaded.getBundleBanners();
            this.premierPassBanners = loaded.getPremierBanner();
            com.disney.wdpro.analytics.o oVar = this.crashHelper;
            GenieDayLoggingKt.toBreadcrumbs(loaded);
            oVar.sendBreadcrumb("Itinerary:\n" + Unit.INSTANCE);
        } else if (myDayState instanceof RecommenderMyDayState.ErrorWhileLoading) {
            RecommenderMyDayState.ErrorWhileLoading errorWhileLoading = (RecommenderMyDayState.ErrorWhileLoading) myDayState;
            setItinerarySummaryPark$recommender_lib_release(errorWhileLoading.getItinerarySummaryPark());
            this.vasCallFailed = Boolean.valueOf(errorWhileLoading.getVasCallFailed());
        }
        refreshItinerary();
    }

    @NotNull
    public final List<UIRecommenderItem> mapBundleBanners$recommender_lib_release() {
        String parkName;
        String str;
        List<RecommenderLLBundleContent> list = this.bundleBanners;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            RecommenderLLBundleContent recommenderLLBundleContent = (RecommenderLLBundleContent) obj;
            String productName = recommenderLLBundleContent.getProductName();
            if (productName == null || productName.length() == 0) {
                parkName = null;
                str = null;
            } else {
                str = productName;
                parkName = null;
            }
            RecommenderLLBundleContent.BundleBannerStates displayState = recommenderLLBundleContent.getDisplayState();
            boolean zIsDayOf = recommenderLLBundleContent.isDayOf();
            boolean zAreEqual = Intrinsics.areEqual(this.hasOnboarded, Boolean.TRUE);
            Date itineraryDateOrSelectedDate$recommender_lib_release = this.onboardingViewModel.getItineraryDateOrSelectedDate$recommender_lib_release();
            TextWithAccessibility description = recommenderLLBundleContent.getDescription();
            String text = description != null ? description.getText() : parkName;
            String text2 = recommenderLLBundleContent.getHeaderText().getText();
            RecommenderLLBundleContent.BundleDisplay bundleDisplay = recommenderLLBundleContent.getBundleDisplay();
            String productContentId = bundleDisplay != null ? bundleDisplay.getProductContentId() : parkName;
            RecommenderLLBundleContent.BundleDisplay bundleDisplay2 = recommenderLLBundleContent.getBundleDisplay();
            if (bundleDisplay2 != null) {
                parkName = bundleDisplay2.getParkName();
            }
            arrayList.add(getRecommenderLLBundleBannerUIItemFactory().provide(recommenderLLBundleContent, new RecommenderTrackingContent.BundleBannerTrackingContent(displayState, zIsDayOf, i2, 1, zAreEqual, itineraryDateOrSelectedDate$recommender_lib_release, str, text, "multiple", text2, "N", "Y", parkName, productContentId)).createUIItemBanner());
            i = i2;
        }
        return arrayList;
    }

    public final void moveRecommendedToMustDo(@NotNull String itineraryItemId) {
        List<ItineraryItem> items;
        Object next;
        Intrinsics.checkNotNullParameter(itineraryItemId, RecommenderServiceConstants.ITINERARY_ITEM_ID);
        IItinerary iItinerary = this.currentItinerary;
        String experienceId = null;
        if (iItinerary != null && (items = iItinerary.getItems()) != null) {
            Iterator<T> it = items.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((ItineraryItem) next).getId(), itineraryItemId));
            ItineraryItem itineraryItem = (ItineraryItem) next;
            if (itineraryItem != null) {
                experienceId = itineraryItem.getExperienceId();
            }
        }
        List selectedMustDosIds = this.onboardingViewModel.getSelectedMustDosIds();
        if (selectedMustDosIds == null || experienceId == null || selectedMustDosIds.indexOf(experienceId) >= 0) {
            return;
        }
        selectedMustDosIds.add(experienceId);
        refreshItinerary();
    }

    public final synchronized void notifyAllChanged$recommender_lib_release() {
        submitList(CollectionsKt.toList(this.items));
    }

    public void onAttachedToRecyclerView(@NotNull RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super/*androidx.recyclerview.widget.RecyclerView.h*/.onAttachedToRecyclerView(recyclerView);
        this.recyclerParent = recyclerView;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x010d  */
    public final void orderBundleBanners$recommender_lib_release() {
        MADiffUtilAdapterItem mADiffUtilAdapterItem;
        boolean z;
        List<MADiffUtilAdapterItem> list = this.items;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((MADiffUtilAdapterItem) obj).getViewType() == 1046) {
                arrayList.add(obj);
            }
        }
        List listAsReversed = CollectionsKt.asReversed(arrayList);
        List<MADiffUtilAdapterItem> mutableList = CollectionsKt.toMutableList(this.items);
        List<MADiffUtilAdapterItem> list2 = this.items;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        int i = 0;
        for (Object obj2 : list2) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            arrayList2.add(TuplesKt.to(Integer.valueOf(i), (MADiffUtilAdapterItem) obj2));
            i = i2;
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : arrayList2) {
            if (((MADiffUtilAdapterItem) ((Pair) obj3).getSecond()).getViewType() == 1046) {
                arrayList3.add(obj3);
            }
        }
        int i3 = 0;
        for (Object obj4 : arrayList3) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            int iIntValue = ((Number) ((Pair) obj4).component1()).intValue();
            MADiffUtilAdapterItem mADiffUtilAdapterItem2 = (MADiffUtilAdapterItem) CollectionsKt.getOrNull(listAsReversed, i3);
            if (mADiffUtilAdapterItem2 != null) {
                mutableList.set(iIntValue, mADiffUtilAdapterItem2);
            }
            i3 = i4;
        }
        int size = mutableList.size();
        for (int i5 = 0; i5 < size; i5++) {
            if (i5 < this.items.size() && (mADiffUtilAdapterItem = (MADiffUtilAdapterItem) CollectionsKt.getOrNull(this.items, i5)) != null && mADiffUtilAdapterItem.getViewType() == 1046) {
                RecommenderLLBundleBannerAdapter.ViewType viewType = mADiffUtilAdapterItem instanceof RecommenderLLBundleBannerAdapter.ViewType ? (RecommenderLLBundleBannerAdapter.ViewType) mADiffUtilAdapterItem : null;
                if (viewType != null) {
                    RecommenderLLBundleContent bundleBannerContent = viewType.getLLBundleBannerItem$recommender_lib_release().getBundleBannerContent();
                    RecommenderLLBundleContent.BundleBannerStates displayState = bundleBannerContent != null ? bundleBannerContent.getDisplayState() : null;
                    RecommenderLLBundleContent bundleBannerContent2 = viewType.getLLBundleBannerItem$recommender_lib_release().getBundleBannerContent();
                    if (bundleBannerContent2 != null) {
                        z = bundleBannerContent2.isDayOf();
                    }
                    int iCalculateBundleBannerPositionRelativeToPremierPassBanner = -1;
                    switch (displayState == null ? -1 : WhenMappings.$EnumSwitchMapping$0[displayState.ordinal()]) {
                        case MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX /* 1 */:
                            iCalculateBundleBannerPositionRelativeToPremierPassBanner = z ? calculateBundleBannerPositionRelativeToPremierPassBanner() : calculateBundleBannerPositionRelativeToRecommendations();
                            break;
                        case ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS /* 2 */:
                        case 3:
                        case 4:
                        case ScanAndGoConstantsKt.TOTAL_COLONS_IN_PAYMENT_METHODS_ANALYTICS /* 5 */:
                            iCalculateBundleBannerPositionRelativeToPremierPassBanner = calculateBundleBannerPositionRelativeToPremierPassBanner();
                            break;
                        case 6:
                            if (!z) {
                                iCalculateBundleBannerPositionRelativeToPremierPassBanner = calculateBundleBannerPositionRelativeToRecommendations();
                            }
                            break;
                    }
                    if (iCalculateBundleBannerPositionRelativeToPremierPassBanner >= 0 && iCalculateBundleBannerPositionRelativeToPremierPassBanner < mutableList.size()) {
                        mutableList.add(iCalculateBundleBannerPositionRelativeToPremierPassBanner, mutableList.remove(i5));
                    }
                }
            }
        }
        this.items = mutableList;
    }

    @Nullable
    public final Object removeItineraryItem(@NotNull final String str, @NotNull Continuation<? super Unit> continuation) {
        RecyclerView.g0 g0VarFindViewHolderForAdapterPosition;
        RecyclerView.g0 g0VarFindViewHolderForAdapterPosition2;
        IItinerary iItinerary = this.currentItinerary;
        if (iItinerary != null) {
            List<ItineraryItem> items = iItinerary.getItems();
            ArrayList arrayList = new ArrayList();
            for (Object obj : items) {
                if (!Intrinsics.areEqual(((ItineraryItem) obj).getId(), str)) {
                    arrayList.add(obj);
                }
            }
            iItinerary.setItems(CollectionsKt.toMutableList(arrayList));
        }
        ListIterator<MADiffUtilAdapterItem> listIterator = this.items.listIterator();
        while (listIterator.hasNext()) {
            int iNextIndex = listIterator.nextIndex();
            UIRecommenderItem uIRecommenderItem = (MADiffUtilAdapterItem) listIterator.next();
            if ((uIRecommenderItem instanceof UIRecommenderItem) && Intrinsics.areEqual(uIRecommenderItem.getId(), str)) {
                if (this.items.get(listIterator.previousIndex()).getViewType() != 1030) {
                    listIterator.remove();
                    break;
                }
                listIterator.remove();
                listIterator.previous();
                listIterator.remove();
                break;
            }
            if (uIRecommenderItem instanceof ItineraryRecommendationsContainerAdapter.ItineraryRecommendationsContainerAdapterViewType) {
                ItineraryRecommendationsContainerAdapter.ItineraryRecommendationsContainerAdapterViewType itineraryRecommendationsContainerAdapterViewType = (ItineraryRecommendationsContainerAdapter.ItineraryRecommendationsContainerAdapterViewType) uIRecommenderItem;
                List<UIRecommenderItem> recommendations = itineraryRecommendationsContainerAdapterViewType.getRecommendations();
                final Function1 function1 = new Function1() { // from class: com.disney.wdpro.recommender.ui.itinerary.b
                    public final Object invoke(Object obj2) {
                        return Boolean.valueOf(ItineraryAdapter.removeItineraryItem$lambda$1(str, (UIRecommenderItem) obj2));
                    }
                };
                if (recommendations.removeIf(new Predicate() { // from class: com.disney.wdpro.recommender.ui.itinerary.c
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj2) {
                        return ItineraryAdapter.removeItineraryItem$lambda$2(function1, obj2);
                    }
                })) {
                    List<RecommenderRAContent> list = this.recommendedActivitiesContent;
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : list) {
                        if (Intrinsics.areEqual(((RecommenderRAContent) obj2).getRecommendedActivityType(), str)) {
                            arrayList2.add(obj2);
                        }
                    }
                    this.recommendedActivitiesContent = arrayList2;
                    RecyclerView recyclerView = this.recyclerParent;
                    if (recyclerView != null && (g0VarFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(iNextIndex)) != null) {
                        ItineraryRecommendationsContainerAdapter.ItineraryRecommendationsContainerAdapterViewHolder itineraryRecommendationsContainerAdapterViewHolder = g0VarFindViewHolderForAdapterPosition instanceof ItineraryRecommendationsContainerAdapter.ItineraryRecommendationsContainerAdapterViewHolder ? (ItineraryRecommendationsContainerAdapter.ItineraryRecommendationsContainerAdapterViewHolder) g0VarFindViewHolderForAdapterPosition : null;
                        if (itineraryRecommendationsContainerAdapterViewHolder == null) {
                            this.crashHelper.recordHandledException(new RecommenderUnableToRemoveItemException("The view holder returned by the parent RecyclerView didn't match the expected ItineraryRecommendationsContainerAdapterViewHolder. The ViewHolder class was: " + g0VarFindViewHolderForAdapterPosition.getClass().getName()));
                            break;
                        }
                        itineraryRecommendationsContainerAdapterViewHolder.updateRecommendationsList(itineraryRecommendationsContainerAdapterViewType.getRecommendations());
                        if (itineraryRecommendationsContainerAdapterViewType.getRecommendations().size() != 0) {
                            break;
                        }
                        listIterator.remove();
                        break;
                    }
                    break;
                    break;
                }
            } else {
                if (uIRecommenderItem instanceof RecommenderGeniePlusReminderDayOfAdapter.ViewType) {
                    RecyclerView recyclerView2 = this.recyclerParent;
                    if (recyclerView2 != null && (g0VarFindViewHolderForAdapterPosition2 = recyclerView2.findViewHolderForAdapterPosition(iNextIndex)) != null) {
                        listIterator.remove();
                        break;
                    }
                    break;
                    break;
                }
                if (uIRecommenderItem instanceof RecommenderGeniePlusReminderPreArrivalAdapter.ViewType) {
                    if (this.items.get(listIterator.previousIndex()).getViewType() != 1044) {
                        listIterator.remove();
                        break;
                    }
                    listIterator.remove();
                    listIterator.previous();
                    listIterator.remove();
                    break;
                }
                if (uIRecommenderItem instanceof RecommenderLLBundleBannerAdapter.ViewType) {
                    listIterator.remove();
                    List<RecommenderLLBundleContent> list2 = this.bundleBanners;
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj3 : list2) {
                        if (Intrinsics.areEqual(((RecommenderLLBundleContent) obj3).getDisplayState().name(), str)) {
                            arrayList3.add(obj3);
                        }
                    }
                    this.bundleBanners = arrayList3;
                }
            }
        }
        refreshItinerary();
        this.itineraryFragment.reloadItinerary();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:87:0x0189 A[PHI: r8
  0x0189: PHI (r8v17 java.lang.String) = (r8v9 java.lang.String), (r8v11 java.lang.String), (r8v18 java.lang.String) binds: [B:92:0x0197, B:95:0x019f, B:86:0x0187] A[DONT_GENERATE, DONT_INLINE]] */
    public final void replaceItineraryItem(@NotNull String oldItineraryItemId, @NotNull ItineraryItem newItineraryItem) {
        RecyclerView recyclerView;
        RecyclerView.g0 g0VarFindViewHolderForAdapterPosition;
        String ancestorEntertainmentVenue;
        String str;
        Facility facility;
        Intrinsics.checkNotNullParameter(oldItineraryItemId, RecommenderServiceConstants.OLD_ITINERARY_ITEM_ID);
        Intrinsics.checkNotNullParameter(newItineraryItem, "newItineraryItem");
        IItinerary iItinerary = this.currentItinerary;
        int i = 0;
        if (iItinerary != null) {
            List mutableList = CollectionsKt.toMutableList(iItinerary.getItems());
            List list = mutableList;
            int i2 = 0;
            for (Object obj : list) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                if (Intrinsics.areEqual(((ItineraryItem) obj).getId(), oldItineraryItemId)) {
                    mutableList.set(i2, newItineraryItem);
                }
                i2 = i3;
            }
            iItinerary.setItems(CollectionsKt.toList(list));
        }
        MADiffUtilAdapterItem mADiffUtilAdapterItemTransform$default = ItineraryItemTransformer.transform$default(new ItineraryItemAdapterTransformer(this.context, getRecommenderThemer(), (List) this.onboardingViewModel.linkedGuests$recommender_lib_release().getValue(), this.onboardingViewModel, this.crashHelper, this.entryPoint), newItineraryItem, false, false, null, 14, null);
        if (mADiffUtilAdapterItemTransform$default != null) {
            final Ref.IntRef intRef = new Ref.IntRef();
            intRef.element = -1;
            ItineraryParkHeaderAdapter.ItineraryParkHeaderAdapterViewType itineraryParkHeaderAdapterViewType = null;
            boolean z = false;
            for (Object obj2 : this.items) {
                int i4 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                UIRecommenderItem uIRecommenderItem = (MADiffUtilAdapterItem) obj2;
                if ((uIRecommenderItem instanceof UIRecommenderItem) && Intrinsics.areEqual(uIRecommenderItem.getId(), oldItineraryItemId)) {
                    int i5 = i - 1;
                    if (this.items.get(i5).getViewType() == 1030) {
                        com.disney.wdpro.commons.adapter.g gVar = this.items.size() > 1 ? this.items.get(i - 2) : null;
                        if (gVar != null && (gVar instanceof UIRecommenderItem)) {
                            Facility facility2 = ((UIRecommenderItem) gVar).getFacility();
                            String ancestorThemePark = facility2 != null ? facility2.getAncestorThemePark() : null;
                            Facility facility3 = mADiffUtilAdapterItemTransform$default.getFacility();
                            if (Intrinsics.areEqual(ancestorThemePark, facility3 != null ? facility3.getAncestorThemePark() : null)) {
                                z = true;
                            }
                        }
                        if (!z) {
                            com.disney.wdpro.commons.adapter.g gVar2 = !this.items.isEmpty() ? this.items.get(i5) : null;
                            if (gVar2 != null) {
                                if (gVar2 instanceof ItineraryParkHeaderAdapter.ItineraryParkHeaderAdapterViewType) {
                                    ItineraryParkHeaderAdapter.ItineraryParkHeaderAdapterViewType itineraryParkHeaderAdapterViewType2 = (ItineraryParkHeaderAdapter.ItineraryParkHeaderAdapterViewType) gVar2;
                                    String ancestorName = itineraryParkHeaderAdapterViewType2.getAncestorName();
                                    Facility facility4 = mADiffUtilAdapterItemTransform$default.getFacility();
                                    if (!Intrinsics.areEqual(ancestorName, facility4 != null ? facility4.getAncestorThemePark() : null)) {
                                        Facility facility5 = mADiffUtilAdapterItemTransform$default.getFacility();
                                        itineraryParkHeaderAdapterViewType2.setAncestorName(facility5 != null ? facility5.getAncestorThemePark() : null);
                                    }
                                }
                                String ancestorThemePark2 = (!(gVar2 instanceof UIRecommenderItem) || (facility = ((UIRecommenderItem) gVar2).getFacility()) == null) ? null : facility.getAncestorThemePark();
                                if (ancestorThemePark2 != null) {
                                    Facility facility6 = mADiffUtilAdapterItemTransform$default.getFacility();
                                    if (!Intrinsics.areEqual(ancestorThemePark2, facility6 != null ? facility6.getAncestorThemePark() : null)) {
                                        Facility facility7 = mADiffUtilAdapterItemTransform$default.getFacility();
                                        String ancestorThemeParkId = facility7 != null ? facility7.getAncestorThemeParkId() : null;
                                        Facility facility8 = mADiffUtilAdapterItemTransform$default.getFacility();
                                        if (facility8 == null || (ancestorEntertainmentVenue = facility8.getAncestorThemePark()) == null) {
                                            Facility facility9 = mADiffUtilAdapterItemTransform$default.getFacility();
                                            ancestorEntertainmentVenue = facility9 != null ? facility9.getAncestorEntertainmentVenue() : null;
                                            if (ancestorEntertainmentVenue != null) {
                                                str = ancestorEntertainmentVenue;
                                            } else {
                                                Facility facility10 = mADiffUtilAdapterItemTransform$default.getFacility();
                                                if (facility10 != null) {
                                                    ancestorEntertainmentVenue = facility10.getAncestorResort();
                                                    str = ancestorEntertainmentVenue;
                                                } else {
                                                    str = null;
                                                }
                                            }
                                        } else {
                                            str = ancestorEntertainmentVenue;
                                        }
                                        itineraryParkHeaderAdapterViewType = new ItineraryParkHeaderAdapter.ItineraryParkHeaderAdapterViewType(ancestorThemeParkId, str, 1, this.itineraryFragment.getDestinationCode(), mADiffUtilAdapterItemTransform$default.getFacility(), this.onboardingViewModel.getItineraryDate$recommender_lib_release(), mADiffUtilAdapterItemTransform$default.getAnalyticsContext(), getRecommenderThemer(), this.onboardingViewModel, getAnalyticsUtils());
                                    }
                                }
                            }
                        }
                    }
                    UIRecommenderItem uIRecommenderItem2 = this.items.get(i);
                    UIRecommenderItem uIRecommenderItem3 = uIRecommenderItem2 instanceof UIRecommenderItem ? uIRecommenderItem2 : null;
                    if (uIRecommenderItem3 != null) {
                        uIRecommenderItem3.setCardAccessibilityLabel(mADiffUtilAdapterItemTransform$default.getCardAccessibilityLabel());
                    }
                    this.items.set(i, mADiffUtilAdapterItemTransform$default);
                    intRef.element = i;
                } else if ((uIRecommenderItem instanceof ItineraryRecommendationsContainerAdapter.ItineraryRecommendationsContainerAdapterViewType) && (recyclerView = this.recyclerParent) != null && (g0VarFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i)) != null) {
                    Intrinsics.checkNotNull(g0VarFindViewHolderForAdapterPosition, "null cannot be cast to non-null type com.disney.wdpro.recommender.ui.itinerary.ItineraryRecommendationsContainerAdapter.ItineraryRecommendationsContainerAdapterViewHolder");
                    ((ItineraryRecommendationsContainerAdapter.ItineraryRecommendationsContainerAdapterViewHolder) g0VarFindViewHolderForAdapterPosition).replaceItineraryItem(oldItineraryItemId, mADiffUtilAdapterItemTransform$default);
                }
                i = i4;
            }
            if (intRef.element > -1) {
                ViewUtils.postDelayed(this.recyclerView, 100L, new Function0() { // from class: com.disney.wdpro.recommender.ui.itinerary.a
                    public final Object invoke() {
                        return ItineraryAdapter.replaceItineraryItem$lambda$1$1(this.a, intRef);
                    }
                });
                if (itineraryParkHeaderAdapterViewType != null) {
                    this.items.add(intRef.element - 1, itineraryParkHeaderAdapterViewType);
                }
            }
            if (z) {
                this.items.remove(intRef.element - 1);
            }
            notifyAllChanged$recommender_lib_release();
        }
    }

    public final void sendUserAlertAnalytics$recommender_lib_release() {
        for (UserAlertAnalyticsDataModel userAlertAnalyticsDataModel : this.userAlertAnalytics) {
            getItineraryAnalytics().trackItineraryUserAlert(userAlertAnalyticsDataModel.getParkName(), userAlertAnalyticsDataModel.getItineraryDate(), userAlertAnalyticsDataModel.getAlertTitle(), userAlertAnalyticsDataModel.getAlertMessage(), userAlertAnalyticsDataModel.getUserAlertType());
        }
        this.userAlertAnalytics.clear();
    }

    public final void setAnalyticsUtils(@NotNull AnalyticsUtils analyticsUtils) {
        Intrinsics.checkNotNullParameter(analyticsUtils, "<set-?>");
        this.analyticsUtils = analyticsUtils;
    }

    public final void setAppVersionUtils(@NotNull com.disney.wdpro.commons.utils.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.appVersionUtils = aVar;
    }

    public final void setAppliesForHeaderUseCase(@NotNull RecommenderItineraryAppliesForHeaderUseCase recommenderItineraryAppliesForHeaderUseCase) {
        Intrinsics.checkNotNullParameter(recommenderItineraryAppliesForHeaderUseCase, "<set-?>");
        this.appliesForHeaderUseCase = recommenderItineraryAppliesForHeaderUseCase;
    }

    public final void setAuthenticationManager(@NotNull com.disney.wdpro.httpclient.authentication.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<set-?>");
        this.authenticationManager = fVar;
    }

    public final void setBundleBanners$recommender_lib_release(@NotNull List<RecommenderLLBundleContent> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.bundleBanners = list;
    }

    public final void setCurrentItinerary$recommender_lib_release(@Nullable IItinerary iItinerary) {
        this.currentItinerary = iItinerary;
    }

    public final void setDestinationCode(@NotNull DestinationCode destinationCode) {
        Intrinsics.checkNotNullParameter(destinationCode, "<set-?>");
        this.destinationCode = destinationCode;
    }

    public final void setFacilityManager(@NotNull FacilityManager facilityManager) {
        Intrinsics.checkNotNullParameter(facilityManager, "<set-?>");
        this.facilityManager = facilityManager;
    }

    public final void setFacilityRepository(@NotNull yn.l lVar) {
        Intrinsics.checkNotNullParameter(lVar, "<set-?>");
        this.facilityRepository = lVar;
    }

    public final void setGenieMapDetailsProvider(@NotNull RecommenderMapDetailsProvider recommenderMapDetailsProvider) {
        Intrinsics.checkNotNullParameter(recommenderMapDetailsProvider, "<set-?>");
        this.genieMapDetailsProvider = recommenderMapDetailsProvider;
    }

    public final void setHasOnboarded$recommender_lib_release(@Nullable Boolean bool) {
        this.hasOnboarded = bool;
    }

    public final void setItems(@NotNull List<MADiffUtilAdapterItem> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.items = list;
    }

    public final void setItineraryAnalytics(@NotNull ItineraryAnalytics itineraryAnalytics) {
        Intrinsics.checkNotNullParameter(itineraryAnalytics, "<set-?>");
        this.itineraryAnalytics = itineraryAnalytics;
    }

    public final void setItinerarySummaryPark$recommender_lib_release(@NotNull RecommenderItinerarySummaryPark recommenderItinerarySummaryPark) {
        Intrinsics.checkNotNullParameter(recommenderItinerarySummaryPark, "<set-?>");
        this.itinerarySummaryPark = recommenderItinerarySummaryPark;
    }

    public final void setLinkedGuestUtils(@NotNull LinkedGuestUtils linkedGuestUtils) {
        Intrinsics.checkNotNullParameter(linkedGuestUtils, "<set-?>");
        this.linkedGuestUtils = linkedGuestUtils;
    }

    public final void setOppDataStorageManager(@NotNull OppDataStorageManager oppDataStorageManager) {
        Intrinsics.checkNotNullParameter(oppDataStorageManager, "<set-?>");
        this.oppDataStorageManager = oppDataStorageManager;
    }

    public final void setPremierPassBanners$recommender_lib_release(@NotNull List<RecommenderPremierPassBannerContent> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.premierPassBanners = list;
    }

    public final void setRecommenderDayOfArrivalReminderCardAnalyticsHelper(@NotNull RecommenderDayOfArrivalReminderCardAnalyticsHelper recommenderDayOfArrivalReminderCardAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(recommenderDayOfArrivalReminderCardAnalyticsHelper, "<set-?>");
        this.recommenderDayOfArrivalReminderCardAnalyticsHelper = recommenderDayOfArrivalReminderCardAnalyticsHelper;
    }

    public final void setRecommenderLLBundleBannerAnalyticsHelper(@NotNull RecommenderLLBundleBannerAnalyticsHelper recommenderLLBundleBannerAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(recommenderLLBundleBannerAnalyticsHelper, "<set-?>");
        this.recommenderLLBundleBannerAnalyticsHelper = recommenderLLBundleBannerAnalyticsHelper;
    }

    public final void setRecommenderLLBundleBannerUIItemFactory(@NotNull RecommenderLLBundleBannerUIItemFactoryProvider recommenderLLBundleBannerUIItemFactoryProvider) {
        Intrinsics.checkNotNullParameter(recommenderLLBundleBannerUIItemFactoryProvider, "<set-?>");
        this.recommenderLLBundleBannerUIItemFactory = recommenderLLBundleBannerUIItemFactoryProvider;
    }

    public final void setRecommenderLLPremierBannerUIItemFactory(@NotNull RecommenderPremierBannerUIItemFactoryProvider recommenderPremierBannerUIItemFactoryProvider) {
        Intrinsics.checkNotNullParameter(recommenderPremierBannerUIItemFactoryProvider, "<set-?>");
        this.recommenderLLPremierBannerUIItemFactory = recommenderPremierBannerUIItemFactoryProvider;
    }

    public final void setRecommenderPreArrivalReminderCardAnalyticsHelper(@NotNull RecommenderPreArrivalReminderCardAnalyticsHelper recommenderPreArrivalReminderCardAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(recommenderPreArrivalReminderCardAnalyticsHelper, "<set-?>");
        this.recommenderPreArrivalReminderCardAnalyticsHelper = recommenderPreArrivalReminderCardAnalyticsHelper;
    }

    public final void setRecommenderPremierPassBannerAnalyticsHelper(@NotNull RecommenderPremierPassBannerAnalyticsHelper recommenderPremierPassBannerAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(recommenderPremierPassBannerAnalyticsHelper, "<set-?>");
        this.recommenderPremierPassBannerAnalyticsHelper = recommenderPremierPassBannerAnalyticsHelper;
    }

    public final void setRecommenderRACardAnalyticsHelper(@NotNull RecommenderRACardAnalyticsHelper recommenderRACardAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(recommenderRACardAnalyticsHelper, "<set-?>");
        this.recommenderRACardAnalyticsHelper = recommenderRACardAnalyticsHelper;
    }

    public final void setRecommenderRAUIRecommenderItemFactory(@NotNull RecommenderRAUIItemFactory recommenderRAUIItemFactory) {
        Intrinsics.checkNotNullParameter(recommenderRAUIItemFactory, "<set-?>");
        this.recommenderRAUIRecommenderItemFactory = recommenderRAUIItemFactory;
    }

    public final void setRecommenderThemer(@NotNull RecommenderThemer recommenderThemer) {
        Intrinsics.checkNotNullParameter(recommenderThemer, "<set-?>");
        this.recommenderThemer = recommenderThemer;
    }

    public final void setReminderCardContent$recommender_lib_release(@Nullable RecommenderGpPurchaseReminderSectionContent recommenderGpPurchaseReminderSectionContent) {
        this.reminderCardContent = recommenderGpPurchaseReminderSectionContent;
    }

    public final void setRendererFactory$recommender_lib_release(@NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "<set-?>");
        this.rendererFactory = mAAssetTypeRendererFactory;
    }

    public final void setSelectedParkHeaderId$recommender_lib_release(@Nullable String str) {
        this.selectedParkHeaderId = str;
    }

    public final void setSharedPreferences(@NotNull SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "<set-?>");
        this.sharedPreferences = sharedPreferences;
    }

    public final void setTime(@NotNull com.disney.wdpro.commons.x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<set-?>");
        this.time = xVar;
    }

    public final void setWalkupListDataStorageManager(@NotNull DineWalkUpListDataStorageManager dineWalkUpListDataStorageManager) {
        Intrinsics.checkNotNullParameter(dineWalkUpListDataStorageManager, "<set-?>");
        this.walkupListDataStorageManager = dineWalkUpListDataStorageManager;
    }

    public final void toggleLoadingMessage(@NotNull String itineraryId, boolean notify) {
        Intrinsics.checkNotNullParameter(itineraryId, "itineraryId");
        int i = 0;
        for (Object obj : this.items) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            UIRecommenderItem uIRecommenderItem = (MADiffUtilAdapterItem) obj;
            if (uIRecommenderItem instanceof UIRecommenderItem) {
                UIRecommenderItem uIRecommenderItem2 = uIRecommenderItem;
                if (Intrinsics.areEqual(uIRecommenderItem2.getId(), itineraryId)) {
                    uIRecommenderItem2.setLoadingMessage("");
                }
            }
            i = i2;
        }
        if (notify) {
            notifyAllChanged$recommender_lib_release();
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0097  */
    public final void trackItineraryLoad$recommender_lib_release(@NotNull List<? extends UIRecommenderItem> uiRecommenderItems, @Nullable IItinerary itinerary, @Nullable String userAlerts, @Nullable List<String> locations) {
        String strJoinToString$default;
        Object second;
        int i;
        String str;
        String olciEligibilityStatus;
        ArrayList arrayList;
        ArrayList arrayList2;
        String productListTemplate;
        String str2;
        RecommenderLLBundleContent.BundleBannerStates displayState;
        String forPrice;
        AnalyticBannerData analytics;
        String checkInStatus;
        List<ItineraryItem> items;
        Intrinsics.checkNotNullParameter(uiRecommenderItems, "uiRecommenderItems");
        String str3 = (uiRecommenderItems.isEmpty() || !Intrinsics.areEqual(this.hasOnboarded, Boolean.TRUE)) ? "GEXP:NotOnboarded|" : "GEXP:Onboarded|";
        String strJoinToString$default2 = null;
        if (itinerary == null || (items = itinerary.getItems()) == null) {
            strJoinToString$default = null;
        } else {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : items) {
                if (((ItineraryItem) obj).getItemType() == ItineraryItem.ItemType.RESORT) {
                    arrayList3.add(obj);
                }
            }
            if (arrayList3.isEmpty()) {
                arrayList3 = null;
            }
            if (arrayList3 != null) {
                ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
                Iterator it = arrayList3.iterator();
                while (it.hasNext()) {
                    Resort resort = ((ItineraryItem) it.next()).getResort();
                    arrayList4.add(resort != null ? resort.getReservationId() : null);
                }
                strJoinToString$default = CollectionsKt.joinToString$default(arrayList4, ScanAndGoConstantsKt.COMMA_SEPARATOR_NO_SPACE, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
            } else {
                strJoinToString$default = null;
            }
        }
        List list = (List) this.onboardingViewModel.linkedGuests$recommender_lib_release().getValue();
        String str4 = "";
        if (list != null) {
            List list2 = list;
            ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList5.add(getLinkedGuestUtils().toGuest((ILinkedGuest) it2.next()));
            }
            Pair partyInfo$recommender_lib_release = getAnalyticsUtils().formatPartyInfo$recommender_lib_release(arrayList5);
            int iIntValue = ((Number) partyInfo$recommender_lib_release.getFirst()).intValue();
            second = partyInfo$recommender_lib_release.getSecond();
            i = iIntValue;
        } else {
            second = "";
            i = 0;
        }
        this.fulfillmentValue = itinerary != null ? Intrinsics.areEqual(itinerary.getHasAllMustDos(), Boolean.TRUE) : false ? RecommenderServiceConstants.Header.TRUE_VALUE : RecommenderServiceConstants.Header.FALSE_VALUE;
        if (Intrinsics.areEqual(this.hasOnboarded, Boolean.TRUE)) {
            String str5 = this.fulfillmentValue;
            if (str5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fulfillmentValue");
                str5 = null;
            }
            str = "hasAllMustDos=" + str5;
        } else {
            str = "";
        }
        this.fulfillment = str;
        ArrayList arrayList6 = new ArrayList();
        Iterator<T> it3 = uiRecommenderItems.iterator();
        while (it3.hasNext()) {
            ItineraryItem itineraryItem = ((UIRecommenderItem) it3.next()).getItineraryItem();
            Resort resort2 = itineraryItem != null ? itineraryItem.getResort() : null;
            if (resort2 != null) {
                arrayList6.add(resort2);
            }
        }
        Resort resort3 = (Resort) CollectionsKt.firstOrNull(arrayList6);
        String str6 = "NULL";
        if (resort3 == null || (olciEligibilityStatus = resort3.getOlciEligibilityStatus()) == null) {
            olciEligibilityStatus = "NULL";
        }
        Resort resort4 = (Resort) CollectionsKt.firstOrNull(arrayList6);
        if (resort4 != null && (checkInStatus = resort4.getCheckInStatus()) != null) {
            str6 = checkInStatus;
        }
        String str7 = "OLCI=" + olciEligibilityStatus + ",checkInStatus=" + str6;
        Boolean bool = (Boolean) this.onboardingViewModel.heightToggle$recommender_lib_release().getValue();
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        Boolean bool2 = (Boolean) this.onboardingViewModel.accessibilityToggle$recommender_lib_release().getValue();
        List listListOf = CollectionsKt.listOf(new String[]{"heightConsiderationsSelected=" + zBooleanValue, "showAccessibilitySelected=" + (bool2 != null ? bool2.booleanValue() : false)});
        List list3 = (List) this.onboardingViewModel.interestsSelected$recommender_lib_release().getValue();
        if (list3 != null) {
            List list4 = list3;
            ArrayList arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
            Iterator it4 = list4.iterator();
            while (it4.hasNext()) {
                String[] optionIds = ((SelectedInterestOption) it4.next()).getOptionIds();
                arrayList7.add(ListExtensionsKt.joinWithCommas(optionIds != null ? ArraysKt.toList(optionIds) : null));
            }
            arrayList = arrayList7;
        } else {
            arrayList = null;
        }
        List selectedMustDosIds = this.onboardingViewModel.getSelectedMustDosIds();
        if (selectedMustDosIds != null) {
            List list5 = selectedMustDosIds;
            ArrayList arrayList8 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list5, 10));
            Iterator it5 = list5.iterator();
            while (it5.hasNext()) {
                arrayList8.add((String) CollectionsKt.first(StringsKt.split$default((String) it5.next(), new char[]{';'}, false, 0, 6, (Object) null)));
            }
            arrayList2 = arrayList8;
        } else {
            arrayList2 = null;
        }
        Integer eecDaysUntilBookingEligible = this.onboardingViewModel.getEecDaysUntilBookingEligible();
        int iIntValue2 = eecDaysUntilBookingEligible != null ? eecDaysUntilBookingEligible.intValue() : 0;
        Integer dineDaysUntilBookingEligible = this.onboardingViewModel.getDineDaysUntilBookingEligible();
        String str8 = "eecDaysRemaining:" + iIntValue2 + ", dineDaysRemaining:" + (dineDaysUntilBookingEligible != null ? dineDaysUntilBookingEligible.intValue() : 0);
        RecommenderThemer recommenderThemer = getRecommenderThemer();
        ItineraryBannerData geniePlusBannerStateData = getRecommenderThemer().getGeniePlusBannerStateData((String) this.onboardingViewModel.geniePlusBannerState$recommender_lib_release().getValue());
        if (geniePlusBannerStateData == null || (analytics = geniePlusBannerStateData.getAnalytics()) == null || (productListTemplate = analytics.getProductListTemplate()) == null) {
            productListTemplate = "";
        }
        Float f = (Float) this.onboardingViewModel.geniePlusPrice$recommender_lib_release().getValue();
        if (f != null && (forPrice = RecommenderItineraryUtilsKt.formatForPrice(f.floatValue())) != null) {
            str4 = forPrice;
        }
        String str9 = recommenderThemer.getThemedString(productListTemplate, MapsKt.mapOf(TuplesKt.to("price", str4))) + getReminderProducts(this.items);
        String strValueOf = String.valueOf(getTime().i().get(11));
        RecommenderPremierPassBannerContent recommenderPremierPassBannerContent = (RecommenderPremierPassBannerContent) CollectionsKt.firstOrNull(this.premierPassBanners);
        String status = recommenderPremierPassBannerContent != null ? recommenderPremierPassBannerContent.getStatus() : null;
        RecommenderLLBundleContent recommenderLLBundleContent = (RecommenderLLBundleContent) CollectionsKt.firstOrNull(this.bundleBanners);
        String strName = (recommenderLLBundleContent == null || (displayState = recommenderLLBundleContent.getDisplayState()) == null) ? null : displayState.name();
        ItineraryAnalytics itineraryAnalytics = getItineraryAnalytics();
        String simpleName = ItineraryFragment.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        Long l = (Long) this.onboardingViewModel.selectedDate$recommender_lib_release().getValue();
        String str10 = (String) second;
        String itineraryAnalyticsEntitlements$recommender_lib_release = this.onboardingViewModel.getItineraryAnalyticsEntitlements$recommender_lib_release();
        String str11 = this.fulfillment;
        if (str11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fulfillment");
            str2 = null;
        } else {
            str2 = str11;
        }
        if (locations != null) {
            strJoinToString$default2 = CollectionsKt.joinToString$default(locations, ScanAndGoConstantsKt.COMMA_SEPARATOR_NO_SPACE, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        }
        itineraryAnalytics.trackItineraryLoad(simpleName, l, i, str10, str3, uiRecommenderItems, strJoinToString$default, itineraryAnalyticsEntitlements$recommender_lib_release, strJoinToString$default2, userAlerts, str2, generateSListItems$default(this, this.items, null, null, null, 14, null), itinerary != null ? itinerary.getId() : null, listListOf, str8, str7, arrayList, arrayList2, str9, (Boolean) this.onboardingViewModel.hasGeniePlus$recommender_lib_release().getValue(), strValueOf, status, strName);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Nullable
    public final Object transformItineraryToItems$recommender_lib_release(@NotNull Continuation<? super List<? extends UIRecommenderItem>> continuation) {
        ItineraryAdapter$transformItineraryToItems$1 itineraryAdapter$transformItineraryToItems$1;
        List list;
        if (continuation instanceof ItineraryAdapter$transformItineraryToItems$1) {
            itineraryAdapter$transformItineraryToItems$1 = (ItineraryAdapter$transformItineraryToItems$1) continuation;
            int i = itineraryAdapter$transformItineraryToItems$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                itineraryAdapter$transformItineraryToItems$1.label = i - Integer.MIN_VALUE;
            } else {
                itineraryAdapter$transformItineraryToItems$1 = new ItineraryAdapter$transformItineraryToItems$1(this, continuation);
            }
        } else {
            itineraryAdapter$transformItineraryToItems$1 = new ItineraryAdapter$transformItineraryToItems$1(this, continuation);
        }
        Object recommendedActivities$recommender_lib_release = itineraryAdapter$transformItineraryToItems$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = itineraryAdapter$transformItineraryToItems$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(recommendedActivities$recommender_lib_release);
            List list2 = (List) this.onboardingViewModel.linkedGuests$recommender_lib_release().getValue();
            RecommenderItinerary recommenderItinerary = this.currentItinerary;
            RecommenderItinerary recommenderItinerary2 = recommenderItinerary instanceof RecommenderItinerary ? recommenderItinerary : null;
            if (recommenderItinerary2 == null) {
                return CollectionsKt.emptyList();
            }
            if (!this.onboardingViewModel.isItineraryDayOf$recommender_lib_release()) {
                List selectedMustDosIds = this.onboardingViewModel.getSelectedMustDosIds();
                List<String> mutableList = selectedMustDosIds != null ? CollectionsKt.toMutableList(selectedMustDosIds) : null;
                for (ItineraryItem itineraryItem : recommenderItinerary2.getItems()) {
                    if (mutableList != null) {
                        String experienceId = itineraryItem.getExperienceId();
                        if (experienceId == null) {
                            experienceId = "";
                        }
                        if (mutableList.contains(experienceId)) {
                            TypeIntrinsics.asMutableCollection(mutableList).remove(itineraryItem.getExperienceId());
                        }
                    }
                }
                List mutableList2 = CollectionsKt.toMutableList(recommenderItinerary2.getItems());
                if (mutableList != null) {
                    int i3 = 0;
                    for (String str : mutableList) {
                        ItineraryItem.ItemType itemTypeTransformItineraryToItems$lambda$1$checkFacets = ItineraryItem.ItemType.STANDBY;
                        if (StringsKt.contains(str, "merchandisefacility", true)) {
                            itemTypeTransformItineraryToItems$lambda$1$checkFacets = ItineraryItem.ItemType.EEC;
                        } else if (StringsKt.contains(str, "restaurant", true)) {
                            itemTypeTransformItineraryToItems$lambda$1$checkFacets = transformItineraryToItems$lambda$1$checkFacets(this, str);
                        }
                        mutableList2.add(new ItineraryItem("mds-" + i3, false, null, str, null, null, itemTypeTransformItineraryToItems$lambda$1$checkFacets, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, Boxing.boxBoolean(false), null, null, null, null, null, null, null, null, -76, 2043, null));
                        i3 += -1;
                    }
                }
                recommenderItinerary2.setItems(CollectionsKt.toList(mutableList2));
            }
            ItineraryItemAdapterTransformer itineraryItemAdapterTransformer = new ItineraryItemAdapterTransformer(this.context, getRecommenderThemer(), list2, this.onboardingViewModel, this.crashHelper, this.entryPoint);
            List items = recommenderItinerary2.getItems();
            ArrayList arrayList = new ArrayList();
            for (Object obj : items) {
                ItineraryItem itineraryItem2 = (ItineraryItem) obj;
                if (itineraryItem2.isExistingPlanItem() && RecommenderItineraryUtils.Companion.determineVQTypeEnum(itineraryItem2) != VQTypeEnum.Expired) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ItineraryQueuePosition vqPosition = ((ItineraryItem) it.next()).getVqPosition();
                String queueId = vqPosition != null ? vqPosition.getQueueId() : null;
                if (queueId != null) {
                    arrayList2.add(queueId);
                }
            }
            itineraryItemAdapterTransformer.setVqExistingQueueIds(arrayList2);
            List items2 = recommenderItinerary2.getItems();
            ArrayList arrayList3 = new ArrayList();
            Iterator it2 = items2.iterator();
            while (it2.hasNext()) {
                UIRecommenderItem uIRecommenderItemTransform$default = ItineraryItemTransformer.transform$default(itineraryItemAdapterTransformer, (ItineraryItem) it2.next(), false, false, null, 14, null);
                if (uIRecommenderItemTransform$default != null) {
                    arrayList3.add(uIRecommenderItemTransform$default);
                }
            }
            List mutableList3 = CollectionsKt.toMutableList(arrayList3);
            itineraryAdapter$transformItineraryToItems$1.L$0 = SpillingKt.nullOutSpilledVariable(list2);
            itineraryAdapter$transformItineraryToItems$1.L$1 = SpillingKt.nullOutSpilledVariable(recommenderItinerary2);
            itineraryAdapter$transformItineraryToItems$1.L$2 = SpillingKt.nullOutSpilledVariable(itineraryItemAdapterTransformer);
            itineraryAdapter$transformItineraryToItems$1.L$3 = mutableList3;
            itineraryAdapter$transformItineraryToItems$1.label = 1;
            recommendedActivities$recommender_lib_release = getRecommendedActivities$recommender_lib_release(itineraryAdapter$transformItineraryToItems$1);
            if (recommendedActivities$recommender_lib_release == coroutine_suspended) {
                return coroutine_suspended;
            }
            list = mutableList3;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            List list3 = (List) itineraryAdapter$transformItineraryToItems$1.L$3;
            ResultKt.throwOnFailure(recommendedActivities$recommender_lib_release);
            list = list3;
        }
        list.addAll((List) recommendedActivities$recommender_lib_release);
        list.addAll(mapBundleBanners$recommender_lib_release());
        List listConvertUIRecommenderItemsToMapPins = RecommenderItineraryUtils.Companion.convertUIRecommenderItemsToMapPins(list, getRecommenderThemer(), this.onboardingViewModel.isPreArrival$recommender_lib_release(), getDestinationCode() == DestinationCode.WDW, getTime());
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEEE, MMMM dd", Locale.getDefault());
        simpleDateFormat.setTimeZone(getTime().F());
        Date itineraryDateOrSelectedDate$recommender_lib_release = this.onboardingViewModel.getItineraryDateOrSelectedDate$recommender_lib_release();
        String string = getRecommenderThemer().getString(MerlinStringType.ItineraryMapTitle);
        String str2 = simpleDateFormat.format(itineraryDateOrSelectedDate$recommender_lib_release);
        RecommenderMapDetailsProviderImpl genieMapDetailsProvider = getGenieMapDetailsProvider();
        Intrinsics.checkNotNull(genieMapDetailsProvider, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.di.RecommenderMapDetailsProviderImpl");
        Text text = new Text(string, string, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 60, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNull(str2);
        genieMapDetailsProvider.updateMapContract(new co.i(listConvertUIRecommenderItemsToMapPins, (co.j) null, new co.h(new co.f(text, new Text(str2, str2, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 60, (DefaultConstructorMarker) null), (ImageDefinition) null, 4, (DefaultConstructorMarker) null), Boxing.boxBoolean(true), false, (Map) null, (com.disney.wdpro.commons.utils.q) null, 24, (DefaultConstructorMarker) null), (co.a) null, 10, (DefaultConstructorMarker) null));
        return CollectionsKt.toList(list);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x008d  */
    public final void updateUIRecommenderWaitTimes() {
        String string;
        ListIterator<MADiffUtilAdapterItem> listIterator = this.items.listIterator();
        while (listIterator.hasNext()) {
            int iNextIndex = listIterator.nextIndex();
            MADiffUtilAdapterItem next = listIterator.next();
            ItineraryRecommendationsContainerAdapter.ItineraryRecommendationsContainerAdapterViewType itineraryRecommendationsContainerAdapterViewType = next instanceof ItineraryRecommendationsContainerAdapter.ItineraryRecommendationsContainerAdapterViewType ? (ItineraryRecommendationsContainerAdapter.ItineraryRecommendationsContainerAdapterViewType) next : null;
            if (itineraryRecommendationsContainerAdapterViewType != null) {
                int i = 0;
                for (Object obj : itineraryRecommendationsContainerAdapterViewType.getRecommendations()) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    UIRecommenderItem uIRecommenderItem = (UIRecommenderItem) obj;
                    ItineraryItem itineraryItem = uIRecommenderItem.getItineraryItem();
                    if ((itineraryItem != null ? itineraryItem.getItemType() : null) == ItineraryItem.ItemType.STANDBY && (StringsKt.equals$default(uIRecommenderItem.getRecommendedArrivalHeader(), getRecommenderThemer().getString(MerlinStringType.StandbyPlanTimeAndCurrentWaitHeader), false, 2, (Object) null) || shouldShowCurrentTime(uIRecommenderItem.getItineraryItem(), this.onboardingViewModel))) {
                        String experienceId = uIRecommenderItem.getItineraryItem().getExperienceId();
                        if (experienceId == null) {
                            string = this.context.getString(R.string.wait_time_not_available);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        } else {
                            WaitTimeInfo facilityStatus = getFacilityManager().getFacilityStatus(experienceId);
                            string = facilityStatus != null ? facilityStatus.getDisplayableWaitTime() : null;
                            if (string == null) {
                                string = this.context.getString(R.string.wait_time_not_available);
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            }
                        }
                        String string2 = getRecommenderThemer().getString(MerlinStringType.ItineraryForecastedWaitTimeDescription, MapsKt.mapOf(TuplesKt.to("waittime", string)));
                        if (string.length() > 0) {
                            String str = uIRecommenderItem.getStartTime() + " | " + string2;
                            if (!Intrinsics.areEqual(str, uIRecommenderItem.getRecommendedArrivalTime())) {
                                uIRecommenderItem.setRecommendedArrivalTime(str);
                                ItineraryRecommendationsContainerAdapter.ItineraryRecommendationsContainerAdapterViewHolder itineraryRecommendationsContainerAdapterViewHolder = getItineraryRecommendationsContainerAdapterViewHolder(iNextIndex);
                                if (itineraryRecommendationsContainerAdapterViewHolder != null) {
                                    itineraryRecommendationsContainerAdapterViewHolder.notifyRecommendationChanged(i);
                                }
                            }
                        }
                    }
                    i = i2;
                }
            }
        }
    }
}
