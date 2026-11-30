package com.disney.wdpro.opp.dine.di;

import com.disney.wdpro.opp.dine.util.OppTimeFormatter;
import com.disney.wdpro.opp.dine.util.OppTimeFormatterImpl;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineModule_ProvideOppTimeUtilsWrapperFactory implements tk0.e<OppTimeFormatter> {
    private final tk0.j<OppTimeFormatterImpl> implProvider;
    private final OppDineModule module;

    private OppDineModule_ProvideOppTimeUtilsWrapperFactory(OppDineModule oppDineModule, tk0.j<OppTimeFormatterImpl> jVar) {
        this.module = oppDineModule;
        this.implProvider = jVar;
    }

    public static OppDineModule_ProvideOppTimeUtilsWrapperFactory create(OppDineModule oppDineModule, tk0.j<OppTimeFormatterImpl> jVar) {
        return new OppDineModule_ProvideOppTimeUtilsWrapperFactory(oppDineModule, jVar);
    }

    public static OppTimeFormatter provideOppTimeUtilsWrapper(OppDineModule oppDineModule, OppTimeFormatterImpl oppTimeFormatterImpl) {
        return (OppTimeFormatter) tk0.i.e(oppDineModule.provideOppTimeUtilsWrapper(oppTimeFormatterImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OppTimeFormatter m1266get() {
        return provideOppTimeUtilsWrapper(this.module, (OppTimeFormatterImpl) this.implProvider.get());
    }
}
