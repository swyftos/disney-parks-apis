package com.disney.wdpro.dlr.di;

import android.content.Context;
import com.disney.wdpro.dlr.settings.DLREnvironmentInstanceCreator;
import com.disney.wdpro.dlr.settings.DLRSecretConfig;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class j4 implements tk0.e<com.disney.wdpro.commons.settings.b> {
    private final tk0.j<Context> contextProvider;
    private final tk0.j<lm.f> decryptionHandlerProvider;
    private final tk0.j<DLREnvironmentInstanceCreator> dlrEnvironmentInstanceCreatorProvider;
    private final tk0.j<DLRSecretConfig> dlrSecretConfigProvider;
    private final a4 module;

    private j4(a4 a4Var, tk0.j<Context> jVar, tk0.j<DLRSecretConfig> jVar2, tk0.j<lm.f> jVar3, tk0.j<DLREnvironmentInstanceCreator> jVar4) {
        this.module = a4Var;
        this.contextProvider = jVar;
        this.dlrSecretConfigProvider = jVar2;
        this.decryptionHandlerProvider = jVar3;
        this.dlrEnvironmentInstanceCreatorProvider = jVar4;
    }

    public static j4 a(a4 a4Var, tk0.j<Context> jVar, tk0.j<DLRSecretConfig> jVar2, tk0.j<lm.f> jVar3, tk0.j<DLREnvironmentInstanceCreator> jVar4) {
        return new j4(a4Var, jVar, jVar2, jVar3, jVar4);
    }

    public static com.disney.wdpro.commons.settings.b c(a4 a4Var, Context context, DLRSecretConfig dLRSecretConfig, lm.f fVar, DLREnvironmentInstanceCreator dLREnvironmentInstanceCreator) {
        return (com.disney.wdpro.commons.settings.b) tk0.i.e(a4Var.j(context, dLRSecretConfig, fVar, dLREnvironmentInstanceCreator));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.settings.b get() {
        return c(this.module, (Context) this.contextProvider.get(), (DLRSecretConfig) this.dlrSecretConfigProvider.get(), (lm.f) this.decryptionHandlerProvider.get(), (DLREnvironmentInstanceCreator) this.dlrEnvironmentInstanceCreatorProvider.get());
    }
}
