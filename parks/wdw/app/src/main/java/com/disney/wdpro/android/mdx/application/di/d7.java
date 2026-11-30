package com.disney.wdpro.android.mdx.application.di;

import android.content.Context;
import com.disney.wdpro.locationservices.location_regions.configuration.LocationRegionsConfiguration;
import com.disney.wdpro.magicble.settings.LocationRegionsSecretConfig;

/* JADX INFO: loaded from: classes32.dex */
public final class d7 implements jm0.e<LocationRegionsConfiguration> {
    private final jm0.j<com.disney.wdpro.park.analytics.i> appInstanceIdProvider;
    private final jm0.j<Context> contextProvider;
    private final jm0.j<LocationRegionsSecretConfig> locationRegionsSecretConfigProvider;
    private final b7 module;

    private d7(b7 b7Var, jm0.j<Context> jVar, jm0.j<LocationRegionsSecretConfig> jVar2, jm0.j<com.disney.wdpro.park.analytics.i> jVar3) {
        this.module = b7Var;
        this.contextProvider = jVar;
        this.locationRegionsSecretConfigProvider = jVar2;
        this.appInstanceIdProvider = jVar3;
    }

    public static d7 a(b7 b7Var, jm0.j<Context> jVar, jm0.j<LocationRegionsSecretConfig> jVar2, jm0.j<com.disney.wdpro.park.analytics.i> jVar3) {
        return new d7(b7Var, jVar, jVar2, jVar3);
    }

    public static LocationRegionsConfiguration c(b7 b7Var, Context context, LocationRegionsSecretConfig locationRegionsSecretConfig, com.disney.wdpro.park.analytics.i iVar) {
        return (LocationRegionsConfiguration) jm0.i.e(b7Var.b(context, locationRegionsSecretConfig, iVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LocationRegionsConfiguration get() {
        return c(this.module, (Context) this.contextProvider.get(), (LocationRegionsSecretConfig) this.locationRegionsSecretConfigProvider.get(), (com.disney.wdpro.park.analytics.i) this.appInstanceIdProvider.get());
    }
}
