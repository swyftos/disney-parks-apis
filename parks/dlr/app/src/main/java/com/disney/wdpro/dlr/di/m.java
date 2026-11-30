package com.disney.wdpro.dlr.di;

import com.disney.wdpro.commerce.admissionsoverview.AdmissionOverviewConfiguration;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class m implements tk0.e<AdmissionOverviewConfiguration> {
    private final a module;
    private final tk0.j<la> specialEventsCommerceConfigurationProvider;

    private m(a aVar, tk0.j<la> jVar) {
        this.module = aVar;
        this.specialEventsCommerceConfigurationProvider = jVar;
    }

    public static m a(a aVar, tk0.j<la> jVar) {
        return new m(aVar, jVar);
    }

    public static AdmissionOverviewConfiguration c(a aVar, la laVar) {
        return (AdmissionOverviewConfiguration) tk0.i.e(aVar.l(laVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public AdmissionOverviewConfiguration get() {
        return c(this.module, (la) this.specialEventsCommerceConfigurationProvider.get());
    }
}
