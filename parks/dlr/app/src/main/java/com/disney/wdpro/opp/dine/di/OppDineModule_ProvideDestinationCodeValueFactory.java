package com.disney.wdpro.opp.dine.di;

import com.disney.wdpro.service.business.DestinationCode;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineModule_ProvideDestinationCodeValueFactory implements tk0.e<String> {
    private final tk0.j<DestinationCode> destinationCodeProvider;
    private final OppDineModule module;

    private OppDineModule_ProvideDestinationCodeValueFactory(OppDineModule oppDineModule, tk0.j<DestinationCode> jVar) {
        this.module = oppDineModule;
        this.destinationCodeProvider = jVar;
    }

    public static OppDineModule_ProvideDestinationCodeValueFactory create(OppDineModule oppDineModule, tk0.j<DestinationCode> jVar) {
        return new OppDineModule_ProvideDestinationCodeValueFactory(oppDineModule, jVar);
    }

    public static String provideDestinationCodeValue(OppDineModule oppDineModule, DestinationCode destinationCode) {
        return (String) tk0.i.e(oppDineModule.provideDestinationCodeValue(destinationCode));
    }

    public String get() {
        return provideDestinationCodeValue(this.module, (DestinationCode) this.destinationCodeProvider.get());
    }
}
