package com.disney.wdpro.itinerary_cache.domain.interactor;

import com.disney.wdpro.service.model.itinerary.ItineraryItem;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class ItineraryItemEntityInserter_Factory implements jm0.e<ItineraryItemEntityInserter> {
    private final jm0.j<ItineraryDatabase> databaseProvider;
    private final jm0.j<GuestDao> guestDaoProvider;
    private final jm0.j<Map<Class<? extends ItineraryItem>, BaseItineraryEntityInserter>> itemTransformerMapProvider;
    private final jm0.j<ItineraryCacheDao> itineraryCacheDaoProvider;

    private ItineraryItemEntityInserter_Factory(jm0.j<ItineraryDatabase> jVar, jm0.j<ItineraryCacheDao> jVar2, jm0.j<GuestDao> jVar3, jm0.j<Map<Class<? extends ItineraryItem>, BaseItineraryEntityInserter>> jVar4) {
        this.databaseProvider = jVar;
        this.itineraryCacheDaoProvider = jVar2;
        this.guestDaoProvider = jVar3;
        this.itemTransformerMapProvider = jVar4;
    }

    public static ItineraryItemEntityInserter_Factory create(jm0.j<ItineraryDatabase> jVar, jm0.j<ItineraryCacheDao> jVar2, jm0.j<GuestDao> jVar3, jm0.j<Map<Class<? extends ItineraryItem>, BaseItineraryEntityInserter>> jVar4) {
        return new ItineraryItemEntityInserter_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static ItineraryItemEntityInserter newInstance(ItineraryDatabase itineraryDatabase, ItineraryCacheDao itineraryCacheDao, GuestDao guestDao, Map<Class<? extends ItineraryItem>, BaseItineraryEntityInserter> map) {
        return new ItineraryItemEntityInserter(itineraryDatabase, itineraryCacheDao, guestDao, map);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ItineraryItemEntityInserter m52get() {
        return newInstance((ItineraryDatabase) this.databaseProvider.get(), (ItineraryCacheDao) this.itineraryCacheDaoProvider.get(), (GuestDao) this.guestDaoProvider.get(), (Map) this.itemTransformerMapProvider.get());
    }
}
