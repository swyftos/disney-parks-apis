package com.disney.wdpro.dlr.di;

import com.disney.wdpro.apcommerce.APCommerceConfiguration;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class l implements tk0.e<APCommerceConfiguration> {
    private final tk0.j<com.disney.wdpro.dlr.a> apCommerceConfigurationImplProvider;
    private final a module;

    private l(a aVar, tk0.j<com.disney.wdpro.dlr.a> jVar) {
        this.module = aVar;
        this.apCommerceConfigurationImplProvider = jVar;
    }

    public static l a(a aVar, tk0.j<com.disney.wdpro.dlr.a> jVar) {
        return new l(aVar, jVar);
    }

    public static APCommerceConfiguration c(a aVar, com.disney.wdpro.dlr.a aVar2) {
        return (APCommerceConfiguration) tk0.i.e(aVar.k(aVar2));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public APCommerceConfiguration get() {
        return c(this.module, (com.disney.wdpro.dlr.a) this.apCommerceConfigurationImplProvider.get());
    }
}
