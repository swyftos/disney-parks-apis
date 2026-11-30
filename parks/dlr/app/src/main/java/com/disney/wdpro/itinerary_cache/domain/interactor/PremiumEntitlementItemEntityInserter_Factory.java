package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class PremiumEntitlementItemEntityInserter_Factory implements tk0.e<PremiumEntitlementItemEntityInserter> {
    private final tk0.j<GuestDao> guestDaoProvider;
    private final tk0.j<ItineraryFacilityItemDao> itineraryFacilityItemDaoProvider;
    private final tk0.j<PremiumEntitlementItemDao> premiumEntitlementItemDaoProvider;

    private PremiumEntitlementItemEntityInserter_Factory(tk0.j<GuestDao> jVar, tk0.j<ItineraryFacilityItemDao> jVar2, tk0.j<PremiumEntitlementItemDao> jVar3) {
        this.guestDaoProvider = jVar;
        this.itineraryFacilityItemDaoProvider = jVar2;
        this.premiumEntitlementItemDaoProvider = jVar3;
    }

    public static PremiumEntitlementItemEntityInserter_Factory create(tk0.j<GuestDao> jVar, tk0.j<ItineraryFacilityItemDao> jVar2, tk0.j<PremiumEntitlementItemDao> jVar3) {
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
