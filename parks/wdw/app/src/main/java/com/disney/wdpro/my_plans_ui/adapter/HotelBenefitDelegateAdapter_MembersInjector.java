package com.disney.wdpro.my_plans_ui.adapter;

import com.disney.wdpro.service.business.DestinationCode;

/* JADX INFO: loaded from: classes10.dex */
public final class HotelBenefitDelegateAdapter_MembersInjector implements im0.b<HotelBenefitDelegateAdapter> {
    private final jm0.j<DestinationCode> destinationCodeProvider;

    private HotelBenefitDelegateAdapter_MembersInjector(jm0.j<DestinationCode> jVar) {
        this.destinationCodeProvider = jVar;
    }

    public static im0.b<HotelBenefitDelegateAdapter> create(jm0.j<DestinationCode> jVar) {
        return new HotelBenefitDelegateAdapter_MembersInjector(jVar);
    }

    public static void injectDestinationCode(HotelBenefitDelegateAdapter hotelBenefitDelegateAdapter, DestinationCode destinationCode) {
        hotelBenefitDelegateAdapter.destinationCode = destinationCode;
    }

    public void injectMembers(HotelBenefitDelegateAdapter hotelBenefitDelegateAdapter) {
        injectDestinationCode(hotelBenefitDelegateAdapter, (DestinationCode) this.destinationCodeProvider.get());
    }
}
