package tl;

import com.disney.wdpro.itinerary_cache.domain.interactor.InsertItineraryItemsInteractor;
import com.disney.wdpro.itinerary_cache.domain.interactor.LoadItineraryItemsInteractor;
import com.disney.wdpro.itinerary_cache.domain.interactor.SoftDeleteItineraryItemInteractor;
import com.disney.wdpro.itinerary_cache.domain.interactor.UpdateItineraryItemInteractor;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes32.dex */
public final class d implements e<c> {
    private final j<InsertItineraryItemsInteractor> insertItineraryItemsInteractorProvider;
    private final j<LoadItineraryItemsInteractor> loadItineraryItemsInteractorProvider;
    private final j<SoftDeleteItineraryItemInteractor> softDeleteItineraryItemInteractorProvider;
    private final j<UpdateItineraryItemInteractor> updateItineraryItemInteractorProvider;

    private d(j<InsertItineraryItemsInteractor> jVar, j<UpdateItineraryItemInteractor> jVar2, j<SoftDeleteItineraryItemInteractor> jVar3, j<LoadItineraryItemsInteractor> jVar4) {
        this.insertItineraryItemsInteractorProvider = jVar;
        this.updateItineraryItemInteractorProvider = jVar2;
        this.softDeleteItineraryItemInteractorProvider = jVar3;
        this.loadItineraryItemsInteractorProvider = jVar4;
    }

    public static d a(j<InsertItineraryItemsInteractor> jVar, j<UpdateItineraryItemInteractor> jVar2, j<SoftDeleteItineraryItemInteractor> jVar3, j<LoadItineraryItemsInteractor> jVar4) {
        return new d(jVar, jVar2, jVar3, jVar4);
    }

    public static c c(InsertItineraryItemsInteractor insertItineraryItemsInteractor, UpdateItineraryItemInteractor updateItineraryItemInteractor, SoftDeleteItineraryItemInteractor softDeleteItineraryItemInteractor, LoadItineraryItemsInteractor loadItineraryItemsInteractor) {
        return new c(insertItineraryItemsInteractor, updateItineraryItemInteractor, softDeleteItineraryItemInteractor, loadItineraryItemsInteractor);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c get() {
        return c((InsertItineraryItemsInteractor) this.insertItineraryItemsInteractorProvider.get(), (UpdateItineraryItemInteractor) this.updateItineraryItemInteractorProvider.get(), (SoftDeleteItineraryItemInteractor) this.softDeleteItineraryItemInteractorProvider.get(), (LoadItineraryItemsInteractor) this.loadItineraryItemsInteractorProvider.get());
    }
}
