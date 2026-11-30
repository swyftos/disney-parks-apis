package com.disney.wdpro.opp.dine.di;

import com.disney.wdpro.opp.dine.data.services.order.moo.MobileOrderApiClient;
import com.disney.wdpro.opp.dine.data.services.order.moo.MobileOrderApiClientImpl;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineModule_ProvideDinePlanApiClientFactory implements tk0.e<MobileOrderApiClient> {
    private final tk0.j<MobileOrderApiClientImpl> implProvider;
    private final OppDineModule module;

    private OppDineModule_ProvideDinePlanApiClientFactory(OppDineModule oppDineModule, tk0.j<MobileOrderApiClientImpl> jVar) {
        this.module = oppDineModule;
        this.implProvider = jVar;
    }

    public static OppDineModule_ProvideDinePlanApiClientFactory create(OppDineModule oppDineModule, tk0.j<MobileOrderApiClientImpl> jVar) {
        return new OppDineModule_ProvideDinePlanApiClientFactory(oppDineModule, jVar);
    }

    public static MobileOrderApiClient provideDinePlanApiClient(OppDineModule oppDineModule, MobileOrderApiClientImpl mobileOrderApiClientImpl) {
        return (MobileOrderApiClient) tk0.i.e(oppDineModule.provideDinePlanApiClient(mobileOrderApiClientImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderApiClient m1259get() {
        return provideDinePlanApiClient(this.module, (MobileOrderApiClientImpl) this.implProvider.get());
    }
}
