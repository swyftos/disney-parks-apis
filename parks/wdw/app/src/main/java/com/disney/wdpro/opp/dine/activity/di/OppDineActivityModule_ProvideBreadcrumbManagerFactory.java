package com.disney.wdpro.opp.dine.activity.di;

import jm0.e;
import jm0.i;
import jm0.j;
import up.a;
import up.b;

/* JADX INFO: loaded from: classes14.dex */
public final class OppDineActivityModule_ProvideBreadcrumbManagerFactory implements e<a> {
    private final j<b> implProvider;
    private final OppDineActivityModule module;

    private OppDineActivityModule_ProvideBreadcrumbManagerFactory(OppDineActivityModule oppDineActivityModule, j<b> jVar) {
        this.module = oppDineActivityModule;
        this.implProvider = jVar;
    }

    public static OppDineActivityModule_ProvideBreadcrumbManagerFactory create(OppDineActivityModule oppDineActivityModule, j<b> jVar) {
        return new OppDineActivityModule_ProvideBreadcrumbManagerFactory(oppDineActivityModule, jVar);
    }

    public static a provideBreadcrumbManager(OppDineActivityModule oppDineActivityModule, b bVar) {
        return (a) i.e(oppDineActivityModule.provideBreadcrumbManager(bVar));
    }

    public a get() {
        return provideBreadcrumbManager(this.module, (b) this.implProvider.get());
    }
}
