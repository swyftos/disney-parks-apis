package com.disney.wdpro.android.mdx.application.di;

/* JADX INFO: loaded from: classes32.dex */
public final class g9 implements jm0.e<dt.a> {
    private final jm0.j<c5> mdxSecretSettingsProvider;
    private final d9 module;

    private g9(d9 d9Var, jm0.j<c5> jVar) {
        this.module = d9Var;
        this.mdxSecretSettingsProvider = jVar;
    }

    public static g9 a(d9 d9Var, jm0.j<c5> jVar) {
        return new g9(d9Var, jVar);
    }

    public static dt.a c(d9 d9Var, c5 c5Var) {
        return (dt.a) jm0.i.e(d9Var.c(c5Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public dt.a get() {
        return c(this.module, (c5) this.mdxSecretSettingsProvider.get());
    }
}
