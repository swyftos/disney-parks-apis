package com.disney.wdpro.my_plans_ui.ui.activity;

import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class ItineraryHybridViewModel_Factory implements tk0.e<ItineraryHybridViewModel> {
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<l0> ioDispatcherProvider;
    private final tk0.j<l0> mainDispatcherProvider;

    private ItineraryHybridViewModel_Factory(tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar, tk0.j<l0> jVar2, tk0.j<l0> jVar3) {
        this.authenticationManagerProvider = jVar;
        this.ioDispatcherProvider = jVar2;
        this.mainDispatcherProvider = jVar3;
    }

    public static ItineraryHybridViewModel_Factory create(tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar, tk0.j<l0> jVar2, tk0.j<l0> jVar3) {
        return new ItineraryHybridViewModel_Factory(jVar, jVar2, jVar3);
    }

    public static ItineraryHybridViewModel newInstance(com.disney.wdpro.httpclient.authentication.f fVar, l0 l0Var, l0 l0Var2) {
        return new ItineraryHybridViewModel(fVar, l0Var, l0Var2);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ItineraryHybridViewModel m275get() {
        return newInstance((com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get(), (l0) this.ioDispatcherProvider.get(), (l0) this.mainDispatcherProvider.get());
    }
}
