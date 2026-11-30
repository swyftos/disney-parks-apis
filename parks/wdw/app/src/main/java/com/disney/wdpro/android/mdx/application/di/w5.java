package com.disney.wdpro.android.mdx.application.di;

import android.content.Context;

/* JADX INFO: loaded from: classes32.dex */
public final class w5 implements jm0.e<com.disney.wdpro.commons.settings.b> {
    private final jm0.j<Context> contextProvider;
    private final jm0.j<en.f> decryptionHandlerProvider;
    private final jm0.j<c5> mdxSecretConfigProvider;
    private final f5 module;
    private final jm0.j<com.disney.wdpro.android.mdx.application.settings.f> wdwEnvironmentInstanceCreatorProvider;

    private w5(f5 f5Var, jm0.j<Context> jVar, jm0.j<c5> jVar2, jm0.j<en.f> jVar3, jm0.j<com.disney.wdpro.android.mdx.application.settings.f> jVar4) {
        this.module = f5Var;
        this.contextProvider = jVar;
        this.mdxSecretConfigProvider = jVar2;
        this.decryptionHandlerProvider = jVar3;
        this.wdwEnvironmentInstanceCreatorProvider = jVar4;
    }

    public static w5 a(f5 f5Var, jm0.j<Context> jVar, jm0.j<c5> jVar2, jm0.j<en.f> jVar3, jm0.j<com.disney.wdpro.android.mdx.application.settings.f> jVar4) {
        return new w5(f5Var, jVar, jVar2, jVar3, jVar4);
    }

    public static com.disney.wdpro.commons.settings.b c(f5 f5Var, Context context, c5 c5Var, en.f fVar, com.disney.wdpro.android.mdx.application.settings.f fVar2) {
        return (com.disney.wdpro.commons.settings.b) jm0.i.e(f5Var.r(context, c5Var, fVar, fVar2));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.settings.b get() {
        return c(this.module, (Context) this.contextProvider.get(), (c5) this.mdxSecretConfigProvider.get(), (en.f) this.decryptionHandlerProvider.get(), (com.disney.wdpro.android.mdx.application.settings.f) this.wdwEnvironmentInstanceCreatorProvider.get());
    }
}
