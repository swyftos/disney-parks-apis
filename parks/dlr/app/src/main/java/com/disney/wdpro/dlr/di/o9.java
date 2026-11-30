package com.disney.wdpro.dlr.di;

import com.disney.wdpro.dlr.settings.DLRSecretConfig;
import com.disney.wdpro.photopasslib.config.PhotoPassSecretConfig;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class o9 implements tk0.e<PhotoPassSecretConfig> {
    private final tk0.j<DLRSecretConfig> dlrSecretConfigProvider;
    private final l9 module;

    private o9(l9 l9Var, tk0.j<DLRSecretConfig> jVar) {
        this.module = l9Var;
        this.dlrSecretConfigProvider = jVar;
    }

    public static o9 a(l9 l9Var, tk0.j<DLRSecretConfig> jVar) {
        return new o9(l9Var, jVar);
    }

    public static PhotoPassSecretConfig c(l9 l9Var, DLRSecretConfig dLRSecretConfig) {
        return (PhotoPassSecretConfig) tk0.i.e(l9Var.d(dLRSecretConfig));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public PhotoPassSecretConfig get() {
        return c(this.module, (DLRSecretConfig) this.dlrSecretConfigProvider.get());
    }
}
