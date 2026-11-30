package com.disney.wdpro.recommender.ui.itinerary.factory;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.core.result.ResultKt;
import com.disney.wdpro.recommender.cms.database.dto.model.ItineraryParkHeaderData;
import com.disney.wdpro.recommender.cms.recommended_activities.RecommenderRAActivityContent;
import com.disney.wdpro.recommender.core.analytics.itinerary.RecommenderAnalyticsCardClickTypeInfo;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.core.utils.VQTypeEnum;
import com.disney.wdpro.recommender.services.RecommenderServiceConstants;
import com.disney.wdpro.recommender.ui.itinerary.RecommenderEllipsisButtonAccessibilityProvider;
import com.disney.wdpro.recommender.ui.itinerary.RecommenderTrackingContent;
import com.disney.wdpro.recommender.ui.itinerary.model.RecommenderRAContent;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.support.dashboard.Action;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u008d\u0001\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00132\u001a\u0010\u001a\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00150\u00172\u0014\u0010\u001b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\u00150\u0013¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010 ¨\u0006!"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/factory/RecommenderTempRecommendedActivitiesStateFactory;", "", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "recommenderThemer", "<init>", "(Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;)V", "", "Lcom/disney/wdpro/recommender/cms/recommended_activities/RecommenderRAActivityContent;", "rACards", "", RecommenderServiceConstants.PARK_ID, "Lcom/disney/wdpro/recommender/core/utils/VQTypeEnum;", "vQTypeEnum", "", "hasOnboarded", "Ljava/util/Date;", "itineraryDateOrSelectedDate", "Lkotlin/Function1;", "Lcom/disney/wdpro/support/dashboard/Action$DeepLink;", "", "onRACardTapped", "Lkotlin/Function2;", "Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent;", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderAnalyticsCardClickTypeInfo;", "analyticsTrackAction", "onRACardRemoved", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderRAContent;", "transformRACards", "(Ljava/util/List;Ljava/lang/String;Lcom/disney/wdpro/recommender/core/utils/VQTypeEnum;ZLjava/util/Date;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommenderTempRecommendedActivitiesStateFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderTempRecommendedActivitiesStateFactory.kt\ncom/disney/wdpro/recommender/ui/itinerary/factory/RecommenderTempRecommendedActivitiesStateFactory\n+ 2 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,64:1\n27#2,2:65\n29#2,3:71\n1563#3:67\n1634#3,3:68\n*S KotlinDebug\n*F\n+ 1 RecommenderTempRecommendedActivitiesStateFactory.kt\ncom/disney/wdpro/recommender/ui/itinerary/factory/RecommenderTempRecommendedActivitiesStateFactory\n*L\n34#1:65,2\n34#1:71,3\n35#1:67\n35#1:68,3\n*E\n"})
public final class RecommenderTempRecommendedActivitiesStateFactory {
    public static final int $stable = 8;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final RecommenderThemer recommenderThemer;

    @Inject
    public RecommenderTempRecommendedActivitiesStateFactory(@NotNull o oVar, @NotNull RecommenderThemer recommenderThemer) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(recommenderThemer, "recommenderThemer");
        this.crashHelper = oVar;
        this.recommenderThemer = recommenderThemer;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0062  */
    @Nullable
    public final List<RecommenderRAContent> transformRACards(@NotNull List<RecommenderRAActivityContent> rACards, @Nullable String parkId, @Nullable VQTypeEnum vQTypeEnum, boolean hasOnboarded, @NotNull Date itineraryDateOrSelectedDate, @NotNull Function1<? super Action.DeepLink, Unit> onRACardTapped, @NotNull Function2<? super RecommenderTrackingContent, ? super RecommenderAnalyticsCardClickTypeInfo, Unit> analyticsTrackAction, @NotNull Function1<? super String, Unit> onRACardRemoved) {
        Result.Success failure;
        String parkName;
        RecommenderTempRecommendedActivitiesStateFactory recommenderTempRecommendedActivitiesStateFactory = this;
        Intrinsics.checkNotNullParameter(rACards, "rACards");
        Date date = itineraryDateOrSelectedDate;
        Intrinsics.checkNotNullParameter(date, "itineraryDateOrSelectedDate");
        Intrinsics.checkNotNullParameter(onRACardTapped, "onRACardTapped");
        Intrinsics.checkNotNullParameter(analyticsTrackAction, "analyticsTrackAction");
        Intrinsics.checkNotNullParameter(onRACardRemoved, "onRACardRemoved");
        o oVar = recommenderTempRecommendedActivitiesStateFactory.crashHelper;
        try {
            List<RecommenderRAActivityContent> list = rACards;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (RecommenderRAActivityContent recommenderRAActivityContent : list) {
                if (parkId != null) {
                    ItineraryParkHeaderData itineraryParkHeader = recommenderTempRecommendedActivitiesStateFactory.recommenderThemer.getItineraryParkHeader(StringsKt.substringBefore$default(parkId, RecommenderServiceConstants.FACILITY_ID_SUFFIX, (String) null, 2, (Object) null));
                    parkName = itineraryParkHeader != null ? itineraryParkHeader.getParkName() : null;
                    if (parkName == null) {
                        parkName = "";
                    }
                } else {
                    parkName = "";
                }
                ArrayList arrayList2 = arrayList;
                arrayList2.add(new RecommenderRAContent(recommenderRAActivityContent.getCtaTitle(), recommenderRAActivityContent.getDeepLink(), recommenderRAActivityContent.getDescription(), recommenderRAActivityContent.getTitle(), new RecommenderRAContent.HeaderContent(recommenderRAActivityContent.getHeaderText(), recommenderRAActivityContent.getHeaderIcon()), recommenderRAActivityContent.getImage(), recommenderRAActivityContent.getRaBullets(), recommenderRAActivityContent.getDashboardImageUrl(), recommenderRAActivityContent.getRecommendedActivityType(), new RecommenderRAContent.ParkContent(parkId, parkName), date, hasOnboarded, vQTypeEnum, new RecommenderEllipsisButtonAccessibilityProvider(recommenderTempRecommendedActivitiesStateFactory.recommenderThemer).getEllipsesMenuButtonAccessibilityLabel(), onRACardTapped, onRACardRemoved, analyticsTrackAction, false, 131072, null));
                date = itineraryDateOrSelectedDate;
                arrayList = arrayList2;
                recommenderTempRecommendedActivitiesStateFactory = this;
            }
            failure = new Result.Success(arrayList);
        } catch (Exception e) {
            oVar.recordHandledException(e);
            failure = new Result.Failure(e);
        }
        return (List) ResultKt.getData(failure);
    }
}
