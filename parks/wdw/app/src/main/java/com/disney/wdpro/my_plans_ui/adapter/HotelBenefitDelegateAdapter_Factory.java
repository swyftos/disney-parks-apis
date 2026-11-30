package com.disney.wdpro.my_plans_ui.adapter;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository;
import com.disney.wdpro.my_plans_ui.manager.MyPlansManager;
import com.disney.wdpro.service.business.DestinationCode;

/* JADX INFO: loaded from: classes10.dex */
public final class HotelBenefitDelegateAdapter_Factory implements jm0.e<HotelBenefitDelegateAdapter> {
    private final jm0.j<DestinationCode> destinationCodeProvider;
    private final jm0.j<MyPlansManager> myPlansManagerProvider;
    private final jm0.j<MyPlansRepository> myPlansRepositoryProvider;
    private final jm0.j<x> timeProvider;

    private HotelBenefitDelegateAdapter_Factory(jm0.j<x> jVar, jm0.j<MyPlansManager> jVar2, jm0.j<MyPlansRepository> jVar3, jm0.j<DestinationCode> jVar4) {
        this.timeProvider = jVar;
        this.myPlansManagerProvider = jVar2;
        this.myPlansRepositoryProvider = jVar3;
        this.destinationCodeProvider = jVar4;
    }

    public static HotelBenefitDelegateAdapter_Factory create(jm0.j<x> jVar, jm0.j<MyPlansManager> jVar2, jm0.j<MyPlansRepository> jVar3, jm0.j<DestinationCode> jVar4) {
        return new HotelBenefitDelegateAdapter_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static HotelBenefitDelegateAdapter newInstance(x xVar, MyPlansManager myPlansManager, MyPlansRepository myPlansRepository) {
        return new HotelBenefitDelegateAdapter(xVar, myPlansManager, myPlansRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HotelBenefitDelegateAdapter m187get() {
        HotelBenefitDelegateAdapter hotelBenefitDelegateAdapterNewInstance = newInstance((x) this.timeProvider.get(), (MyPlansManager) this.myPlansManagerProvider.get(), (MyPlansRepository) this.myPlansRepositoryProvider.get());
        HotelBenefitDelegateAdapter_MembersInjector.injectDestinationCode(hotelBenefitDelegateAdapterNewInstance, (DestinationCode) this.destinationCodeProvider.get());
        return hotelBenefitDelegateAdapterNewInstance;
    }
}
