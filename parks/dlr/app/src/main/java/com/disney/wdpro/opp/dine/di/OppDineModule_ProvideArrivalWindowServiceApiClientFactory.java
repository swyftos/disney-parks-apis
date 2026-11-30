package com.disney.wdpro.opp.dine.di;

import com.disney.wdpro.opp.dine.data.services.arrival.ArrivalWindowServiceApiClient;
import com.disney.wdpro.opp.dine.data.services.arrival.ArrivalWindowServiceApiClientImpl;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineModule_ProvideArrivalWindowServiceApiClientFactory implements tk0.e<ArrivalWindowServiceApiClient> {
    private final tk0.j<ArrivalWindowServiceApiClientImpl> implProvider;
    private final OppDineModule module;

    private OppDineModule_ProvideArrivalWindowServiceApiClientFactory(OppDineModule oppDineModule, tk0.j<ArrivalWindowServiceApiClientImpl> jVar) {
        this.module = oppDineModule;
        this.implProvider = jVar;
    }

    public static OppDineModule_ProvideArrivalWindowServiceApiClientFactory create(OppDineModule oppDineModule, tk0.j<ArrivalWindowServiceApiClientImpl> jVar) {
        return new OppDineModule_ProvideArrivalWindowServiceApiClientFactory(oppDineModule, jVar);
    }

    public static ArrivalWindowServiceApiClient provideArrivalWindowServiceApiClient(OppDineModule oppDineModule, ArrivalWindowServiceApiClientImpl arrivalWindowServiceApiClientImpl) {
        return (ArrivalWindowServiceApiClient) tk0.i.e(oppDineModule.provideArrivalWindowServiceApiClient(arrivalWindowServiceApiClientImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ArrivalWindowServiceApiClient m1255get() {
        return provideArrivalWindowServiceApiClient(this.module, (ArrivalWindowServiceApiClientImpl) this.implProvider.get());
    }
}
