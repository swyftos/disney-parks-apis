package com.disney.wdpro.dlr.di;

import com.disney.wdpro.dlr.settings.DLRSecretConfig;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class ka implements tk0.e<rk.b> {
    private final tk0.j<DLRSecretConfig> configProvider;
    private final ja module;

    private ka(ja jaVar, tk0.j<DLRSecretConfig> jVar) {
        this.module = jaVar;
        this.configProvider = jVar;
    }

    public static ka a(ja jaVar, tk0.j<DLRSecretConfig> jVar) {
        return new ka(jaVar, jVar);
    }

    public static rk.b c(ja jaVar, DLRSecretConfig dLRSecretConfig) {
        return (rk.b) tk0.i.e(jaVar.a(dLRSecretConfig));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public rk.b get() {
        return c(this.module, (DLRSecretConfig) this.configProvider.get());
    }
}
