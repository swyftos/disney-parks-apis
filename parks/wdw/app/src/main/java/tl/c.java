package tl;

import com.disney.wdpro.dine.host.DineItineraryCacheManager;
import com.disney.wdpro.itinerary_cache.domain.interactor.InsertItineraryItemsInteractor;
import com.disney.wdpro.itinerary_cache.domain.interactor.LoadItineraryItemsInteractor;
import com.disney.wdpro.itinerary_cache.domain.interactor.SoftDeleteItineraryItemInteractor;
import com.disney.wdpro.itinerary_cache.domain.interactor.UpdateItineraryItemInteractor;
import com.disney.wdpro.itinerary_cache.domain.interactor.transaction.InsertItineraryItemsTransaction;
import com.disney.wdpro.itinerary_cache.domain.interactor.transaction.SoftDeleteItineraryItemTransaction;
import com.disney.wdpro.itinerary_cache.domain.interactor.transaction.UpdateItineraryItemTransaction;
import com.disney.wdpro.service.business.ItineraryType;
import com.disney.wdpro.service.model.itinerary.ItineraryItem;
import com.google.common.collect.q1;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes32.dex */
public class c implements DineItineraryCacheManager {
    private final InsertItineraryItemsInteractor insertItineraryItemsInteractor;
    private final LoadItineraryItemsInteractor loadItineraryItemsInteractor;
    private final SoftDeleteItineraryItemInteractor softDeleteItineraryItemInteractor;
    private final UpdateItineraryItemInteractor updateItineraryItemInteractor;

    @Inject
    public c(InsertItineraryItemsInteractor insertItineraryItemsInteractor, UpdateItineraryItemInteractor updateItineraryItemInteractor, SoftDeleteItineraryItemInteractor softDeleteItineraryItemInteractor, LoadItineraryItemsInteractor loadItineraryItemsInteractor) {
        this.insertItineraryItemsInteractor = insertItineraryItemsInteractor;
        this.updateItineraryItemInteractor = updateItineraryItemInteractor;
        this.softDeleteItineraryItemInteractor = softDeleteItineraryItemInteractor;
        this.loadItineraryItemsInteractor = loadItineraryItemsInteractor;
    }

    public void insertItineraryItem(List<ItineraryItem> list) {
        this.insertItineraryItemsInteractor.execute(new InsertItineraryItemsTransaction.Builder(list).build());
    }

    public ItineraryItem retrieveItineraryItem(String str) {
        return this.loadItineraryItemsInteractor.getPlanFromCache(ItineraryType.DINING_ITINERARY_TYPE, str);
    }

    public void softDeleteItineraryItem(String str) {
        this.softDeleteItineraryItemInteractor.execute(new SoftDeleteItineraryItemTransaction.Builder(q1.l(new String[]{str})).build());
    }

    public void updateItineraryItem(ItineraryItem itineraryItem, ItineraryItem itineraryItem2) {
        this.updateItineraryItemInteractor.execute(new UpdateItineraryItemTransaction.Builder(itineraryItem, itineraryItem2).build());
    }
}
