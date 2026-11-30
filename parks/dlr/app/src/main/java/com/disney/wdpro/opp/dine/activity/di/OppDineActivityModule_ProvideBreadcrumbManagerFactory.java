package com.disney.wdpro.opp.dine.activity.di;

import ep.a;
import ep.b;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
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

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public a m971get() {
        return provideBreadcrumbManager(this.module, (b) this.implProvider.get());
    }
}
