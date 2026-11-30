package com.disney.wdpro.dlr.di;

import android.content.Context;
import com.disney.wdpro.dlr.settings.DLREnvironmentInstanceCreator;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class z8 implements tk0.e<com.disney.wdpro.commons.settings.b> {
    private final tk0.j<Context> contextProvider;
    private final tk0.j<lm.f> decryptionHandlerProvider;
    private final tk0.j<DLREnvironmentInstanceCreator> dlrEnvironmentInstanceCreatorProvider;
    private final r8 module;

    private z8(r8 r8Var, tk0.j<Context> jVar, tk0.j<lm.f> jVar2, tk0.j<DLREnvironmentInstanceCreator> jVar3) {
        this.module = r8Var;
        this.contextProvider = jVar;
        this.decryptionHandlerProvider = jVar2;
        this.dlrEnvironmentInstanceCreatorProvider = jVar3;
    }

    public static z8 a(r8 r8Var, tk0.j<Context> jVar, tk0.j<lm.f> jVar2, tk0.j<DLREnvironmentInstanceCreator> jVar3) {
        return new z8(r8Var, jVar, jVar2, jVar3);
    }

    public static com.disney.wdpro.commons.settings.b c(r8 r8Var, Context context, lm.f fVar, DLREnvironmentInstanceCreator dLREnvironmentInstanceCreator) {
        return (com.disney.wdpro.commons.settings.b) tk0.i.e(r8Var.k(context, fVar, dLREnvironmentInstanceCreator));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.settings.b get() {
        return c(this.module, (Context) this.contextProvider.get(), (lm.f) this.decryptionHandlerProvider.get(), (DLREnvironmentInstanceCreator) this.dlrEnvironmentInstanceCreatorProvider.get());
    }
}
