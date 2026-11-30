package com.disney.wdpro.recommender.ui.itinerary.factory;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.core.result.ResultKt;
import com.disney.wdpro.recommender.cms.database.dto.model.ItineraryParkHeaderData;
import com.disney.wdpro.recommender.cms.database.dto.model.RecommenderDynamicDataKey;
import com.disney.wdpro.recommender.cms.database.dto.model.RecommenderGenieDayDynamicDataValue;
import com.disney.wdpro.recommender.cms.recommended_activities.RecommenderRAActivityContent;
import com.disney.wdpro.recommender.core.analytics.itinerary.RecommenderAnalyticsCardClickTypeInfo;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.core.utils.DateTimeUtils;
import com.disney.wdpro.recommender.core.utils.RecommenderItineraryUtils;
import com.disney.wdpro.recommender.core.utils.VQTypeEnum;
import com.disney.wdpro.recommender.domain.genie_day.RecommenderGenieDay;
import com.disney.wdpro.recommender.domain.genie_day.RecommenderItinerary;
import com.disney.wdpro.recommender.services.RecommenderServiceConstants;
import com.disney.wdpro.recommender.services.model.ItineraryItem;
import com.disney.wdpro.recommender.services.utils.IDateTimeUtils;
import com.disney.wdpro.recommender.ui.itinerary.RecommenderEllipsisButtonAccessibilityProvider;
import com.disney.wdpro.recommender.ui.itinerary.RecommenderTrackingContent;
import com.disney.wdpro.recommender.ui.itinerary.model.RecommenderRAContent;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.support.dashboard.Action;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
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
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJq\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u00122\u001a\u0010\u0019\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00140\u00162\u0014\u0010\u001b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u001a\u0012\u0004\u0012\u00020\u00140\u0012¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010 R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010!¨\u0006\""}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/factory/RecommenderMyDayRecommendedActivitiesStateFactory;", "", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "recommenderThemer", "Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;", "dateTimeUtils", "<init>", "(Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;)V", "Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderGenieDay;", "recommenderGenieDay", "Ljava/util/Date;", "getItineraryDateOrSelectedDate", "(Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderGenieDay;)Ljava/util/Date;", "", "Lcom/disney/wdpro/recommender/cms/recommended_activities/RecommenderRAActivityContent;", "rACards", "Lkotlin/Function1;", "Lcom/disney/wdpro/support/dashboard/Action$DeepLink;", "", "onRACardTapped", "Lkotlin/Function2;", "Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent;", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderAnalyticsCardClickTypeInfo;", "analyticsTrackAction", "", "onRACardRemoved", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderRAContent;", "transformRACards", "(Ljava/util/List;Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderGenieDay;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommenderMyDayRecommendedActivitiesStateFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderMyDayRecommendedActivitiesStateFactory.kt\ncom/disney/wdpro/recommender/ui/itinerary/factory/RecommenderMyDayRecommendedActivitiesStateFactory\n+ 2 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,89:1\n27#2,2:90\n29#2,3:97\n1563#3:92\n1634#3,2:93\n1636#3:96\n1#4:95\n*S KotlinDebug\n*F\n+ 1 RecommenderMyDayRecommendedActivitiesStateFactory.kt\ncom/disney/wdpro/recommender/ui/itinerary/factory/RecommenderMyDayRecommendedActivitiesStateFactory\n*L\n37#1:90,2\n37#1:97,3\n38#1:92\n38#1:93,2\n38#1:96\n*E\n"})
public final class RecommenderMyDayRecommendedActivitiesStateFactory {
    public static final int $stable = 8;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final DateTimeUtils dateTimeUtils;

    @NotNull
    private final RecommenderThemer recommenderThemer;

    @Inject
    public RecommenderMyDayRecommendedActivitiesStateFactory(@NotNull o oVar, @NotNull RecommenderThemer recommenderThemer, @NotNull DateTimeUtils dateTimeUtils) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(recommenderThemer, "recommenderThemer");
        Intrinsics.checkNotNullParameter(dateTimeUtils, "dateTimeUtils");
        this.crashHelper = oVar;
        this.recommenderThemer = recommenderThemer;
        this.dateTimeUtils = dateTimeUtils;
    }

    private final Date getItineraryDateOrSelectedDate(RecommenderGenieDay recommenderGenieDay) {
        if (recommenderGenieDay.getItinerary() != null) {
            String itineraryDate = recommenderGenieDay.getItinerary().getItineraryDate();
            Date serverDate$default = StringsKt.isBlank(itineraryDate) ? null : IDateTimeUtils.parseServerDate$default(this.dateTimeUtils, itineraryDate, null, 2, null);
            if (serverDate$default != null) {
                return serverDate$default;
            }
        }
        return this.dateTimeUtils.serverTodayStart();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x007f  */
    @Nullable
    public final List<RecommenderRAContent> transformRACards(@NotNull List<RecommenderRAActivityContent> rACards, @NotNull RecommenderGenieDay recommenderGenieDay, @NotNull Function1<? super Action.DeepLink, Unit> onRACardTapped, @NotNull Function2<? super RecommenderTrackingContent, ? super RecommenderAnalyticsCardClickTypeInfo, Unit> analyticsTrackAction, @NotNull Function1<? super String, Unit> onRACardRemoved) {
        Result.Success failure;
        String parkName;
        List items;
        Object next;
        RecommenderMyDayRecommendedActivitiesStateFactory recommenderMyDayRecommendedActivitiesStateFactory = this;
        Intrinsics.checkNotNullParameter(rACards, "rACards");
        Intrinsics.checkNotNullParameter(recommenderGenieDay, "recommenderGenieDay");
        Intrinsics.checkNotNullParameter(onRACardTapped, "onRACardTapped");
        Intrinsics.checkNotNullParameter(analyticsTrackAction, "analyticsTrackAction");
        Intrinsics.checkNotNullParameter(onRACardRemoved, "onRACardRemoved");
        o oVar = recommenderMyDayRecommendedActivitiesStateFactory.crashHelper;
        try {
            List<RecommenderRAActivityContent> list = rACards;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (RecommenderRAActivityContent recommenderRAActivityContent : list) {
                RecommenderGenieDayDynamicDataValue recommenderGenieDayDynamicDataValue = (RecommenderGenieDayDynamicDataValue) recommenderGenieDay.getDynamicData().get(RecommenderDynamicDataKey.RA_CARD_PARK_ID);
                VQTypeEnum vQTypeEnumDetermineVQTypeEnum = null;
                String value = (recommenderGenieDayDynamicDataValue != null ? recommenderGenieDayDynamicDataValue.getType() : null) == RecommenderGenieDayDynamicDataValue.DynamicValueType.DATA ? recommenderGenieDayDynamicDataValue.getValue() : null;
                if (value == null) {
                    parkName = "";
                } else {
                    ItineraryParkHeaderData itineraryParkHeader = recommenderMyDayRecommendedActivitiesStateFactory.recommenderThemer.getItineraryParkHeader(StringsKt.substringBefore$default(value, RecommenderServiceConstants.FACILITY_ID_SUFFIX, (String) null, 2, (Object) null));
                    parkName = itineraryParkHeader != null ? itineraryParkHeader.getParkName() : null;
                    if (parkName == null) {
                        parkName = "";
                    }
                }
                RecommenderItinerary itinerary = recommenderGenieDay.getItinerary();
                if (itinerary != null && (items = itinerary.getItems()) != null) {
                    Iterator it = items.iterator();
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
                ArrayList arrayList2 = arrayList;
                arrayList2.add(new RecommenderRAContent(recommenderRAActivityContent.getCtaTitle(), recommenderRAActivityContent.getDeepLink(), recommenderRAActivityContent.getDescription(), recommenderRAActivityContent.getTitle(), new RecommenderRAContent.HeaderContent(recommenderRAActivityContent.getHeaderText(), recommenderRAActivityContent.getHeaderIcon()), recommenderRAActivityContent.getImage(), recommenderRAActivityContent.getRaBullets(), recommenderRAActivityContent.getDashboardImageUrl(), recommenderRAActivityContent.getRecommendedActivityType(), new RecommenderRAContent.ParkContent(value, parkName), recommenderMyDayRecommendedActivitiesStateFactory.getItineraryDateOrSelectedDate(recommenderGenieDay), Intrinsics.areEqual(recommenderGenieDay.getOnboardedPartyData().getHasOnboarded(), Boolean.TRUE), vQTypeEnumDetermineVQTypeEnum, new RecommenderEllipsisButtonAccessibilityProvider(recommenderMyDayRecommendedActivitiesStateFactory.recommenderThemer).getEllipsesMenuButtonAccessibilityLabel(), onRACardTapped, onRACardRemoved, analyticsTrackAction, recommenderGenieDay.isParkHopEligible()));
                arrayList = arrayList2;
                recommenderMyDayRecommendedActivitiesStateFactory = this;
            }
            failure = new Result.Success(arrayList);
        } catch (Exception e) {
            oVar.recordHandledException(e);
            failure = new Result.Failure(e);
        }
        return (List) ResultKt.getData(failure);
    }
}
