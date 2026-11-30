package com.disney.wdpro.recommender.ui.itinerary.factory;

import com.disney.wdpro.recommender.domain.genie_day.RecommenderGenieDay;
import com.disney.wdpro.recommender.domain.genie_day.RecommenderItinerary;
import com.disney.wdpro.recommender.ui.itinerary.model.RecommenderItinerarySummaryPark;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/factory/RecommenderItinerarySummaryParkStateFactory;", "", "<init>", "()V", "transformItinerarySummaryPark", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderItinerarySummaryPark;", "recommenderGenieDay", "Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderGenieDay;", "selectedFormattedDate", "", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class RecommenderItinerarySummaryParkStateFactory {
    public static final int $stable = 0;

    @Inject
    public RecommenderItinerarySummaryParkStateFactory() {
    }

    /* JADX WARN: Code duplicated, block: B:29:0x004f  */
    @NotNull
    public final RecommenderItinerarySummaryPark transformItinerarySummaryPark(@Nullable RecommenderGenieDay recommenderGenieDay, @NotNull String selectedFormattedDate) {
        boolean z;
        Boolean failureToLoadItinerary;
        String itineraryDate;
        Intrinsics.checkNotNullParameter(selectedFormattedDate, "selectedFormattedDate");
        RecommenderGenieDay.OnboardedPartyData onboardedPartyData = recommenderGenieDay != null ? recommenderGenieDay.getOnboardedPartyData() : null;
        RecommenderItinerary itinerary = recommenderGenieDay != null ? recommenderGenieDay.getItinerary() : null;
        Boolean hasOnboarded = onboardedPartyData != null ? onboardedPartyData.getHasOnboarded() : null;
        List items = itinerary != null ? itinerary.getItems() : null;
        if (items == null || items.isEmpty()) {
            List bundleBanners = recommenderGenieDay != null ? recommenderGenieDay.getBundleBanners() : null;
            if ((bundleBanners == null || bundleBanners.isEmpty()) && !Intrinsics.areEqual(hasOnboarded, Boolean.TRUE)) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        if (itinerary != null && (itineraryDate = itinerary.getItineraryDate()) != null && !StringsKt.isBlank(itineraryDate)) {
            selectedFormattedDate = itineraryDate;
        }
        String str = selectedFormattedDate;
        boolean zBooleanValue = false;
        if (itinerary != null && (failureToLoadItinerary = itinerary.getFailureToLoadItinerary()) != null) {
            zBooleanValue = failureToLoadItinerary.booleanValue();
        }
        return new RecommenderItinerarySummaryPark(hasOnboarded, str, zBooleanValue, z, onboardedPartyData != null ? onboardedPartyData.getEarliestOnboardedPartyParkId() : null);
    }
}
