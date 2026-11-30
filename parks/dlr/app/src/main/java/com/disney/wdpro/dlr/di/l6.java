package com.disney.wdpro.dlr.di;

import android.content.Context;
import com.disney.wdpro.locationservices.location_regions.configuration.LocationRegionsConfiguration;
import com.disney.wdpro.magicble.settings.LocationRegionsSecretConfig;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class l6 implements tk0.e<LocationRegionsConfiguration> {
    private final tk0.j<com.disney.wdpro.park.analytics.i> appInstanceIdProvider;
    private final tk0.j<Context> contextProvider;
    private final tk0.j<LocationRegionsSecretConfig> locationRegionsSecretConfigProvider;
    private final j6 module;

    private l6(j6 j6Var, tk0.j<Context> jVar, tk0.j<LocationRegionsSecretConfig> jVar2, tk0.j<com.disney.wdpro.park.analytics.i> jVar3) {
        this.module = j6Var;
        this.contextProvider = jVar;
        this.locationRegionsSecretConfigProvider = jVar2;
        this.appInstanceIdProvider = jVar3;
    }

    public static l6 a(j6 j6Var, tk0.j<Context> jVar, tk0.j<LocationRegionsSecretConfig> jVar2, tk0.j<com.disney.wdpro.park.analytics.i> jVar3) {
        return new l6(j6Var, jVar, jVar2, jVar3);
    }

    public static LocationRegionsConfiguration c(j6 j6Var, Context context, LocationRegionsSecretConfig locationRegionsSecretConfig, com.disney.wdpro.park.analytics.i iVar) {
        return (LocationRegionsConfiguration) tk0.i.e(j6Var.b(context, locationRegionsSecretConfig, iVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LocationRegionsConfiguration get() {
        return c(this.module, (Context) this.contextProvider.get(), (LocationRegionsSecretConfig) this.locationRegionsSecretConfigProvider.get(), (com.disney.wdpro.park.analytics.i) this.appInstanceIdProvider.get());
    }
}
