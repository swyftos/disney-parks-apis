package com.disney.wdpro.recommender.ui.itinerary.factory;

import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.recommender.cms.database.dto.model.ItineraryConflictTypeData;
import com.disney.wdpro.recommender.cms.database.dto.model.RecommenderGeniePlusPurchaseReminderSection;
import com.disney.wdpro.recommender.cms.myday_banners.ll_bundle_banner.RecommenderLLBundleBannerSectionContent;
import com.disney.wdpro.recommender.cms.myday_banners.premier_banner.RecommenderPremierBannerSectionContent;
import com.disney.wdpro.recommender.cms.passes.plan_data.RecommenderPlanDataContent;
import com.disney.wdpro.recommender.cms.recommended_activities.RecommenderRAActivityContent;
import com.disney.wdpro.recommender.cms.reminder_cards.RecommenderReminderCardContent;
import com.disney.wdpro.recommender.core.analytics.itinerary.RecommenderAnalyticsCardClickTypeInfo;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.domain.genie_day.RecommenderGenieDay;
import com.disney.wdpro.recommender.domain.genie_day.RecommenderItinerary;
import com.disney.wdpro.recommender.services.model.IItinerary;
import com.disney.wdpro.recommender.services.model.ItineraryItem;
import com.disney.wdpro.recommender.services.model.Resort;
import com.disney.wdpro.recommender.services.model.V3ItineraryItemConflict;
import com.disney.wdpro.recommender.ui.common.factory.RecommenderUIStateFactory;
import com.disney.wdpro.recommender.ui.itinerary.RecommenderTrackingContent;
import com.disney.wdpro.recommender.ui.itinerary.model.RecommenderGeniePlus;
import com.disney.wdpro.recommender.ui.itinerary.model.RecommenderGpPurchaseReminderSectionContent;
import com.disney.wdpro.recommender.ui.itinerary.model.RecommenderItinerarySummaryPark;
import com.disney.wdpro.recommender.ui.itinerary.model.RecommenderMyDayState;
import com.disney.wdpro.recommender.ui.itinerary.model.RecommenderRAContent;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.metadata.util.ServicesConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.service.business.DestinationCode;
import com.disney.wdpro.support.dashboard.Action;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001!BQ\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u0002H\u0016J\"\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/factory/RecommenderMyDayStateFactory;", "Lcom/disney/wdpro/recommender/ui/common/factory/RecommenderUIStateFactory;", "Lcom/disney/wdpro/recommender/ui/itinerary/factory/RecommenderMyDayStateFactory$RecommenderMyDayStateConfig;", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderMyDayState;", "recommenderMyDayReminderStateFactory", "Lcom/disney/wdpro/recommender/ui/itinerary/factory/RecommenderMyDayReminderStateFactory;", "recommenderMyDayRecommendedActivitiesStateFactory", "Lcom/disney/wdpro/recommender/ui/itinerary/factory/RecommenderMyDayRecommendedActivitiesStateFactory;", "recommenderItinerarySummaryParkStateFactory", "Lcom/disney/wdpro/recommender/ui/itinerary/factory/RecommenderItinerarySummaryParkStateFactory;", "recommenderGeniePlusStateFactory", "Lcom/disney/wdpro/recommender/ui/itinerary/factory/RecommenderGeniePlusStateFactory;", "recommenderItineraryItemFactory", "Lcom/disney/wdpro/recommender/ui/itinerary/factory/RecommenderItineraryItemFactory;", "recommenderMyDayBundleBannerStateFactory", "Lcom/disney/wdpro/recommender/ui/itinerary/factory/RecommenderMyDayBundleBannerStateFactory;", "recommenderMyDayPremierBannerStateFactory", "Lcom/disney/wdpro/recommender/ui/itinerary/factory/RecommenderMyDayPremierBannerStateFactory;", "recommenderThemer", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "destinationCode", "Lcom/disney/wdpro/service/business/DestinationCode;", "<init>", "(Lcom/disney/wdpro/recommender/ui/itinerary/factory/RecommenderMyDayReminderStateFactory;Lcom/disney/wdpro/recommender/ui/itinerary/factory/RecommenderMyDayRecommendedActivitiesStateFactory;Lcom/disney/wdpro/recommender/ui/itinerary/factory/RecommenderItinerarySummaryParkStateFactory;Lcom/disney/wdpro/recommender/ui/itinerary/factory/RecommenderGeniePlusStateFactory;Lcom/disney/wdpro/recommender/ui/itinerary/factory/RecommenderItineraryItemFactory;Lcom/disney/wdpro/recommender/ui/itinerary/factory/RecommenderMyDayBundleBannerStateFactory;Lcom/disney/wdpro/recommender/ui/itinerary/factory/RecommenderMyDayPremierBannerStateFactory;Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;Lcom/disney/wdpro/service/business/DestinationCode;)V", "getUIStateFor", "input", "checkIfItineraryIsDone", "Lcom/disney/wdpro/recommender/services/model/IItinerary;", "itineraryValue", "Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderItinerary;", "itineraryCacheItems", "", "Lcom/disney/wdpro/recommender/services/model/ItineraryItem;", "RecommenderMyDayStateConfig", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommenderMyDayStateFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderMyDayStateFactory.kt\ncom/disney/wdpro/recommender/ui/itinerary/factory/RecommenderMyDayStateFactory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,230:1\n1761#2,3:231\n1869#2:234\n1761#2,3:235\n1870#2:238\n1869#2:239\n295#2,2:240\n295#2,2:242\n2746#2,3:244\n295#2,2:247\n1870#2:249\n*S KotlinDebug\n*F\n+ 1 RecommenderMyDayStateFactory.kt\ncom/disney/wdpro/recommender/ui/itinerary/factory/RecommenderMyDayStateFactory\n*L\n98#1:231,3\n157#1:234\n158#1:235,3\n157#1:238\n172#1:239\n174#1:240,2\n190#1:242,2\n198#1:244,3\n208#1:247,2\n172#1:249\n*E\n"})
public final class RecommenderMyDayStateFactory implements RecommenderUIStateFactory<RecommenderMyDayStateConfig, RecommenderMyDayState> {
    public static final int $stable = 8;

    @NotNull
    private final DestinationCode destinationCode;

    @NotNull
    private final RecommenderGeniePlusStateFactory recommenderGeniePlusStateFactory;

    @NotNull
    private final RecommenderItineraryItemFactory recommenderItineraryItemFactory;

    @NotNull
    private final RecommenderItinerarySummaryParkStateFactory recommenderItinerarySummaryParkStateFactory;

    @NotNull
    private final RecommenderMyDayBundleBannerStateFactory recommenderMyDayBundleBannerStateFactory;

    @NotNull
    private final RecommenderMyDayPremierBannerStateFactory recommenderMyDayPremierBannerStateFactory;

    @NotNull
    private final RecommenderMyDayRecommendedActivitiesStateFactory recommenderMyDayRecommendedActivitiesStateFactory;

    @NotNull
    private final RecommenderMyDayReminderStateFactory recommenderMyDayReminderStateFactory;

    @NotNull
    private final RecommenderThemer recommenderThemer;

    @Inject
    public RecommenderMyDayStateFactory(@NotNull RecommenderMyDayReminderStateFactory recommenderMyDayReminderStateFactory, @NotNull RecommenderMyDayRecommendedActivitiesStateFactory recommenderMyDayRecommendedActivitiesStateFactory, @NotNull RecommenderItinerarySummaryParkStateFactory recommenderItinerarySummaryParkStateFactory, @NotNull RecommenderGeniePlusStateFactory recommenderGeniePlusStateFactory, @NotNull RecommenderItineraryItemFactory recommenderItineraryItemFactory, @NotNull RecommenderMyDayBundleBannerStateFactory recommenderMyDayBundleBannerStateFactory, @NotNull RecommenderMyDayPremierBannerStateFactory recommenderMyDayPremierBannerStateFactory, @NotNull RecommenderThemer recommenderThemer, @NotNull DestinationCode destinationCode) {
        Intrinsics.checkNotNullParameter(recommenderMyDayReminderStateFactory, "recommenderMyDayReminderStateFactory");
        Intrinsics.checkNotNullParameter(recommenderMyDayRecommendedActivitiesStateFactory, "recommenderMyDayRecommendedActivitiesStateFactory");
        Intrinsics.checkNotNullParameter(recommenderItinerarySummaryParkStateFactory, "recommenderItinerarySummaryParkStateFactory");
        Intrinsics.checkNotNullParameter(recommenderGeniePlusStateFactory, "recommenderGeniePlusStateFactory");
        Intrinsics.checkNotNullParameter(recommenderItineraryItemFactory, "recommenderItineraryItemFactory");
        Intrinsics.checkNotNullParameter(recommenderMyDayBundleBannerStateFactory, "recommenderMyDayBundleBannerStateFactory");
        Intrinsics.checkNotNullParameter(recommenderMyDayPremierBannerStateFactory, "recommenderMyDayPremierBannerStateFactory");
        Intrinsics.checkNotNullParameter(recommenderThemer, "recommenderThemer");
        Intrinsics.checkNotNullParameter(destinationCode, "destinationCode");
        this.recommenderMyDayReminderStateFactory = recommenderMyDayReminderStateFactory;
        this.recommenderMyDayRecommendedActivitiesStateFactory = recommenderMyDayRecommendedActivitiesStateFactory;
        this.recommenderItinerarySummaryParkStateFactory = recommenderItinerarySummaryParkStateFactory;
        this.recommenderGeniePlusStateFactory = recommenderGeniePlusStateFactory;
        this.recommenderItineraryItemFactory = recommenderItineraryItemFactory;
        this.recommenderMyDayBundleBannerStateFactory = recommenderMyDayBundleBannerStateFactory;
        this.recommenderMyDayPremierBannerStateFactory = recommenderMyDayPremierBannerStateFactory;
        this.recommenderThemer = recommenderThemer;
        this.destinationCode = destinationCode;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x008c  */
    private final IItinerary checkIfItineraryIsDone(RecommenderItinerary itineraryValue, List<ItineraryItem> itineraryCacheItems) {
        List items;
        List items2;
        Object next;
        List items3;
        Object next2;
        Resort resort;
        String reservationId;
        Resort resort2;
        List listEmptyList;
        List mutableList;
        if (itineraryValue != null && itineraryValue.getItineraryConflicted()) {
            List mutableList2 = CollectionsKt.toMutableList(itineraryValue.getItems());
            for (ItineraryItem itineraryItem : itineraryCacheItems) {
                List list = mutableList2;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    do {
                        if (it.hasNext()) {
                        }
                    } while (!Intrinsics.areEqual(((ItineraryItem) it.next()).getSourceId(), itineraryItem.getSourceId()));
                }
                mutableList2.add(itineraryItem);
            }
            itineraryValue.setItems(CollectionsKt.toList(mutableList2));
            return itineraryValue;
        }
        if (this.destinationCode == DestinationCode.WDW && itineraryValue != null) {
            List items4 = itineraryValue.getItems();
            if (items4 == null || (mutableList = CollectionsKt.toMutableList(items4)) == null) {
                listEmptyList = CollectionsKt.emptyList();
            } else {
                CollectionsKt.removeAll(mutableList, new Function1() { // from class: com.disney.wdpro.recommender.ui.itinerary.factory.b
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(RecommenderMyDayStateFactory.checkIfItineraryIsDone$lambda$1$0((ItineraryItem) obj));
                    }
                });
                listEmptyList = CollectionsKt.toList(mutableList);
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
            }
            itineraryValue.setItems(listEmptyList);
        }
        for (ItineraryItem itineraryItem2 : itineraryCacheItems) {
            Object obj = null;
            if (itineraryItem2.getItemType() == ItineraryItem.ItemType.RESORT && itineraryValue != null && (items3 = itineraryValue.getItems()) != null) {
                Iterator it2 = items3.iterator();
                do {
                    if (!it2.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it2.next();
                    Resort resort3 = ((ItineraryItem) next2).getResort();
                    reservationId = resort3 != null ? resort3.getReservationId() : null;
                    resort2 = itineraryItem2.getResort();
                } while (!Intrinsics.areEqual(reservationId, resort2 != null ? resort2.getReservationId() : null));
                ItineraryItem itineraryItem3 = (ItineraryItem) next2;
                if (itineraryItem3 != null && (resort = itineraryItem2.getResort()) != null) {
                    Resort resort4 = itineraryItem3.getResort();
                    if (resort4 != null) {
                        resort4.setResortCardViewModel(resort.getResortCardViewModel());
                    }
                    Resort resort5 = itineraryItem3.getResort();
                    if (resort5 != null) {
                        resort5.setTravelPlanId(resort.getTravelPlanId());
                    }
                    Resort resort6 = itineraryItem3.getResort();
                    if (resort6 != null) {
                        resort6.setOlciEligibilityStatus(resort.getOlciEligibilityStatus());
                    }
                    Resort resort7 = itineraryItem3.getResort();
                    if (resort7 != null) {
                        resort7.setCheckInStatus(resort.getCheckInStatus());
                    }
                    Resort resort8 = itineraryItem3.getResort();
                    if (resort8 != null) {
                        resort8.setConfirmationNumber(resort.getConfirmationNumber());
                    }
                    Resort resort9 = itineraryItem3.getResort();
                    if (resort9 != null) {
                        resort9.setOlcoEligible(resort.isOlcoEligible());
                    }
                    Resort resort10 = itineraryItem3.getResort();
                    if (resort10 != null) {
                        resort10.setDlrResortItemContract(resort.getDlrResortItemContract());
                    }
                    Resort resort11 = itineraryItem3.getResort();
                    if (resort11 != null) {
                        resort11.setDlrHotelCode(resort.getDlrHotelCode());
                    }
                }
            }
            if (itineraryItem2.getItemType() == ItineraryItem.ItemType.TSR && itineraryValue != null && (items2 = itineraryValue.getItems()) != null) {
                Iterator it3 = items2.iterator();
                do {
                    if (!it3.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it3.next();
                } while (!Intrinsics.areEqual(((ItineraryItem) next).getSourceId(), itineraryItem2.getSourceId()));
                ItineraryItem itineraryItem4 = (ItineraryItem) next;
                if (itineraryItem4 != null) {
                    itineraryItem4.setExperienceName(itineraryItem2.getExperienceName());
                }
            }
            boolean z = false;
            if (itineraryValue != null ? Intrinsics.areEqual(itineraryValue.getFailureToLoadItinerary(), Boolean.TRUE) : false) {
                List items5 = itineraryValue.getItems();
                if (!(items5 instanceof Collection) || !items5.isEmpty()) {
                    Iterator it4 = items5.iterator();
                    do {
                        if (!it4.hasNext()) {
                            z = true;
                            break;
                        }
                    } while (!Intrinsics.areEqual(((ItineraryItem) it4.next()).getSourceId(), itineraryItem2.getSourceId()));
                } else {
                    z = true;
                    break;
                }
                if (z) {
                    List mutableList3 = CollectionsKt.toMutableList(itineraryValue.getItems());
                    mutableList3.add(itineraryItem2);
                    itineraryValue.setItems(mutableList3);
                }
            }
            if (itineraryItem2.getItemType() == ItineraryItem.ItemType.PP && this.destinationCode == DestinationCode.DLR && itineraryValue != null && (items = itineraryValue.getItems()) != null) {
                for (Object obj2 : items) {
                    if (Intrinsics.areEqual(((ItineraryItem) obj2).getSourceId(), itineraryItem2.getSourceId())) {
                        obj = obj2;
                        break;
                    }
                }
                ItineraryItem itineraryItem5 = (ItineraryItem) obj;
                if (itineraryItem5 != null) {
                    itineraryItem5.setValidDateRange(itineraryItem2.getValidDateRange());
                    itineraryItem5.setLink(itineraryItem2.getLink());
                    itineraryItem5.setSlot(itineraryItem2.getSlot());
                }
            }
            if (itineraryItem2.getItemType() == ItineraryItem.ItemType.PP && this.destinationCode == DestinationCode.WDW && itineraryValue != null) {
                List mutableList4 = CollectionsKt.toMutableList(itineraryValue.getItems());
                mutableList4.add(itineraryItem2);
                itineraryValue.setItems(CollectionsKt.toMutableList(mutableList4));
            }
        }
        return itineraryValue;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean checkIfItineraryIsDone$lambda$1$0(ItineraryItem itineraryItem) {
        Intrinsics.checkNotNullParameter(itineraryItem, "it");
        return itineraryItem.getItemType() == ItineraryItem.ItemType.PP;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.recommender.ui.common.factory.RecommenderUIStateFactory
    @NotNull
    public RecommenderMyDayState getUIStateFor(@NotNull RecommenderMyDayStateConfig input) throws NoWhenBranchMatchedException {
        String conflictType;
        boolean itineraryConflicted;
        Intrinsics.checkNotNullParameter(input, "input");
        boolean z = true;
        if (!(input instanceof RecommenderMyDayStateConfig.DataLoaded)) {
            if (input instanceof RecommenderMyDayStateConfig.ItineraryError) {
                return new RecommenderMyDayState.ErrorWhileLoading(this.recommenderItinerarySummaryParkStateFactory.transformItinerarySummaryPark(null, ((RecommenderMyDayStateConfig.ItineraryError) input).getSelectedFormattedDate()), true);
            }
            throw new NoWhenBranchMatchedException();
        }
        RecommenderMyDayStateConfig.DataLoaded dataLoaded = (RecommenderMyDayStateConfig.DataLoaded) input;
        RecommenderReminderCardContent recommenderCardContent = dataLoaded.getRecommenderCardContent();
        RecommenderGpPurchaseReminderSectionContent recommenderGpPurchaseReminderSectionContentTransformReminderCard = recommenderCardContent != null ? this.recommenderMyDayReminderStateFactory.transformReminderCard(dataLoaded.getRecommenderGenieDay(), recommenderCardContent, dataLoaded.getOnGpReminderCardTapped(), dataLoaded.getOnRemoveActionTapped(), dataLoaded.getAnalyticsTrackAction()) : null;
        List<RecommenderRAContent> listTransformRACards = this.recommenderMyDayRecommendedActivitiesStateFactory.transformRACards(dataLoaded.getRecommendedActivities(), dataLoaded.getRecommenderGenieDay(), dataLoaded.getOnRACardTapped(), dataLoaded.getAnalyticsTrackAction(), dataLoaded.getOnRACardRemoveTapped());
        if (listTransformRACards == null) {
            listTransformRACards = CollectionsKt.emptyList();
        }
        List<RecommenderRAContent> list = listTransformRACards;
        RecommenderItinerarySummaryPark recommenderItinerarySummaryParkTransformItinerarySummaryPark = this.recommenderItinerarySummaryParkStateFactory.transformItinerarySummaryPark(dataLoaded.getRecommenderGenieDay(), dataLoaded.getSelectedFormattedDate());
        RecommenderGeniePlus recommenderGeniePlusTransformGeniePlus = this.recommenderGeniePlusStateFactory.transformGeniePlus(dataLoaded.getRecommenderGenieDay().getGeniePlusData());
        RecommenderItineraryItemFactory recommenderItineraryItemFactory = this.recommenderItineraryItemFactory;
        List<? extends com.disney.wdpro.service.model.itinerary.ItineraryItem> existingItineraryItems = dataLoaded.getRecommenderGenieDay().getExistingItineraryItems();
        RecommenderItinerary itinerary = dataLoaded.getRecommenderGenieDay().getItinerary();
        List<ItineraryItem> listTransformItineraryCacheItems = recommenderItineraryItemFactory.transformItineraryCacheItems(existingItineraryItems, itinerary != null ? itinerary.getItineraryDate() : null);
        RecommenderItinerary itinerary2 = dataLoaded.getRecommenderGenieDay().getItinerary();
        if (itinerary2 != null) {
            itineraryConflicted = itinerary2.getItineraryConflicted();
        } else {
            List<ItineraryItem> list2 = listTransformItineraryCacheItems;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator<T> it = list2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    }
                    ItineraryItem itineraryItem = (ItineraryItem) it.next();
                    RecommenderThemer recommenderThemer = this.recommenderThemer;
                    V3ItineraryItemConflict conflict = itineraryItem.getConflict();
                    if (conflict == null || (conflictType = conflict.getConflictType()) == null) {
                        conflictType = "";
                    }
                    ItineraryConflictTypeData itineraryConflictType = recommenderThemer.getItineraryConflictType(conflictType);
                    if (itineraryConflictType != null && itineraryConflictType.getShowConflictHeader()) {
                        break;
                    }
                }
            } else {
                z = false;
                break;
            }
            itineraryConflicted = z;
        }
        return new RecommenderMyDayState.Loaded(recommenderGpPurchaseReminderSectionContentTransformReminderCard, checkIfItineraryIsDone(dataLoaded.getRecommenderGenieDay().getItinerary(), listTransformItineraryCacheItems), list, recommenderItinerarySummaryParkTransformItinerarySummaryPark, recommenderGeniePlusTransformGeniePlus, Boolean.valueOf(itineraryConflicted), listTransformItineraryCacheItems, dataLoaded.getRecommenderGenieDay().getVasCallFailed(), dataLoaded.getRecommenderGenieDay().getItineraryAlerts(), this.recommenderMyDayBundleBannerStateFactory.transformBundleBanners(dataLoaded.getBundleBannersContent(), dataLoaded.getRecommenderGenieDay().getBundleBanners(), dataLoaded.getRecommenderGenieDay(), dataLoaded.getBundleBannerTap(), dataLoaded.getOnBundleRemoved(), dataLoaded.getAnalyticsTrackAction(), dataLoaded.getPlanData()), this.recommenderMyDayPremierBannerStateFactory.transformPremierPassBanner(dataLoaded.getPremierPassBannersContent(), dataLoaded.getRecommenderGenieDay().getPremierPassBanners(), dataLoaded.getRecommenderGenieDay(), dataLoaded.getOnPremierBannerTap(), dataLoaded.getPlanData(), dataLoaded.getAnalyticsTrackAction(), dataLoaded.getPremierTodayLabel()));
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/factory/RecommenderMyDayStateFactory$RecommenderMyDayStateConfig;", "", "DataLoaded", "ItineraryError", "Lcom/disney/wdpro/recommender/ui/itinerary/factory/RecommenderMyDayStateFactory$RecommenderMyDayStateConfig$DataLoaded;", "Lcom/disney/wdpro/recommender/ui/itinerary/factory/RecommenderMyDayStateFactory$RecommenderMyDayStateConfig$ItineraryError;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public interface RecommenderMyDayStateConfig {

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/factory/RecommenderMyDayStateFactory$RecommenderMyDayStateConfig$ItineraryError;", "Lcom/disney/wdpro/recommender/ui/itinerary/factory/RecommenderMyDayStateFactory$RecommenderMyDayStateConfig;", "selectedFormattedDate", "", "<init>", "(Ljava/lang/String;)V", "getSelectedFormattedDate", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final /* data */ class ItineraryError implements RecommenderMyDayStateConfig {
            public static final int $stable = 0;

            @NotNull
            private final String selectedFormattedDate;

            public ItineraryError(@NotNull String str) {
                Intrinsics.checkNotNullParameter(str, "selectedFormattedDate");
                this.selectedFormattedDate = str;
            }

            public static /* synthetic */ ItineraryError copy$default(ItineraryError itineraryError, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = itineraryError.selectedFormattedDate;
                }
                return itineraryError.copy(str);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getSelectedFormattedDate() {
                return this.selectedFormattedDate;
            }

            @NotNull
            public final ItineraryError copy(@NotNull String selectedFormattedDate) {
                Intrinsics.checkNotNullParameter(selectedFormattedDate, "selectedFormattedDate");
                return new ItineraryError(selectedFormattedDate);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ItineraryError) && Intrinsics.areEqual(this.selectedFormattedDate, ((ItineraryError) other).selectedFormattedDate);
            }

            @NotNull
            public final String getSelectedFormattedDate() {
                return this.selectedFormattedDate;
            }

            public int hashCode() {
                return this.selectedFormattedDate.hashCode();
            }

            @NotNull
            public String toString() {
                return "ItineraryError(selectedFormattedDate=" + this.selectedFormattedDate + ")";
            }
        }

        @Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b-\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B¯\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00126\u0010\u0006\u001a2\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\f¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\u0007\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0010\u0012\u001a\u0010\u0011\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u000e0\u0007\u0012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u000e0\u0015\u0012\u0014\u0010\u0017\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\u000e0\u0015\u0012\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019\u0012\u0006\u0010\u001b\u001a\u00020\f\u0012\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u0019\u0012\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u000e0\u0015\u0012\u0014\u0010\u001f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\u000e0\u0015\u0012\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010\u0019\u0012\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u000e0\u0015\u0012\b\u0010#\u001a\u0004\u0018\u00010$\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010&¢\u0006\u0004\b'\u0010(J\t\u0010B\u001a\u00020\u0003HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0005HÆ\u0003J9\u0010D\u001a2\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\f¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\u0007HÆ\u0003J\u000f\u0010E\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0010HÆ\u0003J\u001d\u0010F\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u000e0\u0007HÆ\u0003J\u0015\u0010G\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u000e0\u0015HÆ\u0003J\u0017\u0010H\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\u000e0\u0015HÆ\u0003J\u000f\u0010I\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019HÆ\u0003J\t\u0010J\u001a\u00020\fHÆ\u0003J\u0011\u0010K\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u0019HÆ\u0003J\u0015\u0010L\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u000e0\u0015HÆ\u0003J\u0017\u0010M\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\u000e0\u0015HÆ\u0003J\u0011\u0010N\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010\u0019HÆ\u0003J\u0015\u0010O\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u000e0\u0015HÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010$HÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010&HÆ\u0003JÏ\u0002\u0010R\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u000528\b\u0002\u0010\u0006\u001a2\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\f¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\u00072\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00102\u001c\b\u0002\u0010\u0011\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u000e0\u00072\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u000e0\u00152\u0016\b\u0002\u0010\u0017\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\u000e0\u00152\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\b\b\u0002\u0010\u001b\u001a\u00020\f2\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u00192\u0014\b\u0002\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u000e0\u00152\u0016\b\u0002\u0010\u001f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\u000e0\u00152\u0010\b\u0002\u0010 \u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010\u00192\u0014\b\u0002\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u000e0\u00152\n\b\u0002\u0010#\u001a\u0004\u0018\u00010$2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010&HÆ\u0001J\u0013\u0010S\u001a\u00020T2\b\u0010U\u001a\u0004\u0018\u00010VHÖ\u0003J\t\u0010W\u001a\u00020XHÖ\u0001J\t\u0010Y\u001a\u00020\fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,RA\u0010\u0006\u001a2\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\f¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\u0007¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0010¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R%\u0010\u0011\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u000e0\u0007¢\u0006\b\n\u0000\u001a\u0004\b1\u0010.R\u001d\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u000e0\u0015¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u001f\u0010\u0017\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\u000e0\u0015¢\u0006\b\n\u0000\u001a\u0004\b4\u00103R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019¢\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u0011\u0010\u001b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u0019\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\b9\u00106R\u001d\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u000e0\u0015¢\u0006\b\n\u0000\u001a\u0004\b:\u00103R\u001f\u0010\u001f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\u000e0\u0015¢\u0006\b\n\u0000\u001a\u0004\b;\u00103R\u0019\u0010 \u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\b<\u00106R\u001d\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u000e0\u0015¢\u0006\b\n\u0000\u001a\u0004\b=\u00103R\u0013\u0010#\u001a\u0004\u0018\u00010$¢\u0006\b\n\u0000\u001a\u0004\b>\u0010?R\u0013\u0010%\u001a\u0004\u0018\u00010&¢\u0006\b\n\u0000\u001a\u0004\b@\u0010A¨\u0006Z"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/factory/RecommenderMyDayStateFactory$RecommenderMyDayStateConfig$DataLoaded;", "Lcom/disney/wdpro/recommender/ui/itinerary/factory/RecommenderMyDayStateFactory$RecommenderMyDayStateConfig;", "recommenderGenieDay", "Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderGenieDay;", "recommenderCardContent", "Lcom/disney/wdpro/recommender/cms/reminder_cards/RecommenderReminderCardContent;", "onGpReminderCardTapped", "Lkotlin/Function2;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommenderGeniePlusPurchaseReminderSection$ReminderType;", "Lkotlin/ParameterName;", ServicesConstants.NAME, "reminderType", "", "deeplink", "", "onRemoveActionTapped", "Lkotlin/Function0;", "analyticsTrackAction", "Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent;", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderAnalyticsCardClickTypeInfo;", "onRACardTapped", "Lkotlin/Function1;", "Lcom/disney/wdpro/support/dashboard/Action$DeepLink;", "onRACardRemoveTapped", "recommendedActivities", "", "Lcom/disney/wdpro/recommender/cms/recommended_activities/RecommenderRAActivityContent;", "selectedFormattedDate", "bundleBannersContent", "Lcom/disney/wdpro/recommender/cms/myday_banners/ll_bundle_banner/RecommenderLLBundleBannerSectionContent;", "bundleBannerTap", "onBundleRemoved", "premierPassBannersContent", "Lcom/disney/wdpro/recommender/cms/myday_banners/premier_banner/RecommenderPremierBannerSectionContent;", "onPremierBannerTap", "planData", "Lcom/disney/wdpro/recommender/cms/passes/plan_data/RecommenderPlanDataContent;", "premierTodayLabel", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "<init>", "(Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderGenieDay;Lcom/disney/wdpro/recommender/cms/reminder_cards/RecommenderReminderCardContent;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lcom/disney/wdpro/recommender/cms/passes/plan_data/RecommenderPlanDataContent;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getRecommenderGenieDay", "()Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderGenieDay;", "getRecommenderCardContent", "()Lcom/disney/wdpro/recommender/cms/reminder_cards/RecommenderReminderCardContent;", "getOnGpReminderCardTapped", "()Lkotlin/jvm/functions/Function2;", "getOnRemoveActionTapped", "()Lkotlin/jvm/functions/Function0;", "getAnalyticsTrackAction", "getOnRACardTapped", "()Lkotlin/jvm/functions/Function1;", "getOnRACardRemoveTapped", "getRecommendedActivities", "()Ljava/util/List;", "getSelectedFormattedDate", "()Ljava/lang/String;", "getBundleBannersContent", "getBundleBannerTap", "getOnBundleRemoved", "getPremierPassBannersContent", "getOnPremierBannerTap", "getPlanData", "()Lcom/disney/wdpro/recommender/cms/passes/plan_data/RecommenderPlanDataContent;", "getPremierTodayLabel", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "copy", "equals", "", "other", "", "hashCode", "", "toString", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final /* data */ class DataLoaded implements RecommenderMyDayStateConfig {
            public static final int $stable = 8;

            @NotNull
            private final Function2<RecommenderTrackingContent, RecommenderAnalyticsCardClickTypeInfo, Unit> analyticsTrackAction;

            @NotNull
            private final Function1<Action.DeepLink, Unit> bundleBannerTap;

            @Nullable
            private final List<RecommenderLLBundleBannerSectionContent> bundleBannersContent;

            @NotNull
            private final Function1<String, Unit> onBundleRemoved;

            @NotNull
            private final Function2<RecommenderGeniePlusPurchaseReminderSection.ReminderType, String, Unit> onGpReminderCardTapped;

            @NotNull
            private final Function1<Action.DeepLink, Unit> onPremierBannerTap;

            @NotNull
            private final Function1<String, Unit> onRACardRemoveTapped;

            @NotNull
            private final Function1<Action.DeepLink, Unit> onRACardTapped;

            @NotNull
            private final Function0<Unit> onRemoveActionTapped;

            @Nullable
            private final RecommenderPlanDataContent planData;

            @Nullable
            private final List<RecommenderPremierBannerSectionContent> premierPassBannersContent;

            @Nullable
            private final TextWithAccessibility premierTodayLabel;

            @NotNull
            private final List<RecommenderRAActivityContent> recommendedActivities;

            @Nullable
            private final RecommenderReminderCardContent recommenderCardContent;

            @NotNull
            private final RecommenderGenieDay recommenderGenieDay;

            @NotNull
            private final String selectedFormattedDate;

            /* JADX WARN: Multi-variable type inference failed */
            public DataLoaded(@NotNull RecommenderGenieDay recommenderGenieDay, @Nullable RecommenderReminderCardContent recommenderReminderCardContent, @NotNull Function2<? super RecommenderGeniePlusPurchaseReminderSection.ReminderType, ? super String, Unit> function2, @NotNull Function0<Unit> function0, @NotNull Function2<? super RecommenderTrackingContent, ? super RecommenderAnalyticsCardClickTypeInfo, Unit> function3, @NotNull Function1<? super Action.DeepLink, Unit> function1, @NotNull Function1<? super String, Unit> function4, @NotNull List<RecommenderRAActivityContent> list, @NotNull String str, @Nullable List<RecommenderLLBundleBannerSectionContent> list2, @NotNull Function1<? super Action.DeepLink, Unit> function5, @NotNull Function1<? super String, Unit> function6, @Nullable List<RecommenderPremierBannerSectionContent> list3, @NotNull Function1<? super Action.DeepLink, Unit> function7, @Nullable RecommenderPlanDataContent recommenderPlanDataContent, @Nullable TextWithAccessibility textWithAccessibility) {
                Intrinsics.checkNotNullParameter(recommenderGenieDay, "recommenderGenieDay");
                Intrinsics.checkNotNullParameter(function2, "onGpReminderCardTapped");
                Intrinsics.checkNotNullParameter(function0, "onRemoveActionTapped");
                Intrinsics.checkNotNullParameter(function3, "analyticsTrackAction");
                Intrinsics.checkNotNullParameter(function1, "onRACardTapped");
                Intrinsics.checkNotNullParameter(function4, "onRACardRemoveTapped");
                Intrinsics.checkNotNullParameter(list, "recommendedActivities");
                Intrinsics.checkNotNullParameter(str, "selectedFormattedDate");
                Intrinsics.checkNotNullParameter(function5, "bundleBannerTap");
                Intrinsics.checkNotNullParameter(function6, "onBundleRemoved");
                Intrinsics.checkNotNullParameter(function7, "onPremierBannerTap");
                this.recommenderGenieDay = recommenderGenieDay;
                this.recommenderCardContent = recommenderReminderCardContent;
                this.onGpReminderCardTapped = function2;
                this.onRemoveActionTapped = function0;
                this.analyticsTrackAction = function3;
                this.onRACardTapped = function1;
                this.onRACardRemoveTapped = function4;
                this.recommendedActivities = list;
                this.selectedFormattedDate = str;
                this.bundleBannersContent = list2;
                this.bundleBannerTap = function5;
                this.onBundleRemoved = function6;
                this.premierPassBannersContent = list3;
                this.onPremierBannerTap = function7;
                this.planData = recommenderPlanDataContent;
                this.premierTodayLabel = textWithAccessibility;
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final RecommenderGenieDay getRecommenderGenieDay() {
                return this.recommenderGenieDay;
            }

            @Nullable
            public final List<RecommenderLLBundleBannerSectionContent> component10() {
                return this.bundleBannersContent;
            }

            @NotNull
            public final Function1<Action.DeepLink, Unit> component11() {
                return this.bundleBannerTap;
            }

            @NotNull
            public final Function1<String, Unit> component12() {
                return this.onBundleRemoved;
            }

            @Nullable
            public final List<RecommenderPremierBannerSectionContent> component13() {
                return this.premierPassBannersContent;
            }

            @NotNull
            public final Function1<Action.DeepLink, Unit> component14() {
                return this.onPremierBannerTap;
            }

            @Nullable
            /* JADX INFO: renamed from: component15, reason: from getter */
            public final RecommenderPlanDataContent getPlanData() {
                return this.planData;
            }

            @Nullable
            /* JADX INFO: renamed from: component16, reason: from getter */
            public final TextWithAccessibility getPremierTodayLabel() {
                return this.premierTodayLabel;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final RecommenderReminderCardContent getRecommenderCardContent() {
                return this.recommenderCardContent;
            }

            @NotNull
            public final Function2<RecommenderGeniePlusPurchaseReminderSection.ReminderType, String, Unit> component3() {
                return this.onGpReminderCardTapped;
            }

            @NotNull
            public final Function0<Unit> component4() {
                return this.onRemoveActionTapped;
            }

            @NotNull
            public final Function2<RecommenderTrackingContent, RecommenderAnalyticsCardClickTypeInfo, Unit> component5() {
                return this.analyticsTrackAction;
            }

            @NotNull
            public final Function1<Action.DeepLink, Unit> component6() {
                return this.onRACardTapped;
            }

            @NotNull
            public final Function1<String, Unit> component7() {
                return this.onRACardRemoveTapped;
            }

            @NotNull
            public final List<RecommenderRAActivityContent> component8() {
                return this.recommendedActivities;
            }

            @NotNull
            /* JADX INFO: renamed from: component9, reason: from getter */
            public final String getSelectedFormattedDate() {
                return this.selectedFormattedDate;
            }

            @NotNull
            public final DataLoaded copy(@NotNull RecommenderGenieDay recommenderGenieDay, @Nullable RecommenderReminderCardContent recommenderCardContent, @NotNull Function2<? super RecommenderGeniePlusPurchaseReminderSection.ReminderType, ? super String, Unit> onGpReminderCardTapped, @NotNull Function0<Unit> onRemoveActionTapped, @NotNull Function2<? super RecommenderTrackingContent, ? super RecommenderAnalyticsCardClickTypeInfo, Unit> analyticsTrackAction, @NotNull Function1<? super Action.DeepLink, Unit> onRACardTapped, @NotNull Function1<? super String, Unit> onRACardRemoveTapped, @NotNull List<RecommenderRAActivityContent> recommendedActivities, @NotNull String selectedFormattedDate, @Nullable List<RecommenderLLBundleBannerSectionContent> bundleBannersContent, @NotNull Function1<? super Action.DeepLink, Unit> bundleBannerTap, @NotNull Function1<? super String, Unit> onBundleRemoved, @Nullable List<RecommenderPremierBannerSectionContent> premierPassBannersContent, @NotNull Function1<? super Action.DeepLink, Unit> onPremierBannerTap, @Nullable RecommenderPlanDataContent planData, @Nullable TextWithAccessibility premierTodayLabel) {
                Intrinsics.checkNotNullParameter(recommenderGenieDay, "recommenderGenieDay");
                Intrinsics.checkNotNullParameter(onGpReminderCardTapped, "onGpReminderCardTapped");
                Intrinsics.checkNotNullParameter(onRemoveActionTapped, "onRemoveActionTapped");
                Intrinsics.checkNotNullParameter(analyticsTrackAction, "analyticsTrackAction");
                Intrinsics.checkNotNullParameter(onRACardTapped, "onRACardTapped");
                Intrinsics.checkNotNullParameter(onRACardRemoveTapped, "onRACardRemoveTapped");
                Intrinsics.checkNotNullParameter(recommendedActivities, "recommendedActivities");
                Intrinsics.checkNotNullParameter(selectedFormattedDate, "selectedFormattedDate");
                Intrinsics.checkNotNullParameter(bundleBannerTap, "bundleBannerTap");
                Intrinsics.checkNotNullParameter(onBundleRemoved, "onBundleRemoved");
                Intrinsics.checkNotNullParameter(onPremierBannerTap, "onPremierBannerTap");
                return new DataLoaded(recommenderGenieDay, recommenderCardContent, onGpReminderCardTapped, onRemoveActionTapped, analyticsTrackAction, onRACardTapped, onRACardRemoveTapped, recommendedActivities, selectedFormattedDate, bundleBannersContent, bundleBannerTap, onBundleRemoved, premierPassBannersContent, onPremierBannerTap, planData, premierTodayLabel);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof DataLoaded)) {
                    return false;
                }
                DataLoaded dataLoaded = (DataLoaded) other;
                return Intrinsics.areEqual(this.recommenderGenieDay, dataLoaded.recommenderGenieDay) && Intrinsics.areEqual(this.recommenderCardContent, dataLoaded.recommenderCardContent) && Intrinsics.areEqual(this.onGpReminderCardTapped, dataLoaded.onGpReminderCardTapped) && Intrinsics.areEqual(this.onRemoveActionTapped, dataLoaded.onRemoveActionTapped) && Intrinsics.areEqual(this.analyticsTrackAction, dataLoaded.analyticsTrackAction) && Intrinsics.areEqual(this.onRACardTapped, dataLoaded.onRACardTapped) && Intrinsics.areEqual(this.onRACardRemoveTapped, dataLoaded.onRACardRemoveTapped) && Intrinsics.areEqual(this.recommendedActivities, dataLoaded.recommendedActivities) && Intrinsics.areEqual(this.selectedFormattedDate, dataLoaded.selectedFormattedDate) && Intrinsics.areEqual(this.bundleBannersContent, dataLoaded.bundleBannersContent) && Intrinsics.areEqual(this.bundleBannerTap, dataLoaded.bundleBannerTap) && Intrinsics.areEqual(this.onBundleRemoved, dataLoaded.onBundleRemoved) && Intrinsics.areEqual(this.premierPassBannersContent, dataLoaded.premierPassBannersContent) && Intrinsics.areEqual(this.onPremierBannerTap, dataLoaded.onPremierBannerTap) && Intrinsics.areEqual(this.planData, dataLoaded.planData) && Intrinsics.areEqual(this.premierTodayLabel, dataLoaded.premierTodayLabel);
            }

            @NotNull
            public final Function2<RecommenderTrackingContent, RecommenderAnalyticsCardClickTypeInfo, Unit> getAnalyticsTrackAction() {
                return this.analyticsTrackAction;
            }

            @NotNull
            public final Function1<Action.DeepLink, Unit> getBundleBannerTap() {
                return this.bundleBannerTap;
            }

            @Nullable
            public final List<RecommenderLLBundleBannerSectionContent> getBundleBannersContent() {
                return this.bundleBannersContent;
            }

            @NotNull
            public final Function1<String, Unit> getOnBundleRemoved() {
                return this.onBundleRemoved;
            }

            @NotNull
            public final Function2<RecommenderGeniePlusPurchaseReminderSection.ReminderType, String, Unit> getOnGpReminderCardTapped() {
                return this.onGpReminderCardTapped;
            }

            @NotNull
            public final Function1<Action.DeepLink, Unit> getOnPremierBannerTap() {
                return this.onPremierBannerTap;
            }

            @NotNull
            public final Function1<String, Unit> getOnRACardRemoveTapped() {
                return this.onRACardRemoveTapped;
            }

            @NotNull
            public final Function1<Action.DeepLink, Unit> getOnRACardTapped() {
                return this.onRACardTapped;
            }

            @NotNull
            public final Function0<Unit> getOnRemoveActionTapped() {
                return this.onRemoveActionTapped;
            }

            @Nullable
            public final RecommenderPlanDataContent getPlanData() {
                return this.planData;
            }

            @Nullable
            public final List<RecommenderPremierBannerSectionContent> getPremierPassBannersContent() {
                return this.premierPassBannersContent;
            }

            @Nullable
            public final TextWithAccessibility getPremierTodayLabel() {
                return this.premierTodayLabel;
            }

            @NotNull
            public final List<RecommenderRAActivityContent> getRecommendedActivities() {
                return this.recommendedActivities;
            }

            @Nullable
            public final RecommenderReminderCardContent getRecommenderCardContent() {
                return this.recommenderCardContent;
            }

            @NotNull
            public final RecommenderGenieDay getRecommenderGenieDay() {
                return this.recommenderGenieDay;
            }

            @NotNull
            public final String getSelectedFormattedDate() {
                return this.selectedFormattedDate;
            }

            public int hashCode() {
                int iHashCode = this.recommenderGenieDay.hashCode() * 31;
                RecommenderReminderCardContent recommenderReminderCardContent = this.recommenderCardContent;
                int iHashCode2 = (((((((((((((((iHashCode + (recommenderReminderCardContent == null ? 0 : recommenderReminderCardContent.hashCode())) * 31) + this.onGpReminderCardTapped.hashCode()) * 31) + this.onRemoveActionTapped.hashCode()) * 31) + this.analyticsTrackAction.hashCode()) * 31) + this.onRACardTapped.hashCode()) * 31) + this.onRACardRemoveTapped.hashCode()) * 31) + this.recommendedActivities.hashCode()) * 31) + this.selectedFormattedDate.hashCode()) * 31;
                List<RecommenderLLBundleBannerSectionContent> list = this.bundleBannersContent;
                int iHashCode3 = (((((iHashCode2 + (list == null ? 0 : list.hashCode())) * 31) + this.bundleBannerTap.hashCode()) * 31) + this.onBundleRemoved.hashCode()) * 31;
                List<RecommenderPremierBannerSectionContent> list2 = this.premierPassBannersContent;
                int iHashCode4 = (((iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31) + this.onPremierBannerTap.hashCode()) * 31;
                RecommenderPlanDataContent recommenderPlanDataContent = this.planData;
                int iHashCode5 = (iHashCode4 + (recommenderPlanDataContent == null ? 0 : recommenderPlanDataContent.hashCode())) * 31;
                TextWithAccessibility textWithAccessibility = this.premierTodayLabel;
                return iHashCode5 + (textWithAccessibility != null ? textWithAccessibility.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "DataLoaded(recommenderGenieDay=" + this.recommenderGenieDay + ", recommenderCardContent=" + this.recommenderCardContent + ", onGpReminderCardTapped=" + this.onGpReminderCardTapped + ", onRemoveActionTapped=" + this.onRemoveActionTapped + ", analyticsTrackAction=" + this.analyticsTrackAction + ", onRACardTapped=" + this.onRACardTapped + ", onRACardRemoveTapped=" + this.onRACardRemoveTapped + ", recommendedActivities=" + this.recommendedActivities + ", selectedFormattedDate=" + this.selectedFormattedDate + ", bundleBannersContent=" + this.bundleBannersContent + ", bundleBannerTap=" + this.bundleBannerTap + ", onBundleRemoved=" + this.onBundleRemoved + ", premierPassBannersContent=" + this.premierPassBannersContent + ", onPremierBannerTap=" + this.onPremierBannerTap + ", planData=" + this.planData + ", premierTodayLabel=" + this.premierTodayLabel + ")";
            }

            public /* synthetic */ DataLoaded(RecommenderGenieDay recommenderGenieDay, RecommenderReminderCardContent recommenderReminderCardContent, Function2 function2, Function0 function0, Function2 function3, Function1 function1, Function1 function4, List list, String str, List list2, Function1 function5, Function1 function6, List list3, Function1 function7, RecommenderPlanDataContent recommenderPlanDataContent, TextWithAccessibility textWithAccessibility, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(recommenderGenieDay, recommenderReminderCardContent, function2, function0, function3, function1, function4, list, str, list2, function5, function6, list3, function7, recommenderPlanDataContent, (i & 32768) != 0 ? null : textWithAccessibility);
            }
        }
    }
}
