package com.disney.wdpro.recommender.ui.itinerary.temp;

import com.disney.wdpro.recommender.services.model.V1ItineraryResponse;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.service.model.itinerary.ItineraryItem;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Singleton
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/temp/RecommenderTempItineraryResponsePublisherImpl;", "Lcom/disney/wdpro/recommender/ui/itinerary/temp/RecommenderTempItineraryResponsePublisher;", "<init>", "()V", "publishItineraryResponse", "Lcom/disney/wdpro/recommender/ui/itinerary/temp/RecommenderTempItineraryResponsePublisher$RecommenderTempItineraryResponseEvent;", "itineraryResponse", "Lcom/disney/wdpro/recommender/services/model/V1ItineraryResponse;", "existingItineraryItemsResponse", "", "Lcom/disney/wdpro/service/model/itinerary/ItineraryItem;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class RecommenderTempItineraryResponsePublisherImpl implements RecommenderTempItineraryResponsePublisher {
    public static final int $stable = 0;

    @Inject
    public RecommenderTempItineraryResponsePublisherImpl() {
    }

    @Override // com.disney.wdpro.recommender.ui.itinerary.temp.RecommenderTempItineraryResponsePublisher
    @NotNull
    public RecommenderTempItineraryResponsePublisher.RecommenderTempItineraryResponseEvent publishItineraryResponse(@Nullable V1ItineraryResponse itineraryResponse, @NotNull List<? extends ItineraryItem> existingItineraryItemsResponse) {
        Intrinsics.checkNotNullParameter(existingItineraryItemsResponse, "existingItineraryItemsResponse");
        RecommenderTempItineraryResponsePublisher.RecommenderTempItineraryResponseEvent recommenderTempItineraryResponseEvent = new RecommenderTempItineraryResponsePublisher.RecommenderTempItineraryResponseEvent();
        recommenderTempItineraryResponseEvent.setResult(new RecommenderTempItineraryResponsePublisher.RecommenderTempItineraryResponseData(itineraryResponse, existingItineraryItemsResponse));
        return recommenderTempItineraryResponseEvent;
    }
}
