package com.disney.wdpro.dlr.di;

import com.disney.wdpro.secommerce.SpecialEventCommerceConfiguration;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class o implements tk0.e<SpecialEventCommerceConfiguration> {
    private final a module;
    private final tk0.j<la> specialEventsCommerceConfigurationProvider;

    private o(a aVar, tk0.j<la> jVar) {
        this.module = aVar;
        this.specialEventsCommerceConfigurationProvider = jVar;
    }

    public static o a(a aVar, tk0.j<la> jVar) {
        return new o(aVar, jVar);
    }

    public static SpecialEventCommerceConfiguration c(a aVar, la laVar) {
        return (SpecialEventCommerceConfiguration) tk0.i.e(aVar.n(laVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public SpecialEventCommerceConfiguration get() {
        return c(this.module, (la) this.specialEventsCommerceConfigurationProvider.get());
    }
}
