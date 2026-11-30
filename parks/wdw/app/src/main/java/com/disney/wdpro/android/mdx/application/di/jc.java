package com.disney.wdpro.android.mdx.application.di;

import android.content.Context;

/* JADX INFO: loaded from: classes32.dex */
public final class jc implements jm0.e<com.disney.wdpro.commons.settings.b> {
    private final jm0.j<Context> contextProvider;
    private final jm0.j<en.f> decryptionHandlerProvider;
    private final cc module;
    private final jm0.j<com.disney.wdpro.android.mdx.application.settings.f> wdwEnvironmentInstanceCreatorProvider;

    private jc(cc ccVar, jm0.j<Context> jVar, jm0.j<en.f> jVar2, jm0.j<com.disney.wdpro.android.mdx.application.settings.f> jVar3) {
        this.module = ccVar;
        this.contextProvider = jVar;
        this.decryptionHandlerProvider = jVar2;
        this.wdwEnvironmentInstanceCreatorProvider = jVar3;
    }

    public static jc a(cc ccVar, jm0.j<Context> jVar, jm0.j<en.f> jVar2, jm0.j<com.disney.wdpro.android.mdx.application.settings.f> jVar3) {
        return new jc(ccVar, jVar, jVar2, jVar3);
    }

    public static com.disney.wdpro.commons.settings.b c(cc ccVar, Context context, en.f fVar, com.disney.wdpro.android.mdx.application.settings.f fVar2) {
        return (com.disney.wdpro.commons.settings.b) jm0.i.e(ccVar.k(context, fVar, fVar2));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.settings.b get() {
        return c(this.module, (Context) this.contextProvider.get(), (en.f) this.decryptionHandlerProvider.get(), (com.disney.wdpro.android.mdx.application.settings.f) this.wdwEnvironmentInstanceCreatorProvider.get());
    }
}
