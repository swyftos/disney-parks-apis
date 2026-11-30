package com.disney.wdpro.dlr.di;

import android.content.Context;
import com.disney.wdpro.opp.dine.common.MobileOrderEnvironment;
import com.disney.wdpro.opp.dine.settings.OppVenueNextSecretConfig;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class w8 implements tk0.e<MobileOrderEnvironment> {
    private final tk0.j<com.disney.wdpro.commons.settings.b> appSettingsProvider;
    private final tk0.j<Context> contextProvider;
    private final r8 module;
    private final tk0.j<OppVenueNextSecretConfig> oppVenueNextSecretConfigProvider;

    private w8(r8 r8Var, tk0.j<Context> jVar, tk0.j<com.disney.wdpro.commons.settings.b> jVar2, tk0.j<OppVenueNextSecretConfig> jVar3) {
        this.module = r8Var;
        this.contextProvider = jVar;
        this.appSettingsProvider = jVar2;
        this.oppVenueNextSecretConfigProvider = jVar3;
    }

    public static w8 a(r8 r8Var, tk0.j<Context> jVar, tk0.j<com.disney.wdpro.commons.settings.b> jVar2, tk0.j<OppVenueNextSecretConfig> jVar3) {
        return new w8(r8Var, jVar, jVar2, jVar3);
    }

    public static MobileOrderEnvironment c(r8 r8Var, Context context, com.disney.wdpro.commons.settings.b bVar, OppVenueNextSecretConfig oppVenueNextSecretConfig) {
        return (MobileOrderEnvironment) tk0.i.e(r8Var.h(context, bVar, oppVenueNextSecretConfig));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MobileOrderEnvironment get() {
        return c(this.module, (Context) this.contextProvider.get(), (com.disney.wdpro.commons.settings.b) this.appSettingsProvider.get(), (OppVenueNextSecretConfig) this.oppVenueNextSecretConfigProvider.get());
    }
}
