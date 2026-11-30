package com.disney.wdpro.my_plans_ui.adapter;

import com.disney.wdpro.service.business.DestinationCode;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class HotelBenefitDelegateAdapter_MembersInjector implements sk0.b<HotelBenefitDelegateAdapter> {
    private final tk0.j<DestinationCode> destinationCodeProvider;

    private HotelBenefitDelegateAdapter_MembersInjector(tk0.j<DestinationCode> jVar) {
        this.destinationCodeProvider = jVar;
    }

    public static sk0.b<HotelBenefitDelegateAdapter> create(tk0.j<DestinationCode> jVar) {
        return new HotelBenefitDelegateAdapter_MembersInjector(jVar);
    }

    public static void injectDestinationCode(HotelBenefitDelegateAdapter hotelBenefitDelegateAdapter, DestinationCode destinationCode) {
        hotelBenefitDelegateAdapter.destinationCode = destinationCode;
    }

    public void injectMembers(HotelBenefitDelegateAdapter hotelBenefitDelegateAdapter) {
        injectDestinationCode(hotelBenefitDelegateAdapter, (DestinationCode) this.destinationCodeProvider.get());
    }
}
