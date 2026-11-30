package com.disney.wdpro.android.mdx.application;

import android.content.Context;
import com.disney.wdpro.android.mdx.application.di.c5;

/* JADX INFO: loaded from: classes32.dex */
public final class h implements jm0.e<g> {
    private final jm0.j<Context> contextProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<c5> mdxSecretConfigProvider;

    private h(jm0.j<Context> jVar, jm0.j<com.disney.wdpro.analytics.o> jVar2, jm0.j<c5> jVar3) {
        this.contextProvider = jVar;
        this.crashHelperProvider = jVar2;
        this.mdxSecretConfigProvider = jVar3;
    }

    public static h a(jm0.j<Context> jVar, jm0.j<com.disney.wdpro.analytics.o> jVar2, jm0.j<c5> jVar3) {
        return new h(jVar, jVar2, jVar3);
    }

    public static g c(Context context, com.disney.wdpro.analytics.o oVar, c5 c5Var) {
        return new g(context, oVar, c5Var);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public g get() {
        return c((Context) this.contextProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (c5) this.mdxSecretConfigProvider.get());
    }
}
