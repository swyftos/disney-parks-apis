package com.disney.wdpro.facilityui.datasources.fetchers;

import java.util.List;
import kotlinx.coroutines.l0;
import ro.a0;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class b implements tk0.e<a> {
    private final tk0.j<l0> backgroundDispatcherProvider;
    private final tk0.j<com.disney.wdpro.facilityui.manager.n> facilityManagerProvider;
    private final tk0.j<List<a0>> propertiesProvider;

    private b(tk0.j<com.disney.wdpro.facilityui.manager.n> jVar, tk0.j<List<a0>> jVar2, tk0.j<l0> jVar3) {
        this.facilityManagerProvider = jVar;
        this.propertiesProvider = jVar2;
        this.backgroundDispatcherProvider = jVar3;
    }

    public static b a(tk0.j<com.disney.wdpro.facilityui.manager.n> jVar, tk0.j<List<a0>> jVar2, tk0.j<l0> jVar3) {
        return new b(jVar, jVar2, jVar3);
    }

    public static a c(com.disney.wdpro.facilityui.manager.n nVar, List<a0> list, l0 l0Var) {
        return new a(nVar, list, l0Var);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((com.disney.wdpro.facilityui.manager.n) this.facilityManagerProvider.get(), (List) this.propertiesProvider.get(), (l0) this.backgroundDispatcherProvider.get());
    }
}
