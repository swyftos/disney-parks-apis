package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: classes5.dex */
public final class PremiumEntitlementItemEntityInserter_Factory implements jm0.e<PremiumEntitlementItemEntityInserter> {
    private final jm0.j<GuestDao> guestDaoProvider;
    private final jm0.j<ItineraryFacilityItemDao> itineraryFacilityItemDaoProvider;
    private final jm0.j<PremiumEntitlementItemDao> premiumEntitlementItemDaoProvider;

    private PremiumEntitlementItemEntityInserter_Factory(jm0.j<GuestDao> jVar, jm0.j<ItineraryFacilityItemDao> jVar2, jm0.j<PremiumEntitlementItemDao> jVar3) {
        this.guestDaoProvider = jVar;
        this.itineraryFacilityItemDaoProvider = jVar2;
        this.premiumEntitlementItemDaoProvider = jVar3;
    }

    public static PremiumEntitlementItemEntityInserter_Factory create(jm0.j<GuestDao> jVar, jm0.j<ItineraryFacilityItemDao> jVar2, jm0.j<PremiumEntitlementItemDao> jVar3) {
        return new PremiumEntitlementItemEntityInserter_Factory(jVar, jVar2, jVar3);
    }

    public static PremiumEntitlementItemEntityInserter newInstance(GuestDao guestDao, ItineraryFacilityItemDao itineraryFacilityItemDao, PremiumEntitlementItemDao premiumEntitlementItemDao) {
        return new PremiumEntitlementItemEntityInserter(guestDao, itineraryFacilityItemDao, premiumEntitlementItemDao);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PremiumEntitlementItemEntityInserter m59get() {
        return newInstance((GuestDao) this.guestDaoProvider.get(), (ItineraryFacilityItemDao) this.itineraryFacilityItemDaoProvider.get(), (PremiumEntitlementItemDao) this.premiumEntitlementItemDaoProvider.get());
    }
}
