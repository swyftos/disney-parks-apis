package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.android.mdx.models.finder.MapConfigurationProvider;

/* JADX INFO: loaded from: classes32.dex */
public final class q4 implements jm0.e<com.disney.wdpro.facilityui.maps.r> {
    private final jm0.j<MapConfigurationProvider> mapConfigurationProvider;
    private final k3 module;

    private q4(k3 k3Var, jm0.j<MapConfigurationProvider> jVar) {
        this.module = k3Var;
        this.mapConfigurationProvider = jVar;
    }

    public static q4 a(k3 k3Var, jm0.j<MapConfigurationProvider> jVar) {
        return new q4(k3Var, jVar);
    }

    public static com.disney.wdpro.facilityui.maps.r c(k3 k3Var, MapConfigurationProvider mapConfigurationProvider) {
        return (com.disney.wdpro.facilityui.maps.r) jm0.i.e(k3Var.J(mapConfigurationProvider));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.facilityui.maps.r get() {
        return c(this.module, (MapConfigurationProvider) this.mapConfigurationProvider.get());
    }
}
