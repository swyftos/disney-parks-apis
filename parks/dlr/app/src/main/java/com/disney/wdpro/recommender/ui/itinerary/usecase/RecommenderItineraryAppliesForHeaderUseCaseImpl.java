package com.disney.wdpro.recommender.ui.itinerary.usecase;

import com.disney.wdpro.recommender.services.model.DateTimeRange;
import com.disney.wdpro.recommender.services.model.ItineraryItem;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0096\u0002¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/usecase/RecommenderItineraryAppliesForHeaderUseCaseImpl;", "Lcom/disney/wdpro/recommender/ui/itinerary/usecase/RecommenderItineraryAppliesForHeaderUseCase;", "<init>", "()V", "invoke", "", "itinerary", "Lcom/disney/wdpro/recommender/services/model/ItineraryItem;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class RecommenderItineraryAppliesForHeaderUseCaseImpl implements RecommenderItineraryAppliesForHeaderUseCase {
    public static final int $stable = 0;

    @Inject
    public RecommenderItineraryAppliesForHeaderUseCaseImpl() {
    }

    @Override // com.disney.wdpro.recommender.ui.itinerary.usecase.RecommenderItineraryAppliesForHeaderUseCase
    public boolean invoke(@Nullable ItineraryItem itinerary) {
        if ((itinerary != null ? itinerary.getItemType() : null) != ItineraryItem.ItemType.NON_STANDARD) {
            return true;
        }
        if (Intrinsics.areEqual(itinerary.getMultipleParks(), Boolean.TRUE)) {
            return false;
        }
        DateTimeRange arrivalTimeRange = itinerary.getArrivalTimeRange();
        if ((arrivalTimeRange != null ? arrivalTimeRange.getStartTime() : null) == null) {
            return false;
        }
        DateTimeRange arrivalTimeRange2 = itinerary.getArrivalTimeRange();
        return (arrivalTimeRange2 != null ? arrivalTimeRange2.getEndTime() : null) != null;
    }
}
