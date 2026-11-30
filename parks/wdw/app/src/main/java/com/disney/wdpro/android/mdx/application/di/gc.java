package com.disney.wdpro.android.mdx.application.di;

import android.content.Context;
import com.disney.wdpro.opp.dine.common.MobileOrderEnvironment;
import com.disney.wdpro.opp.dine.settings.OppVenueNextSecretConfig;

/* JADX INFO: loaded from: classes32.dex */
public final class gc implements jm0.e<MobileOrderEnvironment> {
    private final jm0.j<com.disney.wdpro.commons.settings.b> appSettingsProvider;
    private final jm0.j<Context> contextProvider;
    private final cc module;
    private final jm0.j<OppVenueNextSecretConfig> oppVenueNextSecretConfigProvider;

    private gc(cc ccVar, jm0.j<Context> jVar, jm0.j<com.disney.wdpro.commons.settings.b> jVar2, jm0.j<OppVenueNextSecretConfig> jVar3) {
        this.module = ccVar;
        this.contextProvider = jVar;
        this.appSettingsProvider = jVar2;
        this.oppVenueNextSecretConfigProvider = jVar3;
    }

    public static gc a(cc ccVar, jm0.j<Context> jVar, jm0.j<com.disney.wdpro.commons.settings.b> jVar2, jm0.j<OppVenueNextSecretConfig> jVar3) {
        return new gc(ccVar, jVar, jVar2, jVar3);
    }

    public static MobileOrderEnvironment c(cc ccVar, Context context, com.disney.wdpro.commons.settings.b bVar, OppVenueNextSecretConfig oppVenueNextSecretConfig) {
        return (MobileOrderEnvironment) jm0.i.e(ccVar.h(context, bVar, oppVenueNextSecretConfig));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MobileOrderEnvironment get() {
        return c(this.module, (Context) this.contextProvider.get(), (com.disney.wdpro.commons.settings.b) this.appSettingsProvider.get(), (OppVenueNextSecretConfig) this.oppVenueNextSecretConfigProvider.get());
    }
}
