package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: classes5.dex */
public final class GeniePlusItemEntityInserter_Factory implements jm0.e<GeniePlusItemEntityInserter> {
    private final jm0.j<GeniePlusItemDao> geniePlusItemDaoProvider;
    private final jm0.j<GuestDao> guestDaoProvider;

    private GeniePlusItemEntityInserter_Factory(jm0.j<GuestDao> jVar, jm0.j<GeniePlusItemDao> jVar2) {
        this.guestDaoProvider = jVar;
        this.geniePlusItemDaoProvider = jVar2;
    }

    public static GeniePlusItemEntityInserter_Factory create(jm0.j<GuestDao> jVar, jm0.j<GeniePlusItemDao> jVar2) {
        return new GeniePlusItemEntityInserter_Factory(jVar, jVar2);
    }

    public static GeniePlusItemEntityInserter newInstance(GuestDao guestDao, GeniePlusItemDao geniePlusItemDao) {
        return new GeniePlusItemEntityInserter(guestDao, geniePlusItemDao);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GeniePlusItemEntityInserter m8get() {
        return newInstance((GuestDao) this.guestDaoProvider.get(), (GeniePlusItemDao) this.geniePlusItemDaoProvider.get());
    }
}
