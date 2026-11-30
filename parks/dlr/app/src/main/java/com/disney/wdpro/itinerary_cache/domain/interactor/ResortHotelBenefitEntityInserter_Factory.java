package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class ResortHotelBenefitEntityInserter_Factory implements tk0.e<ResortHotelBenefitEntityInserter> {
    private final tk0.j<GuestDao> guestDaoProvider;
    private final tk0.j<ItineraryFacilityItemDao> itineraryFacilityItemDaoProvider;
    private final tk0.j<ResortHotelBenefitItemDao> resortHotelBenefitItemDaoProvider;

    private ResortHotelBenefitEntityInserter_Factory(tk0.j<GuestDao> jVar, tk0.j<ItineraryFacilityItemDao> jVar2, tk0.j<ResortHotelBenefitItemDao> jVar3) {
        this.guestDaoProvider = jVar;
        this.itineraryFacilityItemDaoProvider = jVar2;
        this.resortHotelBenefitItemDaoProvider = jVar3;
    }

    public static ResortHotelBenefitEntityInserter_Factory create(tk0.j<GuestDao> jVar, tk0.j<ItineraryFacilityItemDao> jVar2, tk0.j<ResortHotelBenefitItemDao> jVar3) {
        return new ResortHotelBenefitEntityInserter_Factory(jVar, jVar2, jVar3);
    }

    public static ResortHotelBenefitEntityInserter newInstance(GuestDao guestDao, ItineraryFacilityItemDao itineraryFacilityItemDao, ResortHotelBenefitItemDao resortHotelBenefitItemDao) {
        return new ResortHotelBenefitEntityInserter(guestDao, itineraryFacilityItemDao, resortHotelBenefitItemDao);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ResortHotelBenefitEntityInserter m60get() {
        return newInstance((GuestDao) this.guestDaoProvider.get(), (ItineraryFacilityItemDao) this.itineraryFacilityItemDaoProvider.get(), (ResortHotelBenefitItemDao) this.resortHotelBenefitItemDaoProvider.get());
    }
}
