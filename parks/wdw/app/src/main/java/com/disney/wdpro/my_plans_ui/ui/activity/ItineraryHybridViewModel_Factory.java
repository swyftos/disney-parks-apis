package com.disney.wdpro.my_plans_ui.ui.activity;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: classes10.dex */
public final class ItineraryHybridViewModel_Factory implements jm0.e<ItineraryHybridViewModel> {
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<l0> ioDispatcherProvider;
    private final jm0.j<l0> mainDispatcherProvider;

    private ItineraryHybridViewModel_Factory(jm0.j<AuthenticationManager> jVar, jm0.j<l0> jVar2, jm0.j<l0> jVar3) {
        this.authenticationManagerProvider = jVar;
        this.ioDispatcherProvider = jVar2;
        this.mainDispatcherProvider = jVar3;
    }

    public static ItineraryHybridViewModel_Factory create(jm0.j<AuthenticationManager> jVar, jm0.j<l0> jVar2, jm0.j<l0> jVar3) {
        return new ItineraryHybridViewModel_Factory(jVar, jVar2, jVar3);
    }

    public static ItineraryHybridViewModel newInstance(AuthenticationManager authenticationManager, l0 l0Var, l0 l0Var2) {
        return new ItineraryHybridViewModel(authenticationManager, l0Var, l0Var2);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ItineraryHybridViewModel m275get() {
        return newInstance((AuthenticationManager) this.authenticationManagerProvider.get(), (l0) this.ioDispatcherProvider.get(), (l0) this.mainDispatcherProvider.get());
    }
}
