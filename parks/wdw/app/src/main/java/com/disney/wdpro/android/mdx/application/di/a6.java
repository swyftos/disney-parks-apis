package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.opp.dine.settings.OppVenueNextSecretConfig;

/* JADX INFO: loaded from: classes32.dex */
public final class a6 implements jm0.e<OppVenueNextSecretConfig> {
    private final jm0.j<c5> mdxSecretConfigProvider;
    private final f5 module;

    private a6(f5 f5Var, jm0.j<c5> jVar) {
        this.module = f5Var;
        this.mdxSecretConfigProvider = jVar;
    }

    public static a6 a(f5 f5Var, jm0.j<c5> jVar) {
        return new a6(f5Var, jVar);
    }

    public static OppVenueNextSecretConfig c(f5 f5Var, c5 c5Var) {
        return (OppVenueNextSecretConfig) jm0.i.e(f5Var.v(c5Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public OppVenueNextSecretConfig get() {
        return c(this.module, (c5) this.mdxSecretConfigProvider.get());
    }
}
