package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.locationservices.location_regions.services.environment.LocationRegionsEnvironment;

/* JADX INFO: loaded from: classes32.dex */
public final class e7 implements jm0.e<LocationRegionsEnvironment> {
    private final jm0.j<com.disney.wdpro.android.mdx.application.settings.e> environmentProvider;
    private final b7 module;

    private e7(b7 b7Var, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar) {
        this.module = b7Var;
        this.environmentProvider = jVar;
    }

    public static e7 a(b7 b7Var, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar) {
        return new e7(b7Var, jVar);
    }

    public static LocationRegionsEnvironment c(b7 b7Var, com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return (LocationRegionsEnvironment) jm0.i.e(b7Var.c(eVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LocationRegionsEnvironment get() {
        return c(this.module, (com.disney.wdpro.android.mdx.application.settings.e) this.environmentProvider.get());
    }
}
