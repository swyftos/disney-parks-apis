package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.service.ItineraryConfiguration;

/* JADX INFO: loaded from: classes32.dex */
public final class m implements jm0.e<ItineraryConfiguration> {
    private final d module;
    private final jm0.j<com.disney.wdpro.park.settings.b0> tripExploreNavBarOmnibusConfigProvider;

    private m(d dVar, jm0.j<com.disney.wdpro.park.settings.b0> jVar) {
        this.module = dVar;
        this.tripExploreNavBarOmnibusConfigProvider = jVar;
    }

    public static m a(d dVar, jm0.j<com.disney.wdpro.park.settings.b0> jVar) {
        return new m(dVar, jVar);
    }

    public static ItineraryConfiguration c(d dVar, com.disney.wdpro.park.settings.b0 b0Var) {
        return (ItineraryConfiguration) jm0.i.e(dVar.i(b0Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ItineraryConfiguration get() {
        return c(this.module, (com.disney.wdpro.park.settings.b0) this.tripExploreNavBarOmnibusConfigProvider.get());
    }
}
