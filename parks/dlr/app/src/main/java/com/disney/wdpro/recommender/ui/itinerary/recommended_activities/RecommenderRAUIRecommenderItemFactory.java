package com.disney.wdpro.recommender.ui.itinerary.recommended_activities;

import android.annotation.SuppressLint;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsEventString;
import com.disney.wdpro.recommender.core.analytics.itinerary.RecommenderRACardAnalyticsHelper;
import com.disney.wdpro.recommender.core.model.UIRecommenderItem;
import com.disney.wdpro.recommender.core.utils.DateTimeUtils;
import com.disney.wdpro.recommender.core.utils.StringUtils;
import com.disney.wdpro.recommender.services.RecommenderServiceConstants;
import com.disney.wdpro.recommender.services.model.ItineraryItem;
import com.disney.wdpro.recommender.ui.common.RecommenderAdapterViewTypes;
import com.disney.wdpro.recommender.ui.itinerary.RecommenderTrackingContent;
import com.disney.wdpro.recommender.ui.itinerary.model.RecommenderRAContent;
import com.disney.wdpro.recommender.ui.itinerary.usecase.GetEnabledRecommendedActivityCardsUseCase;
import com.disney.wdpro.recommender.ui.utils.SubMenuType;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.common.analytics.MMCPriceCheckBaseAnalytics;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.support.dashboard.Action;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e*\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0082@¢\u0006\u0004\b\u0010\u0010\u0011J.\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0014\u001a\u00020\u0013H\u0097@¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001aR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001bR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/recommended_activities/RecommenderRAUIRecommenderItemFactory;", "Lcom/disney/wdpro/recommender/ui/itinerary/recommended_activities/RecommenderRAUIItemFactory;", "Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;", "dateTimeUtils", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/recommender/ui/itinerary/usecase/GetEnabledRecommendedActivityCardsUseCase;", "enabledRACardsUseCase", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderRACardAnalyticsHelper;", "recommenderRACardAnalyticsHelper", "<init>", "(Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/recommender/ui/itinerary/usecase/GetEnabledRecommendedActivityCardsUseCase;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderRACardAnalyticsHelper;)V", "", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderRAContent;", "withEnabledRAActivitiesFiltered", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recommendedActivitiesContent", "Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent$RACardTrackingContent;", "rACardTrackingContent", "Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;", "getRecommendedActivities", "(Ljava/util/List;Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent$RACardTrackingContent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/recommender/ui/itinerary/usecase/GetEnabledRecommendedActivityCardsUseCase;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderRACardAnalyticsHelper;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommenderRAUIRecommenderItemFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderRAUIRecommenderItemFactory.kt\ncom/disney/wdpro/recommender/ui/itinerary/recommended_activities/RecommenderRAUIRecommenderItemFactory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,116:1\n1573#2:117\n1604#2,3:118\n1607#2:122\n774#2:123\n865#2,2:124\n1#3:121\n*S KotlinDebug\n*F\n+ 1 RecommenderRAUIRecommenderItemFactory.kt\ncom/disney/wdpro/recommender/ui/itinerary/recommended_activities/RecommenderRAUIRecommenderItemFactory\n*L\n49#1:117\n49#1:118,3\n49#1:122\n109#1:123\n109#1:124,2\n*E\n"})
public final class RecommenderRAUIRecommenderItemFactory implements RecommenderRAUIItemFactory {
    public static final int $stable = 8;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final DateTimeUtils dateTimeUtils;

    @NotNull
    private final GetEnabledRecommendedActivityCardsUseCase enabledRACardsUseCase;

    @NotNull
    private final RecommenderRACardAnalyticsHelper recommenderRACardAnalyticsHelper;

    @NotNull
    private final x time;

    /* JADX INFO: renamed from: com.disney.wdpro.recommender.ui.itinerary.recommended_activities.RecommenderRAUIRecommenderItemFactory$getRecommendedActivities$1, reason: invalid class name */
    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.recommender.ui.itinerary.recommended_activities.RecommenderRAUIRecommenderItemFactory", f = "RecommenderRAUIRecommenderItemFactory.kt", i = {0, 0, 0}, l = {49}, m = "getRecommendedActivities", n = {"recommendedActivitiesContent", "rACardTrackingContent", "rAOrderIndex"}, s = {"L$0", "L$1", "L$2"}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RecommenderRAUIRecommenderItemFactory.this.getRecommendedActivities(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.recommender.ui.itinerary.recommended_activities.RecommenderRAUIRecommenderItemFactory$withEnabledRAActivitiesFiltered$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.recommender.ui.itinerary.recommended_activities.RecommenderRAUIRecommenderItemFactory", f = "RecommenderRAUIRecommenderItemFactory.kt", i = {0}, l = {108}, m = "withEnabledRAActivitiesFiltered", n = {"$this$withEnabledRAActivitiesFiltered"}, s = {"L$0"}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class C00241 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C00241(Continuation<? super C00241> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RecommenderRAUIRecommenderItemFactory.this.withEnabledRAActivitiesFiltered(null, this);
        }
    }

    @Inject
    public RecommenderRAUIRecommenderItemFactory(@NotNull DateTimeUtils dateTimeUtils, @NotNull x xVar, @NotNull GetEnabledRecommendedActivityCardsUseCase getEnabledRecommendedActivityCardsUseCase, @NotNull o oVar, @NotNull RecommenderRACardAnalyticsHelper recommenderRACardAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(dateTimeUtils, "dateTimeUtils");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(getEnabledRecommendedActivityCardsUseCase, "enabledRACardsUseCase");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(recommenderRACardAnalyticsHelper, "recommenderRACardAnalyticsHelper");
        this.dateTimeUtils = dateTimeUtils;
        this.time = xVar;
        this.enabledRACardsUseCase = getEnabledRecommendedActivityCardsUseCase;
        this.crashHelper = oVar;
        this.recommenderRACardAnalyticsHelper = recommenderRACardAnalyticsHelper;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object withEnabledRAActivitiesFiltered(List<RecommenderRAContent> list, Continuation<? super List<RecommenderRAContent>> continuation) {
        C00241 c00241;
        if (continuation instanceof C00241) {
            c00241 = (C00241) continuation;
            int i = c00241.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00241.label = i - Integer.MIN_VALUE;
            } else {
                c00241 = new C00241(continuation);
            }
        } else {
            c00241 = new C00241(continuation);
        }
        Object objInvoke = c00241.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00241.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objInvoke);
            GetEnabledRecommendedActivityCardsUseCase getEnabledRecommendedActivityCardsUseCase = this.enabledRACardsUseCase;
            c00241.L$0 = list;
            c00241.label = 1;
            objInvoke = getEnabledRecommendedActivityCardsUseCase.invoke(c00241);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = (List) c00241.L$0;
            ResultKt.throwOnFailure(objInvoke);
        }
        List list2 = (List) objInvoke;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (list2.contains(((RecommenderRAContent) obj).getRecommendedActivityType())) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.disney.wdpro.recommender.ui.itinerary.recommended_activities.RecommenderRAUIItemFactory
    @SuppressLint({"VisibleForTests"})
    @Nullable
    public Object getRecommendedActivities(@NotNull List<RecommenderRAContent> list, @NotNull RecommenderTrackingContent.RACardTrackingContent rACardTrackingContent, @NotNull Continuation<? super List<? extends UIRecommenderItem>> continuation) {
        AnonymousClass1 anonymousClass1;
        RecommenderTrackingContent.RACardTrackingContent rACardTrackingContent2;
        Ref.IntRef intRef;
        int i;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i2 = anonymousClass1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i2 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = anonymousClass1.label;
        int i4 = 1;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.IntRef intRef2 = new Ref.IntRef();
            intRef2.element = rACardTrackingContent.getOrderIndex();
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(list);
            rACardTrackingContent2 = rACardTrackingContent;
            anonymousClass1.L$1 = rACardTrackingContent2;
            anonymousClass1.L$2 = intRef2;
            anonymousClass1.label = 1;
            Object objWithEnabledRAActivitiesFiltered = withEnabledRAActivitiesFiltered(list, anonymousClass1);
            if (objWithEnabledRAActivitiesFiltered == coroutine_suspended) {
                return coroutine_suspended;
            }
            intRef = intRef2;
            obj = objWithEnabledRAActivitiesFiltered;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            intRef = (Ref.IntRef) anonymousClass1.L$2;
            rACardTrackingContent2 = (RecommenderTrackingContent.RACardTrackingContent) anonymousClass1.L$1;
            ResultKt.throwOnFailure(obj);
        }
        RecommenderTrackingContent.RACardTrackingContent rACardTrackingContent3 = rACardTrackingContent2;
        Iterable iterable = (Iterable) obj;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
        Iterator it = iterable.iterator();
        boolean z = false;
        int i5 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i6 = i5 + 1;
            if (i5 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            RecommenderRAContent recommenderRAContent = (RecommenderRAContent) next;
            intRef.element += i4;
            RecommenderRAContent.ParkContent parkContent = recommenderRAContent.getParkContent();
            String parkId = parkContent.getParkId();
            String deepLink = recommenderRAContent.getDeepLink();
            if (!StringsKt.contains$default(recommenderRAContent.getDeepLink(), RecommenderServiceConstants.PARK_ID, z, 2, (Object) null) || parkId == null) {
                i = 2;
            } else {
                i = 2;
                deepLink = StringUtils.getThemedString$default(deepLink, MapsKt.mapOf(TuplesKt.to(RecommenderServiceConstants.PARK_ID, parkId)), this.crashHelper, (String) null, (String) null, 12, (Object) null);
            }
            Date itineraryDateOrSelectedDate = recommenderRAContent.getItineraryDateOrSelectedDate();
            if (StringsKt.contains$default(deepLink, RecommenderServiceConstants.DATE, z, i, (Object) null)) {
                DateTimeUtils dateTimeUtils = this.dateTimeUtils;
                long time = itineraryDateOrSelectedDate.getTime();
                TimeZone timeZoneF = this.time.F();
                Intrinsics.checkNotNullExpressionValue(timeZoneF, "getTimeZone(...)");
                deepLink = StringUtils.getThemedString$default(deepLink, MapsKt.mapOf(TuplesKt.to(RecommenderServiceConstants.DATE, dateTimeUtils.formatServerDate(time, RecommenderServiceConstants.ITINERARY_DATE_FORMAT, timeZoneF))), this.crashHelper, (String) null, (String) null, 12, (Object) null);
            }
            Action.DeepLink deepLink2 = new Action.DeepLink(deepLink + StringUtils.getThemedString$default("&isParkHopEligible=[isParkHopEligible]", MapsKt.mapOf(TuplesKt.to("isParkHopEligible", Boxing.boxBoolean(recommenderRAContent.isParkHopEligible()))), this.crashHelper, (String) null, (String) null, 12, (Object) null), (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null);
            String selectedParkName = parkContent.getSelectedParkName();
            Date itineraryDateOrSelectedDate2 = recommenderRAContent.getItineraryDateOrSelectedDate();
            int i7 = intRef.element;
            boolean zIsOnboarded = recommenderRAContent.isOnboarded();
            Ref.IntRef intRef3 = intRef;
            int i8 = i5;
            Iterator it2 = it;
            ArrayList arrayList2 = arrayList;
            RecommenderTrackingContent.RACardTrackingContent rACardTrackingContentCopy$default = RecommenderTrackingContent.RACardTrackingContent.copy$default(rACardTrackingContent3, selectedParkName, itineraryDateOrSelectedDate2, i7, 0, recommenderRAContent.getRaBullets(), Boxing.boxBoolean(zIsOnboarded), recommenderRAContent.getVqTypeEnum(), null, recommenderRAContent.getRecommendedActivityType(), null, 648, null);
            UIRecommenderItem.Builder builder = new UIRecommenderItem.Builder();
            ItineraryItem.ItemType itemType = ItineraryItem.ItemType.RECOMMENDED_ACTIVITIES;
            String lowerCase = itemType.getValue().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            UIRecommenderItem.Builder builderEllipsesMenuButtonAccessibilityLabel = builder.id(lowerCase + ScanAndGoConstantsKt.DASH_SEPARATOR + i8).itemType(itemType.getValue()).isExistingPlanItem(false).recommendedActivityType(recommenderRAContent.getRecommendedActivityType()).recommenderRAActivityContent(recommenderRAContent).isRecommendedActivityItem(true).showRecommendationBackground(true).startDate(itineraryDateOrSelectedDate).endDate(itineraryDateOrSelectedDate).viewType(RecommenderAdapterViewTypes.RECOMMENDED_ACTIVITY_CARD_VIEW_TYPE).analyticsContext(MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(MMCPriceCheckBaseAnalytics.ANALYTICS_KEY_PRODUCTS, this.recommenderRACardAnalyticsHelper.getProductString((MAAnalyticsEventString) null))})).submenuTypes(CollectionsKt.listOf(SubMenuType.REMOVE)).name(recommenderRAContent.getHeaderContent().getHeaderText()).primaryCTA(recommenderRAContent.getCtaTitle(), deepLink2).setRAAction(recommenderRAContent.getOnRACardTapped()).setCardTrackingContent(rACardTrackingContentCopy$default).setAnalyticsTracker(recommenderRAContent.getAnalyticsTrackAction()).ellipsesMenuButtonAccessibilityLabel(recommenderRAContent.getEllipsesMenuButtonAccessibilityLabel());
            if (parkId != null) {
                builderEllipsesMenuButtonAccessibilityLabel.recommendedActivityParkId(parkId);
            }
            arrayList2.add(builderEllipsesMenuButtonAccessibilityLabel.build());
            it = it2;
            arrayList = arrayList2;
            z = false;
            i4 = 1;
            i5 = i6;
            intRef = intRef3;
        }
        ArrayList arrayList3 = arrayList;
        if (arrayList3.isEmpty()) {
            return null;
        }
        return arrayList3;
    }
}
